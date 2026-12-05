import { Ejercicio } from './ejercicio';

export interface Workout {
  nombre: string;
  descripcion: string;
  nivel: number;
  video: string;
  ejercicios: Ejercicio[];
}

