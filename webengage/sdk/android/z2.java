package com.webengage.sdk.android;

import android.content.Context;
import androidx.browser.customtabs.CustomTabsCallback;
import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.utils.WebEngageConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;

/* loaded from: classes4.dex */
public class z2 {

    /* renamed from: a, reason: collision with root package name */
    Context f20454a;

    /* renamed from: b, reason: collision with root package name */
    i f20455b;

    public z2(i iVar, Context context) {
        this.f20455b = iVar;
        this.f20454a = context.getApplicationContext();
    }

    public void a() {
        try {
            o3.a(this.f20454a).a(y3.f20433c, n0.b("visitor_new_session", androidx.appcompat.view.a.d("session_type", "background"), null, null, this.f20454a));
        } catch (Exception e6) {
            try {
                o3.a(this.f20454a).a(y3.f20437h, e6);
            } catch (Exception unused) {
            }
        }
    }

    public void b() {
        HashMap d6 = androidx.appcompat.view.a.d("session_type", CustomTabsCallback.ONLINE_EXTRAS_KEY);
        String e6 = DataHolder.get().e();
        HashMap hashMap = new HashMap();
        if (!e6.isEmpty()) {
            hashMap.put("sdk_meta", DataHolder.get().e());
        }
        try {
            o3.a(this.f20454a).a(y3.f20433c, n0.b("visitor_new_session", d6, hashMap, null, this.f20454a));
            x.a(this.f20454a).onNewSessionStarted();
        } catch (Exception e7) {
            try {
                o3.a(this.f20454a).a(y3.f20437h, e7);
            } catch (Exception unused) {
            }
        }
    }

    public void c() {
        try {
            o3.a(this.f20454a).a(y3.f20433c, n0.b("visitor_session_close", null, null, null, this.f20454a));
        } catch (Exception e6) {
            try {
                o3.a(this.f20454a).a(y3.f20437h, e6);
            } catch (Exception unused) {
            }
        }
    }

    public void d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(WebEngageConstant.d.PAGE_RULE);
        try {
            o3.a(this.f20454a).a(y3.l, arrayList);
        } catch (Exception e6) {
            try {
                o3.a(this.f20454a).a(y3.f20437h, e6);
            } catch (Exception unused) {
            }
        }
    }

    public void e() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(WebEngageConstant.d.SESSION_RULE);
        arrayList.add(WebEngageConstant.d.PAGE_RULE);
        try {
            o3.a(this.f20454a).a(y3.l, arrayList);
        } catch (Exception e6) {
            try {
                o3.a(this.f20454a).a(y3.f20437h, e6);
            } catch (Exception unused) {
            }
        }
    }

    public void f() {
        this.f20455b.o(new UUID(System.currentTimeMillis(), UUID.randomUUID().getLeastSignificantBits()).toString());
    }

    public void g() {
        WebEngage.startService(l1.a(y3.f20433c, n0.b("visitor_session_close", null, null, null, this.f20454a), this.f20454a), this.f20454a);
    }

    public void h() {
        WebEngage.startService(l1.a(y3.f20433c, n0.b("visitor_new_session", androidx.appcompat.view.a.d("session_type", "background"), null, null, this.f20454a), this.f20454a), this.f20454a);
    }

    public void a(long j6) {
        HashMap hashMap = new HashMap();
        hashMap.put("time_spent", Long.valueOf(j6));
        try {
            o3.a(this.f20454a).a(y3.f20433c, n0.b("user_increment", hashMap, null, null, this.f20454a));
        } catch (Exception e6) {
            try {
                o3.a(this.f20454a).a(y3.f20437h, e6);
            } catch (Exception unused) {
            }
        }
    }
}
