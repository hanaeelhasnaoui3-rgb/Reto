import { TitleCasePipe } from '@angular/common';
import { Component, EventEmitter, Input, Output } from '@angular/core';
import { Categoria } from '../../models/nivel';
import { Workout } from '../../models/workout';
import { DuracionPipe } from '../../pipes/duracion-pipe';
import { categoriaDeNivel } from '../../utils/niveles';
import { calcularTiempoWorkout } from '../../utils/tiempo';


@Component({
  selector: 'app-workout-card',
  imports: [DuracionPipe, TitleCasePipe], // los dos pipes que se usan en el HTML
  templateUrl: './workout-card.html',
  styleUrl: './workout-card.css',
})

export class WorkoutCard {

  // ENTRADAS: las pasa workout-list
  @Input() workout!: Workout; // la rutina que se dibuja
  @Input() seleccionado = false; // true si es la rutina elegida

  // SALIDA: avisa a la lista cuando se pulsa la tarjeta
  @Output() seleccionar = new EventEmitter<Workout>();

  // Nivel en texto: 'principiante', 'intermedio' o 'avanzado'
  categoria(): Categoria {
    return categoriaDeNivel(this.workout.nivel);
  }

  // Tiempo total de la rutina, en segundos
  tiempoTotal(): number {
    return calcularTiempoWorkout(this.workout);
  }

  
}