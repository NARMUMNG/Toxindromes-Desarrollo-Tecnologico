package com.rei.aph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class ToxindromeLogic {

    // iconos de los sintomas (Healthicons, licencia MIT) + flechita + color segun el sistema

    // indicador
    public static final int IND_NINGUNO = 0;
    public static final int IND_SUBE = 1;      // ↑ aumentado
    public static final int IND_BAJA = 2;      // ↓ disminuido
    public static final int IND_AUSENTE = 3;   // ⊘ ausente / nulo
    public static final int IND_PUNTUAL = 4;   // • puntiforme

    // sistema (para el color)
    public static final int SIS_CARDIO = 0;    // cardiorrespiratorio
    public static final int SIS_TERMO = 1;     // termorregulación
    public static final int SIS_AUTO = 2;      // autonómico: pupilas, piel, secreciones
    public static final int SIS_GI = 3;        // gastrointestinal / genitourinario
    public static final int SIS_NEURO = 4;     // neurológico / estado mental

    public static final int[] sintomasIconos = {
        R.drawable.ic_sx_heart_cardiogram, // 0: FC Baja
        R.drawable.ic_sx_heart_cardiogram, // 1: FC Alta
        R.drawable.ic_sx_lungs,            // 2: FR Baja
        R.drawable.ic_sx_lungs,            // 3: FR Alta
        R.drawable.ic_sx_blood_pressure,   // 4: TA Baja
        R.drawable.ic_sx_blood_pressure,   // 5: TA Alta
        R.drawable.ic_sx_thermometer,      // 6: Temp Baja
        R.drawable.ic_sx_thermometer,      // 7: Temp Alta
        R.drawable.ic_sx_eye,              // 8: Miosis
        R.drawable.ic_sx_eye,              // 9: Midriasis
        R.drawable.ic_sx_sweating,         // 10: Piel Sudorosa
        R.drawable.ic_sx_sweating,         // 11: Piel Seca
        R.drawable.ic_sx_mouth,            // 12: Secreciones
        R.drawable.ic_sx_intestine,        // 13: Ruidos Intestinales Bajos
        R.drawable.ic_sx_intestine,        // 14: Ruidos Intestinales Altos
        R.drawable.ic_sx_face_confused,    // 15: Delirio / Confusión
        R.drawable.ic_sx_leg,              // 16: Clonus / Espasmos
        R.drawable.ic_sx_face_angry,       // 17: Agitación
        R.drawable.ic_sx_mental_disorders, // 18: Alucinaciones
        R.drawable.ic_sx_eye,              // 19: Miosis Puntiforme
        R.drawable.ic_sx_bladder,          // 20: Retención Urinaria
        R.drawable.ic_sx_face_sleepy,      // 21: Coma
        R.drawable.ic_sx_face_flushed,     // 22: Rubicundez Cutánea
        R.drawable.ic_sx_intestine,        // 23: Ruidos Intestinales Nulos
        R.drawable.ic_sx_seizure,          // 24: Convulsiones
        R.drawable.ic_sx_heart_organ       // 25: Dolor Torácico
    };

    public static final int[] sintomasIndicador = {
        IND_BAJA, IND_SUBE,       // 0-1: FC
        IND_BAJA, IND_SUBE,       // 2-3: FR
        IND_BAJA, IND_SUBE,       // 4-5: TA
        IND_BAJA, IND_SUBE,       // 6-7: Temperatura
        IND_BAJA, IND_SUBE,       // 8-9: Pupilas
        IND_SUBE, IND_BAJA,       // 10-11: Sudoración
        IND_SUBE,                 // 12: Secreciones
        IND_BAJA, IND_SUBE,       // 13-14: Ruidos intestinales
        IND_NINGUNO,              // 15: Delirio
        IND_NINGUNO,              // 16: Clonus
        IND_NINGUNO,              // 17: Agitación
        IND_NINGUNO,              // 18: Alucinaciones
        IND_PUNTUAL,              // 19: Miosis puntiforme
        IND_NINGUNO,              // 20: Retención urinaria
        IND_BAJA,                 // 21: Coma (conciencia disminuida)
        IND_NINGUNO,              // 22: Rubicundez
        IND_AUSENTE,              // 23: Ruidos intestinales nulos
        IND_NINGUNO,              // 24: Convulsiones
        IND_NINGUNO               // 25: Dolor torácico
    };

    public static final int[] sintomasSistema = {
        SIS_CARDIO, SIS_CARDIO, SIS_CARDIO, SIS_CARDIO, SIS_CARDIO, SIS_CARDIO, // 0-5
        SIS_TERMO, SIS_TERMO,                                                  // 6-7
        SIS_AUTO, SIS_AUTO, SIS_AUTO, SIS_AUTO, SIS_AUTO,                      // 8-12
        SIS_GI, SIS_GI,                                                        // 13-14
        SIS_NEURO, SIS_NEURO, SIS_NEURO, SIS_NEURO,                            // 15-18
        SIS_AUTO,                                                              // 19
        SIS_GI,                                                                // 20
        SIS_NEURO,                                                             // 21
        SIS_AUTO,                                                              // 22
        SIS_GI,                                                                // 23
        SIS_NEURO,                                                             // 24
        SIS_CARDIO                                                             // 25
    };

    // titulo de la tarjeta
    public static final String[] sintomasTitulo = {
        "Bradicardia", "Taquicardia", "Bradipnea", "Taquipnea",
        "Hipotensión", "Hipertensión", "Hipotermia", "Hipertermia",
        "Miosis", "Midriasis", "Diaforesis", "Piel seca",
        "Sialorrea", "Ruidos intestinales", "Ruidos intestinales",
        "Delirio", "Clonus", "Agitación", "Alucinaciones",
        "Miosis puntiforme", "Retención urinaria", "Coma",
        "Rubicundez", "Ruidos intestinales", "Convulsiones", "Dolor torácico"
    };

    // subtitulo
    public static final String[] sintomasDetalle = {
        "FC baja", "FC alta", "FR baja", "FR alta",
        "TA baja", "TA alta", "Temperatura baja", "Temperatura alta",
        "Pupilas pequeñas", "Pupilas dilatadas", "Piel sudorosa", "Sin sudoración",
        "Secreciones aumentadas", "Disminuidos", "Aumentados",
        "Confusión", "Espasmos", "Inquietud psicomotora", "Percepción alterada",
        "No reactiva", "Vejiga distendida", "Glasgow deteriorado",
        "Piel enrojecida", "Ausentes (íleo)", "Espasmos tónicos", "Isquemia"
    };

    public static int indicadorDrawable(int indicador) {
        switch (indicador) {
            case IND_SUBE: return R.drawable.ic_ind_up;
            case IND_BAJA: return R.drawable.ic_ind_down;
            case IND_AUSENTE: return R.drawable.ic_ind_null;
            case IND_PUNTUAL: return R.drawable.ic_ind_dot;
            default: return 0;
        }
    }

    public static int sistemaColorFondo(int sistema) {
        switch (sistema) {
            case SIS_CARDIO: return R.color.sys_cardio_bg;
            case SIS_TERMO: return R.color.sys_termo_bg;
            case SIS_AUTO: return R.color.sys_auto_bg;
            case SIS_GI: return R.color.sys_gi_bg;
            default: return R.color.sys_neuro_bg;
        }
    }

    public static int sistemaColorGlifo(int sistema) {
        switch (sistema) {
            case SIS_CARDIO: return R.color.sys_cardio_fg;
            case SIS_TERMO: return R.color.sys_termo_fg;
            case SIS_AUTO: return R.color.sys_auto_fg;
            case SIS_GI: return R.color.sys_gi_fg;
            default: return R.color.sys_neuro_fg;
        }
    }

    public static final String[] sintomasNombres = {
        "FC Baja (Bradicardia)",               // 0
        "FC Alta (Taquicardia)",               // 1
        "FR Baja (Bradipnea)",                 // 2
        "FR Alta (Taquipnea)",                 // 3
        "TA Baja (Hipotensión)",               // 4
        "TA Alta (Hipertensión)",              // 5
        "Temp Baja (Hipotermia)",              // 6
        "Temp Alta (Hipertermia)",             // 7
        "Miosis (Pupilas Pequeñas)",           // 8
        "Midriasis (Pupilas Dilatadas)",       // 9
        "Piel Sudorosa (Diaforesis)",          // 10
        "Piel Seca",                           // 11
        "Secreciones / Sialorrea",             // 12
        "Ruidos Intestinales Bajos",           // 13
        "Ruidos Intestinales Altos",           // 14
        "Delirio / Confusión",                 // 15
        "Clonus / Espasmos",                   // 16
        "Agitación",                           // 17
        "Alucinaciones",                       // 18
        "Miosis Puntiforme No Reactiva",       // 19
        "Retención Urinaria",                  // 20
        "Coma / Glasgow Deteriorado",          // 21
        "Rubicundez Cutánea",                  // 22
        "Ruidos Intestinales Nulos (Íleo)",    // 23
        "Convulsiones / Espasmos Tónicos",     // 24
        "Dolor Torácico / Isquemia"            // 25
    };

    public static final String[] toxindromesNombres = {
        "Hipnótico Sedante",
        "Opioide",
        "Simpaticomimético",
        "Serotoninérgico",
        "Colinérgico",
        "Anticolinérgico"
    };

    /**
     * Matriz de Ponderación (Pesos):
     * 0 = Síntoma no asociado.
     * 1 = Síntoma leve / inespecífico.
     * 2 = Síntoma moderado / característico.
     * 3 = Síntoma clave / patognomónico (Máximo peso).
     */
    public static final int[][] matrizC = {
        // 0: Hipnótico Sedante
        // 0:FCB, 1:FCA, 2:FRB, 3:FRA, 4:TAB, 5:TAA, 6:TempB, 7:TempA, 8:Mios, 9:Midr, 10:Sud, 11:Seca, 12:Secr, 13:RuiB, 14:RuiA, 15:Deli, 16:Clon, 17:Agit, 18:Aluc, 19:MiosP, 20:RetU, 21:Coma, 22:Rubi, 23:RuiN, 24:Conv, 25:DolT
        {  2,     0,    2,    0,    2,    0,    1,     0,      0,       0,      0,       0,       0,       1,      0,      0,       0,      0,      0,      0,       0,     3,     0,      2,      0,       0    },

        // 1: Opioide
        {  2,     0,    3,    0,    2,    0,    2,     0,      2,       0,      0,       0,       0,       1,      0,      0,       0,      0,      0,      3,       2,     3,     0,      2,      0,       0    },

        // 2: Simpaticomimético
        {  0,     2,    0,    2,    0,    2,    0,     2,      0,       2,      2,       0,       0,       1,      0,      1,       0,      3,      2,      0,       0,     0,     0,      0,      2,       3    },

        // 3: Serotoninérgico
        {  0,     2,    0,    2,    0,    2,    0,     3,      0,       2,      2,       0,       0,       0,      2,      2,       3,      2,      2,      0,       0,     0,     0,      0,      2,       0    },

        // 4: Colinérgico
        {  2,     1,    2,    1,    2,    1,    1,     0,      2,       0,      3,       0,       3,       0,      2,      0,       0,      1,       0,      3,       0,     2,     0,      0,      2,       0    },

        // 5: Anticolinérgico
        {  0,     2,    0,    1,    0,    2,    0,     3,      0,       3,      0,       3,       0,       1,      0,      3,       0,      3,      3,      0,       3,     1,     3,      3,      2,       0    }
    };

    public static class Resultado implements Comparable<Resultado> {
        public String toxindrome;
        public double probabilidad;
        public double puntos;
        public int indice = -1;

        public Resultado(String toxindrome, double probabilidad, double puntos) {
            this.toxindrome = toxindrome;
            this.probabilidad = probabilidad;
            this.puntos = puntos;
        }

        @Override
        public int compareTo(Resultado otro) {
            return Double.compare(otro.probabilidad, this.probabilidad);
        }
    }

    // probabilidad de cada toxindrome, ordenada de mayor a menor
    public static List<Resultado> calcular(List<Integer> sintomasEscaneados) {
        int[] presente = new int[sintomasNombres.length];
        for (int idx : sintomasEscaneados) {
            if (idx >= 0 && idx < sintomasNombres.length) {
                presente[idx] = 1;
            }
        }

        double[] pesosObtenidos = new double[matrizC.length];
        double[] puntajeRaw = new double[matrizC.length];
        double sumaPuntajesRaw = 0;

        for (int i = 0; i < matrizC.length; i++) {
            double wObtenido = 0;
            double wTotal = 0;

            for (int j = 0; j < sintomasNombres.length; j++) {
                int peso = matrizC[i][j];
                if (peso > 0) {
                    wTotal += peso;
                    if (presente[j] == 1) {
                        wObtenido += peso;
                    }
                }
            }

            pesosObtenidos[i] = wObtenido;

            if (wObtenido > 0) {
                // Coherencia del cuadro clínico = wObtenido / wTotal
                double coherencia = wObtenido / wTotal;
                // Puntaje proporcional considerando tanto el acumulado de puntos como la especificidad
                double raw = wObtenido * (1.0 + coherencia);
                puntajeRaw[i] = raw;
                sumaPuntajesRaw += raw;
            }
        }

        List<Resultado> resultados = new ArrayList<>();
        if (sumaPuntajesRaw > 0) {
            for (int i = 0; i < matrizC.length; i++) {
                if (puntajeRaw[i] > 0) {
                    // Probabilidad relativa respecto al total ponderado acumulado
                    double probabilidad = (puntajeRaw[i] / sumaPuntajesRaw) * 100.0;
                    Resultado r = new Resultado(toxindromesNombres[i], probabilidad, pesosObtenidos[i]);
                    r.indice = i;
                    resultados.add(r);
                }
            }
        }

        Collections.sort(resultados);
        return resultados;
    }

    public static String analizar(List<Integer> sintomasEscaneados) {
        if (sintomasEscaneados.size() < 2) return "Necesitas al menos 2 síntomas para diagnosticar.";

        List<Resultado> resultados = calcular(sintomasEscaneados);
        if (resultados.isEmpty()) return "No hay coincidencias toxicológicas claras.";

        StringBuilder mensaje = new StringBuilder();
        mensaje.append("Análisis Ponderado del Sistema:\n\n");
        for (Resultado res : resultados) {
            mensaje.append("• ").append(res.toxindrome).append(": ")
                   .append(String.format(Locale.getDefault(), "%.1f", res.probabilidad)).append("% ")
                   .append("(").append((int) res.puntos).append(" pts)\n");
        }
        return mensaje.toString();
    }
}
