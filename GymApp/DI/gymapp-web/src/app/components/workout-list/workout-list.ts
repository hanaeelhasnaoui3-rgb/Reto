import { Component, EventEmitter, Input, Output } from '@angular/core';
import { Workout } from '../../models/workout';
import { WorkoutCard } from '../workout-card/workout-card';

@Component({
  selector: 'app-workout-list',
  imports: [WorkoutCard],  // la lista usa la tarjeta, por eso se importa aqui
  templateUrl: './workout-list.html',
  styleUrl: './workout-list.css',
})

export class WorkoutList{

  // ENTRADAS: los datos que le da App
  @Input() workouts: Workout[] = []; // rutinas ya filtradas
  @Input() seleccionado: Workout | null = null; // rutina elegida (o null si no hay)

  // SALIDA: avisa a App cuando el usuario elige una rutina
  @Output() seleccionar = new EventEmitter<Workout>();

}
