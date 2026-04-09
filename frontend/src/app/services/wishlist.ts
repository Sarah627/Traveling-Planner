import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, map } from 'rxjs';
import { Destination } from '../models/destination';

@Injectable({
  providedIn: 'root'
})
export class WishlistService {
  private baseUrl = 'http://localhost:8080/user/wishlist';

  constructor(private http: HttpClient) {}

  addToWishlist(userId: number, destinationId: number): Observable<any> {
    return this.http.post(`${this.baseUrl}/${userId}/${destinationId}`, {});
  }

  getWishlist(userId: number): Observable<Destination[]> {
    return this.http.get<any[]>(`${this.baseUrl}/${userId}`).pipe(
      map((data: any[]) => {
        if (!Array.isArray(data)) {
          return [];
        }

        return data.map((item: any) => {

          if (item.destination) {
            return item.destination;
          }


          return item;
        });
      })
    );
  }

  removeFromWishlist(userId: number, destinationId: number): Observable<any> {
    return this.http.delete(`${this.baseUrl}/${userId}/${destinationId}`);
  }
}
