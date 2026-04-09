import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { DestinationService } from '../../services/destination';
import { DestinationSuggestion } from '../../models/destination-suggestion';

@Component({
  selector: 'app-admin-dashboard',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './admin-dashboard.html'
})
export class AdminDashboardComponent {
  countryName = '';
  suggestions: DestinationSuggestion[] = [];
  addedMessage = '';
  errorMessage = '';

  constructor(private destinationService: DestinationService) {}

  searchSuggestions(): void {
    if (!this.countryName.trim()) {
      return;
    }

    this.destinationService.getSuggestions(this.countryName).subscribe({
      next: (data) => {
        this.suggestions = data;
        this.errorMessage = '';
        this.addedMessage = '';
      },
      error: () => {
        this.errorMessage = 'Could not fetch suggestions';
        this.suggestions = [];
      }
    });
  }

  addDestination(destination: DestinationSuggestion): void {
    this.destinationService.addDestination(destination).subscribe({
      next: () => {
        this.addedMessage = 'Destination added successfully';
        this.suggestions = this.suggestions.filter(item => item.name !== destination.name);
      },
      error: () => {
        this.errorMessage = 'Destination already exists';
      }
    });
  }}
