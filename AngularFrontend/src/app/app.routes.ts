import { Routes } from '@angular/router';
import {Orders} from './orders/orders';
import {AuthGuard} from './guards/auth-guard';

export const routes: Routes = [
  {
    path: 'orders',
    component: Orders,
    canActivate: [AuthGuard],
    data: { roles: ['USER'] }
  }
];
