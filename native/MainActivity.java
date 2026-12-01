package com.hostonpdl.orchidbilling;

import android.graphics.Color;
import android.os.Bundle;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintManager;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
  @Override
  public void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);

    // Keep the app clear of the status bar, navigation buttons, camera cut-outs and keyboard on every Android version
    WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
    final View root = findViewById(android.R.id.content);
    root.setBackgroundColor(Color.parseColor("#121316"));
    ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
      Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
      Insets ime = insets.getInsets(WindowInsetsCompat.Type.ime());
      v.setPadding(bars.left, bars.top, bars.right, Math.max(bars.bottom, ime.bottom));
      return WindowInsetsCompat.CONSUMED;
    });
    WindowInsetsControllerCompat c = WindowCompat.getInsetsController(getWindow(), root);
    c.setAppearanceLightStatusBars(false);
    c.setAppearanceLightNavigationBars(false);
    ViewCompat.requestApplyInsets(root);

    getBridge().getWebView().addJavascriptInterface(new Object() {
      @JavascriptInterface
      public void print(final String title) {
        runOnUiThread(new Runnable() {
          public void run() {
            WebView w = getBridge().getWebView();
            PrintManager pm = (PrintManager) getSystemService(PRINT_SERVICE);
            PrintDocumentAdapter a = w.createPrintDocumentAdapter(title);
            pm.print(title, a, new PrintAttributes.Builder()
              .setMediaSize(PrintAttributes.MediaSize.ISO_A4)
              .setMinMargins(PrintAttributes.Margins.NO_MARGINS).build());
          }
        });
      }
    }, "AndroidPrint");
  }
}
