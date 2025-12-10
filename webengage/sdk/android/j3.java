package com.webengage.sdk.android;

/* loaded from: classes4.dex */
public class j3 {

    /* renamed from: a, reason: collision with root package name */
    private Integer f19978a;

    /* renamed from: b, reason: collision with root package name */
    private Float f19979b;

    /* renamed from: c, reason: collision with root package name */
    private final a f19980c;

    public enum a {
        PX,
        EM,
        PERCENTAGE,
        PT
    }

    public j3(float f6, a aVar) {
        this.f19979b = Float.valueOf(f6);
        this.f19980c = aVar;
    }

    public float a() {
        return this.f19979b.floatValue();
    }

    public int b() {
        return this.f19978a.intValue();
    }

    public a c() {
        return this.f19980c;
    }

    public String toString() {
        StringBuilder sb;
        Object obj;
        if (this.f19978a != null) {
            sb = new StringBuilder("");
            obj = this.f19978a;
        } else {
            sb = new StringBuilder("");
            obj = this.f19979b;
        }
        sb.append(obj);
        sb.append(this.f19980c);
        return sb.toString();
    }

    public j3(int i) {
        this.f19980c = a.PX;
        this.f19978a = Integer.valueOf(i);
    }

    public static j3 a(String str) {
        String concat;
        if (str.equals("0")) {
            return new j3(0.0f, a.EM);
        }
        String replaceAll = str.replaceAll("\\s+", "");
        String substring = replaceAll.substring(0, replaceAll.length() - 2);
        try {
            if (replaceAll.endsWith("px")) {
                return new j3(Integer.parseInt(substring));
            }
            if (replaceAll.endsWith("pt")) {
                return new j3(Integer.parseInt(substring), a.PT);
            }
            if (!replaceAll.endsWith("%")) {
                if (replaceAll.endsWith("em")) {
                    return new j3(Float.parseFloat(substring), a.EM);
                }
                return null;
            }
            try {
                return new j3(Integer.parseInt(replaceAll.substring(0, replaceAll.length() - 1)) / 100.0f, a.PERCENTAGE);
            } catch (NumberFormatException unused) {
                concat = "Can't parse font-size: ".concat(replaceAll);
                Logger.e("WebEngage", concat);
                return null;
            }
        } catch (NumberFormatException unused2) {
            concat = "Can't parse value: ".concat(replaceAll);
        }
    }

    public j3(int i, a aVar) {
        this.f19980c = aVar;
        this.f19978a = Integer.valueOf(i);
    }

    public void a(Integer num) {
        this.f19978a = num;
    }
}
