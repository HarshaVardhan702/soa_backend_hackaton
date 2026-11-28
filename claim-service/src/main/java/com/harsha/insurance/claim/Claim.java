package com.harsha.insurance.claim;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="claims")
public class Claim {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String policyNumber; private String claimantName; private BigDecimal claimAmount; private String status="SUBMITTED"; private LocalDateTime submittedAt=LocalDateTime.now();
 public Long getId(){return id;} public String getPolicyNumber(){return policyNumber;} public void setPolicyNumber(String v){policyNumber=v;}
 public String getClaimantName(){return claimantName;} public void setClaimantName(String v){claimantName=v;}
 public BigDecimal getClaimAmount(){return claimAmount;} public void setClaimAmount(BigDecimal v){claimAmount=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;} public LocalDateTime getSubmittedAt(){return submittedAt;}
}
