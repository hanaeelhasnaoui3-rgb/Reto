import { Categoria } from '../models/nivel';

// Agrupa el nivel numerico (0 a 4) en una categoria:
// 0-1 = principiante, 2-3 = intermedio, 4 = avanzado

export function categoriaDeNivel(nivel: number): Categoria {

  if (nivel <= 1) {
    return 'principiante';
  }

  if (nivel <= 3) {
    return 'intermedio';
  }
  
  return 'avanzado';

}