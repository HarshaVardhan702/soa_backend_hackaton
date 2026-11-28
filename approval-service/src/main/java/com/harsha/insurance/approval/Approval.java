package com.harsha.insurance.approval;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="approvals")
public class Approval {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Long claimId; private String policyNumber; private String decision; private String remarks; private LocalDateTime processedAt=LocalDateTime.now();
 public Long getId(){return id;} public Long getClaimId(){return claimId;} public void setClaimId(Long v){claimId=v;}
 public String getPolicyNumber(){return policyNumber;} public void setPolicyNumber(String v){policyNumber=v;}
 public String getDecision(){return decision;} public void setDecision(String v){decision=v;}
 public String getRemarks(){return remarks;} public void setRemarks(String v){remarks=v;}
 public LocalDateTime getProcessedAt(){return processedAt;}
}
