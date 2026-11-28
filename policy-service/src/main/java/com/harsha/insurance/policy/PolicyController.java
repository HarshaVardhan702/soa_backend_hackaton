package com.harsha.insurance.policy;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
@RestController @RequestMapping("/api/policies")
public class PolicyController {
 private final PolicyRepository repo; public PolicyController(PolicyRepository r){repo=r;}
 @PostMapping public Policy create(@RequestBody Policy p){ if(p.getPolicyNumber()==null || p.getHolderName()==null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"policyNumber and holderName are required"); return repo.save(p); }
 @GetMapping public List<Policy> all(){return repo.findAll();}
 @GetMapping("/{id}") public Policy one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 @GetMapping("/number/{number}") public Policy byNumber(@PathVariable String number){return repo.findByPolicyNumber(number).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Policy not found"));}
 @PutMapping("/{id}") public Policy update(@PathVariable Long id,@RequestBody Policy p){Policy old=one(id); old.setHolderName(p.getHolderName());old.setCoverageAmount(p.getCoverageAmount());old.setActive(p.isActive());return repo.save(old);}
 @DeleteMapping("/{id}") public Map<String,String> delete(@PathVariable Long id){repo.delete(one(id));return Map.of("message","Policy deleted");}
}
