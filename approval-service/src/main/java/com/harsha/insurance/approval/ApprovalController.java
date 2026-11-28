package com.harsha.insurance.approval;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/approvals")
public class ApprovalController {
 private final ApprovalRepository repo; public ApprovalController(ApprovalRepository r){repo=r;}
 record DecisionRequest(Long claimId,String policyNumber,String decision,String remarks){}
 @PostMapping public Approval create(@RequestBody DecisionRequest d){Approval a=new Approval();a.setClaimId(d.claimId());a.setPolicyNumber(d.policyNumber());a.setDecision(d.decision());a.setRemarks(d.remarks());return repo.save(a);}
 @GetMapping public List<Approval> all(){return repo.findAll();}
 @GetMapping("/{id}") public Approval one(@PathVariable Long id){return repo.findById(id).orElseThrow();}
}
