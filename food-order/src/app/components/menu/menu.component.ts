import { Component } from '@angular/core';

interface MenuItem {
  name: string;
  description: string;
  price: number;
  image: string;
}

@Component({
  selector: 'app-menu',
  templateUrl: './menu.component.html',
  styleUrls: ['./menu.component.css']
})
export class MenuComponent {
  menuItems: MenuItem[] = [
    {
      name: 'Cheeseburger',
      description: 'Juicy beef patty with melted cheese and fresh veggies.',
      price: 8.99,
      image: 'https://images.unsplash.com/photo-1550547660-d9450f859349?auto=format&fit=crop&w=800&q=80'
    },
    {
      name: 'Margherita Pizza',
      description: 'Classic pizza with tomato, mozzarella, and basil.',
      price: 12.5,
      image: 'https://ooni.com/cdn/shop/articles/20220211142347-margherita-9920_ba86be55-674e-4f35-8094-2067ab41a671.jpg?crop=center&height=800&v=1737104576&width=800'
    },
    {
      name: 'Caesar Salad',
      description: 'Fresh romaine, parmesan, croutons, and Caesar dressing.',
      price: 7.5,
      image: 'https://media.chefdehome.com/750/0/0/caesar/classic-caesar-salad.jpg'
    },
    {
      name: 'Grilled Sandwich',
      description: 'Toasted sandwich with fresh veggies and cheese.',
      price: 6.99,
      image: 'https://images.unsplash.com/photo-1600891964599-f61ba0e24092?auto=format&fit=crop&w=800&q=80'
    }
  ];

  addToCart(item: MenuItem) {
    alert(`${item.name} added to cart!`);
  }
}
