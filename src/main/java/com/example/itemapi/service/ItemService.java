package com.example.itemapi.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.itemapi.model.Item;

@Service
public class ItemService {

    private List<Item> items = new ArrayList<>();
    private int idCounter = 1;

    // Add a new item
    public Item addItem(Item item) {
        item.setId(idCounter++);
        items.add(item);
        return item;
    }

    // Get single item by id
    public Item getItemById(int id) {

        for (Item item : items) {
            if (item.getId() == id) {
                return item;
            }
        }

        return null;
    }
}

