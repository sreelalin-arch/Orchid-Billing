package com.hostonpdl.orchidbilling;

import android.os.Bundle;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
  @Override
  public void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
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
