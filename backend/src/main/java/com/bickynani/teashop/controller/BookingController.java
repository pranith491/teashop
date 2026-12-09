package com.bickynani.teashop.controller;
import com.bickynani.teashop.dto.BookingRequest;
import com.bickynani.teashop.entity.Booking;
import com.bickynani.teashop.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/bookings")
public class BookingController {
  private final BookingService service;
  public BookingController(BookingService service){this.service=service;}
  @PostMapping @ResponseStatus(HttpStatus.CREATED) public Booking create(@Valid @RequestBody BookingRequest request){return service.create(request);}
  @GetMapping public List<Booking> all(){return service.all();}
  @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
  @GetMapping("/health") public Map<String,String> health(){return Map.of("status","UP","shop","bicky_nani_021");}
}