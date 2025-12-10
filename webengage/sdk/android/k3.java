package com.webengage.sdk.android;

import android.text.SpannableStringBuilder;
import com.webengage.sdk.android.f3;
import com.webengage.sdk.android.j3;

/* loaded from: classes4.dex */
public class k3 extends u3 {

    /* renamed from: b, reason: collision with root package name */
    private final f3 f19994b;

    public k3() {
        this.f19994b = new f3();
    }

    @Override // com.webengage.sdk.android.u3
    public final void a(org.htmlcleaner.v vVar, SpannableStringBuilder spannableStringBuilder, int i, int i3, b3 b3Var) {
        a(vVar, spannableStringBuilder, i, i3, b3Var.a(vVar, c()), b3Var);
    }

    public f3 c() {
        this.f19994b.a(a().b("sans-serif"));
        return this.f19994b;
    }

    public k3(f3 f3Var) {
        this.f19994b = f3Var;
    }

    public void a(org.htmlcleaner.v vVar, SpannableStringBuilder spannableStringBuilder, int i, int i3, f3 f3Var, b3 b3Var) {
        j4 j4Var;
        if (f3Var.f() == f3.b.BLOCK) {
            a(spannableStringBuilder);
            if (f3Var.l() != null) {
                j3 l = f3Var.l();
                if (l.c() == j3.a.PX) {
                    if (l.b() > 0) {
                        a(spannableStringBuilder);
                        j4Var = new j4(Integer.valueOf(l.b()));
                        b3Var.a(j4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length());
                    }
                } else if (l.a() > 0.0f) {
                    a(spannableStringBuilder);
                    j4Var = new j4(Float.valueOf(l.a()));
                    b3Var.a(j4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length());
                }
            }
        }
        if (f3Var.k() != null && f3Var.a() == null) {
            b3Var.a(new h3(a().b().b(), f3Var, i, spannableStringBuilder.length()));
        }
        if (spannableStringBuilder.length() > i) {
            b3Var.a(new h3(a().b().b(), f3Var, i, spannableStringBuilder.length()));
        }
    }

    @Override // com.webengage.sdk.android.u3
    public void a(org.htmlcleaner.v vVar, SpannableStringBuilder spannableStringBuilder, b3 b3Var) {
        j4 j4Var;
        f3 a6 = b3Var.a(vVar, c());
        if (spannableStringBuilder.length() > 0 && a6.f() == f3.b.BLOCK && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        if (a6.n() != null) {
            j3 n = a6.n();
            if (n.c() == j3.a.PX) {
                if (n.b() <= 0 || !a(spannableStringBuilder)) {
                    return;
                } else {
                    j4Var = new j4(Integer.valueOf(n.b()));
                }
            } else if (n.a() <= 0.0f || !a(spannableStringBuilder)) {
                return;
            } else {
                j4Var = new j4(Float.valueOf(n.a()));
            }
            b3Var.a(j4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
    }
}
