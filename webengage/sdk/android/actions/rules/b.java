package com.webengage.sdk.android.actions.rules;

import com.webengage.sdk.android.s0;

/* loaded from: classes4.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private String f19777a;

    /* renamed from: b, reason: collision with root package name */
    private String f19778b;

    /* renamed from: c, reason: collision with root package name */
    private String f19779c;

    /* renamed from: d, reason: collision with root package name */
    private String f19780d;

    /* renamed from: e, reason: collision with root package name */
    private s0 f19781e;

    /* renamed from: com.webengage.sdk.android.actions.rules.b$b, reason: collision with other inner class name */
    public static class C0177b {

        /* renamed from: a, reason: collision with root package name */
        private String f19782a;

        /* renamed from: b, reason: collision with root package name */
        private String f19783b;

        /* renamed from: c, reason: collision with root package name */
        private String f19784c;

        /* renamed from: d, reason: collision with root package name */
        private String f19785d;

        /* renamed from: e, reason: collision with root package name */
        private s0 f19786e;

        public C0177b a(s0 s0Var) {
            this.f19786e = s0Var;
            return this;
        }

        public C0177b b(String str) {
            this.f19785d = str;
            return this;
        }

        public C0177b c(String str) {
            this.f19783b = str;
            return this;
        }

        public C0177b d(String str) {
            this.f19782a = str;
            return this;
        }

        public C0177b a(String str) {
            this.f19784c = str;
            return this;
        }

        public b a() {
            return new b(this);
        }
    }

    private b(C0177b c0177b) {
        this.f19777a = c0177b.f19782a;
        this.f19778b = c0177b.f19783b;
        this.f19779c = c0177b.f19784c;
        this.f19780d = c0177b.f19785d;
        this.f19781e = c0177b.f19786e;
    }

    public String a() {
        return this.f19779c;
    }

    public String b() {
        return this.f19780d;
    }

    public s0 c() {
        return this.f19781e;
    }

    public String d() {
        return this.f19778b;
    }

    public String e() {
        return this.f19777a;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        return ((b) obj).e().equals(e());
    }

    public int hashCode() {
        return e().hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String property = System.getProperty("line.separator");
        sb.append(getClass().getName() + " Object { " + property);
        StringBuilder sb2 = new StringBuilder(" Id : ");
        sb2.append(e());
        sb2.append(property);
        sb.append(sb2.toString());
        sb.append(" Function : " + d().toString() + property);
        sb.append(" Attribute : " + a() + property);
        sb.append(" Attribute Category : " + b() + property);
        StringBuilder sb3 = new StringBuilder(" Rule : ");
        sb3.append(c().toString());
        sb.append(sb3.toString());
        sb.append("}");
        return sb.toString();
    }
}
