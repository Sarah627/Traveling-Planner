import { Routes } from '@angular/router';
import { LoginComponent } from './auth/login/login';
import { RegisterComponent } from './auth/register/register';
import { AdminDashboardComponent } from './admin/admin-dashboard/admin-dashboard';
import { UserDashboardComponent } from './user/user-dashboard/user-dashboard';
import { DestinationDetailsComponent } from './user/destination-details/destination-details';
import { WishlistComponent } from './user/wishlist/wishlist';

export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  { path: 'register', component: RegisterComponent },
  { path: 'admin', component: AdminDashboardComponent },
  { path: 'user', component: UserDashboardComponent },
  { path: 'user/destination/:id', component: DestinationDetailsComponent },
  { path: 'wishlist', component: WishlistComponent }
];
