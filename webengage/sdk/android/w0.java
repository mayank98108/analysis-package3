package com.webengage.sdk.android;

import android.text.SpannableStringBuilder;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.webengage.sdk.android.v;

/* loaded from: classes4.dex */
public class w0 extends k3 {
    public w0() {
        super(new f3());
    }

    @Override // com.webengage.sdk.android.k3
    public void a(org.htmlcleaner.v vVar, SpannableStringBuilder spannableStringBuilder, int i, int i3, f3 f3Var, b3 b3Var) {
        v.y a6;
        v.y a7;
        if (a().d()) {
            String f6 = vVar.f("face");
            String f7 = vVar.f("size");
            String f8 = vVar.f(TypedValues.Custom.S_COLOR);
            f3Var = f3Var.a(a().b(f6));
            if (f7 != null && (a7 = v.a("font-size", f7)) != null) {
                f3Var = a7.a(f3Var, a());
            }
            if (f8 != null && a().f() && (a6 = v.a(TypedValues.Custom.S_COLOR, f8)) != null) {
                f3Var = a6.a(f3Var, a());
            }
        }
        super.a(vVar, spannableStringBuilder, i, i3, f3Var, b3Var);
    }
}
