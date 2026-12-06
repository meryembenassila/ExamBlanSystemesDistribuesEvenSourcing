import {ChangeDetectorRef, Component} from '@angular/core';
import {OrderService} from '../services/order-service';
import {DatePipe, DecimalPipe} from '@angular/common';

@Component({
  selector: 'app-orders',
  imports: [
    DatePipe
  ],
  templateUrl: './orders.html',
  styleUrl: './orders.css',
})
export class Orders {

  orders: any[] = [];
  errorMessage: string = '';

  constructor(private orderService: OrderService, private cdr: ChangeDetectorRef) {}

  ngOnInit(): void {
    this.orderService.getOrders().subscribe({

      next: (data) => {
        console.log('Données reçues :', data);


        this.orders = data;
        this.errorMessage = '';
        this.cdr.detectChanges();
        console.log()
      },

      error: (err) => {
        console.error('Erreur :', err);
        this.errorMessage = 'Erreur lors de la récupération des orders.';
        this.cdr.detectChanges();
      }
    });
  }
}
