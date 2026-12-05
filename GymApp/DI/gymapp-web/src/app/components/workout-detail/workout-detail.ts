import { Component, Input } from '@angular/core';
import { RouterLink } from '@angular/router';

import { Workout } from '../../models/workout';
import { Ejercicio } from '../../models/ejercicio';
import { DuracionPipe } from '../../pipes/duracion-pipe';
import {
  calcularTiempoEjercicio,
  calcularTiempoWorkout,
} from '../../utils/tiempo';

@Component({
  selector: 'app-workout-detail',
  imports: [DuracionPipe, RouterLink],
  templateUrl: './workout-detail.html',
  styleUrl: './workout-detail.css',
})
export class WorkoutDetail {
  @Input() workout: Workout | null = null;
  @Input() workoutIndice = -1;

  tiempoEjercicio(ejercicio: Ejercicio): number {
    return calcularTiempoEjercicio(ejercicio);
  }

  tiempoTotal(): number {
    let total = 0;

    if (this.workout !== null) {
      total = calcularTiempoWorkout(this.workout);
    }

    return total;
  }
}