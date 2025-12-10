package com.webengage.sdk.android;

import android.text.SpannableStringBuilder;

/* loaded from: classes4.dex */
public class d1 extends s4 {
    public d1(k3 k3Var) {
        super(k3Var);
    }

    @Override // com.webengage.sdk.android.s4, com.webengage.sdk.android.k3
    public void a(org.htmlcleaner.v vVar, SpannableStringBuilder spannableStringBuilder, int i, int i3, f3 f3Var, b3 b3Var) {
        int i6 = i3 + 1;
        b3Var.a(new e1(f3Var, i, i6), i, i6);
        a(spannableStringBuilder);
        super.a(vVar, spannableStringBuilder, i, i6, f3Var, b3Var);
    }
}
