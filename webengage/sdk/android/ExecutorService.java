package com.webengage.sdk.android;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* loaded from: classes4.dex */
public class ExecutorService extends u4 {

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19507a;

        static {
            int[] iArr = new int[y3.values().length];
            f19507a = iArr;
            try {
                iArr[y3.f20432b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19507a[y3.i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19507a[y3.f20433c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19507a[y3.f20438j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19507a[y3.f20434d.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19507a[y3.g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19507a[y3.f20437h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f19507a[y3.f20439k.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f19507a[y3.f20435e.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f19507a[y3.l.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f19507a[y3.f20440m.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f19507a[y3.f20441o.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f19507a[y3.n.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    private void a(Context context, Intent intent) {
        if (intent.getExtras().getInt("action_name") != 1) {
            return;
        }
        Analytics a6 = f.a(context);
        a6.c().g();
        a6.c().h();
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
    public /* bridge */ /* synthetic */ void onDestroy() {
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

    @Override // com.webengage.sdk.android.u4
    public void a(Intent intent) {
        Bundle extras;
        Object obj;
        Object b6;
        o3 o3Var;
        Context applicationContext = getApplicationContext();
        try {
            if (intent != null) {
                try {
                    extras = intent.getExtras();
                } catch (Exception e6) {
                    e6.printStackTrace();
                    o3.a(applicationContext).a(y3.f20437h, e6);
                }
                if (extras != null) {
                    y3 y3Var = (y3) extras.get("topic");
                    if (y3Var == null) {
                        a(applicationContext, intent);
                        return;
                    }
                    switch (a.f19507a[y3Var.ordinal()]) {
                        case 1:
                        case 9:
                        case 12:
                            o3.a(applicationContext).a(y3Var, null);
                            break;
                        case 2:
                        case 3:
                            obj = (p0) extras.getSerializable("data");
                            o3.a(applicationContext).a(y3Var, obj);
                            break;
                        case 4:
                            obj = (HashMap) extras.getSerializable("data");
                            o3.a(applicationContext).a(y3Var, obj);
                            break;
                        case 5:
                            obj = extras.getBundle("data");
                            o3.a(applicationContext).a(y3Var, obj);
                            break;
                        case 6:
                            obj = (Intent) extras.getParcelable("data");
                            o3.a(applicationContext).a(y3Var, obj);
                            break;
                        case 7:
                            o3.a(applicationContext).a(y3Var, (Exception) extras.getSerializable("data"));
                            break;
                        case 8:
                            n3 n3Var = (n3) extras.getSerializable("data");
                            if (f.a(getApplicationContext()).a().h().equals(n3Var.a())) {
                                o3 a6 = o3.a(applicationContext);
                                b6 = n3Var.b();
                                o3Var = a6;
                                o3Var.a(y3Var, b6);
                                break;
                            }
                            break;
                        case 10:
                            obj = (ArrayList) extras.getSerializable("data");
                            o3.a(applicationContext).a(y3Var, obj);
                            break;
                        case 11:
                            obj = (Set) extras.getSerializable("data");
                            o3.a(applicationContext).a(y3Var, obj);
                            break;
                        case 13:
                            o3Var = o3.a(applicationContext);
                            b6 = extras.get("data");
                            o3Var.a(y3Var, b6);
                            break;
                    }
                }
            }
        } catch (Exception unused) {
        }
    }
}
