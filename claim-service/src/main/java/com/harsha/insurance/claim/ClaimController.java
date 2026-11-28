package com.harsha.insurance.claim;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;
@RestController @RequestMapping("/api/claims")
public class ClaimController {
 private final ClaimRepository repo; private final ClaimWorkflow workflow;
 public ClaimController(ClaimRepository r,ClaimWorkflow w){repo=r;workflow=w;}
 @PostMapping public ResponseEntity<?> create(@RequestBody Claim c,@RequestHeader("Authorization") String auth){return ResponseEntity.status(201).body(workflow.submit(c,auth));}
 @GetMapping public List<Claim> all(){return repo.findAll();}
 @GetMapping("/{id}") public Claim one(@PathVariable Long id){return repo.findById(id).orElseThrow();}
 @PutMapping("/{id}") public Claim update(@PathVariable Long id,@RequestBody Claim c){Claim old=one(id);old.setClaimantName(c.getClaimantName());old.setClaimAmount(c.getClaimAmount());old.setPolicyNumber(c.getPolicyNumber());return repo.save(old);}
 @DeleteMapping("/{id}") public Map<String,String> delete(@PathVariable Long id){repo.delete(one(id));return Map.of("message","Claim deleted");}
}
