package com.webengage.sdk.android;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import okhttp3.internal.http.HttpStatusCodesKt;

/* loaded from: classes4.dex */
public class l0 {

    /* renamed from: e, reason: collision with root package name */
    private static volatile l0 f20003e;

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, d2> f20004a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map<String, y0> f20005b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final Map<String, i4> f20006c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private f0 f20007d = new g0();

    public class a extends d2 {
        public a(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            return Boolean.valueOf(!((Boolean) l0.a().b("==").a(obj, obj2)).booleanValue());
        }
    }

    public class b extends d2 {
        public b(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            if (obj == null && obj2 == null) {
                return null;
            }
            if (obj == null) {
                if (obj2 instanceof String) {
                    return obj2.toString();
                }
                return null;
            }
            if (obj2 == null) {
                if (obj instanceof String) {
                    return obj.toString();
                }
                return null;
            }
            if ((obj instanceof Number) && (obj2 instanceof Number)) {
                return Double.valueOf(((Number) obj2).doubleValue() + ((Number) obj).doubleValue());
            }
            return obj.toString() + obj2.toString();
        }
    }

    public class c extends d2 {
        public c(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return null;
            }
            return Double.valueOf(((Number) obj).doubleValue() - ((Number) obj2).doubleValue());
        }
    }

    public class d extends d2 {
        public d(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return null;
            }
            return Double.valueOf(((Number) obj2).doubleValue() * ((Number) obj).doubleValue());
        }
    }

    public class e extends d2 {
        public e(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return null;
            }
            return Double.valueOf(((Number) obj).doubleValue() / ((Number) obj2).doubleValue());
        }
    }

    public class f extends d2 {
        public f(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return null;
            }
            return Double.valueOf(Math.pow(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()));
        }
    }

    public class g extends y0 {
        public g(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.y0
        public Object a(List<Object> list) {
            return (list.size() == 0 || list.get(0) == null) ? Boolean.FALSE : Boolean.valueOf(!((Boolean) list.get(0)).booleanValue());
        }
    }

    public class h extends d2 {
        public h(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            ArrayList arrayList = new ArrayList();
            if (obj instanceof Collection) {
                arrayList.addAll((Collection) obj);
            } else {
                arrayList.add(obj);
            }
            if (obj2 instanceof Collection) {
                arrayList.addAll((Collection) obj2);
                return arrayList;
            }
            arrayList.add(obj2);
            return arrayList;
        }
    }

    public class i extends d2 {
        public i(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return Boolean.FALSE;
            }
            return Boolean.valueOf(Double.compare(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()) >= 0);
        }
    }

    public class j extends d2 {
        public j(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return Boolean.FALSE;
            }
            return Boolean.valueOf(Double.compare(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()) <= 0);
        }
    }

    public class k extends d2 {
        public k(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return Boolean.FALSE;
            }
            return Boolean.valueOf(Double.compare(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()) > 0);
        }
    }

    public class l extends d2 {
        public l(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return Boolean.FALSE;
            }
            return Boolean.valueOf(Double.compare(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()) < 0);
        }
    }

    public class m extends d2 {
        public m(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return Boolean.FALSE;
            }
            if (obj.getClass().getSimpleName().equalsIgnoreCase(obj2.getClass().getSimpleName())) {
                return Boolean.valueOf(((Boolean) obj).booleanValue() && ((Boolean) obj2).booleanValue());
            }
            return Boolean.FALSE;
        }
    }

    public class n extends d2 {
        public n(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return Boolean.FALSE;
            }
            if (obj.getClass().getSimpleName().equalsIgnoreCase(obj2.getClass().getSimpleName())) {
                return Boolean.valueOf(((Boolean) obj).booleanValue() || ((Boolean) obj2).booleanValue());
            }
            return Boolean.FALSE;
        }
    }

    public class o extends d2 {
        public o(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            if (obj == null && obj2 == null) {
                return Boolean.TRUE;
            }
            if (obj == null || obj2 == null) {
                return Boolean.FALSE;
            }
            if ((obj instanceof Number) && (obj2 instanceof Number)) {
                return Boolean.valueOf(Double.compare(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()) == 0);
            }
            return !obj.getClass().getSimpleName().equals(obj2.getClass().getSimpleName()) ? Boolean.FALSE : Boolean.valueOf(obj.toString().equals(obj2.toString()));
        }
    }

    private l0() {
        b();
    }

    public static l0 a() {
        if (f20003e == null) {
            synchronized (l0.class) {
                try {
                    if (f20003e == null) {
                        f20003e = new l0();
                    }
                } finally {
                }
            }
        }
        return f20003e;
    }

    public d2 b(String str) {
        d2 d2Var;
        synchronized (this.f20004a) {
            d2Var = this.f20004a.get(str);
        }
        return d2Var;
    }

    public boolean c(String str) {
        boolean containsKey;
        synchronized (this.f20005b) {
            containsKey = this.f20005b.containsKey(str);
        }
        return containsKey;
    }

    public boolean d(String str) {
        boolean containsKey;
        synchronized (this.f20004a) {
            containsKey = this.f20004a.containsKey(str);
        }
        return containsKey;
    }

    public boolean e(String str) {
        return a().d(str) || a().c(str) || a().f(str) || str.equals("[") || str.equals("]") || str.equals("(") || str.equals(")");
    }

    public boolean f(String str) {
        boolean containsKey;
        synchronized (this.f20006c) {
            containsKey = this.f20006c.containsKey(str);
        }
        return containsKey;
    }

    public String g(String str) {
        String str2 = "";
        int i3 = 0;
        for (int i6 = 0; i6 < str.length(); i6++) {
            char charAt = str.charAt(i6);
            if (charAt == '\\') {
                i3++;
            } else {
                i3 >>= 1;
                while (i3 != 0) {
                    str2 = B0.b.c(str2, "\\");
                    i3--;
                }
                str2 = str2 + charAt;
            }
        }
        for (int i7 = i3 >> 1; i7 != 0; i7--) {
            str2 = B0.b.c(str2, "\\");
        }
        return str2;
    }

    private void b() {
        a(new g("!"));
        a(new h(",", Integer.MIN_VALUE));
        a(new i(">=", 100));
        a(new j("<=", 100));
        a(new k(">", 100));
        a(new l("<", 100));
        a(new m("&&", 10));
        a(new n("||", 9));
        a(new o("==", 100));
        a(new a("!=", 100));
        a(new b("+", 101));
        a(new c("-", 101));
        a(new d("*", 102));
        a(new e("/", 102));
        a(new f("^", HttpStatusCodesKt.HTTP_EARLY_HINTS));
    }

    public y0 a(String str) {
        y0 y0Var;
        synchronized (this.f20005b) {
            y0Var = this.f20005b.get(str);
        }
        return y0Var;
    }

    public Object a(List<String> list, boolean z) {
        Object a6;
        if (list == null) {
            return null;
        }
        Stack stack = new Stack();
        for (String str : list) {
            if (!str.equalsIgnoreCase(" ") && !str.isEmpty()) {
                if (f(str)) {
                    a6 = this.f20006c.get(str).a();
                } else if (d(str)) {
                    Object pop = stack.pop();
                    a6 = this.f20004a.get(str).a(stack.pop(), pop);
                } else if (c(str)) {
                    Object pop2 = stack.pop();
                    if (pop2 instanceof List) {
                        a6 = this.f20005b.get(str).a((List) pop2);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(pop2);
                        a6 = this.f20005b.get(str).a(arrayList);
                    }
                } else {
                    f0 f0Var = this.f20007d;
                    if (z) {
                        str = g(str);
                    }
                    a6 = f0Var.a(str);
                }
                stack.push(a6);
            }
        }
        return stack.pop();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x009a -> B:35:0x0079). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<java.lang.String> a(java.lang.String r7, boolean r8) {
        /*
            r6 = this;
            if (r7 == 0) goto Lf9
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto La
            goto Lf9
        La:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.webengage.sdk.android.j1 r1 = new com.webengage.sdk.android.j1
            r1.<init>(r7, r8)
            java.util.ArrayDeque r7 = new java.util.ArrayDeque
            r7.<init>()
            java.lang.String r8 = ""
        L1b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Le8
            java.lang.String r2 = r1.next()
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L2c
            goto L1b
        L2c:
            boolean r3 = r6.d(r2)
            if (r3 != 0) goto Lc6
            boolean r3 = r6.c(r2)
            if (r3 == 0) goto L3a
            goto Lc6
        L3a:
            java.lang.String r3 = "("
            boolean r4 = r2.equalsIgnoreCase(r3)
            if (r4 != 0) goto Le2
            java.lang.String r4 = "["
            boolean r5 = r2.equalsIgnoreCase(r4)
            if (r5 == 0) goto L4c
            goto Le2
        L4c:
            java.lang.String r5 = ")"
            boolean r5 = r2.equalsIgnoreCase(r5)
            if (r5 != 0) goto L6b
            java.lang.String r5 = "]"
            boolean r5 = r2.equalsIgnoreCase(r5)
            if (r5 == 0) goto L5d
            goto L6b
        L5d:
            java.lang.String r8 = r2.trim()
            boolean r2 = r8.isEmpty()
            if (r2 != 0) goto L1b
            r0.add(r8)
            goto L1b
        L6b:
            boolean r5 = r8.equalsIgnoreCase(r3)
            if (r5 != 0) goto L77
            boolean r8 = r8.equalsIgnoreCase(r4)
            if (r8 == 0) goto L7c
        L77:
            java.lang.String r8 = "null"
        L79:
            r0.add(r8)
        L7c:
            boolean r8 = r7.isEmpty()
            if (r8 != 0) goto La1
            java.lang.Object r8 = r7.peek()
            java.lang.String r8 = (java.lang.String) r8
            boolean r8 = r8.equalsIgnoreCase(r3)
            if (r8 != 0) goto La1
            java.lang.Object r8 = r7.peek()
            java.lang.String r8 = (java.lang.String) r8
            boolean r8 = r8.equalsIgnoreCase(r4)
            if (r8 != 0) goto La1
            java.lang.Object r8 = r7.pop()
            java.lang.String r8 = (java.lang.String) r8
            goto L79
        La1:
            boolean r8 = r7.isEmpty()
            if (r8 != 0) goto Laa
            r7.pop()
        Laa:
            boolean r8 = r7.isEmpty()
            if (r8 != 0) goto Le5
            java.lang.Object r8 = r7.peek()
            java.lang.String r8 = (java.lang.String) r8
            boolean r8 = r6.c(r8)
            if (r8 == 0) goto Le5
            java.lang.Object r8 = r7.pop()
            java.lang.String r8 = (java.lang.String) r8
            r0.add(r8)
            goto Le5
        Lc6:
            boolean r8 = r7.isEmpty()
            if (r8 != 0) goto Le2
            java.lang.Object r8 = r7.peek()
            java.lang.String r8 = (java.lang.String) r8
            boolean r8 = r6.a(r2, r8)
            if (r8 == 0) goto Le2
            java.lang.Object r8 = r7.pop()
            java.lang.String r8 = (java.lang.String) r8
            r0.add(r8)
            goto Lc6
        Le2:
            r7.push(r2)
        Le5:
            r8 = r2
            goto L1b
        Le8:
            boolean r8 = r7.isEmpty()
            if (r8 != 0) goto Lf8
            java.lang.Object r8 = r7.pop()
            java.lang.String r8 = (java.lang.String) r8
            r0.add(r8)
            goto Le8
        Lf8:
            return r0
        Lf9:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.l0.a(java.lang.String, boolean):java.util.List");
    }

    public void a(d2 d2Var) {
        synchronized (this.f20004a) {
            this.f20004a.put(d2Var.a(), d2Var);
        }
    }

    public void a(y0 y0Var) {
        synchronized (this.f20005b) {
            this.f20005b.put(y0Var.a(), y0Var);
        }
    }

    public boolean a(String str, String str2) {
        if (!d(str)) {
            return false;
        }
        if (!d(str2)) {
            return c(str2);
        }
        d2 d2Var = this.f20004a.get(str2);
        d2 d2Var2 = this.f20004a.get(str);
        return d2Var.b() == d2Var2.b() ? d2Var2.c() : d2Var2.b() < d2Var.b();
    }
}
