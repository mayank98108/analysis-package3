package com.webengage.sdk.android;

import android.text.SpannableStringBuilder;
import com.webengage.sdk.android.v;

/* loaded from: classes4.dex */
public class g3 extends s4 {
    public g3(k3 k3Var) {
        super(k3Var);
    }

    private f3 a(f3 f3Var, String str) {
        f3 f3Var2 = f3Var;
        for (String str2 : str.split(";")) {
            String[] split = str2.split(":");
            if (split.length != 2) {
                return f3Var;
            }
            v.y a6 = v.a(split[0].toLowerCase().trim(), split[1].toLowerCase().trim());
            if (a6 != null) {
                f3Var2 = a6.a(f3Var2, a());
            }
        }
        return f3Var2;
    }

    @Override // com.webengage.sdk.android.s4, com.webengage.sdk.android.k3
    public void a(org.htmlcleaner.v vVar, SpannableStringBuilder spannableStringBuilder, int i, int i3, f3 f3Var, b3 b3Var) {
        String f6 = vVar.f("style");
        if (!a().d() || f6 == null) {
            super.a(vVar, spannableStringBuilder, i, i3, f3Var, b3Var);
        } else {
            super.a(vVar, spannableStringBuilder, i, i3, a(f3Var, f6), b3Var);
        }
    }
}
