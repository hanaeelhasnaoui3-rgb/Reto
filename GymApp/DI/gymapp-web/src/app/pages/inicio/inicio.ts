import { Component, computed, inject, signal } from '@angular/core';

import { WorkoutDetail } from '../../components/workout-detail/workout-detail';
import { WorkoutFilter } from '../../components/workout-filter/workout-filter';
import { WorkoutList } from '../../components/workout-list/workout-list';

import { Workout } from '../../models/workout';
import { WorkoutService } from '../../services/workout.service';
import { FiltroNivel } from '../../models/nivel';
import { categoriaDeNivel } from '../../utils/niveles';

@Component({
  imports: [WorkoutList, WorkoutDetail, WorkoutFilter],

  selector: 'app-inicio',
  styleUrl: './inicio.css',
  templateUrl: './inicio.html',
})
export class Inicio {

   servicio = inject(WorkoutService);

  seleccionado = signal<Workout | null>(null);

  // Al principio: búsqueda vacía y todos los niveles.
  busqueda = signal('');
  nivel = signal<FiltroNivel>('todos');

  // Se actualiza al cambiar los datos, la búsqueda o el nivel.
  workoutsFiltrados = computed(() => {
    const texto = this.busqueda().trim().toLowerCase();
    const nivelElegido = this.nivel();

    return this.servicio.workouts().filter((workout) => {
      const coincideNombre = workout.nombre
        .toLowerCase()
        .includes(texto);

      const coincideNivel =
        nivelElegido === 'todos' ||
        categoriaDeNivel(workout.nivel) === nivelElegido;

      return coincideNombre && coincideNivel;
    });
  });

  cambiarBusqueda(texto: string): void {
    this.busqueda.set(texto);
    this.revisarSeleccion();
  }

  cambiarNivel(nivel: FiltroNivel): void {
    this.nivel.set(nivel);
    this.revisarSeleccion();
  }

  // Limpia el detalle si la rutina seleccionada deja de estar visible.
  private revisarSeleccion(): void {
    const actual = this.seleccionado();

    if (actual && !this.workoutsFiltrados().includes(actual)) {
      this.seleccionado.set(null);
    }
  }
  indiceSeleccionado = computed(() => {
  const actual = this.seleccionado();

  return actual ? this.servicio.workouts().indexOf(actual) : -1;
  });
}
