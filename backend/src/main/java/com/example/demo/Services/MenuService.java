package com.example.demo.Services;

import com.example.demo.Model.MenuItem;
import com.example.demo.Repository.MenuItemRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MenuService {
    private final MenuItemRepository repository;
    public MenuService(MenuItemRepository repository) { this.repository = repository; }
    public List<MenuItem> getAll() { return repository.findAll(); }
    public MenuItem getById(Long id) { return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Menu item not found.")); }
    public MenuItem create(MenuItem item) { item.setName(item.getName().trim()); item.setCategory(item.getCategory().trim()); return repository.save(item); }
    public MenuItem update(Long id, MenuItem input) {
        MenuItem item = getById(id);
        item.setName(input.getName().trim()); item.setCategory(input.getCategory().trim());
        item.setPrice(input.getPrice()); item.setAvailable(input.isAvailable());
        return repository.save(item);
    }
    public void delete(Long id) { if (!repository.existsById(id)) throw new IllegalArgumentException("Menu item not found."); repository.deleteById(id); }
}
