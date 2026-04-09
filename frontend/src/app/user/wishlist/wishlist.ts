import { Router } from '@angular/router';
import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { WishlistService } from '../../services/wishlist';
import { AuthService } from '../../services/auth';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-wishlist',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './wishlist.html'
})
export class WishlistComponent implements OnInit {
  wishlist: any[] = [];
  userId: number | null = null;

  constructor(
    private wishlistService: WishlistService,
    private authService: AuthService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.userId = this.authService.getUserId();

    if (this.userId !== null) {
      this.loadWishlist();
    } else {
      console.error('userId is missing');
    }
  }

  loadWishlist(): void {
    if (this.userId === null) return;

    this.wishlistService.getWishlist(this.userId).subscribe({
      next: (data) => {
        this.wishlist = data;
      },
      error: (error) => {
        console.error('Failed to load wishlist', error);
      }
    });
  }

  goBack(): void {
    this.router.navigate(['/user']);
  }

  removeFromWishlist(destinationId: number): void {
    if (this.userId === null) return;

    this.wishlistService.removeFromWishlist(this.userId, destinationId).subscribe({
      next: () => {
        this.loadWishlist();
      },
      error: (error) => {
        console.error('Failed to remove from wishlist', error);
      }
    });
  }
}
