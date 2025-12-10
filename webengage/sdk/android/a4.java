package com.webengage.sdk.android;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.camera.camera2.internal.N0;
import androidx.camera.camera2.internal.T;
import androidx.work.WorkRequest;
import com.mobile.gro247.utility.graphql.GraphQLSchema;
import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.utils.Provider;
import com.webengage.sdk.android.utils.WebEngageUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.ws.RealWebSocket;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
class a4 implements z3 {

    /* renamed from: a, reason: collision with root package name */
    Context f19629a;

    /* renamed from: b, reason: collision with root package name */
    private ScheduledThreadPoolExecutor f19630b = null;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Analytics f19631a;

        public a(Analytics analytics) {
            this.f19631a = analytics;
        }

        @Override // java.lang.Runnable
        public void run() {
            long b6 = this.f19631a.a().b();
            q2.b(false);
            this.f19631a.b().a(b6);
        }
    }

    public static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19633a;

        static {
            int[] iArr = new int[y3.values().length];
            f19633a = iArr;
            try {
                iArr[y3.f20432b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19633a[y3.f20433c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19633a[y3.i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19633a[y3.f20438j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19633a[y3.f20434d.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19633a[y3.f20435e.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19633a[y3.n.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f19633a[y3.f20440m.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f19633a[y3.f20441o.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public a4(Context context) {
        this.f19629a = null;
        this.f19629a = context.getApplicationContext();
    }

    private void a() {
        if (!l4.c().e() && WebEngage.get().getWebEngageConfig().getShouldEncryptUserStorage()) {
            l4.c().b();
            ArrayList<String> b6 = WebEngageUtils.b();
            if (b6.isEmpty()) {
                return;
            }
            com.webengage.sdk.android.actions.database.e.b(this.f19629a).b(b6);
            return;
        }
        if (!l4.c().e() || WebEngage.get().getWebEngageConfig().getShouldEncryptUserStorage()) {
            return;
        }
        ArrayList<String> b7 = WebEngageUtils.b();
        if (b7.isEmpty()) {
            return;
        }
        com.webengage.sdk.android.actions.database.e.b(this.f19629a).a(b7);
        l4.c().a();
    }

    private void b(Analytics analytics) {
        if (TextUtils.isEmpty(analytics.a().q())) {
            e(analytics);
        }
        DataHolder.get().f(true);
    }

    private void c(Analytics analytics) {
        String str;
        if (analytics.a().b("webengage_volatile_prefs.txt").contains("referrer")) {
            try {
                str = URLDecoder.decode(analytics.a().d("referrer"), "UTF-8");
            } catch (UnsupportedEncodingException unused) {
                str = "";
            }
            analytics.a().f("referrer");
            HashMap hashMap = new HashMap();
            if (!str.isEmpty()) {
                hashMap.put("referrer", str);
                hashMap.putAll(new z0().a(str));
            }
            WebEngage.startService(l1.a(y3.f20433c, n0.b("app_installed", hashMap, null, null, this.f19629a), this.f19629a), this.f19629a);
        }
    }

    private void d(Analytics analytics) {
        int p6 = analytics.a().p();
        PackageInfo e6 = WebEngageUtils.e(this.f19629a);
        if (e6 != null) {
            int i = e6.versionCode;
            if (p6 != -1 && p6 != i) {
                HashMap hashMap = new HashMap();
                hashMap.put("app_version_code_old", Integer.valueOf(p6));
                hashMap.put("app_version_code_new", Integer.valueOf(i));
                WebEngage.startService(l1.a(y3.f20433c, n0.b("app_upgraded", null, hashMap, null, this.f19629a), this.f19629a), this.f19629a);
                x.a(this.f19629a).onAppUpgraded(this.f19629a, p6, i);
            }
            analytics.a().a(e6.versionCode);
        }
    }

    private void e(Analytics analytics) {
        String h4 = analytics.a().h();
        String[] split = analytics.a().g().split("\\|");
        String c6 = N0.c(androidx.browser.browseractions.a.b(h4, "|"), split[1], "|", WebEngage.get().getWebEngageConfig().getWebEngageKey());
        Logger.i("WebEngage", "generated new WEInstanceID");
        analytics.a().p(c6);
    }

    private void a(Analytics analytics) {
        String g = analytics.a().g();
        if (g.isEmpty()) {
            analytics.a().m(this.f19629a.getPackageName() + "|" + WebEngageUtils.b(this.f19629a));
        } else {
            String str = this.f19629a.getPackageName() + "|" + WebEngageUtils.a();
            if (str.equalsIgnoreCase(g)) {
                analytics.a().m(this.f19629a.getPackageName() + "|" + WebEngageUtils.b(this.f19629a));
                a(str);
            }
        }
        DataHolder.get().d(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ae, code lost:
    
        if ("background".equals(r0) != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c0, code lost:
    
        if ("background".equals(r0) != false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean b(com.webengage.sdk.android.p0 r18) {
        /*
            Method dump skipped, instructions count: 1154
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.a4.b(com.webengage.sdk.android.p0):boolean");
    }

    private void a(p0 p0Var) {
        String d6 = p0Var.d();
        Analytics a6 = f.a(this.f19629a);
        if (d6 != null) {
            if ("user_logged_out".equals(d6)) {
                if (DataHolder.get().L()) {
                    long i = DataHolder.get().i();
                    long currentTimeMillis = System.currentTimeMillis();
                    if (i != -1 && currentTimeMillis > i) {
                        DataHolder.get().a(currentTimeMillis);
                        a6.c().a(currentTimeMillis - i);
                    }
                }
                a6.c().c();
                a6.a().l("");
                WebEngage.get().analytics().a().a(Boolean.FALSE);
                ((e4) d4.a(this.f19629a, a6)).a();
                e(a6);
                String d7 = a6.a().d();
                com.webengage.sdk.android.actions.database.e b6 = com.webengage.sdk.android.actions.database.e.b(this.f19629a);
                if (d7.isEmpty()) {
                    d7 = a6.a().h();
                }
                Map<String, Object> a7 = b6.a(d7);
                if (a7 != null && a7.size() > 0) {
                    DataHolder.get().c(a7);
                }
                if (DataHolder.get().L()) {
                    a6.c().b();
                } else {
                    a6.c().a();
                }
                a6.b().b();
                return;
            }
            if ("visitor_session_close".equals(d6)) {
                return;
            }
            if ("user_logged_in".equals(d6)) {
                try {
                    o3.a(this.f19629a).a(y3.f20440m, new HashSet(Arrays.asList("fetch_profile", "jcx", "static_list")));
                } catch (Exception e6) {
                    try {
                        o3.a(this.f19629a).a(y3.f20437h, e6);
                    } catch (Exception unused) {
                    }
                }
                a6.b().e(System.currentTimeMillis() + RealWebSocket.CANCEL_AFTER_CLOSE_MILLIS);
                return;
            }
            if ("notification_control_group".equals(d6)) {
                DataHolder.get().c(false);
                return;
            }
            if (!"app_upgraded".equals(d6)) {
                "we_wk_activity_start".equals(d6);
                return;
            }
            HashMap hashMap = new HashMap();
            String i3 = a6.a().i();
            if (!WebEngageUtils.d(i3)) {
                hashMap.put("gcm_regId", i3);
                hashMap.put("gcm_project_number", null);
                hashMap.put("provider", Provider.FCM.name());
                WebEngage.startService(l1.a(y3.f20433c, n0.b("gcm_registered", null, hashMap, null, this.f19629a), this.f19629a), this.f19629a);
            }
            HashMap hashMap2 = new HashMap();
            String s6 = a6.a().s();
            String r6 = a6.a().r();
            if (!WebEngageUtils.d(s6)) {
                hashMap2.put("gcm_regId", s6);
                hashMap2.put("gcm_project_number", null);
                hashMap2.put("provider", Provider.MI.name());
                if (!TextUtils.isEmpty(r6)) {
                    hashMap2.put(GraphQLSchema.REGION, r6);
                }
                WebEngage.startService(l1.a(y3.f20433c, n0.b("gcm_registered", null, hashMap2, null, this.f19629a), this.f19629a), this.f19629a);
            }
            HashMap hashMap3 = new HashMap();
            String f6 = a6.a().f();
            if (WebEngageUtils.d(f6)) {
                return;
            }
            hashMap.put("gcm_regId", f6);
            hashMap.put("gcm_project_number", null);
            hashMap.put("provider", Provider.HW.name());
            WebEngage.startService(l1.a(y3.f20433c, n0.b("gcm_registered", null, hashMap3, null, this.f19629a), this.f19629a), this.f19629a);
        }
    }

    @Override // com.webengage.sdk.android.z3
    public boolean b(y3 y3Var, Object obj) {
        JSONObject jSONObject;
        Analytics a6 = f.a(this.f19629a);
        if (!DataHolder.get().O()) {
            a(a6);
        }
        if (!DataHolder.get().P()) {
            b(a6);
        }
        int i = b.f19633a[y3Var.ordinal()];
        if (i == 1) {
            a();
        } else if (i == 2 || i == 3) {
            p0 p0Var = (p0) obj;
            if ("system".equals(p0Var.b())) {
                return b(p0Var);
            }
        } else if (i == 5) {
            Bundle bundle = (Bundle) obj;
            if ("show_system_tray_notification".equalsIgnoreCase(bundle.getString("message_action"))) {
                try {
                    jSONObject = new JSONObject(bundle.getString("message_data"));
                } catch (JSONException e6) {
                    Logger.e("WebEngage", "Exception while parsing push message_data for deduping", e6);
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    String optString = jSONObject.optString("experimentId");
                    String optString2 = jSONObject.optString("identifier");
                    i a7 = f.a(this.f19629a).a();
                    Set<String> m6 = a7.m();
                    if (m6 != null && m6.contains(optString)) {
                        Logger.d("WebEngage", T.b("Push {id: ", optString2, ", experiment-id: ", optString, "} is already shown, hence not rendering."));
                        return false;
                    }
                    a7.i(optString);
                }
            }
        }
        return true;
    }

    @Override // com.webengage.sdk.android.z3
    public void a(y3 y3Var, Object obj) {
        Analytics a6 = f.a(this.f19629a);
        switch (b.f19633a[y3Var.ordinal()]) {
            case 1:
                n4.b().a();
                a6.c().e();
                try {
                    c(a6);
                    d(a6);
                } catch (Exception e6) {
                    Logger.e("WebEngage", "Exception while checking for app install and app upgrade events", e6);
                }
                x2 b6 = a6.b();
                if (!b6.d()) {
                    b6.a(a6.a().b());
                    break;
                }
                break;
            case 2:
            case 3:
                p0 p0Var = (p0) obj;
                if ("system".equals(p0Var.b())) {
                    a(p0Var);
                    if (y3.f20433c.equals(y3Var) && "background".equals(DataHolder.get().q())) {
                        WebEngage.get().c((BroadcastReceiver) null);
                        break;
                    }
                }
                break;
            case 4:
                a6.c().d();
                break;
            case 6:
                if (DataHolder.get().L()) {
                    a6.b().b(System.currentTimeMillis() + 120000);
                }
                if (DataHolder.get().N()) {
                    a6.c().e();
                    DataHolder.get().b("refreshSessionPageRule", Boolean.FALSE);
                    break;
                }
                break;
            case 7:
                if (!DataHolder.get().L()) {
                    a6.b().c(System.currentTimeMillis() + 10800000);
                    break;
                } else if (DataHolder.get().J() == null) {
                    a6.b().c(System.currentTimeMillis() + RealWebSocket.CANCEL_AFTER_CLOSE_MILLIS);
                    break;
                } else {
                    a6.b().c(System.currentTimeMillis() + 15000);
                    break;
                }
            case 8:
                ArrayList arrayList = new ArrayList();
                arrayList.add(h0.USER.toString());
                arrayList.add("cuid");
                String str = (String) DataHolder.get().a(arrayList);
                if (!a6.a().d().isEmpty() && ((str == null || str.isEmpty()) && DataHolder.get().L())) {
                    a6.b().e(System.currentTimeMillis() + RealWebSocket.CANCEL_AFTER_CLOSE_MILLIS);
                }
                a6.c().e();
                break;
            case 9:
                a6.a().a();
                if (this.f19630b == null) {
                    this.f19630b = new ScheduledThreadPoolExecutor(1);
                }
                this.f19630b.schedule(new a(a6), WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, TimeUnit.MILLISECONDS);
                break;
        }
    }

    private void a(String str) {
        WebEngage.startService(l1.a(y3.f20433c, n0.b("user_device_idchange", androidx.appcompat.view.a.d("old_interface_id", str), null, null, this.f19629a), this.f19629a), this.f19629a);
    }
}
