package com.webengage.sdk.android;

import android.content.Context;
import java.util.ArrayList;

/* loaded from: classes4.dex */
class z1 implements d3 {

    /* renamed from: a, reason: collision with root package name */
    Context f20453a;

    public z1(Context context) {
        this.f20453a = context;
    }

    @Override // com.webengage.sdk.android.d3
    public boolean a(p0 p0Var) {
        ArrayList<p0> arrayList = new ArrayList<>();
        arrayList.add(p0Var);
        return a(arrayList);
    }

    public boolean a(ArrayList<p0> arrayList) {
        WebEngage.startService(l1.a(y3.f20436f, arrayList, this.f20453a), this.f20453a);
        return true;
    }
}
