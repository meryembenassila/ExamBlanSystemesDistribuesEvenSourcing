import { Injectable } from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class OrderService {
  constructor(private httpClient:HttpClient) {
  }
  private  apiUrl= "http://localhost:9999/ORDER-SERVICE/commandes/query/commandes";

  getOrders():Observable<any[]>{
    return  this.httpClient.get<any[]>(this.apiUrl);
  }
}
