package com.webengage.sdk.android;

import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import com.webengage.sdk.android.f3;

/* loaded from: classes4.dex */
public class h3 implements a3 {

    /* renamed from: e, reason: collision with root package name */
    private static final float f19947e = Resources.getSystem().getDisplayMetrics().densityDpi / 160;

    /* renamed from: a, reason: collision with root package name */
    private final int f19948a;

    /* renamed from: b, reason: collision with root package name */
    private final int f19949b;

    /* renamed from: c, reason: collision with root package name */
    private final u0 f19950c;

    /* renamed from: d, reason: collision with root package name */
    private final f3 f19951d;

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19952a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f19953b;

        static {
            int[] iArr = new int[f3.f.values().length];
            f19953b = iArr;
            try {
                iArr[f3.f.UNDERLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19953b[f3.f.LINETHROUGH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[f3.e.values().length];
            f19952a = iArr2;
            try {
                iArr2[f3.e.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19952a[f3.e.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19952a[f3.e.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public h3(u0 u0Var, f3 f3Var, int i, int i3) {
        this.f19950c = u0Var;
        this.f19951d = f3Var;
        this.f19948a = i;
        this.f19949b = i3;
    }

    private v0 a(SpannableStringBuilder spannableStringBuilder, int i, int i3) {
        v0[] v0VarArr = (v0[]) spannableStringBuilder.getSpans(i, i3, v0.class);
        if (v0VarArr == null || v0VarArr.length <= 0) {
            return null;
        }
        return v0VarArr[v0VarArr.length - 1];
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00b3  */
    @Override // com.webengage.sdk.android.a3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.webengage.sdk.android.f1 r10, android.text.SpannableStringBuilder r11) {
        /*
            Method dump skipped, instructions count: 721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.h3.a(com.webengage.sdk.android.f1, android.text.SpannableStringBuilder):void");
    }
}
