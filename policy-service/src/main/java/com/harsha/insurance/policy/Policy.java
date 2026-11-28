package com.harsha.insurance.policy;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="policies")
public class Policy {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(unique=true,nullable=false) private String policyNumber;
 private String holderName;
 private BigDecimal coverageAmount;
 private boolean active=true;
 public Long getId(){return id;} public String getPolicyNumber(){return policyNumber;} public void setPolicyNumber(String v){policyNumber=v;}
 public String getHolderName(){return holderName;} public void setHolderName(String v){holderName=v;}
 public BigDecimal getCoverageAmount(){return coverageAmount;} public void setCoverageAmount(BigDecimal v){coverageAmount=v;}
 public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
}
