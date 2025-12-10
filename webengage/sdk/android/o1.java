package com.webengage.sdk.android;

import android.text.SpannableStringBuilder;
import android.text.style.URLSpan;

/* loaded from: classes4.dex */
public class o1 extends u3 {
    @Override // com.webengage.sdk.android.u3
    public void a(org.htmlcleaner.v vVar, SpannableStringBuilder spannableStringBuilder, int i, int i3, b3 b3Var) {
        b3Var.a(new URLSpan(vVar.f("href")), i, i3);
    }
}
