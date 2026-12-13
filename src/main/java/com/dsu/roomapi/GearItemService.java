package com.dsu.roomapi;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class GearItemService {
    private final GearItemRepository repository;

    public GearItemService(GearItemRepository repository) {
        this.repository = repository;
    }

    public List<GearItem> getAll(String category) {
        if (category == null || category.isBlank()) {
            return repository.findAll();
        }
        String normalized = category.trim().toUpperCase();
        return repository.findAll().stream()
                .filter(item -> item.getCategory().equalsIgnoreCase(normalized))
                .toList();
    }

    public GearItem getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Gear item not found: " + id));
    }

    public GearItem create(GearItemRequest request) {
        validateRequest(request);
        GearItem item = new GearItem(
                null,
                request.getName().trim(),
                request.getCategory().trim().toUpperCase(),
                request.getDailyRate(),
                request.getTotalQuantity(),
                request.getTotalQuantity()
        );
        return repository.save(item);
    }

    public GearItem update(Long id, GearItemRequest request) {
        validateRequest(request);
        GearItem existing = getById(id);

        int rentedCount = existing.getTotalQuantity() - existing.getAvailableQuantity();
        if (request.getTotalQuantity() < rentedCount) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Total quantity cannot be less than currently rented count (" + rentedCount + ")"
            );
        }

        existing.setName(request.getName().trim());
        existing.setCategory(request.getCategory().trim().toUpperCase());
        existing.setDailyRate(request.getDailyRate());
        existing.setTotalQuantity(request.getTotalQuantity());
        existing.setAvailableQuantity(request.getTotalQuantity() - rentedCount);

        return repository.save(existing);
    }

    public GearItem rentItem(Long id) {
        GearItem item = getById(id);
        if (item.getAvailableQuantity() <= 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "No units available to rent for item: " + id);
        }
        item.setAvailableQuantity(item.getAvailableQuantity() - 1);
        return repository.save(item);
    }

    public GearItem returnItem(Long id) {
        GearItem item = getById(id);
        if (item.getAvailableQuantity() >= item.getTotalQuantity()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "All units are already returned for item: " + id);
        }
        item.setAvailableQuantity(item.getAvailableQuantity() + 1);
        return repository.save(item);
    }

    public void delete(Long id) {
        if (!repository.deleteById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Gear item not found: " + id);
        }
    }

    private void validateRequest(GearItemRequest request) {
        if (request == null || request.getName() == null || request.getName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name is required");
        }
        if (request.getCategory() == null || request.getCategory().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Category is required");
        }
        if (request.getDailyRate() == null || request.getDailyRate().compareTo(BigDecimal.ZERO) < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Daily rate must be zero or positive");
        }
        if (request.getTotalQuantity() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Total quantity cannot be negative");
        }
    }
}