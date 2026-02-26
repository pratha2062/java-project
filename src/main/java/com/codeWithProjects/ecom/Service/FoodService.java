package com.codeWithProjects.ecom.Service;

import com.codeWithProjects.ecom.Model.Food;
import com.codeWithProjects.ecom.repository.FoodRepository;
import com.codeWithProjects.ecom.dto.FoodDTO;  // This should be the only import
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FoodService {

    @Autowired
    private FoodRepository foodRepository;

    public List<FoodDTO> getAllFoods() {
        return foodRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public FoodDTO getFoodById(Long id) {
        Food food = foodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food not found with id: " + id));
        return convertToDTO(food);
    }

    public FoodDTO createFood(FoodDTO foodDTO) {
        Food food = new Food();
        food.setName(foodDTO.getName());
        food.setDescription(foodDTO.getDescription());
        food.setPrice(foodDTO.getPrice());
        food.setImageUrl(foodDTO.getImageUrl());

        Food savedFood = foodRepository.save(food);
        return convertToDTO(savedFood);
    }

    public FoodDTO updateFood(Long id, FoodDTO foodDTO) {
        Food food = foodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food not found with id: " + id));

        food.setName(foodDTO.getName());
        food.setDescription(foodDTO.getDescription());
        food.setPrice(foodDTO.getPrice());
        food.setImageUrl(foodDTO.getImageUrl());

        Food updatedFood = foodRepository.save(food);
        return convertToDTO(updatedFood);
    }

    public void deleteFood(Long id) {
        Food food = foodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food not found with id: " + id));
        foodRepository.delete(food);
    }

    private FoodDTO convertToDTO(Food food) {
        FoodDTO dto = new FoodDTO();
        dto.setId(food.getId());
        dto.setName(food.getName());
        dto.setDescription(food.getDescription());
        dto.setPrice(food.getPrice());
        dto.setImageUrl(food.getImageUrl());
        return dto;
    }
}