package com.webengage.sdk.android;

/* loaded from: classes4.dex */
public final class y2 {

    /* renamed from: a, reason: collision with root package name */
    private String f20431a;

    public y2(String str) {
        this.f20431a = str;
    }

    public boolean equals(Object obj) {
        if (obj instanceof y2) {
            return ((y2) obj).f20431a.equalsIgnoreCase(this.f20431a);
        }
        return false;
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public String toString() {
        return this.f20431a;
    }
}
