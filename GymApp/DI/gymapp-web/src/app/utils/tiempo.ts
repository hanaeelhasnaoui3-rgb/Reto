import { Ejercicio } from '../models/ejercicio';
import { Workout } from '../models/workout';

// Tiempo de un ejercicio = duración de cada serie + un descanso por serie
export function calcularTiempoEjercicio(ejercicio: Ejercicio): number {
  let total = 0;
  for (const serie of ejercicio.series) {
    total = total + serie.duracion + ejercicio.descanso;
  }
  return total;
}

// Tiempo de un workout = suma del tiempo de todos sus ejercicios
export function calcularTiempoWorkout(workout: Workout): number {

  let total = 0;
  for (const ejercicio of workout.ejercicios) {
    total = total + calcularTiempoEjercicio(ejercicio);
  }

  return total;
  
}
