package com.webengage.sdk.android;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* loaded from: classes4.dex */
public class j4 implements LineHeightSpan {

    /* renamed from: a, reason: collision with root package name */
    private final Float f19986a;

    /* renamed from: b, reason: collision with root package name */
    private final Integer f19987b;

    public j4(Float f6) {
        this.f19986a = f6;
        this.f19987b = null;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i3, int i6, int i7, Paint.FontMetricsInt fontMetricsInt) {
        int abs = Math.abs(fontMetricsInt.descent - fontMetricsInt.ascent);
        Float f6 = this.f19986a;
        if (f6 != null) {
            abs = (int) (f6.floatValue() * abs);
        } else {
            Integer num = this.f19987b;
            if (num != null) {
                abs = num.intValue();
            }
        }
        fontMetricsInt.descent = fontMetricsInt.ascent + abs;
    }

    public j4(Integer num) {
        this.f19987b = num;
        this.f19986a = null;
    }
}
