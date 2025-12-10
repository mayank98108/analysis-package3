package com.webengage.sdk.android;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public class s implements d3 {

    /* renamed from: a, reason: collision with root package name */
    private u f20103a;

    /* renamed from: b, reason: collision with root package name */
    private t0 f20104b;

    public s(u uVar, t0 t0Var) {
        this.f20103a = uVar;
        this.f20104b = t0Var;
    }

    @Override // com.webengage.sdk.android.d3
    public boolean a(p0 p0Var) {
        ArrayList<p0> arrayList = new ArrayList<>();
        arrayList.add(p0Var);
        return a(arrayList);
    }

    public boolean a(ArrayList<p0> arrayList) {
        return this.f20103a.a(arrayList) && this.f20104b.a(arrayList);
    }
}
