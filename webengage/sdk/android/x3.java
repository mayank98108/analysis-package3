package com.webengage.sdk.android;

import java.util.concurrent.Executors;

/* loaded from: classes4.dex */
public class x3 {

    /* renamed from: b, reason: collision with root package name */
    public static x3 f20427b = new x3();

    /* renamed from: a, reason: collision with root package name */
    private java.util.concurrent.ExecutorService f20428a = Executors.newSingleThreadExecutor();

    private x3() {
    }

    public static x3 a() {
        return f20427b;
    }

    public void a(Runnable runnable) {
        this.f20428a.execute(runnable);
    }
}
