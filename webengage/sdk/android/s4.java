package com.webengage.sdk.android;

import android.text.SpannableStringBuilder;

/* loaded from: classes4.dex */
public class s4 extends k3 {

    /* renamed from: c, reason: collision with root package name */
    private final k3 f20115c;

    public s4(k3 k3Var) {
        super(new f3());
        this.f20115c = k3Var;
    }

    @Override // com.webengage.sdk.android.u3
    public void a(f1 f1Var) {
        super.a(f1Var);
        if (d() != null) {
            d().a(f1Var);
        }
    }

    @Override // com.webengage.sdk.android.k3
    public f3 c() {
        return this.f20115c.c();
    }

    public k3 d() {
        return this.f20115c;
    }

    @Override // com.webengage.sdk.android.k3
    public void a(org.htmlcleaner.v vVar, SpannableStringBuilder spannableStringBuilder, int i, int i3, f3 f3Var, b3 b3Var) {
        k3 k3Var = this.f20115c;
        if (k3Var != null) {
            k3Var.a(vVar, spannableStringBuilder, i, i3, f3Var, b3Var);
        }
    }

    @Override // com.webengage.sdk.android.k3, com.webengage.sdk.android.u3
    public void a(org.htmlcleaner.v vVar, SpannableStringBuilder spannableStringBuilder, b3 b3Var) {
        k3 k3Var = this.f20115c;
        if (k3Var != null) {
            k3Var.a(vVar, spannableStringBuilder, b3Var);
        }
    }
}
