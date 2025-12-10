package com.webengage.sdk.android;

import android.text.SpannableStringBuilder;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class i3 extends u3 {
    private void a(String str, b3 b3Var) {
        try {
            Iterator<s2> it = w.a(str).iterator();
            while (it.hasNext()) {
                b3Var.a(v.a(it.next(), a()));
            }
        } catch (Exception e6) {
            Logger.e("WebEngage", "Unparseable CSS definition", e6);
        }
    }

    @Override // com.webengage.sdk.android.u3
    public boolean b() {
        return true;
    }

    @Override // com.webengage.sdk.android.u3
    public void a(org.htmlcleaner.v vVar, SpannableStringBuilder spannableStringBuilder, int i, int i3, b3 b3Var) {
        if (a().d() && vVar.f22296d.size() == 1) {
            Object obj = vVar.f22296d.get(0);
            if (obj instanceof org.htmlcleaner.j) {
                a(((org.htmlcleaner.j) obj).b(), b3Var);
            }
        }
    }
}
