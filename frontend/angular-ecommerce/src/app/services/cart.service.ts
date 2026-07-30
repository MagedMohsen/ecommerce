import { Injectable } from '@angular/core';
import { CartItem } from '../common/cart-item';
import { Subject } from 'rxjs/internal/Subject';

@Injectable({
  providedIn: 'root'
})
export class CartService {

  cartItems: CartItem[] = [];

  totalPrice: Subject<number> = new Subject<number>();
  totalQuantity: Subject<number> = new Subject<number>();

  addToCart(cartItem: CartItem) {
    let itemExistsInCart: boolean = false;
    if (this.cartItems.length > 0) {
      for (let tempCartItem of this.cartItems) {
        if (tempCartItem.id === cartItem.id) {
          tempCartItem.quantity++;
          itemExistsInCart = true;
          break;
        }
      }
      if (!itemExistsInCart) {
        this.cartItems.push(cartItem);
      }
    } else {
      this.cartItems.push(cartItem);
    }
    this.updateCartTotals();
    console.log(`Total Price: ${this.totalPrice}, Total Quantity: ${this.totalQuantity}`);
  }

  updateCartTotals() {
    let totalQuantity = 0;
    let totalPrice = 0;

    for (let cartItem of this.cartItems) {
      totalQuantity += cartItem.quantity;
      totalPrice += cartItem.quantity * cartItem.unitPrice;
    }

    this.totalQuantity.next(totalQuantity);
    this.totalPrice.next(totalPrice);
    console.log(`Total Price: ${totalPrice}, Total Quantity: ${totalQuantity}`);
  }

  decrementQuantity(cartItem: CartItem) {
    cartItem.quantity--;
    if (cartItem.quantity === 0) {
      this.removeFromCart(cartItem);
    } else {
      this.updateCartTotals();
    }
  }

  removeFromCart(cartItem: CartItem) {
    const itemIndex = this.cartItems.findIndex(item => item.id === cartItem.id);
    if (itemIndex > -1) {
      this.cartItems.splice(itemIndex, 1);
      this.updateCartTotals();
    }

  }

  constructor() { }
}
