package com.bickynani.teashop.repository;
import com.bickynani.teashop.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface BookingRepository extends JpaRepository<Booking,Long> {
  List<Booking> findAllByOrderByCreatedAtDesc();
}