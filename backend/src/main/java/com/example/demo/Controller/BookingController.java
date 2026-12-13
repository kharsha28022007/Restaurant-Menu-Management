package com.example.demo.Controller;

import com.example.demo.Model.Booking;
import com.example.demo.Services.BookingService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService service;
    public BookingController(BookingService service) { this.service = service; }

    @GetMapping public List<Booking> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public Booking getById(@PathVariable Long id) { return service.getById(id); }

    @PostMapping public Booking create(@RequestBody BookingRequest request) {
        return service.create(request.customerName, request.menuItemId, request.quantity);
    }

    @PatchMapping("/{id}/status") public Booking updateStatus(@PathVariable Long id, @RequestBody StatusRequest request) {
        return service.updateStatus(id, request.status);
    }

    @DeleteMapping("/{id}") public Map<String, String> delete(@PathVariable Long id) {
        service.delete(id); return Map.of("message", "Booking deleted.");
    }

    public static class BookingRequest {
        public String customerName;
        public Long menuItemId;
        public int quantity;
    }
    public static class StatusRequest { public String status; }
}
