package com.webengage.sdk.android;

import com.webengage.sdk.android.f3;
import com.webengage.sdk.android.j3;

/* loaded from: classes4.dex */
public class c1 extends k3 {

    /* renamed from: c, reason: collision with root package name */
    private final j3 f19808c;

    /* renamed from: d, reason: collision with root package name */
    private final j3 f19809d;

    public c1(float f6, float f7) {
        j3.a aVar = j3.a.EM;
        this.f19808c = new j3(f6, aVar);
        this.f19809d = new j3(f7, aVar);
    }

    @Override // com.webengage.sdk.android.k3
    public f3 c() {
        return super.c().b(this.f19808c).a(f3.d.BOLD).a(f3.b.BLOCK).d(this.f19809d).g(this.f19809d);
    }
}
