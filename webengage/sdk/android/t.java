package com.webengage.sdk.android;

import android.content.Context;

/* loaded from: classes4.dex */
class t implements d3 {

    /* renamed from: a, reason: collision with root package name */
    u f20116a;

    /* renamed from: b, reason: collision with root package name */
    z1 f20117b;

    /* renamed from: c, reason: collision with root package name */
    Context f20118c;

    public t(u uVar, z1 z1Var, Context context) {
        this.f20116a = uVar;
        this.f20117b = z1Var;
        this.f20118c = context;
    }

    @Override // com.webengage.sdk.android.d3
    public boolean a(p0 p0Var) {
        this.f20116a.a(p0Var);
        if (this.f20116a.a() < 5 || !q2.d()) {
            return true;
        }
        this.f20117b.a(this.f20116a.a(5));
        return true;
    }
}
