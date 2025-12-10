package com.webengage.sdk.android;

import com.webengage.sdk.android.m3;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'b' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes4.dex */
public final class y3 {

    /* renamed from: b, reason: collision with root package name */
    public static final y3 f20432b;

    /* renamed from: c, reason: collision with root package name */
    public static final y3 f20433c;

    /* renamed from: d, reason: collision with root package name */
    public static final y3 f20434d;

    /* renamed from: e, reason: collision with root package name */
    public static final y3 f20435e;

    /* renamed from: f, reason: collision with root package name */
    public static final y3 f20436f;
    public static final y3 g;

    /* renamed from: h, reason: collision with root package name */
    public static final y3 f20437h;
    public static final y3 i;

    /* renamed from: j, reason: collision with root package name */
    public static final y3 f20438j;

    /* renamed from: k, reason: collision with root package name */
    public static final y3 f20439k;
    public static final y3 l;

    /* renamed from: m, reason: collision with root package name */
    public static final y3 f20440m;
    public static final y3 n;

    /* renamed from: o, reason: collision with root package name */
    public static final y3 f20441o;

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ y3[] f20442p;

    /* renamed from: a, reason: collision with root package name */
    m3.a[] f20443a;

    static {
        m3.a aVar = e0.f19834c;
        m3.a aVar2 = b1.f19799d;
        y3 y3Var = new y3("BOOT_UP", 0, new m3.a[]{o.f20048c, aVar, aVar2});
        f20432b = y3Var;
        m3.a aVar3 = com.webengage.sdk.android.actions.render.o.f19759c;
        m3.a aVar4 = com.webengage.sdk.android.actions.database.a.f19640c;
        m3.a aVar5 = com.webengage.sdk.android.actions.rules.d.f19791c;
        m3.a aVar6 = p2.f20068d;
        y3 y3Var2 = new y3("EVENT", 1, new m3.a[]{aVar3, aVar4, aVar5, aVar2, aVar6});
        f20433c = y3Var2;
        y3 y3Var3 = new y3("GCM_MESSAGE", 2, new m3.a[]{aVar4, aVar3});
        f20434d = y3Var3;
        y3 y3Var4 = new y3("CONFIG_REFRESH", 3, new m3.a[]{aVar});
        f20435e = y3Var4;
        y3 y3Var5 = new y3("SYNC_TO_SERVER", 4, new m3.a[]{r3.f20100c});
        f20436f = y3Var5;
        y3 y3Var6 = new y3("DEEPLINK", 5, new m3.a[]{k0.f19989c});
        g = y3Var6;
        y3 y3Var7 = new y3("EXCEPTION", 6, new m3.a[]{r0.f20094c});
        f20437h = y3Var7;
        y3 y3Var8 = new y3("INTERNAL_EVENT", 7, new m3.a[]{aVar3, aVar4, aVar5});
        i = y3Var8;
        y3 y3Var9 = new y3("DATA", 8, new m3.a[]{aVar4});
        f20438j = y3Var9;
        y3 y3Var10 = new y3("RENDER", 9, new m3.a[]{aVar3});
        f20439k = y3Var10;
        y3 y3Var11 = new y3("RULE_EXECUTION", 10, new m3.a[]{aVar5});
        l = y3Var11;
        y3 y3Var12 = new y3("FETCH_PROFILE", 11, new m3.a[]{com.webengage.sdk.android.actions.database.g.f19656c});
        f20440m = y3Var12;
        y3 y3Var13 = new y3("REPORT", 12, new m3.a[]{aVar6});
        n = y3Var13;
        y3 y3Var14 = new y3("AMPLIFY", 13, new m3.a[]{e.f19831c});
        f20441o = y3Var14;
        f20442p = new y3[]{y3Var, y3Var2, y3Var3, y3Var4, y3Var5, y3Var6, y3Var7, y3Var8, y3Var9, y3Var10, y3Var11, y3Var12, y3Var13, y3Var14};
    }

    private y3(String str, int i3, m3.a[] aVarArr) {
        this.f20443a = aVarArr;
    }

    public static y3 valueOf(String str) {
        return (y3) Enum.valueOf(y3.class, str);
    }

    public static y3[] values() {
        return (y3[]) f20442p.clone();
    }

    public m3.a[] a() {
        return this.f20443a;
    }
}
