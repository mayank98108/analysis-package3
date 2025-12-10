package com.webengage.sdk.android;

import com.webengage.sdk.android.i1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class w {
    public static int i = 1;

    /* renamed from: a, reason: collision with root package name */
    private final List<String> f20375a;

    /* renamed from: b, reason: collision with root package name */
    private String f20376b;

    /* renamed from: c, reason: collision with root package name */
    private String f20377c;

    /* renamed from: d, reason: collision with root package name */
    private String f20378d;

    /* renamed from: e, reason: collision with root package name */
    private final List<h2> f20379e;

    /* renamed from: f, reason: collision with root package name */
    private c3 f20380f;
    private Character g;

    /* renamed from: h, reason: collision with root package name */
    private c3 f20381h;

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20382a;

        static {
            int[] iArr = new int[c3.values().length];
            f20382a = iArr;
            try {
                iArr[c3.INSIDE_SELECTOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20382a[c3.INSIDE_COMMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20382a[c3.INSIDE_PROPERTY_NAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20382a[c3.INSIDE_VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20382a[c3.INSIDE_VALUE_ROUND_BRACKET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private w() {
        i = 1;
        this.f20376b = "";
        this.f20377c = "";
        this.f20378d = "";
        this.f20379e = new ArrayList();
        this.f20380f = c3.INSIDE_SELECTOR;
        this.g = null;
        this.f20381h = null;
        this.f20375a = new ArrayList();
    }

    public static List<s2> a(String str) {
        Character valueOf;
        Character ch;
        w wVar = new w();
        ArrayList arrayList = new ArrayList();
        if (str != null && str.trim().length() != 0) {
            for (int i3 = 0; i3 < str.length(); i3++) {
                char charAt = str.charAt(i3);
                if (i3 < str.length() - 1) {
                    char charAt2 = str.charAt(i3 + 1);
                    valueOf = Character.valueOf(charAt);
                    ch = Character.valueOf(charAt2);
                } else {
                    valueOf = Character.valueOf(charAt);
                    ch = null;
                }
                wVar.a(arrayList, valueOf, ch);
            }
        }
        return arrayList;
    }

    private void b(Character ch) {
        if (z.f20448e.equals(ch)) {
            this.f20380f = c3.INSIDE_PROPERTY_NAME;
            return;
        }
        if (z.f20447d.equals(ch)) {
            if (this.f20376b.trim().length() == 0) {
                throw new i1(i1.a.FOUND_COLON_WHEN_READING_SELECTOR_NAME, "Found an ',' in a selector name without any actual name before it.");
            }
            this.f20375a.add(this.f20376b.trim());
            this.f20376b = "";
            return;
        }
        this.f20376b += ch;
    }

    private void c(Character ch) {
        if (z.f20450h.equals(ch) || z.f20449f.equals(ch)) {
            this.f20379e.add(new h2(this.f20377c.trim(), this.f20378d.trim()));
            this.f20377c = "";
            this.f20378d = "";
            this.f20380f = c3.INSIDE_PROPERTY_NAME;
            return;
        }
        Character ch2 = z.i;
        if (ch2.equals(ch)) {
            this.f20378d += ch2;
            this.f20380f = c3.INSIDE_VALUE_ROUND_BRACKET;
            return;
        }
        if (z.g.equals(ch)) {
            this.f20378d += ch;
            return;
        }
        this.f20378d += ch;
    }

    private void d(Character ch) {
        Character ch2 = z.f20451j;
        if (!ch2.equals(ch)) {
            this.f20378d += ch;
            return;
        }
        this.f20378d += ch2;
        this.f20380f = c3.INSIDE_VALUE;
    }

    private void a(Character ch) {
        if (z.f20444a.equals(this.g) && z.f20445b.equals(ch)) {
            this.f20380f = this.f20381h;
        }
    }

    private void a(List<s2> list, Character ch) {
        if (z.g.equals(ch)) {
            this.f20380f = c3.INSIDE_VALUE;
            return;
        }
        if (z.f20450h.equals(ch)) {
            throw new i1(i1.a.FOUND_SEMICOLON_WHEN_READING_PROPERTY_NAME, "Unexpected character '" + ch + "' for property '" + this.f20377c.trim() + "' in the selector '" + this.f20376b.trim() + "' should end with an ';', not with '}'.");
        }
        if (!z.f20449f.equals(ch)) {
            this.f20377c += ch;
            return;
        }
        s2 s2Var = new s2();
        Iterator<String> it = this.f20375a.iterator();
        while (it.hasNext()) {
            s2Var.a(new y2(it.next().trim()));
        }
        this.f20375a.clear();
        y2 y2Var = new y2(this.f20376b.trim());
        this.f20376b = "";
        s2Var.a(y2Var);
        Iterator<h2> it2 = this.f20379e.iterator();
        while (it2.hasNext()) {
            s2Var.a(it2.next());
        }
        this.f20379e.clear();
        if (!s2Var.a().isEmpty()) {
            list.add(s2Var);
        }
        this.f20380f = c3.INSIDE_SELECTOR;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x004a, code lost:
    
        if (r5 == com.webengage.sdk.android.z.f20449f) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(java.util.List<com.webengage.sdk.android.s2> r4, java.lang.Character r5, java.lang.Character r6) {
        /*
            r3 = this;
            char r0 = r5.charValue()
            r1 = 10
            r2 = 1
            if (r0 != r1) goto Le
            int r0 = com.webengage.sdk.android.w.i
            int r0 = r0 + r2
            com.webengage.sdk.android.w.i = r0
        Le:
            java.lang.Character r0 = com.webengage.sdk.android.z.f20445b
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L28
            java.lang.Character r0 = com.webengage.sdk.android.z.f20444a
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto L28
            com.webengage.sdk.android.c3 r6 = r3.f20380f
            com.webengage.sdk.android.c3 r0 = com.webengage.sdk.android.c3.INSIDE_COMMENT
            if (r6 == r0) goto L26
            r3.f20381h = r6
        L26:
            r3.f20380f = r0
        L28:
            int[] r6 = com.webengage.sdk.android.w.a.f20382a
            com.webengage.sdk.android.c3 r0 = r3.f20380f
            int r0 = r0.ordinal()
            r6 = r6[r0]
            if (r6 == r2) goto L54
            r0 = 2
            if (r6 == r0) goto L50
            r0 = 3
            if (r6 == r0) goto L4c
            r0 = 4
            if (r6 == r0) goto L45
            r4 = 5
            if (r6 == r4) goto L41
            goto L57
        L41:
            r3.d(r5)
            goto L57
        L45:
            r3.c(r5)
            java.lang.Character r6 = com.webengage.sdk.android.z.f20449f
            if (r5 != r6) goto L57
        L4c:
            r3.a(r4, r5)
            goto L57
        L50:
            r3.a(r5)
            goto L57
        L54:
            r3.b(r5)
        L57:
            r3.g = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.w.a(java.util.List, java.lang.Character, java.lang.Character):void");
    }
}
