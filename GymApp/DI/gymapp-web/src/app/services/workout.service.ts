import { HttpClient } from '@angular/common/http';
import { inject, Injectable, signal } from '@angular/core';
import { Gimnasio } from '../models/gimnasio';
import { Workout } from '../models/workout';


@Injectable({
  providedIn: 'root',
})
export class WorkoutService {
  private http = inject(HttpClient);

  workouts = signal<Workout[]>([]);
  cargando = signal(true);
  error = signal('');

  constructor() {
    this.cargarDatos();
  }

  cargarDatos() {
    this.cargando.set(true);
    this.error.set('');

    this.http
      .get<Gimnasio>(
        'https://raw.githubusercontent.com/HAJAR-NASSIT/gymweb-json/refs/heads/main/gimnasio_comun.json',
      )
      .subscribe({
        next: (datos) => {
          this.workouts.set(datos.workouts);
          this.cargando.set(false);
        },
        error: () => {
          this.error.set('No se han podido cargar los workouts. Inténtalo de nuevo.');
          this.cargando.set(false);
        },
      });
  }
}
