import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';
import { FoodItem } from '../models/food.model';

@Injectable({
  providedIn: 'root'
})
export class CartService {

  private cart: FoodItem[] = [];
  private cartSubject = new BehaviorSubject<FoodItem[]>(this.cart);

  cart$ = this.cartSubject.asObservable();

  getCart() {
    return this.cart;
  }

  addToCart(item: FoodItem) {
    const exist = this.cart.find(f => f.id === item.id);

    if (exist) {
      exist.quantity++;
    } else {
      this.cart.push({ ...item, quantity: 1 });
    }

    this.cartSubject.next(this.cart);
  }

  removeFromCart(item: FoodItem) {
    this.cart = this.cart.filter(f => f.id !== item.id);
    this.cartSubject.next(this.cart);
  }

  clearCart() {
    this.cart = [];
    this.cartSubject.next(this.cart);
  }

  total() {
    return this.cart.reduce((sum, item) => sum + item.price * item.quantity, 0);
  }
}
