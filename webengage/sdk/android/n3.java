package com.webengage.sdk.android;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class n3 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private String f20039a;

    /* renamed from: b, reason: collision with root package name */
    private Object f20040b;

    private n3() {
        this.f20039a = null;
        this.f20040b = null;
    }

    public String a() {
        return this.f20039a;
    }

    public Object b() {
        return this.f20040b;
    }

    public boolean equals(Object obj) {
        return false;
    }

    public int hashCode() {
        if (this.f20039a == null || this.f20040b == null) {
            return super.hashCode();
        }
        return (this.f20039a + this.f20040b).hashCode();
    }

    public n3(String str, Object obj) {
        this.f20039a = str;
        this.f20040b = obj;
    }
}
