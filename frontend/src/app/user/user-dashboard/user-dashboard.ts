import { Component, OnInit } from '@angular/core';
import { Destination } from '../../models/destination';
import { DestinationService } from '../../services/destination';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';
import { AuthService } from '../../services/auth';
import { WishlistService } from '../../services/wishlist';

@Component({
  selector: 'app-user-dashboard',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './user-dashboard.html'
})
export class UserDashboardComponent implements OnInit {
  destinations: Destination[] = [];
  keyword = '';
  userId: number | null = null;
  isLoading = false;

  constructor(
    private destinationService: DestinationService,
    private authService: AuthService,
    private wishlistService: WishlistService
  ) {}

  ngOnInit(): void {
    this.userId = this.authService.getUserId();
    this.loadDestinations();
  }
  loadDestinations(): void {
    this.isLoading = true;

    this.destinationService.getAllDestinations().subscribe({
      next: (data) => {
        this.destinations = data;
        this.isLoading = false;
      },
      error: () => {
        this.isLoading = false;
      }
    });
  }



 search(): void {
   const trimmedKeyword = this.keyword.trim();
   console.log('keyword:', trimmedKeyword);

   if (!trimmedKeyword) {
     this.loadDestinations();
     return;
   }

   this.destinationService.searchDestinations(trimmedKeyword).subscribe({
     next: (data: Destination[]) => {
       console.log('search result:', data);
       this.destinations = data;
     },
     error: (error) => {
       console.error('Search failed', error);
     }
   });
 }

  addToWishlist(destinationId: number): void {
    if (this.userId === null) {
      return;
    }

    this.wishlistService.addToWishlist(this.userId, destinationId).subscribe();
  }
}
