import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Destination } from '../models/destination';
import { DestinationSuggestion } from '../models/destination-suggestion';

@Injectable({
  providedIn: 'root'
})
export class DestinationService {
  private adminUrl = 'http://localhost:8080/admin/destination';
  private userUrl = 'http://localhost:8080/user/destination';

  constructor(private http: HttpClient) {}

  getSuggestions(countryName: string): Observable<DestinationSuggestion[]> {
    return this.http.get<DestinationSuggestion[]>(`${this.adminUrl}/name/${countryName}`);
  }

  addDestination(destination: DestinationSuggestion): Observable<Destination> {
    return this.http.post<Destination>(this.adminUrl, destination);
  }

  deleteDestination(id: number): Observable<void> {
    return this.http.delete<void>(`${this.adminUrl}/${id}`);
  }

  getAllDestinations(): Observable<Destination[]> {
    return this.http.get<Destination[]>(this.userUrl);
  }

  getDestinationById(id: number): Observable<Destination> {
    return this.http.get<Destination>(`${this.userUrl}/${id}`);
  }

  searchDestinations(keyword: string): Observable<Destination[]> {
    return this.http.get<Destination[]>(`${this.userUrl}/search/${keyword}`);
  }
}
