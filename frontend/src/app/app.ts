import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink, RouterOutlet, NavigationEnd } from '@angular/router';
import { filter } from 'rxjs';
import { AuthService } from './services/auth';

@Component({
  selector: 'app-root',
  imports: [CommonModule, RouterOutlet, RouterLink],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App implements OnInit {
  private router = inject(Router);
  private authService = inject(AuthService);

  currentUrl = '';
  userRole: string | null = null;

  ngOnInit(): void {
    this.currentUrl = this.router.url;
    this.updateUserRole();

    this.router.events
      .pipe(filter(event => event instanceof NavigationEnd))
      .subscribe(() => {
        this.currentUrl = this.router.url;
        this.updateUserRole();
      });
  }

  updateUserRole(): void {
    const user = this.authService.getUser();
    this.userRole = user ? user.role : null;
  }

  logout(): void {
    this.authService.logout();
    this.userRole = null;
    this.router.navigate(['/login']);
  }

  isLoginPage(): boolean {
    return this.currentUrl === '/login' || this.currentUrl === '/';
  }

  isRegisterPage(): boolean {
    return this.currentUrl === '/register';
  }

  isUserPage(): boolean {
    return (
      this.currentUrl.startsWith('/user') ||
      this.currentUrl.startsWith('/wishlist')
    ) && this.userRole === 'USER';
  }

  isAdminPage(): boolean {
    return this.currentUrl.startsWith('/admin') && this.userRole === 'ADMIN';
  }
}
