package com.webengage.sdk.android;

import android.content.Context;

/* loaded from: classes4.dex */
public class s1 {

    /* renamed from: a, reason: collision with root package name */
    static r1 f20107a;

    /* renamed from: b, reason: collision with root package name */
    static r1 f20108b;

    private static r1 a() {
        if (f20108b == null) {
            f20108b = new u1();
        }
        return f20108b;
    }

    public static r1 a(Context context) {
        if (!n2.k()) {
            Logger.e("WebEngage", "Unable to initialize location module. Please use play-services-location version 21.0.1 or higher to enable location and geofence features");
        } else {
            if (v1.a("android.permission.ACCESS_FINE_LOCATION", context.getApplicationContext()) || v1.a("android.permission.ACCESS_COARSE_LOCATION", context.getApplicationContext())) {
                if (f20107a == null) {
                    f20107a = new t1(context.getApplicationContext());
                }
                return f20107a;
            }
            Logger.w("WebEngage", "Location Tracking is enabled but location permission is not granted to application");
        }
        return a();
    }
}
