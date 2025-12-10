package com.webengage.sdk.android;

import android.content.Context;
import java.util.Queue;

/* loaded from: classes4.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    static Analytics f19847a;

    /* renamed from: b, reason: collision with root package name */
    static Analytics f19848b;

    /* renamed from: c, reason: collision with root package name */
    static Analytics f19849c;

    public static Analytics a() {
        if (f19848b == null) {
            f19848b = new h();
        }
        return f19848b;
    }

    public static Analytics a(Context context) {
        if (f19847a == null) {
            i iVar = new i(context.getApplicationContext());
            f19847a = new g(context, iVar, new z2(iVar, context.getApplicationContext()), new x2(context.getApplicationContext()));
        }
        return f19847a;
    }

    public static Analytics a(Queue<v3> queue) {
        if (f19849c == null) {
            f19849c = new k2(queue);
        }
        return f19849c;
    }
}
