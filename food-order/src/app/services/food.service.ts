import { Injectable } from '@angular/core';
import { FoodItem } from '../models/food.model';

@Injectable({
  providedIn: 'root'
})
export class FoodService {
  private foodItems: FoodItem[] = [
    { id: 1, name: 'Burger', price: 5, quantity: 0 },
    { id: 2, name: 'Pizza', price: 8, quantity: 0 },
    { id: 3, name: 'Pasta', price: 7, quantity: 0 },
  ];

  getAll() {
    return this.foodItems;
  }
}
