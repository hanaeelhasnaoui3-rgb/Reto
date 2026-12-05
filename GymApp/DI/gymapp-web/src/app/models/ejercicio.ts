import { Serie } from './serie';

export interface Ejercicio {
  nombre: string;
  descripcion: string;
  descanso: number;
  series: Serie[];
}
