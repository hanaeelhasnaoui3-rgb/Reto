import { Component, input, output } from '@angular/core';
import { FiltroNivel } from '../../models/nivel';

@Component({
  imports: [],
  selector: 'app-workout-filter',
  styleUrl: './workout-filter.css',
  templateUrl: './workout-filter.html',
})
export class WorkoutFilter {
  busqueda = input('');
  nivel = input<FiltroNivel>('todos');

  busquedaChange = output<string>();
  nivelChange = output<FiltroNivel>();

  limpiar(): void {
    this.busquedaChange.emit('');
    this.nivelChange.emit('todos');
  }
}