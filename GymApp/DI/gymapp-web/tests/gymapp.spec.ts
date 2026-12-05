import { test, expect } from '@playwright/test';
import datos from "./fitxures/gimnasio_comun.json";

test('GymApp carga todos los workouts del JSON', async ({ page }) => {
  await page.goto('http://localhost:4200');

  // Comprobar que el JSON contiene 14 workouts
  expect(datos.workouts.length).toBe(14);

  // Comprobar que Angular muestra las 14 rutinas
  await expect(page.getByText('14 rutinas', { exact: true })).toBeVisible();
});

test('Filtro Principiante', async ({ page }) => {
  await page.goto('http://localhost:4200');

  await page
    .getByRole('button', {
      name: 'Principiante',
    })
    .click();

  await expect(page.getByText('6 rutinas', { exact: true })).toBeVisible();
});

test('Filtro Intermedio', async ({ page }) => {
  await page.goto('http://localhost:4200');

  await page
    .getByRole('button', {
      name: 'Intermedio',
    })
    .click();

  await expect(page.getByText('6 rutinas', { exact: true })).toBeVisible();
});

test('Filtro Avanzado', async ({ page }) => {
  await page.goto('http://localhost:4200');

  await page
    .getByRole('button', {
      name: 'Avanzado',
    })
    .click();

  await expect(page.getByText('2 rutinas', { exact: true })).toBeVisible();
});

/*
 * TESTS ADICIONALES - GYMAPP WEB
 * Basados en gimnasio.json y en la rubrica.
 */

// Tiempo: duracion de cada serie + descanso por serie.
function tiempoEjercicio(ejercicio: {
  descanso: number;
  series: { duracion: number }[];
}): number {
  let total = 0;

  for (const serie of ejercicio.series) {
    total += serie.duracion + ejercicio.descanso;
  }

  return total;
}

function tiempoWorkout(workout: typeof datos.workouts[number]): number {
  let total = 0;

  for (const ejercicio of workout.ejercicios) {
    total += tiempoEjercicio(ejercicio);
  }

  return total;
}

function formatoTiempo(segundos: number): string {
  const minutos = Math.floor(segundos / 60);
  const resto = segundos % 60;

  return String(minutos).padStart(2, '0') +
    ':' + String(resto).padStart(2, '0');
}

async function abrirWorkout(
  page: import('@playwright/test').Page,
  nombre: string
) {
  const tarjeta = page.locator('.tarjeta').filter({
    has: page.locator('.nombre', { hasText: nombre })
  });

  await tarjeta.getByRole('button', {
    name: 'Ver detalles'
  }).click();
}

// CRITERIO 2 - CARGA DE DATOS

test('05 - Todos los nombres del JSON aparecen', async ({ page }) => {
  await page.goto('http://localhost:4200');

  for (const workout of datos.workouts) {
    await expect(
      page.locator('.tarjeta .nombre', {
        hasText: workout.nombre
      })
    ).toBeVisible();
  }
});

test('06 - Aparece el estado de carga', async ({ page }) => {
  await page.route('**/gimnasio_comun.json*', async route => {
    await new Promise(resolve => setTimeout(resolve, 1500));
    await route.continue();
  });

  await page.goto('http://localhost:4200');

  await expect(
    page.getByRole('status')
  ).toContainText('Cargando rutinas');

  await expect(
    page.getByText('14 rutinas')
  ).toBeVisible();
});

test('07 - Error al fallar el servidor', async ({ page }) => {
  await page.route('**/gimnasio_comun.json*', route => {
    return route.abort();
  });

  await page.goto('http://localhost:4200');

  await expect(
    page.getByRole('alert')
  ).toContainText('No se han podido cargar');

  await expect(
    page.getByRole('button', { name: 'Reintentar' })
  ).toBeVisible();
});

test('08 - Reintentar recupera los datos', async ({ page }) => {
  let fallar = true;

  await page.route('**/gimnasio_comun.json*', async route => {
    if (fallar) {
      await route.abort();
    } else {
      await route.continue();
    }
  });

  await page.goto('http://localhost:4200');

  await expect(page.getByRole('alert')).toBeVisible();

  fallar = false;

  await page.getByRole('button', {
    name: 'Reintentar'
  }).click();

  await expect(
    page.getByText('14 rutinas')
  ).toBeVisible();
});

// CRITERIO 3 - VISUALIZACION Y SELECCION

test('09 - Muestra todos los ejercicios de Fuerza de piernas', async ({ page }) => {
  await page.goto('http://localhost:4200');

  await abrirWorkout(page, 'Fuerza de piernas');

  const detalle = page.locator('app-workout-detail');

  await expect(
    detalle.getByText('Sentadilla', { exact: true })
  ).toBeVisible();

  await expect(
    detalle.getByText('Zancada alterna', { exact: true })
  ).toBeVisible();

  await expect(
    detalle.getByText('Elevación de talones', { exact: true })
  ).toBeVisible();

  await expect(
    detalle.locator('article.ejercicio')
  ).toHaveCount(3);
});

