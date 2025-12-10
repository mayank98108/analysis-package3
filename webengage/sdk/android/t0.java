package com.webengage.sdk.android;

import android.content.Context;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class t0 implements d3 {

    /* renamed from: a, reason: collision with root package name */
    private Context f20119a;

    /* renamed from: b, reason: collision with root package name */
    private z1 f20120b;

    public t0(Context context, z1 z1Var) {
        this.f20119a = context;
        this.f20120b = z1Var;
    }

    private boolean a() {
        m0 b6 = m0.b(this.f20119a);
        for (int e6 = b6.e(); e6 > 0 && q2.d(); e6 -= 10) {
            this.f20120b.a(b6.a(10));
        }
        return true;
    }

    @Override // com.webengage.sdk.android.d3
    public boolean a(p0 p0Var) {
        return a();
    }

    public boolean a(ArrayList<p0> arrayList) {
        return a();
    }
}
