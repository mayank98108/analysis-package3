package com.webengage.sdk.android;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;

/* loaded from: classes4.dex */
public class v0 extends TypefaceSpan {

    /* renamed from: a, reason: collision with root package name */
    private final u0 f20331a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f20332b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f20333c;

    public v0(u0 u0Var) {
        super(u0Var == null ? null : u0Var.e());
        this.f20331a = u0Var;
    }

    public u0 a() {
        return this.f20331a;
    }

    public void b(boolean z) {
        this.f20333c = z;
    }

    public boolean c() {
        return this.f20333c;
    }

    @Override // android.text.style.TypefaceSpan
    public String toString() {
        StringBuilder sb = new StringBuilder("{\n");
        if (this.f20331a != null) {
            sb.append("  font-family: ");
            sb.append(this.f20331a.e());
            sb.append("\n");
        }
        sb.append("  bold: ");
        sb.append(b());
        sb.append("\n  italic: ");
        sb.append(c());
        sb.append("\n}");
        return sb.toString();
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        a(textPaint, this.f20331a);
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        a(textPaint, this.f20331a);
    }

    private void a(Paint paint, u0 u0Var) {
        paint.setAntiAlias(true);
        paint.setTypeface(u0Var.c());
        if (this.f20332b) {
            if (u0Var.f()) {
                paint.setFakeBoldText(true);
            } else {
                paint.setTypeface(u0Var.b());
            }
        }
        if (this.f20333c) {
            if (u0Var.g()) {
                paint.setTextSkewX(-0.25f);
            } else {
                paint.setTypeface(u0Var.d());
            }
        }
        if (this.f20332b && this.f20333c && u0Var.a() != null) {
            paint.setTypeface(u0Var.a());
        }
    }

    public boolean b() {
        return this.f20332b;
    }

    public void a(boolean z) {
        this.f20332b = z;
    }
}
