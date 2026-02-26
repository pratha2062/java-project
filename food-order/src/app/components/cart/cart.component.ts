import { Component, OnInit } from '@angular/core';
import { CartService } from '../../services/cart.service';
import { FoodItem } from '../../models/food.model';

@Component({
  selector: 'app-cart',
  templateUrl: './cart.component.html'
})
export class CartComponent implements OnInit {

  cart: FoodItem[] = [];

  constructor(private cartService: CartService) {}

  ngOnInit() {
    this.cartService.cart$.subscribe(items => {
      this.cart = items;
    });
  }

  total() {
    return this.cartService.total();
  }

  remove(item: FoodItem) {
    this.cartService.removeFromCart(item);
  }

  clear() {
    this.cartService.clearCart();
  }
}
