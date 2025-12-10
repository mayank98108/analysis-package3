package com.webengage.sdk.android;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.text.style.LineBackgroundSpan;
import com.webengage.sdk.android.j3;

/* loaded from: classes4.dex */
public class e1 implements LineBackgroundSpan {

    /* renamed from: a, reason: collision with root package name */
    private final int f19836a;

    /* renamed from: b, reason: collision with root package name */
    private final int f19837b;

    /* renamed from: c, reason: collision with root package name */
    private final f3 f19838c;

    public e1(f3 f3Var, int i, int i3) {
        this.f19836a = i;
        this.f19837b = i3;
        this.f19838c = f3Var;
    }

    @Override // android.text.style.LineBackgroundSpan
    public void drawBackground(Canvas canvas, Paint paint, int i, int i3, int i6, int i7, int i8, CharSequence charSequence, int i9, int i10, int i11) {
        int i12 = 0;
        if (this.f19838c.m() != null) {
            j3 m6 = this.f19838c.m();
            if (m6.c() == j3.a.PX) {
                if (m6.b() > 0) {
                    i12 = m6.b();
                }
            } else if (m6.a() > 0.0f) {
                i12 = (int) (m6.a() * 10.0f);
            }
            i12--;
        }
        if (i12 > 0) {
            i += i12;
        }
        int color = paint.getColor();
        float strokeWidth = paint.getStrokeWidth();
        paint.setColor(Color.parseColor("#000000"));
        if (this.f19838c.b() != null) {
            paint.setColor(this.f19838c.b().intValue());
        }
        paint.setStrokeWidth((this.f19838c.d() == null || this.f19838c.d().c() != j3.a.PX) ? 1 : this.f19838c.d().b());
        paint.setStyle(Paint.Style.STROKE);
        float f6 = (i8 + i6) / 2;
        canvas.drawLine(i, f6, i3 - r15, f6, paint);
        paint.setColor(color);
        paint.setStrokeWidth(strokeWidth);
    }
}
