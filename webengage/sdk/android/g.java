package com.webengage.sdk.android;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.Intent;
import com.mobile.gro247.service.impl.notification.PushMessagingService;
import com.webengage.sdk.android.Analytics;
import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.utils.DataType;
import com.webengage.sdk.android.utils.WebEngageUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
class g extends Analytics {

    /* renamed from: a, reason: collision with root package name */
    Context f19895a;

    /* renamed from: b, reason: collision with root package name */
    i f19896b;

    /* renamed from: c, reason: collision with root package name */
    WeakReference<Activity> f19897c = null;

    /* renamed from: d, reason: collision with root package name */
    z2 f19898d;

    /* renamed from: e, reason: collision with root package name */
    x2 f19899e;

    /* renamed from: f, reason: collision with root package name */
    AtomicInteger f19900f;

    public g(Context context, i iVar, z2 z2Var, x2 x2Var) {
        this.f19895a = null;
        this.f19896b = null;
        this.f19898d = null;
        this.f19899e = null;
        this.f19900f = null;
        this.f19895a = context.getApplicationContext();
        this.f19896b = iVar;
        this.f19899e = x2Var;
        this.f19898d = z2Var;
        this.f19900f = new AtomicInteger(0);
    }

    private long d() {
        long sessionDestroyTime = WebEngage.get().getWebEngageConfig().getSessionDestroyTime();
        if (sessionDestroyTime == -1) {
            sessionDestroyTime = a().k();
        }
        if (sessionDestroyTime == -1) {
            return 1800000L;
        }
        if (sessionDestroyTime > 3600) {
            return 3600000L;
        }
        if (sessionDestroyTime < 15) {
            return 1800000L;
        }
        return sessionDestroyTime * 1000;
    }

    @Override // com.webengage.sdk.android.Analytics
    public i a() {
        return this.f19896b;
    }

    @Override // com.webengage.sdk.android.Analytics
    public x2 b() {
        return this.f19899e;
    }

    @Override // com.webengage.sdk.android.Analytics
    public z2 c() {
        return this.f19898d;
    }

    @Override // com.webengage.sdk.android.Analytics
    public WeakReference<Activity> getActivity() {
        return this.f19897c;
    }

    @Override // com.webengage.sdk.android.Analytics
    public void installed(Intent intent) {
        try {
            if (intent == null) {
                Logger.e("WebEngage", "Intent is Null");
                return;
            }
            if (this.f19896b.u()) {
                return;
            }
            this.f19896b.b(true);
            if (intent.hasExtra("referrer")) {
                this.f19896b.b("referrer", intent.getStringExtra("referrer"));
            } else {
                this.f19896b.b("referrer", "");
            }
        } catch (Exception e6) {
            b(e6);
        }
    }

    @Override // com.webengage.sdk.android.Analytics
    public void screenNavigated(String str) {
        screenNavigated(str, null);
    }

    @Override // com.webengage.sdk.android.Analytics
    public void setScreenData(Map<String, ? extends Object> map) {
        Map map2;
        try {
            Logger.d("WebEngage", "Set screen data: " + map);
            ArrayList arrayList = new ArrayList();
            arrayList.add(h0.PAGE.toString());
            arrayList.add(PushMessagingService.CUSTOM);
            HashMap hashMap = new HashMap();
            try {
                map2 = (Map) DataType.cloneExternal(map);
            } catch (Exception unused) {
                map2 = null;
            }
            hashMap.put("data", map2);
            hashMap.put("path", arrayList);
            WebEngage.startService(l1.a(y3.f20438j, hashMap, this.f19895a), this.f19895a);
        } catch (Exception e6) {
            b(e6);
        }
    }

    @Override // com.webengage.sdk.android.Analytics
    public void start(Activity activity) {
        try {
            this.f19899e.a();
            int incrementAndGet = this.f19900f.incrementAndGet();
            DataHolder.get().a(true);
            this.f19897c = new WeakReference<>(activity);
            if (activity != null) {
                Logger.d("WebEngage", " Activity start: ".concat(activity.getClass().getName()));
                HashMap hashMap = new HashMap();
                hashMap.put("screen_path", activity.getClass().getName());
                if (activity.getTitle() != null) {
                    hashMap.put("screen_title", activity.getTitle().toString());
                }
                HashMap hashMap2 = new HashMap();
                hashMap2.put("activity_count", Integer.valueOf(incrementAndGet));
                WebEngage.startService(l1.a(y3.i, n0.b("we_wk_activity_start", hashMap, null, hashMap2, this.f19895a), this.f19895a), this.f19895a);
                if (WebEngage.get().getWebEngageConfig().getEveryActivityIsScreen()) {
                    screenNavigated(activity.getClass().getName());
                }
            }
        } catch (Exception e6) {
            b(e6);
        }
    }

