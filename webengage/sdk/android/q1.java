package com.webengage.sdk.android;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;

/* loaded from: classes4.dex */
public class q1 implements LeadingMarginSpan {

    /* renamed from: b, reason: collision with root package name */
    private static final int f20077b = f1.l;

    /* renamed from: c, reason: collision with root package name */
    private static final int f20078c = f1.f19850k;

    /* renamed from: d, reason: collision with root package name */
    public static final int f20079d = f1.f19851m;

    /* renamed from: a, reason: collision with root package name */
    private final int f20080a;

    public q1() {
        this.f20080a = -1;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i3, int i6, int i7, int i8, CharSequence charSequence, int i9, int i10, boolean z, Layout layout) {
        if (((Spanned) charSequence).getSpanStart(this) == i9) {
            Paint.Style style = paint.getStyle();
            paint.setStyle(Paint.Style.FILL);
            if (this.f20080a != -1) {
                canvas.drawText(android.support.v4.media.b.c(new StringBuilder(), ".", this.f20080a), i + i3, i7, paint);
            } else {
                canvas.drawText("•", i + i3, i7, paint);
            }
            paint.setStyle(style);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return (this.f20080a != -1 ? f20078c : f20077b) + f20079d;
    }

    public q1(int i) {
        this.f20080a = i;
    }
}
