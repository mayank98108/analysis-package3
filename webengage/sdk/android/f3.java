package com.webengage.sdk.android;

/* loaded from: classes4.dex */
public class f3 {

    /* renamed from: a, reason: collision with root package name */
    private final u0 f19860a;

    /* renamed from: b, reason: collision with root package name */
    private final e f19861b;

    /* renamed from: c, reason: collision with root package name */
    private final j3 f19862c;

    /* renamed from: d, reason: collision with root package name */
    private final d f19863d;

    /* renamed from: e, reason: collision with root package name */
    private final c f19864e;

    /* renamed from: f, reason: collision with root package name */
    private final Integer f19865f;
    private final Integer g;

    /* renamed from: h, reason: collision with root package name */
    private final Integer f19866h;
    private final b i;

    /* renamed from: j, reason: collision with root package name */
    private final a f19867j;

    /* renamed from: k, reason: collision with root package name */
    private final j3 f19868k;
    private final j3 l;

    /* renamed from: m, reason: collision with root package name */
    private final j3 f19869m;
    private final j3 n;

    /* renamed from: o, reason: collision with root package name */
    private final j3 f19870o;

    /* renamed from: p, reason: collision with root package name */
    private final j3 f19871p;

    /* renamed from: q, reason: collision with root package name */
    private final j3 f19872q;

    /* renamed from: r, reason: collision with root package name */
    private final f f19873r;

    public enum a {
        SOLID,
        DASHED,
        DOTTED,
        DOUBLE
    }

    public enum b {
        BLOCK,
        INLINE
    }

    public enum c {
        NORMAL,
        ITALIC
    }

    public enum d {
        NORMAL,
        BOLD
    }

    public enum e {
        LEFT,
        CENTER,
        RIGHT
    }

    public enum f {
        UNDERLINE,
        LINETHROUGH
    }

    public f3() {
        this.f19860a = null;
        this.f19861b = null;
        this.f19862c = null;
        this.f19863d = null;
        this.f19864e = null;
        this.f19865f = null;
        this.g = null;
        this.i = null;
        this.n = null;
        this.l = null;
        this.f19869m = null;
        this.f19870o = null;
        this.f19871p = null;
        this.f19866h = null;
        this.f19867j = null;
        this.f19868k = null;
        this.f19872q = null;
        this.f19873r = null;
    }

    public f3 a(a aVar) {
        return new f3(this.f19860a, this.f19861b, this.f19862c, this.f19863d, this.f19864e, this.f19865f, this.g, this.i, this.f19869m, this.n, this.f19870o, this.f19871p, this.l, this.f19866h, aVar, this.f19868k, this.f19872q, this.f19873r);
    }

    public f3 b(j3 j3Var) {
        return new f3(this.f19860a, this.f19861b, j3Var, this.f19863d, this.f19864e, this.f19865f, this.g, this.i, this.f19869m, this.n, this.f19870o, this.f19871p, this.l, this.f19866h, this.f19867j, this.f19868k, this.f19872q, this.f19873r);
    }

    public a c() {
        return this.f19867j;
    }

    public f3 d(j3 j3Var) {
        return new f3(this.f19860a, this.f19861b, this.f19862c, this.f19863d, this.f19864e, this.f19865f, this.g, this.i, this.f19869m, j3Var, this.f19870o, this.f19871p, this.l, this.f19866h, this.f19867j, this.f19868k, this.f19872q, this.f19873r);
    }

    public f3 e(j3 j3Var) {
        return new f3(this.f19860a, this.f19861b, this.f19862c, this.f19863d, this.f19864e, this.f19865f, this.g, this.i, this.f19869m, this.n, j3Var, this.f19871p, this.l, this.f19866h, this.f19867j, this.f19868k, this.f19872q, this.f19873r);
    }

    public b f() {
        return this.i;
    }

    public f3 g(j3 j3Var) {
        return new f3(this.f19860a, this.f19861b, this.f19862c, this.f19863d, this.f19864e, this.f19865f, this.g, this.i, j3Var, this.n, this.f19870o, this.f19871p, this.l, this.f19866h, this.f19867j, this.f19868k, this.f19872q, this.f19873r);
    }

