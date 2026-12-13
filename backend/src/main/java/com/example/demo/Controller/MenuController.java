package com.example.demo.Controller;

import com.example.demo.Model.MenuItem;
import com.example.demo.Services.MenuService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {
    private final MenuService service;
    public MenuController(MenuService service) { this.service = service; }

    @GetMapping public List<MenuItem> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public MenuItem getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public MenuItem create(@Valid @RequestBody MenuItem item) { return service.create(item); }
    @PutMapping("/{id}") public MenuItem update(@PathVariable Long id, @Valid @RequestBody MenuItem item) { return service.update(id, item); }
    @DeleteMapping("/{id}") public java.util.Map<String, String> delete(@PathVariable Long id) {
        service.delete(id); return java.util.Map.of("message", "Menu item deleted.");
    }
}
