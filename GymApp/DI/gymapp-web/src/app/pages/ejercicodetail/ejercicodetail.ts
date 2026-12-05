import { Component, computed, inject } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { toSignal } from '@angular/core/rxjs-interop';

import { WorkoutService } from '../../services/workout.service';
import { DuracionPipe } from '../../pipes/duracion-pipe';
import { calcularTiempoEjercicio } from '../../utils/tiempo';
@Component({
  imports: [RouterLink, DuracionPipe],
  selector: 'app-ejercicodetail',
  styleUrl: './ejercicodetail.css',
  templateUrl: './ejercicodetail.html',
})
export class Ejercicodetail {

  servicio = inject(WorkoutService);
  ruta = inject(ActivatedRoute);

  // Los dos números que vienen en la URL.
  workoutIndice = Number(
    this.ruta.snapshot.paramMap.get('workout')
  );

  ejercicioIndice = Number(
    this.ruta.snapshot.paramMap.get('ejercicio')
  );

  // Busca el ejercicio cuando se cargan los workouts.
  ejercicio = computed(() => {
    const workouts = this.servicio.workouts();
    const workout = workouts[this.workoutIndice];

    if (workout === undefined) {
      return null;
    }

    const ejercicio = workout.ejercicios[this.ejercicioIndice];

    if (ejercicio === undefined) {
      return null;
    }

    return ejercicio;
  });

  tiempoTotal(): number {
    const actual = this.ejercicio();

    if (actual === null) {
      return 0;
    }

    return calcularTiempoEjercicio(actual);
  }
}
