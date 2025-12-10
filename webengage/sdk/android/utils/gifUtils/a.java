package com.webengage.sdk.android.utils.gifUtils;

import android.graphics.Bitmap;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentTransaction;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: A, reason: collision with root package name */
    protected Bitmap f20213A;

    /* renamed from: H, reason: collision with root package name */
    protected int f20220H;

    /* renamed from: I, reason: collision with root package name */
    protected short[] f20221I;

    /* renamed from: J, reason: collision with root package name */
    protected byte[] f20222J;

    /* renamed from: K, reason: collision with root package name */
    protected byte[] f20223K;

    /* renamed from: L, reason: collision with root package name */
    protected byte[] f20224L;

    /* renamed from: M, reason: collision with root package name */
    protected ArrayList<C0180a> f20225M;

    /* renamed from: N, reason: collision with root package name */
    protected int f20226N;

    /* renamed from: a, reason: collision with root package name */
    protected ByteBuffer f20227a;

    /* renamed from: b, reason: collision with root package name */
    protected int f20228b;

    /* renamed from: c, reason: collision with root package name */
    protected int f20229c;

    /* renamed from: d, reason: collision with root package name */
    protected int f20230d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f20231e;

    /* renamed from: f, reason: collision with root package name */
    protected int f20232f;

    /* renamed from: h, reason: collision with root package name */
    protected int[] f20233h;
    protected int[] i;

    /* renamed from: j, reason: collision with root package name */
    protected int[] f20234j;

    /* renamed from: k, reason: collision with root package name */
    protected int f20235k;
    protected int l;

    /* renamed from: m, reason: collision with root package name */
    protected int f20236m;
    protected int n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f20237o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f20238p;

    /* renamed from: q, reason: collision with root package name */
    protected int f20239q;

    /* renamed from: r, reason: collision with root package name */
    protected int f20240r;

    /* renamed from: s, reason: collision with root package name */
    protected int f20241s;

    /* renamed from: t, reason: collision with root package name */
    protected int f20242t;

    /* renamed from: u, reason: collision with root package name */
    protected int f20243u;

    /* renamed from: v, reason: collision with root package name */
    protected int f20244v;

    /* renamed from: w, reason: collision with root package name */
    protected int f20245w;

    /* renamed from: x, reason: collision with root package name */
    protected int f20246x;

    /* renamed from: y, reason: collision with root package name */
    protected int f20247y;
    protected Bitmap z;
    protected int g = 1;

    /* renamed from: B, reason: collision with root package name */
    protected final byte[] f20214B = new byte[256];

    /* renamed from: C, reason: collision with root package name */
    protected int f20215C = 0;

    /* renamed from: D, reason: collision with root package name */
    protected int f20216D = 0;

    /* renamed from: E, reason: collision with root package name */
    protected int f20217E = 0;

    /* renamed from: F, reason: collision with root package name */
    protected boolean f20218F = false;

    /* renamed from: G, reason: collision with root package name */
    protected int f20219G = 0;

    /* renamed from: com.webengage.sdk.android.utils.gifUtils.a$a, reason: collision with other inner class name */
    public static class C0180a {

        /* renamed from: a, reason: collision with root package name */
        public final Bitmap f20248a;

        /* renamed from: b, reason: collision with root package name */
        public final int f20249b;

        public C0180a(Bitmap bitmap, int i) {
            this.f20248a = bitmap;
            this.f20249b = i;
        }
    }

    public int a(int i) {
        this.f20219G = -1;
        if (i >= 0 && i < this.f20226N) {
            this.f20219G = this.f20225M.get(i).f20249b;
        }
        return this.f20219G;
    }

    public int b(byte[] bArr) {
        int i;
        c();
        if (bArr != null) {
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            this.f20227a = wrap;
            wrap.rewind();
            this.f20227a.order(ByteOrder.LITTLE_ENDIAN);
            i();
            if (!b()) {
                g();
                i = this.f20226N < 0 ? 1 : 2;
            }
            return this.f20228b;
        }
        this.f20228b = i;
        return this.f20228b;
    }

    public void c() {
        this.f20228b = 0;
        this.f20226N = 0;
        this.f20225M = new ArrayList<>();
        this.f20233h = null;
        this.i = null;
    }

    public int d() {
        try {
            return this.f20227a.get() & 255;
        } catch (Exception unused) {
            this.f20228b = 1;
            return 0;
        }
    }

    public void e() {
        this.f20240r = l();
        this.f20241s = l();
        this.f20242t = l();
        this.f20243u = l();
        int d6 = d();
        int i = 0;
        this.f20237o = (d6 & 128) != 0;
        int pow = (int) Math.pow(2.0d, (d6 & 7) + 1);
        this.f20239q = pow;
        this.f20238p = (d6 & 64) != 0;
        if (this.f20237o) {
            int[] c6 = c(pow);
            this.i = c6;
            this.f20234j = c6;
        } else {
            this.f20234j = this.f20233h;
            if (this.f20235k == this.f20220H) {
                this.l = 0;
            }
        }
        if (this.f20218F) {
            int[] iArr = this.f20234j;
            int i3 = this.f20220H;
            int i6 = iArr[i3];
            iArr[i3] = 0;
            i = i6;
        }
        if (this.f20234j == null) {
            this.f20228b = 1;
        }
        if (b()) {
            return;
        }
        a();
        o();
        if (b()) {
            return;
        }
        this.f20226N++;
        this.z = Bitmap.createBitmap(this.f20229c, this.f20230d, Bitmap.Config.ARGB_4444);
        n();
        this.f20225M.add(new C0180a(this.z, this.f20219G));
        if (this.f20218F) {
            this.f20234j[this.f20220H] = i;
        }
        m();
    }

    public int f() {
        int d6 = d();
        this.f20215C = d6;
        int i = 0;
        if (d6 > 0) {
            while (true) {
                try {
                    int i3 = this.f20215C;
                    if (i >= i3) {
                        break;
                    }
                    int i6 = i3 - i;
                    this.f20227a.get(this.f20214B, i, i6);
                    i += i6;
                } catch (Exception unused) {
                    this.f20228b = 1;
                }
            }
        }
        return i;
    }

    public void g() {
        boolean z = false;
        while (!z && !b()) {
            int d6 = d();
            if (d6 == 33) {
                int d7 = d();
                if (d7 != 1) {
                    if (d7 == 249) {
                        h();
                    } else if (d7 != 254 && d7 == 255) {
                        f();
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < 11; i++) {
                            sb.append((char) this.f20214B[i]);
                        }
                        if (sb.toString().equals("NETSCAPE2.0")) {
                            k();
                        }
                    }
                }
                o();
            } else if (d6 == 44) {
                e();
            } else if (d6 != 59) {
                this.f20228b = 1;
            } else {
                z = true;
            }
        }
    }

    public void h() {
        d();
        int d6 = d();
        int i = (d6 & 28) >> 2;
        this.f20216D = i;
        if (i == 0) {
            this.f20216D = 1;
        }
        this.f20218F = (d6 & 1) != 0;
        int l = l() * 10;
        this.f20219G = l;
        if (l < 20) {
            this.f20219G = 100;
        }
        this.f20220H = d();
        d();
    }

    public void i() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) d());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f20228b = 1;
            return;
        }
        j();
        if (!this.f20231e || b()) {
            return;
        }
        int[] c6 = c(this.f20232f);
        this.f20233h = c6;
        this.l = c6[this.f20235k];
    }

    public void j() {
        this.f20229c = l();
        this.f20230d = l();
        int d6 = d();
        this.f20231e = (d6 & 128) != 0;
        this.f20232f = 2 << (d6 & 7);
        this.f20235k = d();
        this.n = d();
    }

    public void k() {
        do {
            f();
            byte[] bArr = this.f20214B;
            if (bArr[0] == 1) {
                this.g = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f20215C <= 0) {
                return;
            }
        } while (!b());
    }

    public int l() {
        return d() | (d() << 8);
    }

    public void m() {
        this.f20217E = this.f20216D;
        this.f20244v = this.f20240r;
        this.f20245w = this.f20241s;
        this.f20246x = this.f20242t;
        this.f20247y = this.f20243u;
        this.f20213A = this.z;
        this.f20236m = this.l;
        this.f20216D = 0;
        this.f20218F = false;
        this.f20219G = 0;
        this.i = null;
    }

    public void n() {
        int i;
        int[] iArr = new int[this.f20229c * this.f20230d];
        int i3 = this.f20217E;
        int i6 = 0;
        if (i3 > 0) {
            if (i3 == 3) {
                int i7 = this.f20226N;
                this.f20213A = i7 + (-2) > 0 ? b(i7 - 3) : null;
            }
            Bitmap bitmap = this.f20213A;
            if (bitmap != null) {
                int i8 = this.f20229c;
                bitmap.getPixels(iArr, 0, i8, 0, 0, i8, this.f20230d);
                if (this.f20217E == 2) {
                    int i9 = !this.f20218F ? this.f20236m : 0;
                    for (int i10 = 0; i10 < this.f20247y; i10++) {
                        int i11 = ((this.f20245w + i10) * this.f20229c) + this.f20244v;
                        int i12 = this.f20246x + i11;
                        while (i11 < i12) {
                            iArr[i11] = i9;
                            i11++;
                        }
                    }
                }
            }
        }
        int i13 = 8;
        int i14 = 1;
        int i15 = 0;
        while (true) {
            int i16 = this.f20243u;
            if (i6 >= i16) {
                this.z = Bitmap.createBitmap(iArr, this.f20229c, this.f20230d, Bitmap.Config.ARGB_4444);
                return;
            }
            if (this.f20238p) {
                if (i15 >= i16) {
                    i14++;
                    if (i14 == 2) {
                        i15 = 4;
                    } else if (i14 == 3) {
                        i13 = 4;
                        i15 = 2;
                    } else if (i14 == 4) {
                        i15 = 1;
                        i13 = 2;
                    }
                }
                i = i15 + i13;
            } else {
                i = i15;
                i15 = i6;
            }
            int i17 = i15 + this.f20241s;
            if (i17 < this.f20230d) {
                int i18 = this.f20229c;
                int i19 = i17 * i18;
                int i20 = this.f20240r + i19;
                int i21 = this.f20242t;
                int i22 = i20 + i21;
                int i23 = i19 + i18;
                if (i23 < i22) {
                    i22 = i23;
                }
                int i24 = i21 * i6;
                while (i20 < i22) {
                    int i25 = i24 + 1;
                    int i26 = this.f20234j[this.f20224L[i24] & 255];
                    if (i26 != 0) {
                        iArr[i20] = i26;
                    }
                    i20++;
                    i24 = i25;
                }
            }
            i6++;
            i15 = i;
        }
    }

    public void o() {
        do {
            f();
            if (this.f20215C <= 0) {
                return;
            }
        } while (!b());
    }

    public static a a(byte[] bArr) {
        a aVar = new a();
        aVar.b(bArr);
        return aVar;
    }

    public Bitmap b(int i) {
        int i3 = this.f20226N;
        if (i3 <= 0) {
            return null;
        }
        return this.f20225M.get(i % i3).f20248a;
    }

    public int[] c(int i) {
        int[] iArr;
        byte[] bArr = new byte[i * 3];
        try {
            this.f20227a.get(bArr);
            iArr = new int[256];
            int i3 = 0;
            int i6 = 0;
            while (i3 < i) {
                int i7 = i6 + 1;
                try {
                    int i8 = bArr[i6] & 255;
                    int i9 = i6 + 2;
                    i6 += 3;
                    int i10 = i3 + 1;
                    iArr[i3] = ((bArr[i7] & 255) << 8) | (i8 << 16) | ViewCompat.MEASURED_STATE_MASK | (bArr[i9] & 255);
                    i3 = i10;
                } catch (BufferUnderflowException unused) {
                    this.f20228b = 1;
                    return iArr;
                }
            }
            return iArr;
        } catch (BufferUnderflowException unused2) {
            iArr = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11, types: [short] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    public void a() {
        int i;
        short s6;
        int i3 = this.f20242t * this.f20243u;
        byte[] bArr = this.f20224L;
        if (bArr == null || bArr.length < i3) {
            this.f20224L = new byte[i3];
        }
        if (this.f20221I == null) {
            this.f20221I = new short[4096];
        }
        if (this.f20222J == null) {
            this.f20222J = new byte[4096];
        }
        if (this.f20223K == null) {
            this.f20223K = new byte[FragmentTransaction.TRANSIT_FRAGMENT_OPEN];
        }
        int d6 = d();
        int i6 = 1;
        int i7 = 1 << d6;
        int i8 = i7 + 1;
        int i9 = i7 + 2;
        int i10 = d6 + 1;
        int i11 = (1 << i10) - 1;
        int i12 = 0;
        for (int i13 = 0; i13 < i7; i13++) {
            this.f20221I[i13] = 0;
            this.f20222J[i13] = (byte) i13;
        }
        byte[] bArr2 = this.f20214B;
        int i14 = -1;
        int i15 = i10;
        int i16 = i9;
        int i17 = i11;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = -1;
        while (true) {
            if (i18 >= i3) {
                break;
            }
            if (i19 == 0) {
                i19 = f();
                if (i19 <= 0) {
                    this.f20228b = i6;
                    break;
                }
                i23 = i12;
            }
            int i27 = i6;
            i21 += (bArr2[i23] & 255) << i22;
            i23++;
            i19 += i14;
            int i28 = i22 + 8;
            int i29 = i25;
            int i30 = i26;
            int i31 = i15;
            int i32 = i10;
            int i33 = i16;
            while (true) {
                i = i28;
                if (i28 >= i31) {
                    int i34 = i21 & i17;
                    i21 >>= i31;
                    i -= i31;
                    if (i34 == i7) {
                        i33 = i9;
                        i17 = i11;
                        i31 = i32;
                        i28 = i;
                        i30 = -1;
                    } else {
                        if (i34 == i8) {
                            break;
                        }
                        int i35 = i8;
                        if (i30 == -1) {
                            this.f20224L[i20] = this.f20222J[i34];
                            i20++;
                            i18++;
                            i30 = i34;
                            i29 = i30;
                            i28 = i;
                            i8 = i35;
                        } else {
                            if (i34 >= i33) {
                                this.f20223K[i24] = (byte) i29;
                                i24++;
                                s6 = i30;
                            } else {
                                s6 = i34;
                            }
                            while (s6 >= i7) {
                                this.f20223K[i24] = this.f20222J[s6];
                                i24++;
                                s6 = this.f20221I[s6];
                                i34 = i34;
                            }
                            int i36 = i34;
                            i29 = this.f20222J[s6] & 255;
                            byte b6 = (byte) i29;
                            this.f20224L[i20] = b6;
                            while (true) {
                                i20++;
                                i18++;
                                if (i24 <= 0) {
                                    break;
                                }
                                i24--;
                                this.f20224L[i20] = this.f20223K[i24];
                            }
                            if (i33 < 4096) {
                                this.f20221I[i33] = (short) i30;
                                this.f20222J[i33] = b6;
                                i33++;
                                if ((i33 & i17) == 0 && i33 < 4096) {
                                    i31++;
                                    i17 += i33;
                                }
                            }
                            i28 = i;
                            i8 = i35;
                            i30 = i36;
                        }
                    }
                }
            }
            i26 = i30;
            i25 = i29;
            i22 = i;
            i6 = i27;
            i12 = 0;
            i16 = i33;
            i10 = i32;
            i15 = i31;
            i14 = -1;
        }
        Arrays.fill(this.f20224L, i20, i3, (byte) 0);
    }

    public boolean b() {
        return this.f20228b != 0;
    }
}
