package com.webengage.sdk.android;

/* loaded from: classes4.dex */
public class m4 {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f20034a = {7, 12, 17, 22, 5, 9, 14, 20, 4, 11, 16, 23, 6, 10, 15, 21};

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f20035b = new int[64];

    static {
        for (int i = 0; i < 64; i++) {
            f20035b[i] = (int) (Math.abs(Math.sin(r3)) * 4.294967296E9d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0115 A[LOOP:5: B:48:0x0113->B:49:0x0115, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] a(byte[] r21) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.m4.a(byte[]):byte[]");
    }

    public static String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b6 : bArr) {
            sb.append(String.format("%02X", Integer.valueOf(b6 & 255)));
        }
        return sb.toString();
    }
}