    public f3 h(j3 j3Var) {
        return new f3(this.f19860a, this.f19861b, this.f19862c, this.f19863d, this.f19864e, this.f19865f, this.g, this.i, this.f19869m, this.n, this.f19870o, this.f19871p, j3Var, this.f19866h, this.f19867j, this.f19868k, this.f19872q, this.f19873r);
    }

    public c i() {
        return this.f19864e;
    }

    public d j() {
        return this.f19863d;
    }

    public j3 k() {
        return this.f19872q;
    }

    public j3 l() {
        return this.n;
    }

    public j3 m() {
        return this.f19870o;
    }

    public j3 n() {
        return this.f19869m;
    }

    public e o() {
        return this.f19861b;
    }

    public f p() {
        return this.f19873r;
    }

    public j3 q() {
        return this.l;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{\n");
        if (this.f19860a != null) {
            sb.append("  font-family: ");
            sb.append(this.f19860a.e());
            sb.append("\n");
        }
        if (this.f19861b != null) {
            sb.append("  text-alignment: ");
            sb.append(this.f19861b);
            sb.append("\n");
        }
        if (this.f19862c != null) {
            sb.append("  font-size: ");
            sb.append(this.f19862c);
            sb.append("\n");
        }
        if (this.f19863d != null) {
            sb.append("  font-weight: ");
            sb.append(this.f19863d);
            sb.append("\n");
        }
        if (this.f19864e != null) {
            sb.append("  font-style: " + this.f19864e + "\n");
        }
        if (this.f19865f != null) {
            sb.append("  color: " + this.f19865f + "\n");
        }
        if (this.g != null) {
            sb.append("  background-color: " + this.g + "\n");
        }
        if (this.i != null) {
            sb.append("  display: " + this.i + "\n");
        }
        if (this.f19869m != null) {
            sb.append("  margin-top: " + this.f19869m + "\n");
        }
        if (this.n != null) {
            sb.append("  margin-bottom: " + this.n + "\n");
        }
        if (this.f19870o != null) {
            sb.append("  margin-left: " + this.f19870o + "\n");
        }
        if (this.f19871p != null) {
            sb.append("  margin-right: " + this.f19871p + "\n");
        }
        if (this.l != null) {
            sb.append("  text-indent: " + this.l + "\n");
        }
        if (this.f19867j != null) {
            sb.append("  border-style: " + this.f19867j + "\n");
        }
        if (this.f19866h != null) {
            sb.append("  border-color: " + this.f19866h + "\n");
        }
        if (this.f19868k != null) {
            sb.append("  border-style: " + this.f19868k + "\n");
        }
        sb.append("}\n");
        return sb.toString();
    }

    public f3(u0 u0Var, e eVar, j3 j3Var, d dVar, c cVar, Integer num, Integer num2, b bVar, j3 j3Var2, j3 j3Var3, j3 j3Var4, j3 j3Var5, j3 j3Var6, Integer num3, a aVar, j3 j3Var7, j3 j3Var8, f fVar) {
        this.f19860a = u0Var;
        this.f19861b = eVar;
        this.f19862c = j3Var;
        this.f19863d = dVar;
        this.f19864e = cVar;
        this.f19865f = num;
        this.g = num2;
        this.i = bVar;
        this.n = j3Var3;
        this.l = j3Var6;
        this.f19869m = j3Var2;
        this.f19870o = j3Var4;
        this.f19871p = j3Var5;
        this.f19866h = num3;
        this.f19868k = j3Var7;
        this.f19867j = aVar;
        this.f19872q = j3Var8;
        this.f19873r = fVar;
    }

    public f3 a(b bVar) {
        return new f3(this.f19860a, this.f19861b, this.f19862c, this.f19863d, this.f19864e, this.f19865f, this.g, bVar, this.f19869m, this.n, this.f19870o, this.f19871p, this.l, this.f19866h, this.f19867j, this.f19868k, this.f19872q, this.f19873r);
    }

    public f3 b(Integer num) {
        return new f3(this.f19860a, this.f19861b, this.f19862c, this.f19863d, this.f19864e, this.f19865f, this.g, this.i, this.f19869m, this.n, this.f19870o, this.f19871p, this.l, num, this.f19867j, this.f19868k, this.f19872q, this.f19873r);
    }

    public f3 c(j3 j3Var) {
        return new f3(this.f19860a, this.f19861b, this.f19862c, this.f19863d, this.f19864e, this.f19865f, this.g, this.i, this.f19869m, this.n, this.f19870o, this.f19871p, this.l, this.f19866h, this.f19867j, this.f19868k, j3Var, this.f19873r);
    }

    public j3 d() {
        return this.f19868k;
    }

    public Integer e() {
        return this.f19865f;
    }

    public f3 f(j3 j3Var) {
        return new f3(this.f19860a, this.f19861b, this.f19862c, this.f19863d, this.f19864e, this.f19865f, this.g, this.i, this.f19869m, this.n, this.f19870o, j3Var, this.l, this.f19866h, this.f19867j, this.f19868k, this.f19872q, this.f19873r);
    }

    public u0 g() {
        return this.f19860a;
    }

    public j3 h() {
        return this.f19862c;
    }

    public f3 a(c cVar) {
        return new f3(this.f19860a, this.f19861b, this.f19862c, this.f19863d, cVar, this.f19865f, this.g, this.i, this.f19869m, this.n, this.f19870o, this.f19871p, this.l, this.f19866h, this.f19867j, this.f19868k, this.f19872q, this.f19873r);
    }

    public Integer b() {
        return this.f19866h;
    }

    public f3 c(Integer num) {
        return new f3(this.f19860a, this.f19861b, this.f19862c, this.f19863d, this.f19864e, num, this.g, this.i, this.f19869m, this.n, this.f19870o, this.f19871p, this.l, this.f19866h, this.f19867j, this.f19868k, this.f19872q, this.f19873r);
    }

    public f3 a(d dVar) {
        return new f3(this.f19860a, this.f19861b, this.f19862c, dVar, this.f19864e, this.f19865f, this.g, this.i, this.f19869m, this.n, this.f19870o, this.f19871p, this.l, this.f19866h, this.f19867j, this.f19868k, this.f19872q, this.f19873r);
    }

    public f3 a(e eVar) {
        return new f3(this.f19860a, eVar, this.f19862c, this.f19863d, this.f19864e, this.f19865f, this.g, this.i, this.f19869m, this.n, this.f19870o, this.f19871p, this.l, this.f19866h, this.f19867j, this.f19868k, this.f19872q, this.f19873r);
    }

    public f3 a(f fVar) {
        return new f3(this.f19860a, this.f19861b, this.f19862c, this.f19863d, this.f19864e, this.f19865f, this.g, this.i, this.f19869m, this.n, this.f19870o, this.f19871p, this.l, this.f19866h, this.f19867j, this.f19868k, this.f19872q, fVar);
    }

    public f3 a(j3 j3Var) {
        return new f3(this.f19860a, this.f19861b, this.f19862c, this.f19863d, this.f19864e, this.f19865f, this.g, this.i, this.f19869m, this.n, this.f19870o, this.f19871p, this.l, this.f19866h, this.f19867j, j3Var, this.f19872q, this.f19873r);
    }

    public f3 a(u0 u0Var) {
        return new f3(u0Var, this.f19861b, this.f19862c, this.f19863d, this.f19864e, this.f19865f, this.g, this.i, this.f19869m, this.n, this.f19870o, this.f19871p, this.l, this.f19866h, this.f19867j, this.f19868k, this.f19872q, this.f19873r);
    }

    public f3 a(Integer num) {
        return new f3(this.f19860a, this.f19861b, this.f19862c, this.f19863d, this.f19864e, this.f19865f, num, this.i, this.f19869m, this.n, this.f19870o, this.f19871p, this.l, this.f19866h, this.f19867j, this.f19868k, this.f19872q, this.f19873r);
    }

    public Integer a() {
        return this.g;
    }
}
