
// Las tres categorias que se ensenan en pantalla
export type Categoria = 'principiante' | 'intermedio' | 'avanzado';

// Lo que se puede elegir en el filtro: una categoria o "todos"
export type FiltroNivel = Categoria | 'todos';