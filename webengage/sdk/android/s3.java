package com.webengage.sdk.android;

import android.graphics.Typeface;

/* loaded from: classes4.dex */
public class s3 implements x0 {

    /* renamed from: a, reason: collision with root package name */
    private u0 f20111a = new u0(null, null);

    /* renamed from: b, reason: collision with root package name */
    private u0 f20112b = new u0("serif", Typeface.SERIF);

    /* renamed from: c, reason: collision with root package name */
    private u0 f20113c = new u0("sans-serif", Typeface.SANS_SERIF);

    /* renamed from: d, reason: collision with root package name */
    private final u0 f20114d = new u0("monospace", Typeface.MONOSPACE);

    @Override // com.webengage.sdk.android.x0
    public u0 a() {
        return this.f20114d;
    }

    @Override // com.webengage.sdk.android.x0
    public u0 b() {
        return this.f20111a;
    }

    public u0 c() {
        return this.f20113c;
    }

    public u0 d() {
        return this.f20112b;
    }

    @Override // com.webengage.sdk.android.x0
    public u0 a(String str) {
        if (str != null && str.length() > 0) {
            String[] split = str.split(",(\\s)*");
            for (int i = 0; i < split.length; i++) {
                String str2 = split[i];
                if (str2.startsWith("\"") && str2.endsWith("\"")) {
                    str2 = str2.substring(1, str2.length() - 1);
                }
                if (str2.startsWith("'") && str2.endsWith("'")) {
                    str2 = str2.substring(1, str2.length() - 1);
                }
                u0 b6 = b(str2);
                if (b6 != null) {
                    return b6;
                }
            }
        }
        return b();
    }

    public u0 b(String str) {
        if (str.equalsIgnoreCase("serif")) {
            return d();
        }
        if (str.equalsIgnoreCase("sans-serif")) {
            return c();
        }
        if (str.equalsIgnoreCase("monospace")) {
            return this.f20114d;
        }
        return null;
    }
}
