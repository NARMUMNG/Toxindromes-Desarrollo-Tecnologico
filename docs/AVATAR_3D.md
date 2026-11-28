# Avatar 3D del paciente — guía para el equipo

Responsable: Nicolás. Esta guía explica qué partes de la app usa el avatar 3D y qué hacer si cambian el código, para que siga funcionando.

## Cómo funciona (resumen)

```
JuegoActivity  ──"Ver avatar"──►  Avatar3DActivity.abrir(this, sintomas, RC_AVATAR)
                                   │  arma un JSON con datos de ToxindromeLogic:
                                   │   s = síntomas escaneados
                                   │   t, p = toxíndrome calculado y su %
                                   │   f = signos típicos (peso ≥ 2 en matrizC) que no se escanearon
                                   │   n, d = sintomasTitulo y sintomasDetalle
                                   ▼
                   WebView (sin internet) → assets/avatar3d/index.html
                       ├─ config.js        qué parte del cuerpo / efecto / animación va con cada síntoma
                       ├─ avatar.glb       modelo 3D (personaje, signos SX_*, animaciones)
                       ├─ anclas3d.json    posiciones 3D de cada zona del cuerpo
                       └─ model-viewer.min.js  visor 3D de Google (local)
```

## Lo que NO deben romper

| Qué | Dónde | Por qué |
|---|---|---|
| `Avatar3DActivity` y su entrada en `AndroidManifest.xml` | `app/src/main/java/com/rei/aph/` | Es la pantalla del avatar |
| Dependencia `androidx.webkit:webkit` | `app/build.gradle` | Carga el visor sin internet |
| Carpeta `assets/avatar3d/` completa | `app/src/main/assets/avatar3d/` | Modelo, visor y configuración |
| En `ToxindromeLogic`: `calcular()`, `Resultado.toxindrome`, `Resultado.probabilidad`, `Resultado.indice`, `matrizC`, `sintomasTitulo`, `sintomasDetalle` | `ToxindromeLogic.java` | De ahí salen todos los datos clínicos del avatar |

Si renombran alguno de estos, hay que actualizar `Avatar3DActivity.armarDatos()`. Es el único punto de contacto.

## Lo que pueden cambiar sin tocar el avatar

- **Pesos de la matriz C:** los signos típicos que faltaron se recalculan solos.
- **Nombres de toxíndromes o síntomas:** el avatar los toma de `ToxindromeLogic`. El texto corto de `config.js` tiene prioridad; si quieren que se use el nuevo nombre, borren el `corto` de ese síntoma.
- **Pantallas, diálogos, Firebase, QR/NFC:** no afectan nada. Para abrir el avatar desde otra parte, basta con:
  ```java
  Avatar3DActivity.abrir(this, listaDeSintomas, -1);   // -1 = sin esperar resultado
  ```

## Si agregan un síntoma nuevo (índice 26, 27…)

Aparece solo en el avatar, con su nombre de `sintomasTitulo`, sobre la cabeza. Para ponerlo en el lugar correcto, añadan una línea en `assets/avatar3d/config.js`:

```js
26: { ancla: "abdomen", corto: "Dolor abdominal" },
```

Anclas disponibles: `cabeza, frente, ojos, mejilla, boca, cuello, corazon, pulmon, brazo_L, abdomen, vejiga, pierna_L`.

Si el síntoma debe verse en el cuerpo (no solo como etiqueta) o cambiar la animación, se agrega en `EFECTOS` o en `ANIMACIONES` del mismo archivo. Un efecto nuevo que no exista en el modelo (por ejemplo, labios morados) requiere modificar el modelo en Blender: avisarle a Nicolás.

## Si agregan un toxíndrome nuevo

Basta con agregar su fila en `matrizC` y su nombre en `toxindromesNombres`. El avatar lo muestra sin cambios.

## Órganos internos (rayos X)

Cuando el paciente tiene síntomas de corazón, pulmones, intestinos o vejiga, la piel del torso se vuelve translúcida y se ven los órganos con su movimiento: el corazón late a la frecuencia del síntoma, los pulmones respiran, los intestinos se mueven según los ruidos intestinales y la vejiga se agranda si hay retención. Se configura en `ORGANOS` de `config.js`.

Modelos: **HuBMAP CCF 3D Reference Object Library v1.2** (corazón, pulmones, intestino delgado y grueso, vejiga; hombre), licencia **CC BY 4.0**. Hay que mantener el crédito: "Órganos: HuBMAP CCF 3D Reference Organs, CC BY 4.0". El visor lo muestra mientras se ven los órganos.

Se insertan en el modelo con `BLENDER/organos.mjs` (Node + gltf-transform): se simplifican, se escalan al personaje y se cuelgan de los huesos de la columna.

## Regenerar el modelo (solo Nicolás)

En Blender 5.2 con MPFB, en la consola de Python:

```python
exec(open(r'...\BLENDER\capas.py', encoding='utf-8').read())       # personaje base
exec(open(r'...\BLENDER\exportar_3d.py', encoding='utf-8').read()) # signos + animaciones → avatar.glb
```

Después se comprimen las texturas (WebP, 1024 px) con `gltf-transform` y se insertan los órganos con `organos.mjs`.

## Probar sin el celular

Abran `assets/avatar3d/index.html` desde un servidor local (por ejemplo `python -m http.server` dentro de esa carpeta). En el navegador:
`http://localhost:8000/index.html?s=1,9&t=Simpaticomimético`
(este formato simple no calcula los signos faltantes; esos los manda la app).
