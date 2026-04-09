import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { AuthService } from '../../services/auth';
import { RegisterRequest } from '../../models/register-request';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [FormsModule, CommonModule, RouterModule],
  templateUrl: './register.html'
})
export class RegisterComponent {
  registerData: RegisterRequest = {
    email: '',
    password: '',
    name: '',
    role: 'USER'
  };

  successMessage = '';
  errorMessage = '';

  constructor(private authService: AuthService) {}

  onRegister(): void {
    this.authService.register(this.registerData).subscribe({
      next: () => {
        this.successMessage = 'Account created successfully';
        this.errorMessage = '';
      },
      error: () => {
        this.errorMessage = 'Registration failed';
        this.successMessage = '';
      }
    });
  }
}
