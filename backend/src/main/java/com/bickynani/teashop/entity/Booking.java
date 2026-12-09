package com.bickynani.teashop.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
@Entity
@Table(name="bookings")
public class Booking {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(nullable=false,length=80) private String customerName;
  @Column(nullable=false,length=10) private String phone;
  @Column(nullable=false,length=80) private String itemName;
  @Column(nullable=false) private Integer quantity;
  @Column(nullable=false,precision=10,scale=2) private BigDecimal unitPrice;
  @Column(nullable=false,precision=10,scale=2) private BigDecimal totalAmount;
  @Column(nullable=false) private LocalDateTime pickupTime;
  @Column(length=500) private String notes;
  @Column(nullable=false) private LocalDateTime createdAt;
  @PrePersist void onCreate(){createdAt=LocalDateTime.now();}
  public Long getId(){return id;} public String getCustomerName(){return customerName;} public void setCustomerName(String v){customerName=v;}
  public String getPhone(){return phone;} public void setPhone(String v){phone=v;} public String getItemName(){return itemName;} public void setItemName(String v){itemName=v;}
  public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){quantity=v;} public BigDecimal getUnitPrice(){return unitPrice;} public void setUnitPrice(BigDecimal v){unitPrice=v;}
  public BigDecimal getTotalAmount(){return totalAmount;} public void setTotalAmount(BigDecimal v){totalAmount=v;} public LocalDateTime getPickupTime(){return pickupTime;} public void setPickupTime(LocalDateTime v){pickupTime=v;}
  public String getNotes(){return notes;} public void setNotes(String v){notes=v;} public LocalDateTime getCreatedAt(){return createdAt;}
}