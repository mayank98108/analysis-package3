package com.webengage.sdk.android;

import com.webengage.sdk.android.utils.WebEngageConstant;

/* loaded from: classes4.dex */
public class t2 {

    /* renamed from: a, reason: collision with root package name */
    private s0 f20129a;

    /* renamed from: b, reason: collision with root package name */
    private s0 f20130b;

    /* renamed from: c, reason: collision with root package name */
    private s0 f20131c;

    /* renamed from: d, reason: collision with root package name */
    private s0 f20132d;

    public t2(String str) {
        this.f20129a = null;
        this.f20130b = null;
        this.f20131c = null;
        this.f20132d = null;
        this.f20132d = new s0(str);
    }

    public s0 a() {
        return this.f20132d;
    }

    public s0 b() {
        return this.f20131c;
    }

    public WebEngageConstant.d c() {
        return b().toString().equalsIgnoreCase("true") ? WebEngageConstant.d.PAGE_RULE : WebEngageConstant.d.EVENT_RULE;
    }

    public s0 d() {
        return this.f20130b;
    }

    public s0 e() {
        return this.f20129a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof t2) {
            t2 t2Var = (t2) obj;
            if (t2Var.f20129a.equals(this.f20129a) && t2Var.f20130b.equals(this.f20130b) && t2Var.f20131c.equals(this.f20131c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f20129a.toString() + this.f20130b.toString() + this.f20131c.toString()).hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String property = System.getProperty("line.separator");
        sb.append(getClass().getName() + " Object { " + property);
        StringBuilder sb2 = new StringBuilder(" Session Rule : ");
        sb2.append(e());
        sb2.append(property);
        sb.append(sb2.toString());
        sb.append(" Page Rule : " + d() + property);
        sb.append(" Event Rule : " + b() + property);
        sb.append("}");
        return sb.toString();
    }

    public t2(String str, String str2, String str3) {
        this.f20129a = null;
        this.f20130b = null;
        this.f20131c = null;
        this.f20132d = null;
        this.f20129a = new s0(str);
        this.f20130b = new s0(str2);
        this.f20131c = new s0(str3);
    }
}