    @Override // com.webengage.sdk.android.Analytics
    public void stop(Activity activity) {
        if (activity != null) {
            try {
                Logger.d("WebEngage", " Activity stop: ".concat(activity.getClass().getName()));
                try {
                    FragmentManager fragmentManager = activity.getFragmentManager();
                    Fragment findFragmentByTag = fragmentManager.findFragmentByTag("WebEngage");
                    if (findFragmentByTag != null) {
                        fragmentManager.beginTransaction().remove(findFragmentByTag).commitAllowingStateLoss();
                    }
                } catch (Exception unused) {
                    Logger.e("WebEngage", "Unable to remove attached in-app fragment from stopped activity.");
                }
            } catch (Exception e6) {
                b(e6);
                return;
            }
        }
        int decrementAndGet = this.f19900f.decrementAndGet();
        HashMap hashMap = new HashMap();
        hashMap.put("activity_count", Integer.valueOf(decrementAndGet));
        if (decrementAndGet == 0) {
            this.f19897c = null;
            DataHolder.get().a(false);
            long d6 = d();
            Logger.d("WebEngage", "Visitor session timeout: " + d6);
            this.f19899e.d(System.currentTimeMillis() + d6);
        }
        WebEngage.startService(l1.a(y3.i, n0.b("we_wk_activity_stop", null, null, hashMap, this.f19895a), this.f19895a), this.f19895a);
    }

    @Override // com.webengage.sdk.android.Analytics
    public void track(String str) {
        track(str, null, null);
    }

    @Override // com.webengage.sdk.android.Analytics
    public void trackSystem(String str, Map<String, ?> map, Map<String, ?> map2) {
        if (o0.f20050a.contains(str)) {
            if (map2 == null) {
                map2 = null;
            }
            a(n0.b(str, map, map2, null, this.f19895a));
        } else {
            Logger.d("WebEngage", "Event name: " + str + " is not a system event");
        }
    }

    @Override // com.webengage.sdk.android.Analytics
    public void a(Object obj) {
        WebEngage.startService(l1.a(y3.f20433c, obj, this.f19895a), this.f19895a);
    }

    @Override // com.webengage.sdk.android.Analytics
    public void b(Object obj) {
        if (obj != null) {
            Logger.e("WebEngage", "Some error occurred : " + obj.toString());
        }
        WebEngage.startService(l1.a(y3.f20437h, obj, this.f19895a), this.f19895a);
    }

    @Override // com.webengage.sdk.android.Analytics
    public void screenNavigated(String str, Map<String, ? extends Object> map) {
        try {
            DataHolder.get().b(new ArrayList());
            Logger.d("WebEngage", "Screen navigated: " + str + " with data: " + map);
            HashMap hashMap = new HashMap();
            hashMap.put("screen_name", str);
            WebEngage.startService(l1.a(y3.i, n0.b("we_wk_screen_navigated", hashMap, map, null, this.f19895a), this.f19895a), this.f19895a);
            x.a(this.f19895a).screenNavigated(str);
        } catch (Exception e6) {
            b(e6);
        }
    }

    @Override // com.webengage.sdk.android.Analytics
    public void track(String str, Analytics.Options options) {
        track(str, null, options);
    }

    private boolean a(String str) {
        String concat;
        if (WebEngageUtils.c(str)) {
            concat = "Event Name is Invalid";
        } else {
            if (!str.startsWith("we_")) {
                return true;
            }
            concat = "Found prefix \"we_\" in event name : ".concat(str);
        }
        Logger.e("WebEngage", concat);
        return false;
    }

    @Override // com.webengage.sdk.android.Analytics
    public void track(String str, Map<String, ? extends Object> map) {
        track(str, map, null);
    }

    @Override // com.webengage.sdk.android.Analytics
    public void track(String str, Map<String, ?> map, Analytics.Options options) {
        if (a(str)) {
            a(n0.a(str, null, map, options != null ? options.toMap() : null, this.f19895a));
        }
    }
}
