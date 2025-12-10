package com.webengage.sdk.android;

/* loaded from: classes4.dex */
public abstract class d2 {

    /* renamed from: a, reason: collision with root package name */
    private String f19824a;

    /* renamed from: b, reason: collision with root package name */
    int f19825b;

    /* renamed from: c, reason: collision with root package name */
    boolean f19826c;

    public d2(String str, int i) {
        this(str, i, true);
    }

    public abstract Object a(Object obj, Object obj2);

    public String a() {
        return this.f19824a;
    }

    public int b() {
        return this.f19825b;
    }

    public boolean c() {
        return this.f19826c;
    }

    public d2(String str, int i, boolean z) {
        this.f19824a = str;
        this.f19825b = i;
        this.f19826c = z;
    }
}
