package com.webengage.sdk.android;

import android.text.SpannableStringBuilder;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class p1 extends s4 {
    public p1(k3 k3Var) {
        super(k3Var);
    }

    private String b(org.htmlcleaner.v vVar) {
        if (vVar.a() == null) {
            return null;
        }
        return vVar.a().c();
    }

    @Override // com.webengage.sdk.android.s4, com.webengage.sdk.android.k3
    public void a(org.htmlcleaner.v vVar, SpannableStringBuilder spannableStringBuilder, int i, int i3, f3 f3Var, b3 b3Var) {
        q1 q1Var;
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append("\n");
        }
        if (!"ol".equals(b(vVar))) {
            if ("ul".equals(b(vVar))) {
                q1Var = new q1();
            }
            super.a(vVar, spannableStringBuilder, i, i3, f3Var, b3Var);
        }
        q1Var = new q1(a(vVar));
        b3Var.a(q1Var, i, i3);
        super.a(vVar, spannableStringBuilder, i, i3, f3Var, b3Var);
    }

    private int a(org.htmlcleaner.v vVar) {
        if (vVar.a() == null) {
            return -1;
        }
        Iterator it = vVar.a().f22296d.iterator();
        int i = 1;
        while (it.hasNext()) {
            Object next = it.next();
            if (next == vVar) {
                return i;
            }
            if ((next instanceof org.htmlcleaner.v) && "li".equals(((org.htmlcleaner.v) next).c())) {
                i++;
            }
        }
        return -1;
    }
}
