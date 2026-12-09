package com.bickynani.teashop.service;
import com.bickynani.teashop.dto.BookingRequest;
import com.bickynani.teashop.entity.Booking;
import com.bickynani.teashop.repository.BookingRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;
@Service
public class BookingService {
  private final BookingRepository repository;
  private static final Map<String,BigDecimal> MENU=Map.of(
    "Ginger Tea",new BigDecimal("60"),"Elaichi Tea",new BigDecimal("50"),
    "Special Masala Tea",new BigDecimal("100"),"Normal Milk Tea",new BigDecimal("50"),
    "Lemon Tea",new BigDecimal("70"),"Sulaimani Tea",new BigDecimal("80"),
    "Vanilla Scoop",new BigDecimal("70"),"Chocolate Scoop",new BigDecimal("90"),
    "Strawberry Scoop",new BigDecimal("80"));
  public BookingService(BookingRepository repository){this.repository=repository;}
  public Booking create(BookingRequest request){
    BigDecimal officialPrice=MENU.get(request.getItemName());
    if(officialPrice==null) throw new IllegalArgumentException("Please choose an item from the menu.");
    if(officialPrice.compareTo(request.getUnitPrice())!=0) throw new IllegalArgumentException("Menu price does not match. Refresh and try again.");
    Booking b=new Booking(); b.setCustomerName(request.getCustomerName().trim()); b.setPhone(request.getPhone());
    b.setItemName(request.getItemName()); b.setQuantity(request.getQuantity()); b.setUnitPrice(officialPrice);
    b.setTotalAmount(officialPrice.multiply(BigDecimal.valueOf(request.getQuantity()))); b.setPickupTime(request.getPickupTime()); b.setNotes(request.getNotes());
    return repository.save(b);
  }
  public List<Booking> all(){return repository.findAllByOrderByCreatedAtDesc();}
  public void delete(Long id){if(!repository.existsById(id))throw new IllegalArgumentException("Booking not found.");repository.deleteById(id);}
}