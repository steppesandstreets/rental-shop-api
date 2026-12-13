package com.dsu.roomapi;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gear")
public class GearItemController {
    private final GearItemService service;

    public GearItemController(GearItemService service) {
        this.service = service;
    }

    @GetMapping
    public List<GearItem> getAll(@RequestParam(required = false) String category) {
        return service.getAll(category);
    }

    @GetMapping("/{id}")
    public GearItem getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GearItem create(@RequestBody GearItemRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public GearItem update(@PathVariable Long id, @RequestBody GearItemRequest request) {
        return service.update(id, request);
    }

    @PostMapping("/{id}/rent")
    public GearItem rentItem(@PathVariable Long id) {
        return service.rentItem(id);
    }

    @PostMapping("/{id}/return")
    public GearItem returnItem(@PathVariable Long id) {
        return service.returnItem(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}