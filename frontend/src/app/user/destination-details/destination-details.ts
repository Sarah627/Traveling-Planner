import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { DestinationService } from '../../services/destination';
import { Destination } from '../../models/destination';

@Component({
  selector: 'app-destination-details',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './destination-details.html'
})
export class DestinationDetailsComponent implements OnInit {
  destination: Destination | null = null;

  constructor(
    private route: ActivatedRoute,
    private destinationService: DestinationService
  ) {}

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    console.log('Destination ID:', id);

    this.destinationService.getDestinationById(id).subscribe({
      next: (data: Destination) => {
        console.log('Destination details:', data);
        this.destination = data;
      },
      error: (error) => {
        console.error('Failed to load destination details', error);
      }
    });
  }
}
