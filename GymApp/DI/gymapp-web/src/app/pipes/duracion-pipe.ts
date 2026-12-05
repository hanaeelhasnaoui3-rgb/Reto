import { Pipe, PipeTransform } from '@angular/core';

// Convierte segundos en formato mm:ss. Ejemplo: 322 -> "05:22"
@Pipe({
  name: 'duracion',
})

export class DuracionPipe implements PipeTransform {

  transform(segundos: number): string {
    const minutos = Math.floor(segundos / 60);
    const resto = segundos % 60;

    const mm = String(minutos).padStart(2, '0');
    const ss = String(resto).padStart(2, '0');

    return mm + ':' + ss;
  }
  
}
