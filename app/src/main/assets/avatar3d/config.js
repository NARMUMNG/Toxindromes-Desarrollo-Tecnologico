// config del avatar
// los numeros son los mismos indices de ToxindromeLogic
// si agregan un sintoma y no lo ponen aca igual sale (en la cabeza), solo falta agregarlo en SINTOMAS
window.AVATAR_CONFIG = {

  // indice: parte del cuerpo y nombre corto de la etiqueta
  SINTOMAS: {
    0:  { ancla: "corazon",  corto: "Bradicardia" },
    1:  { ancla: "corazon",  corto: "Taquicardia" },
    2:  { ancla: "pulmon",   corto: "Bradipnea" },
    3:  { ancla: "pulmon",   corto: "Taquipnea" },
    4:  { ancla: "brazo_L",  corto: "Hipotensión" },
    5:  { ancla: "brazo_L",  corto: "Hipertensión" },
    6:  { ancla: "cuello",   corto: "Hipotermia" },
    7:  { ancla: "cuello",   corto: "Hipertermia" },
    8:  { ancla: "ojos",     corto: "Miosis" },
    9:  { ancla: "ojos",     corto: "Midriasis" },
    10: { ancla: "frente",   corto: "Diaforesis" },
    11: { ancla: "cuello",   corto: "Piel seca" },
    12: { ancla: "boca",     corto: "Sialorrea" },
    13: { ancla: "abdomen",  corto: "Ruidos int. ↓" },
    14: { ancla: "abdomen",  corto: "Ruidos int. ↑" },
    15: { ancla: "cabeza",   corto: "Delirio" },
    16: { ancla: "pierna_L", corto: "Clonus" },
    17: { ancla: "cabeza",   corto: "Agitación" },
    18: { ancla: "cabeza",   corto: "Alucinaciones" },
    19: { ancla: "ojos",     corto: "Miosis puntif." },
    20: { ancla: "vejiga",   corto: "Retención urin." },
    21: { ancla: "cabeza",   corto: "Coma" },
    22: { ancla: "mejilla",  corto: "Rubicundez" },
    23: { ancla: "abdomen",  corto: "Íleo (sin ruidos)" },
    24: { ancla: "cabeza",   corto: "Convulsiones" },
    25: { ancla: "corazon",  corto: "Dolor torácico" }
  },

  // color y hueso que sigue cada punto (posiciones en anclas3d.json, salen de blender)
  // brazo/pierna: a_lo_largo 0 a 1 sobre el hueso, al_frente en metros
  ANCLAS: {
    cabeza:   { color: "#4F46E5", hueso: "head" },
    frente:   { color: "#0D9488", hueso: "head" },
    ojos:     { color: "#0D9488", hueso: "head" },
    mejilla:  { color: "#D97706", hueso: "head" },
    boca:     { color: "#0D9488", hueso: "head" },
    cuello:   { color: "#D97706", hueso: "neck01" },
    corazon:  { color: "#DB2777", hueso: "spine02" },
    pulmon:   { color: "#0D9488", hueso: "spine02" },
    brazo_L:  { color: "#DB2777", hueso: "upperarm01.L", a_lo_largo: 0.6, al_frente: 0.05 },
    abdomen:  { color: "#65A30D", hueso: "spine04" },
    vejiga:   { color: "#0D9488", hueso: "spine05" },
    pierna_L: { color: "#4F46E5", hueso: "lowerleg01.L", a_lo_largo: 0.4, al_frente: 0.06 }
  },
  ANCLA_POR_DEFECTO: "cabeza",

  // efectos en el cuerpo, las piezas SX_ son materiales del glb
  EFECTOS: [
    { si: [19], piezas: ["SX_pupila_puntiforme", "SX_iris"] },   // puntiforme gana sobre miosis y midriasis
    { si: [8],  piezas: ["SX_pupila_miosis", "SX_iris"], salvo: [19] },
    { si: [9],  piezas: ["SX_pupila_midriasis"], salvo: [19, 8] },
    { si: [10], piezas: ["SX_sudor"] },                           // sudor
    { si: [12], piezas: ["SX_saliva"] },
    { si: [22], piezas: ["SX_rubor"] }
  ],
  PALIDEZ: [4, 6],               // piel palida

  // animacion: gana la primera que cumpla (idle, agitado, somnoliento, convulsion)
  ANIMACIONES: [
    { si: [24],             animacion: "convulsion" },
    { si: [21],             animacion: "somnoliento" },
    { si: [17, 15, 16, 18], animacion: "agitado" }
  ],
  ANIMACION_POR_DEFECTO: "idle",

  // organos (HuBMAP CCF, CC BY 4.0 - hay que dejar el credito)
  // ritmo = latidos o respiraciones por min, movimiento = rapido/lento/nada, tamano = escala
  ORGANOS: [
    { organo: "corazon",           si: [0, 1, 25], banda: [1.13, 1.40], tipo: "latido",   ritmo: { 0: 45, 1: 140 }, normal: 72, alerta: [25] },
    { organo: "pulmones",          si: [2, 3],     banda: [1.13, 1.48], tipo: "respira",  ritmo: { 2: 8, 3: 32 },   normal: 14 },
    { organo: "intestino_delgado", si: [13, 14, 23], banda: [0.94, 1.15], tipo: "intestino", movimiento: { 14: "rapido", 13: "lento", 23: "nada" } },
    { organo: "intestino_grueso",  si: [13, 14, 23], banda: [0.94, 1.15], tipo: "intestino", movimiento: { 14: "rapido", 13: "lento", 23: "nada" } },
    { organo: "vejiga",            si: [20],       banda: [0.84, 0.98], tipo: "tamano",   tamano: { 20: 1.8 } }
  ],
  // piel y ropa transparentes
  RAYOSX_MATERIALES: /Human\.(body|male_casualsuit)/,

  // si encontro uno de estos no marcar el otro como faltante
  EXCLUYENTES: [[8, 9, 19], [13, 14, 23], [0, 1], [2, 3], [4, 5], [6, 7], [10, 11]]
};
