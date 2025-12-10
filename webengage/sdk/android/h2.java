package com.webengage.sdk.android;

/* loaded from: classes4.dex */
public final class h2 {

    /* renamed from: a, reason: collision with root package name */
    private final String f19945a;

    /* renamed from: b, reason: collision with root package name */
    private final String f19946b;

    public h2(String str, String str2) {
        this.f19945a = str;
        this.f19946b = str2;
    }

    public String a() {
        return this.f19945a.trim();
    }

    public String b() {
        return this.f19946b.trim();
    }

    public boolean equals(Object obj) {
        if (obj instanceof h2) {
            h2 h2Var = (h2) obj;
            if (h2Var.f19945a.trim().equalsIgnoreCase(this.f19945a.trim()) && h2Var.f19946b.trim().equalsIgnoreCase(this.f19946b.trim())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public String toString() {
        return this.f19945a + ": " + this.f19946b;
    }
}
