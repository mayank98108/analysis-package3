package com.webengage.sdk.android;

import android.text.SpannableStringBuilder;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class g2 extends u3 {
    @Override // com.webengage.sdk.android.u3
    public void a(org.htmlcleaner.v vVar, SpannableStringBuilder spannableStringBuilder, int i, int i3, b3 b3Var) {
        StringBuffer stringBuffer = new StringBuffer();
        a(stringBuffer, vVar);
        spannableStringBuilder.append((CharSequence) stringBuffer.toString());
        b3Var.a(new v0(a().b().a()), i, spannableStringBuilder.length());
        a(spannableStringBuilder);
        a(spannableStringBuilder);
    }

    @Override // com.webengage.sdk.android.u3
    public boolean b() {
        return true;
    }

    private void a(StringBuffer stringBuffer, Object obj) {
        if (obj instanceof org.htmlcleaner.j) {
            stringBuffer.append(w3.a(((org.htmlcleaner.j) obj).b(), true));
        } else if (obj instanceof org.htmlcleaner.v) {
            Iterator it = ((org.htmlcleaner.v) obj).f22296d.iterator();
            while (it.hasNext()) {
                a(stringBuffer, it.next());
            }
        }
    }
}
