import { Routes } from '@angular/router';

import { Inicio } from './pages/inicio/inicio';
import { Ejercicodetail } from './pages/ejercicodetail/ejercicodetail';
import { Acerca } from './pages/acerca/acerca';
import { Contacto } from './pages/contacto/contacto';

export const routes: Routes = [
  {
    path: '',
    component: Inicio,
    pathMatch: 'full',
  },
  {
    path: 'ejercicio/:workout/:ejercicio',
    component: Ejercicodetail,
  },
  {
    path: 'acerca',
    component: Acerca,
  },
  {
    path: 'contacto',
    component: Contacto,
  },
  {
    path: '**',
    redirectTo: '',
  },
];