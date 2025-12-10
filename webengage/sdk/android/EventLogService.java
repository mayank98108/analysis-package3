package com.webengage.sdk.android;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;

/* loaded from: classes4.dex */
public class EventLogService extends u4 {

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19506a;

        static {
            int[] iArr = new int[y3.values().length];
            f19506a = iArr;
            try {
                iArr[y3.f20436f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    @Override // com.webengage.sdk.android.u4
    public void a(Intent intent) {
        y3 y3Var;
        if (intent != null) {
            try {
                Bundle extras = intent.getExtras();
                if (extras != null && (y3Var = (y3) extras.get("topic")) != null && a.f19506a[y3Var.ordinal()] == 1) {
                    o3.a(getApplicationContext()).a(y3Var, extras.get("data"));
                }
            } catch (Exception e6) {
                try {
                    o3.a(getApplicationContext()).a(y3.f20437h, e6);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // com.webengage.sdk.android.u4, android.app.Service
    public /* bridge */ /* synthetic */ IBinder onBind(Intent intent) {
        return super.onBind(intent);
    }

    @Override // com.webengage.sdk.android.u4, android.app.Service
    public /* bridge */ /* synthetic */ void onCreate() {
        super.onCreate();
    }

    @Override // com.webengage.sdk.android.u4, android.app.Service
    public void onDestroy() {
        q2.c(true);
        super.onDestroy();
    }

    @Override // com.webengage.sdk.android.u4, android.app.Service
    public /* bridge */ /* synthetic */ void onRebind(Intent intent) {
        super.onRebind(intent);
    }

    @Override // com.webengage.sdk.android.u4, android.app.Service
    public /* bridge */ /* synthetic */ int onStartCommand(Intent intent, int i, int i3) {
        return super.onStartCommand(intent, i, i3);
    }

    @Override // com.webengage.sdk.android.u4, android.app.Service
    public /* bridge */ /* synthetic */ boolean onUnbind(Intent intent) {
        return super.onUnbind(intent);
    }
}
