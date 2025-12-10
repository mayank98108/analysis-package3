package com.webengage.sdk.android;

import E1.C0266p;
import E1.InterfaceC0258h;
import E1.InterfaceC0260j;
import android.os.Parcelable;
import com.google.android.gms.location.LocationResult;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes4.dex */
public class n2 {
    public static Object a(String str, String str2, Class<?>[] clsArr, Object[] objArr) {
        try {
            return Class.forName(str).getMethod(str2, clsArr).invoke(null, objArr);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean b() {
        try {
            Class.forName("com.webengage.cordova.WebEngagePlugin");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static boolean c() {
        try {
            int i = C0266p.f420a;
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static boolean d() {
        return true;
    }

    public static boolean e() {
        return true;
    }

    public static boolean f() {
        return true;
    }

    public static boolean g() {
        try {
            Class.forName("com.google.android.gms.gcm.GoogleCloudMessaging");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static boolean h() {
        return true;
    }

    public static boolean i() {
        try {
            return InterfaceC0258h.class.isInterface();
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static boolean j() {
        try {
            return InterfaceC0260j.class.isInterface();
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static boolean k() {
        return c() && i() && j() && l();
    }

    public static boolean l() {
        return true;
    }

    public static boolean m() {
        try {
            Parcelable.Creator<LocationResult> creator = LocationResult.CREATOR;
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static boolean a() {
        return true;
    }
}
