package com.example.itemapi.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.itemapi.model.Item;
import com.example.itemapi.service.ItemService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/items")
public class ItemController {

    private ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    // Add a new item
    @PostMapping
    public ResponseEntity<?> addItem(@RequestBody Item item){

        if (item.getName() == null || item.getName().isBlank()
                || item.getDescription() == null || item.getDescription().isBlank()) {

            return new ResponseEntity<>("Name and description are required",
                    HttpStatus.BAD_REQUEST);
        }

        Item savedItem = itemService.addItem(item);
        return new ResponseEntity<>(savedItem, HttpStatus.CREATED);
    }


    // Get a single item by id
    @GetMapping("/{id}")
    public ResponseEntity<?> getItemById(@PathVariable int id) {

        Item item = itemService.getItemById(id);

        if (item == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Item not found");
        }

        return ResponseEntity.ok(item);
    }
}

