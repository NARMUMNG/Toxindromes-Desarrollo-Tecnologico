package com.rei.aph;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.appcompat.app.AppCompatActivity;
import androidx.webkit.WebViewAssetLoader;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.List;

// pantalla del avatar 3D (carga assets/avatar3d/index.html en un webview, no necesita internet)
// para abrirla: Avatar3DActivity.abrir(this, sintomas, codigo)
// los nombres y el toxindrome salen de ToxindromeLogic, lo de cada sintoma en el cuerpo esta en config.js
public class Avatar3DActivity extends AppCompatActivity {

    public static final String EXTRA_DATOS = "datos_avatar";

    // desde este peso en matrizC el signo cuenta como tipico
    public static final int PESO_TIPICO = 2;

    // sintomas = indices de ToxindromeLogic
    public static void abrir(Activity desde, List<Integer> sintomas, int requestCode) {
        Intent i = new Intent(desde, Avatar3DActivity.class);
        i.putExtra(EXTRA_DATOS, armarDatos(sintomas));
        if (requestCode >= 0) desde.startActivityForResult(i, requestCode);
        else desde.startActivity(i);
    }

    // json para el visor -> s: escaneados, f: tipicos que faltaron, t: toxindrome, n/d: nombres
    static String armarDatos(List<Integer> sintomas) {
        try {
            JSONObject o = new JSONObject();
            JSONArray s = new JSONArray();
            for (int x : sintomas) s.put(x);
            o.put("s", s);

            List<ToxindromeLogic.Resultado> res = ToxindromeLogic.calcular(sintomas);
            ToxindromeLogic.Resultado p = res.isEmpty() ? null : res.get(0);
            o.put("t", p != null ? p.toxindrome : "");
            o.put("p", p != null ? Math.round(p.probabilidad) : 0);

            JSONArray f = new JSONArray();
            if (p != null && p.indice >= 0 && p.indice < ToxindromeLogic.matrizC.length) {
                int[] fila = ToxindromeLogic.matrizC[p.indice];
                for (int j = 0; j < fila.length; j++) {
                    if (fila[j] >= PESO_TIPICO && !sintomas.contains(j)) f.put(j);
                }
            }
            o.put("f", f);

            JSONArray n = new JSONArray(), d = new JSONArray();
            for (String x : ToxindromeLogic.sintomasTitulo) n.put(x);
            for (String x : ToxindromeLogic.sintomasDetalle) d.put(x);
            o.put("n", n);
            o.put("d", d);
            return o.toString();
        } catch (Exception e) {
            return "{}";
        }
    }

    private WebView web;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getSupportActionBar() != null) getSupportActionBar().hide();

        final WebViewAssetLoader loader = new WebViewAssetLoader.Builder()
                .addPathHandler("/assets/", new WebViewAssetLoader.AssetsPathHandler(this))
                .build();

        web = new WebView(this);
        WebSettings ws = web.getSettings();
        ws.setJavaScriptEnabled(true);
        ws.setDomStorageEnabled(true);
        ws.setAllowFileAccess(false);
        ws.setAllowContentAccess(false);
        web.setWebViewClient(new WebViewClient() {
            @Override
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                return loader.shouldInterceptRequest(request.getUrl());
            }
        });
        setContentView(web);

        String datos = getIntent().getStringExtra(EXTRA_DATOS);
        Uri url = Uri.parse("https://appassets.androidplatform.net/assets/avatar3d/index.html").buildUpon()
                .appendQueryParameter("d", datos != null ? datos : "{}")
                .build();
        web.loadUrl(url.toString());
    }

    @Override
    protected void onDestroy() {
        if (web != null) web.destroy();
        super.onDestroy();
    }
}
