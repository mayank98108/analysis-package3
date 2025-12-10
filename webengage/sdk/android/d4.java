package com.webengage.sdk.android;

import android.content.Context;
import java.util.Queue;

/* loaded from: classes4.dex */
class d4 {

    /* renamed from: a, reason: collision with root package name */
    static User f19827a;

    /* renamed from: b, reason: collision with root package name */
    static User f19828b;

    /* renamed from: c, reason: collision with root package name */
    static User f19829c;

    public static User a() {
        if (f19828b == null) {
            f19828b = new f4();
        }
        return f19828b;
    }

    public static User a(Context context, Analytics analytics) {
        if (f19827a == null) {
            f19827a = new e4(context.getApplicationContext(), analytics);
        }
        return f19827a;
    }

    public static User a(Queue<v3> queue) {
        if (f19829c == null) {
            f19829c = new l2(queue);
        }
        return f19829c;
    }
}
