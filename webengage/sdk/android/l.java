package com.webengage.sdk.android;

import android.content.Context;
import com.webengage.sdk.android.utils.http.RequestObject;
import com.webengage.sdk.android.utils.http.WENetworkUtil;
import java.io.InputStream;

/* loaded from: classes4.dex */
public class l {

    public static class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private Object f20001a;

        /* renamed from: b, reason: collision with root package name */
        private Context f20002b;

        private b(Object obj, Context context) {
            this.f20001a = obj;
            this.f20002b = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Object obj = this.f20001a;
                if (obj instanceof Runnable) {
                    ((Runnable) obj).run();
                    return;
                }
                if (obj instanceof RequestObject) {
                    InputStream inputStream = (InputStream) WENetworkUtil.makeRequest(this.f20002b, (RequestObject) obj, true, true).get("data");
                    if (inputStream != null) {
                        inputStream.close();
                    }
                }
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }
    }

    public static void a(Object obj, Context context) {
        x3.a().a(new b(obj, context));
    }
}
