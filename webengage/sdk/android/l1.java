package com.webengage.sdk.android;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes4.dex */
public class l1 {

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20023a;

        static {
            int[] iArr = new int[y3.values().length];
            f20023a = iArr;
            try {
                iArr[y3.f20432b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20023a[y3.f20433c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20023a[y3.f20434d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20023a[y3.g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20023a[y3.f20436f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20023a[y3.f20437h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20023a[y3.i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20023a[y3.f20439k.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20023a[y3.f20435e.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f20023a[y3.l.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f20023a[y3.f20438j.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f20023a[y3.f20440m.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f20023a[y3.f20441o.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f20023a[y3.n.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    public static Intent a(y3 y3Var, Object obj, Context context) {
        Intent intent = new Intent();
        intent.putExtra("topic", y3Var);
        switch (a.f20023a[y3Var.ordinal()]) {
            case 1:
            case 9:
            case 13:
                break;
            case 2:
            case 7:
                intent.putExtra("data", (p0) obj);
                intent.setClass(context, ExecutorService.class);
                return intent;
            case 3:
                intent.putExtra("data", (Bundle) obj);
                intent.setClass(context, ExecutorService.class);
                return intent;
            case 4:
                intent.putExtra("data", (Intent) obj);
                intent.setClass(context, ExecutorService.class);
                return intent;
            case 5:
                intent.setClass(context, EventLogService.class);
                intent.putExtra("data", (ArrayList) obj);
                return intent;
            case 6:
                intent.setClass(context, ExecutorService.class);
                intent.putExtra("data", (Exception) obj);
                return intent;
            case 8:
                intent.putExtra("data", (n3) obj);
                intent.setClass(context, ExecutorService.class);
                return intent;
            case 10:
            case 14:
                intent.putExtra("data", (ArrayList) obj);
                intent.setClass(context, ExecutorService.class);
                return intent;
            case 11:
                intent.putExtra("data", (HashMap) obj);
                intent.setClass(context, ExecutorService.class);
                return intent;
            case 12:
                intent.putExtra("data", (HashSet) obj);
                break;
            default:
                return intent;
        }
        intent.setClass(context, ExecutorService.class);
        return intent;
    }
}
