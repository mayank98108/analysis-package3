package com.webengage.sdk.android;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.LineBackgroundSpan;
import com.webengage.sdk.android.j3;

/* loaded from: classes4.dex */
public class q implements LineBackgroundSpan {

    /* renamed from: a, reason: collision with root package name */
    private final int f20072a;

    /* renamed from: b, reason: collision with root package name */
    private final int f20073b;

    /* renamed from: c, reason: collision with root package name */
    private final f3 f20074c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f20075d;

    public q(f3 f3Var, int i, int i3, boolean z) {
        this.f20072a = i;
        this.f20073b = i3;
        this.f20074c = f3Var;
        this.f20075d = z;
    }

    @Override // android.text.style.LineBackgroundSpan
    public void drawBackground(Canvas canvas, Paint paint, int i, int i3, int i6, int i7, int i8, CharSequence charSequence, int i9, int i10, int i11) {
        int i12 = 0;
        if (this.f20074c.m() != null) {
            j3 m6 = this.f20074c.m();
            if (m6.c() == j3.a.PX) {
                if (m6.b() > 0) {
                    i12 = m6.b();
                }
            } else if (m6.a() > 0.0f) {
                i12 = (int) (m6.a() * 10.0f);
            }
            i12--;
        }
        int i13 = i12 > 0 ? i + i12 : i;
        int color = paint.getColor();
        float strokeWidth = paint.getStrokeWidth();
        if (this.f20075d && this.f20074c.a() != null) {
            paint.setColor(this.f20074c.a().intValue());
            paint.setStyle(Paint.Style.FILL);
            canvas.drawRect(i13, i6, i3, i8, paint);
        }
        if (this.f20075d && this.f20074c.b() != null) {
            paint.setColor(this.f20074c.b().intValue());
        }
        int b6 = (this.f20074c.d() == null || this.f20074c.d().c() != j3.a.PX) ? 1 : this.f20074c.d().b();
        paint.setStrokeWidth(b6);
        int i14 = i3 - b6;
        if (i9 <= this.f20072a) {
            float f6 = i6;
            canvas.drawLine(i13, f6, i14, f6, paint);
        }
        if (i10 >= this.f20073b) {
            float f7 = i8;
            canvas.drawLine(i13, f7, i14, f7, paint);
        }
        float f8 = i13;
        float f9 = i6;
        float f10 = i8;
        canvas.drawLine(f8, f9, f8, f10, paint);
        float f11 = i14;
        canvas.drawLine(f11, f9, f11, f10, paint);
        paint.setColor(color);
        paint.setStrokeWidth(strokeWidth);
    }
}
