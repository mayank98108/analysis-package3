package com.webengage.sdk.android;

import android.text.SpannableStringBuilder;

/* loaded from: classes4.dex */
public class p extends s4 {
    public p(k3 k3Var) {
        super(k3Var);
    }

    @Override // com.webengage.sdk.android.s4, com.webengage.sdk.android.k3
    public void a(org.htmlcleaner.v vVar, SpannableStringBuilder spannableStringBuilder, int i, int i3, f3 f3Var, b3 b3Var) {
        if (vVar.f("border") != null) {
            b3Var.a(new q(f3Var, i, i3, a().f()), i, i3);
        }
        super.a(vVar, spannableStringBuilder, i, i3, f3Var, b3Var);
    }
}
