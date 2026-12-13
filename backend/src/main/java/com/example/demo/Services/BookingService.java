package com.example.demo.Services;

import com.example.demo.Model.Booking;
import com.example.demo.Model.MenuItem;
import com.example.demo.Repository.BookingRepository;
import com.example.demo.Repository.MenuItemRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final MenuItemRepository menuRepository;
    public BookingService(BookingRepository bookingRepository, MenuItemRepository menuRepository) {
        this.bookingRepository = bookingRepository; this.menuRepository = menuRepository;
    }
    public List<Booking> getAll() { return bookingRepository.findAllByOrderByBookingTimeDesc(); }
    public Booking getById(Long id) { return bookingRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Booking not found.")); }
    public Booking create(String customerName, Long menuItemId, int quantity) {
        if (customerName == null || customerName.isBlank()) throw new IllegalArgumentException("Customer name is required.");
        if (quantity < 1 || quantity > 100) throw new IllegalArgumentException("Quantity must be between 1 and 100.");
        MenuItem item = menuRepository.findById(menuItemId).orElseThrow(() -> new IllegalArgumentException("Menu item not found."));
        if (!item.isAvailable()) throw new IllegalArgumentException("This menu item is not available.");
        Booking booking = new Booking();
        booking.setCustomerName(customerName.trim());
        booking.setMenuItem(item);
        booking.setQuantity(quantity);
        booking.setTotalPrice(item.getPrice().multiply(BigDecimal.valueOf(quantity)));
        booking.setStatus("BOOKED");
        return bookingRepository.save(booking);
    }
    public Booking updateStatus(Long id, String status) {
        if (status == null || !List.of("BOOKED", "PREPARING", "COMPLETED", "CANCELLED").contains(status.toUpperCase()))
            throw new IllegalArgumentException("Status must be BOOKED, PREPARING, COMPLETED, or CANCELLED.");
        Booking booking = getById(id); booking.setStatus(status.toUpperCase()); return bookingRepository.save(booking);
    }
    public void delete(Long id) { if (!bookingRepository.existsById(id)) throw new IllegalArgumentException("Booking not found."); bookingRepository.deleteById(id); }
}
