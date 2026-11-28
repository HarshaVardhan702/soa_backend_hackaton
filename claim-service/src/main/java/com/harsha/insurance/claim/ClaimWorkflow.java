package com.harsha.insurance.claim;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.http.HttpHeaders;
import java.math.BigDecimal;
import java.util.Map;

@Service
public class ClaimWorkflow {
    private final ClaimRepository repo;
    private final RestClient client;

    public ClaimWorkflow(ClaimRepository repo, RestClient.Builder loadBalancedRestClientBuilder) {
        this.repo = repo;
        this.client = loadBalancedRestClientBuilder.build();
    }

    @SuppressWarnings("unchecked")
    public Claim submit(Claim claim, String auth) {
        if (claim.getPolicyNumber() == null || claim.getClaimAmount() == null ||
                claim.getClaimantName() == null) {
            throw new IllegalArgumentException(
                    "policyNumber, claimantName and claimAmount are required");
        }

        Map<String, Object> policy = client.get()
                .uri("http://policy-service/api/policies/number/{number}", claim.getPolicyNumber())
                .header(HttpHeaders.AUTHORIZATION, auth)
                .retrieve()
                .body(Map.class);

        if (policy == null) {
            throw new IllegalStateException("Policy Service returned an empty response");
        }

        boolean active = Boolean.TRUE.equals(policy.get("active"));
        BigDecimal coverage = new BigDecimal(String.valueOf(policy.get("coverageAmount")));
        String decision = active && claim.getClaimAmount().compareTo(coverage) <= 0
                ? "APPROVED" : "REJECTED";

        claim.setStatus("SUBMITTED");
        Claim saved = repo.save(claim);

        client.post()
                .uri("http://approval-service/api/approvals")
                .header(HttpHeaders.AUTHORIZATION, auth)
                .body(Map.of(
                        "claimId", saved.getId(),
                        "policyNumber", saved.getPolicyNumber(),
                        "decision", decision,
                        "remarks", decision.equals("APPROVED")
                                ? "Active policy and claim amount is within coverage"
                                : "Inactive policy or claim amount exceeds coverage"))
                .retrieve()
                .toBodilessEntity();

        saved.setStatus(decision);
        return repo.save(saved);
    }
}