test('10 - Cambiar de workout cambia los ejercicios', async ({ page }) => {
  await page.goto('http://localhost:4200');

  await abrirWorkout(page, 'Fuerza de piernas');

  await abrirWorkout(page, 'Tren superior');

  const detalle = page.locator('app-workout-detail');

  await expect(
    detalle.getByText('Flexiones', { exact: true })
  ).toBeVisible();

  await expect(
    detalle.getByText('Sentadilla', { exact: true })
  ).toHaveCount(0);
});

test('11 - La tarjeta seleccionada se destaca', async ({ page }) => {
  await page.goto('http://localhost:4200');

  await abrirWorkout(page, 'Fuerza de piernas');

  const tarjeta = page.locator('.tarjeta').filter({
    has: page.locator('.nombre', {
      hasText: 'Fuerza de piernas'
    })
  });

  await expect(tarjeta).toHaveClass(/seleccionada/);
});

test('12 - El detalle muestra la descripcion correcta', async ({ page }) => {
  await page.goto('http://localhost:4200');

  await abrirWorkout(page, 'Fuerza de piernas');

  await expect(
    page.locator('app-workout-detail').getByText(
      'Sentadillas y zancadas para tren inferior.'
    )
  ).toBeVisible();
});

test('13 - Ver series abre el ejercicio correcto', async ({ page }) => {
  await page.goto('http://localhost:4200');

  await abrirWorkout(page, 'Fuerza de piernas');

  await page.locator('app-workout-detail')
    .getByRole('link', { name: /Ver series/ })
    .first().click();

  await expect(
    page.getByRole('heading', {
      name: 'Sentadilla', exact: true
    })
  ).toBeVisible();

  await expect(
    page.getByText('Series del ejercicio')
  ).toBeVisible();

  await expect(
    page.locator('.serie')
  ).toHaveCount(3);
});

test('14 - Las repeticiones coinciden con el JSON', async ({ page }) => {
  await page.goto('http://localhost:4200');

  await abrirWorkout(page, 'Fuerza de piernas');

  await page.locator('app-workout-detail')
    .getByRole('link', { name: /Ver series/ })
    .first().click();

  const series = page.locator('.serie');

  const sentadilla = datos.workouts
    .find(w => w.nombre === 'Fuerza de piernas')!
    .ejercicios[0];

  for (let i = 0; i < sentadilla.series.length; i++) {
    await expect(
      series.nth(i).getByText(
        String(sentadilla.series[i].repeticiones),
        { exact: true }
      )
    ).toBeVisible();
  }
});

// CRITERIO 4 Y 7 - PIPES Y TIEMPOS

test('15 - Pilates Core dura 05:22', async ({ page }) => {
  await page.goto('http://localhost:4200');

  const pilates = datos.workouts.find(
    w => w.nombre === 'Sesión de Pilates Core'
  )!;

  expect(tiempoWorkout(pilates)).toBe(322);

  await abrirWorkout(page, pilates.nombre);

  await expect(
    page.locator('.tiempo-total strong')
  ).toHaveText('05:22');
});

test('16 - Fuerza de piernas dura 08:20', async ({ page }) => {
  await page.goto('http://localhost:4200');

  const fuerza = datos.workouts.find(
    w => w.nombre === 'Fuerza de piernas'
  )!;

  expect(tiempoWorkout(fuerza)).toBe(500);

  await abrirWorkout(page, fuerza.nombre);

  await expect(
    page.locator('.tiempo-total strong')
  ).toHaveText('08:20');
});

test('17 - Todos los workouts tienen el tiempo correcto', async ({ page }) => {
  await page.goto('http://localhost:4200');

  for (const workout of datos.workouts) {
    await abrirWorkout(page, workout.nombre);

    await expect(
      page.locator('.tiempo-total strong')
    ).toHaveText(
      formatoTiempo(tiempoWorkout(workout))
    );
  }
});

test('18 - Plancha abdominal dura 03:47', async ({ page }) => {
  await page.goto('http://localhost:4200');

  await abrirWorkout(page, 'Sesión de Pilates Core');

  const ejercicio = page.locator('article.ejercicio').filter({
    hasText: 'Plancha abdominal'
  });

  await expect(
    ejercicio.getByText('03:47')
  ).toBeVisible();
});

test('19 - Puente de gluteos dura 01:35', async ({ page }) => {
  await page.goto('http://localhost:4200');

  await abrirWorkout(page, 'Sesión de Pilates Core');

  const ejercicio = page.locator('article.ejercicio').filter({
    hasText: 'Puente de glúteos'
  });

  await expect(
    ejercicio.getByText('01:35')
  ).toBeVisible();
});

// CRITERIO 5 - FILTROS

