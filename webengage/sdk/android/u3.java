package com.webengage.sdk.android;

import android.text.SpannableStringBuilder;

/* loaded from: classes4.dex */
public abstract class u3 {

    /* renamed from: a, reason: collision with root package name */
    private f1 f20159a;

    public f1 a() {
        return this.f20159a;
    }

    public abstract void a(org.htmlcleaner.v vVar, SpannableStringBuilder spannableStringBuilder, int i, int i3, b3 b3Var);

    public boolean b() {
        return false;
    }

    public void a(f1 f1Var) {
        this.f20159a = f1Var;
    }

    public void a(org.htmlcleaner.v vVar, SpannableStringBuilder spannableStringBuilder, b3 b3Var) {
    }

    public boolean a(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length();
        if (this.f20159a.e() && length > 2 && spannableStringBuilder.charAt(length - 1) == '\n' && spannableStringBuilder.charAt(length - 2) == '\n') {
            return false;
        }
        spannableStringBuilder.append("  \n");
        return true;
    }
}
