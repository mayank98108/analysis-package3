package com.webengage.sdk.android.actions.render;

import android.app.Activity;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import com.webengage.sdk.android.Logger;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes4.dex */
class q {

    /* renamed from: a, reason: collision with root package name */
    WebView f19764a;

    /* renamed from: b, reason: collision with root package name */
    String f19765b;

    /* renamed from: c, reason: collision with root package name */
    String f19766c;

    /* renamed from: d, reason: collision with root package name */
    String f19767d;

    /* renamed from: e, reason: collision with root package name */
    f f19768e;

    /* renamed from: f, reason: collision with root package name */
    WeakReference<Activity> f19769f;
    private String g = "<!DOCTYPE html>\n<html>\n  <head>\n    <meta charset='UTF-8'>\n    <title>Full Page Modal In-App</title>\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n  </head>\n  <body style = \"background-color: transparent\">\n      <script type='text/javascript'>\n        \n        var webengage = {};\n\n        webengage.notification = {\n\t       \n         'x' : 1\n        \n        };\n\n        var instance = {\n\n          layoutId : WebEngage.getLayoutId(),\n\n previewJson : true ,          baseURL: \"";

    /* renamed from: h, reason: collision with root package name */
    private String f19770h = "\",\n\n\t        data : JSON.parse(WebEngage.getData()),\n\n\t        click : function (actionId,actionLink,isPrime) {\n\t           WebEngage.onClick(actionId,actionLink,isPrime);\n\t        },\n\n\t        trackEvent : function (eventName,data) {\n\t           WebEngage.trackEvent(eventName,data);\n\t        },\n\n          close : function (){\n             WebEngage.onClose();\n          },\n\n          open : function(){\n             WebEngage.onOpen();\n          },\n\n          error : function(stackTrace){\n             WebEngage.onError(stackTrace);\n          }\n\n        };\n      </script>\n      <script type='text/javascript' src='";
    private String i = "js/notification-prepare.js'></script>\n      <script type='text/javascript'>\n       var weNotification = webengage.notification.prepare(instance);\n       weNotification.show();\n      </script>\n  </body>\n</html>\n";

    /* renamed from: j, reason: collision with root package name */
    private String f19771j;

    public class b extends WebChromeClient {
        private b() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            Logger.d("WebEngage", "onConsoleMessage: " + consoleMessage.message());
            return super.onConsoleMessage(consoleMessage);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
        }
    }

    public q(String str, String str2, String str3, f fVar, Activity activity, JSONObject jSONObject) {
        this.f19771j = null;
        this.f19765b = str;
        this.f19766c = str2;
        this.f19767d = str3;
        this.f19768e = fVar;
        this.f19769f = new WeakReference<>(activity);
        this.f19764a = new WebView(activity);
        this.f19764a.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.f19771j = this.g + str + this.f19770h + str + this.i;
    }

    public WebView a() {
        this.f19764a.getSettings().setJavaScriptEnabled(true);
        this.f19764a.getSettings().setPluginState(WebSettings.PluginState.ON);
        this.f19764a.getSettings().setPluginState(WebSettings.PluginState.ON_DEMAND);
        this.f19764a.getSettings().setCacheMode(-1);
        this.f19764a.addJavascriptInterface(this.f19768e, "WebEngage");
        this.f19764a.setWebChromeClient(new b());
        this.f19764a.loadDataWithBaseURL(this.f19765b, this.f19771j, this.f19766c, this.f19767d, null);
        this.f19764a.setBackgroundColor(0);
        this.f19764a.getSettings().setTextZoom(100);
        return this.f19764a;
    }
}
