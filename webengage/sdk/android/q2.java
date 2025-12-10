package com.webengage.sdk.android;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public class q2 {

    /* renamed from: c, reason: collision with root package name */
    private static AtomicBoolean f20081c = new AtomicBoolean(true);

    /* renamed from: d, reason: collision with root package name */
    private static AtomicBoolean f20082d = new AtomicBoolean(false);

    /* renamed from: a, reason: collision with root package name */
    private AtomicBoolean f20083a = new AtomicBoolean(true);

    /* renamed from: b, reason: collision with root package name */
    private AtomicInteger f20084b = new AtomicInteger(0);

    public static void c(boolean z) {
        f20081c.set(z);
    }

    public static boolean d() {
        return f20081c.get();
    }

    public void a(boolean z) {
        this.f20083a.set(z);
    }

    public int b() {
        return this.f20084b.get();
    }

    public void e() {
        this.f20084b.incrementAndGet();
    }

    public void f() {
        this.f20084b.set(0);
    }

    public static void b(boolean z) {
        f20082d.set(z);
    }

    public static boolean c() {
        return f20082d.get();
    }

    public boolean a() {
        return this.f20083a.get();
    }
}
