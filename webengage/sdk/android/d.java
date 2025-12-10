package com.webengage.sdk.android;

import android.text.SpannableStringBuilder;
import com.webengage.sdk.android.f3;

/* loaded from: classes4.dex */
public class d extends s4 {
    public d(k3 k3Var) {
        super(k3Var);
    }

    @Override // com.webengage.sdk.android.s4, com.webengage.sdk.android.k3
    public void a(org.htmlcleaner.v vVar, SpannableStringBuilder spannableStringBuilder, int i, int i3, f3 f3Var, b3 b3Var) {
        f3.e eVar;
        String f6 = vVar.f("align");
        if ("right".equalsIgnoreCase(f6)) {
            eVar = f3.e.RIGHT;
        } else {
            if (!"center".equalsIgnoreCase(f6)) {
                if ("left".equalsIgnoreCase(f6)) {
                    eVar = f3.e.LEFT;
                }
                super.a(vVar, spannableStringBuilder, i, i3, f3Var, b3Var);
            }
            eVar = f3.e.CENTER;
        }
        f3Var = f3Var.a(eVar);
        super.a(vVar, spannableStringBuilder, i, i3, f3Var, b3Var);
    }
}
