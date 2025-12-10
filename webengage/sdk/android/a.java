package com.webengage.sdk.android;

import android.content.Context;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class a extends m {

    /* renamed from: com.webengage.sdk.android.a$a, reason: collision with other inner class name */
    public class RunnableC0174a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        Map<String, Object> f19624a;

        public RunnableC0174a(Map<String, Object> map) {
            this.f19624a = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a aVar = a.this;
                aVar.e(aVar.d(aVar.e(this.f19624a)));
            } catch (Exception e6) {
                Logger.e("WebEngage", e6.getMessage());
            }
        }
    }

    public a(Context context) {
        super(context);
    }

    public x a(Context context) {
        return x.a(context.getApplicationContext());
    }

    public void b(Object obj) {
        WebEngage.startService(l1.a(y3.f20437h, obj, this.f20030a), this.f20030a);
    }

    public void c(Object obj) {
        WebEngage.startService(l1.a(y3.f20439k, new n3(h(), obj), this.f20030a), this.f20030a);
    }

    public abstract Object d(Object obj);

    public void d(Map<String, Object> map) {
        e(d(e(map)));
    }

    public abstract Object e(Map<String, Object> map);

    public abstract void e(Object obj);

    public void a(Object obj) {
        WebEngage.startService(l1.a(y3.f20433c, obj, this.f20030a), this.f20030a);
    }

    public void c(Map<String, Object> map) {
        l.a(new RunnableC0174a(map), this.f20030a);
    }
}
