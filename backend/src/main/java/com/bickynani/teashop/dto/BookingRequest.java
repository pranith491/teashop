package com.bickynani.teashop.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
public class BookingRequest {
  @NotBlank @Size(max=80) private String customerName;
  @NotBlank @Pattern(regexp="[0-9]{10}",message="Phone must contain exactly 10 digits") private String phone;
  @NotBlank private String itemName;
  @NotNull @Min(1) @Max(20) private Integer quantity;
  @NotNull @DecimalMin("0.01") private BigDecimal unitPrice;
  @NotNull @Future private LocalDateTime pickupTime;
  @Size(max=500) private String notes;
  public String getCustomerName(){return customerName;} public void setCustomerName(String v){customerName=v;}
  public String getPhone(){return phone;} public void setPhone(String v){phone=v;} public String getItemName(){return itemName;} public void setItemName(String v){itemName=v;}
  public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){quantity=v;} public BigDecimal getUnitPrice(){return unitPrice;} public void setUnitPrice(BigDecimal v){unitPrice=v;}
  public LocalDateTime getPickupTime(){return pickupTime;} public void setPickupTime(LocalDateTime v){pickupTime=v;} public String getNotes(){return notes;} public void setNotes(String v){notes=v;}
}