test('20 - Limpiar filtros vuelve a Todos', async ({ page }) => {
  await page.goto('http://localhost:4200');

  await page.getByRole('button', {
    name: 'Avanzado'
  }).click();

  await expect(
    page.getByText('2 rutinas')
  ).toBeVisible();

  await page.getByRole('button', {
    name: 'Limpiar filtros'
  }).click();

  await expect(
    page.getByText('14 rutinas')
  ).toBeVisible();

  await expect(
    page.getByRole('button', { name: 'Todos', exact: true })
  ).toHaveAttribute('aria-pressed', 'true');
});

// CRITERIO 6 - BUSQUEDA

test('21 - Buscar por parte del nombre', async ({ page }) => {
  await page.goto('http://localhost:4200');

  await page.getByPlaceholder(
    'Escribe el nombre...'
  ).fill('pilates');

  await expect(
    page.getByText('1 rutinas')
  ).toBeVisible();

  await expect(
    page.locator('.tarjeta .nombre')
  ).toHaveText(['Sesión de Pilates Core']);
});

test('22 - Buscar con mayusculas', async ({ page }) => {
  await page.goto('http://localhost:4200');

  await page.getByPlaceholder(
    'Escribe el nombre...'
  ).fill('PILATES');

  await expect(
    page.locator('.tarjeta .nombre')
  ).toHaveText(['Sesión de Pilates Core']);
});

test('23 - Combinar busqueda con nivel', async ({ page }) => {
  await page.goto('http://localhost:4200');

  await page.getByRole('button', {
    name: 'Intermedio'
  }).click();

  await page.getByPlaceholder(
    'Escribe el nombre...'
  ).fill('fuerza');

  await expect(
    page.locator('.tarjeta .nombre')
  ).toHaveText([
    'Fuerza de piernas',
    'Fuerza completa'
  ]);
});

test('24 - Limpiar filtros borra tambien la busqueda', async ({ page }) => {
  await page.goto('http://localhost:4200');

  const buscador = page.getByPlaceholder(
    'Escribe el nombre...'
  );

  await buscador.fill('yoga');

  await page.getByRole('button', {
    name: 'Limpiar filtros'
  }).click();

  await expect(buscador).toHaveValue('');

  await expect(
    page.getByText('14 rutinas')
  ).toBeVisible();
});

// CRITERIO 9 - SIN RESULTADOS

test('25 - Busqueda sin coincidencias', async ({ page }) => {
  await page.goto('http://localhost:4200');

  await page.getByPlaceholder(
    'Escribe el nombre...'
  ).fill('xyz123inexistente');

  await expect(
    page.getByText('No hay rutinas disponibles.')
  ).toBeVisible();

  await expect(
    page.locator('.tarjeta')
  ).toHaveCount(0);
});

test('26 - Nivel y busqueda sin coincidencias', async ({ page }) => {
  await page.goto('http://localhost:4200');

  await page.getByRole('button', {
    name: 'Avanzado'
  }).click();

  await page.getByPlaceholder(
    'Escribe el nombre...'
  ).fill('pilates');

  await expect(
    page.getByText('No hay rutinas disponibles.')
  ).toBeVisible();
});

// CRITERIO 8 - RESPONSIVE

test('27 - No hay desbordamiento horizontal en movil', async ({ page }) => {
  await page.setViewportSize({
    width: 375,
    height: 812
  });

  await page.goto('http://localhost:4200');

  await expect(
    page.getByText('Rutinas disponibles')
  ).toBeVisible();

  const ancho = await page.evaluate(() => {
    return document.documentElement.scrollWidth;
  });

  expect(ancho).toBeLessThanOrEqual(375);
});

test('28 - No hay desbordamiento horizontal en tablet', async ({ page }) => {
  await page.setViewportSize({
    width: 768,
    height: 1024
  });

  await page.goto('http://localhost:4200');

  const ancho = await page.evaluate(() => {
    return document.documentElement.scrollWidth;
  });

  expect(ancho).toBeLessThanOrEqual(768);
});

// VALIDACION DEL JSON

test('29 - El JSON tiene 14 workouts, 42 ejercicios y 101 series', async () => {
  const ejercicios = datos.workouts.flatMap(
    workout => workout.ejercicios
  );

  const series = ejercicios.flatMap(
    ejercicio => ejercicio.series
  );

  expect(datos.workouts).toHaveLength(14);
  expect(ejercicios).toHaveLength(42);
  expect(series).toHaveLength(101);
});

test('30 - Ningun ejercicio tiene series vacias', async () => {
  for (const workout of datos.workouts) {
    for (const ejercicio of workout.ejercicios) {
      expect(ejercicio.series.length).toBeGreaterThan(0);

      for (const serie of ejercicio.series) {
        expect(serie.duracion).toBeGreaterThan(0);
        expect(serie.repeticiones).toBeGreaterThan(0);
      }
    }
  }
});
