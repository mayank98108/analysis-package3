package com.webengage.sdk.android;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import com.webengage.sdk.android.j3;

/* loaded from: classes4.dex */
public class n1 implements LineHeightSpan {

    /* renamed from: a, reason: collision with root package name */
    private int f20037a;

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20038a;

        static {
            int[] iArr = new int[j3.a.values().length];
            f20038a = iArr;
            try {
                iArr[j3.a.PT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20038a[j3.a.PX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20038a[j3.a.PERCENTAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20038a[j3.a.EM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public n1(float f6, j3.a aVar, Float f7) {
        int i;
        int i3 = a.f20038a[aVar.ordinal()];
        if (i3 == 1 || i3 == 2) {
            i = (int) f6;
        } else if ((i3 != 3 && i3 != 4) || f7 == null || f7.floatValue() <= 0.0f) {
            return;
        } else {
            i = (int) (f7.floatValue() * f6);
        }
        this.f20037a = i;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i3, int i6, int i7, Paint.FontMetricsInt fontMetricsInt) {
        int i8 = fontMetricsInt.descent;
        int i9 = this.f20037a;
        if (i8 > i9) {
            int min = Math.min(i9, i8);
            fontMetricsInt.descent = min;
            fontMetricsInt.bottom = min;
            fontMetricsInt.ascent = 0;
            fontMetricsInt.top = 0;
            return;
        }
        int i10 = fontMetricsInt.ascent;
        int i11 = -i10;
        if (i11 + i8 > i9) {
            fontMetricsInt.bottom = i8;
            int i12 = (-i9) + i8;
            fontMetricsInt.ascent = i12;
            fontMetricsInt.top = i12;
            return;
        }
        int i13 = fontMetricsInt.bottom;
        if (i11 + i13 > i9) {
            fontMetricsInt.top = i10;
            fontMetricsInt.bottom = i10 + i9;
            return;
        }
        int i14 = fontMetricsInt.top;
        if ((-i14) + i13 > i9) {
            fontMetricsInt.top = i13 - i9;
            return;
        }
        double d6 = (i9 - r6) / 2.0f;
        fontMetricsInt.top = (int) (i14 - Math.ceil(d6));
        int floor = (int) (Math.floor(d6) + fontMetricsInt.bottom);
        fontMetricsInt.bottom = floor;
        fontMetricsInt.ascent = fontMetricsInt.top;
        fontMetricsInt.descent = floor;
    }

    public n1(int i) {
        this.f20037a = i;
    }
}
