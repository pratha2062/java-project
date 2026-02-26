package com.codeWithProjects.ecom.Controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.*;

@RestController
@RequestMapping("/api/foods")
public class FoodController {

    // Just some dummy data
    private static List<Map<String, Object>> foods = new ArrayList<>();

    static {
        foods.add(new HashMap<>() {{
            put("id", 1);
            put("name", "Burger");
            put("price", 5.99);
        }});
        foods.add(new HashMap<>() {{
            put("id", 2);
            put("name", "Pizza");
            put("price", 8.99);
        }});
        foods.add(new HashMap<>() {{
            put("id", 3);
            put("name", "Pasta");
            put("price", 7.49);
        }});
    }

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAllFoods() {
        return ResponseEntity.ok(foods);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getFoodById(@PathVariable int id) {
        return foods.stream()
                .filter(f -> (int) f.get("id") == id)
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
