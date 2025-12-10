package com.webengage.sdk.android;

import android.text.SpannableStringBuilder;

/* loaded from: classes4.dex */
public class a2 extends r4 {

    /* renamed from: c, reason: collision with root package name */
    private final int f19628c;

    public a2(int i, u3 u3Var) {
        super(u3Var);
        this.f19628c = i;
    }

    @Override // com.webengage.sdk.android.r4, com.webengage.sdk.android.u3
    public void a(org.htmlcleaner.v vVar, SpannableStringBuilder spannableStringBuilder, int i, int i3, b3 b3Var) {
        super.a(vVar, spannableStringBuilder, i, i3, b3Var);
        for (int i6 = 0; i6 < this.f19628c; i6++) {
            a(spannableStringBuilder);
        }
    }
}
