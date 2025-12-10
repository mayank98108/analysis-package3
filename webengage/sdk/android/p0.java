package com.webengage.sdk.android;

import com.webengage.sdk.android.utils.DataType;
import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class p0 implements Serializable, g1 {

    /* renamed from: b, reason: collision with root package name */
    String f20058b;

    /* renamed from: c, reason: collision with root package name */
    String f20059c;

    /* renamed from: a, reason: collision with root package name */
    Integer f20057a = -1;

    /* renamed from: d, reason: collision with root package name */
    String f20060d = "";

    /* renamed from: e, reason: collision with root package name */
    String f20061e = "";

    /* renamed from: f, reason: collision with root package name */
    String f20062f = "";
    String g = "";

    /* renamed from: h, reason: collision with root package name */
    String f20063h = "";
    Date i = null;

    /* renamed from: j, reason: collision with root package name */
    Map<String, Object> f20064j = null;

    /* renamed from: k, reason: collision with root package name */
    Map<String, Object> f20065k = null;
    Map<String, Object> l = null;

    public String a() {
        return this.f20062f;
    }

    public String b() {
        return this.g;
    }

    public Map<String, Object> c() {
        try {
            return (Map) DataType.cloneInternal(this.f20064j);
        } catch (Exception unused) {
            return null;
        }
    }

    public String d() {
        return this.f20063h;
    }

    public Date e() {
        try {
            return (Date) DataType.cloneInternal(this.i);
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean equals(Object obj) {
        return false;
    }

    public Map<String, Object> f() {
        try {
            return (Map) DataType.cloneInternal(this.l);
        } catch (Exception unused) {
            return null;
        }
    }

    public Integer g() {
        return this.f20057a;
    }

    public String h() {
        return this.f20058b;
    }

    public int hashCode() {
        return (this.f20063h + this.f20060d + this.f20061e + this.f20062f + this.i.toString()).hashCode();
    }

    public String i() {
        return this.f20060d;
    }

    public String j() {
        return this.f20059c;
    }

    public String k() {
        return this.f20061e;
    }

    public Map<String, Object> l() {
        try {
            return (Map) DataType.cloneInternal(this.f20065k);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.webengage.sdk.android.g1
    public Map<String, Object> toMap() {
        HashMap hashMap = new HashMap();
        hashMap.put("license_code", this.f20059c);
        hashMap.put("interface_id", this.f20058b);
        hashMap.put("suid", this.f20061e);
        hashMap.put("luid", this.f20060d);
        hashMap.put("cuid", this.f20062f.isEmpty() ? null : this.f20062f);
        hashMap.put("category", this.g);
        hashMap.put("event_name", this.f20063h);
        hashMap.put("event_time", e());
        hashMap.put("event_data", c());
        hashMap.put("system_data", l());
        return hashMap;
    }

    public String toString() {
        try {
            return DataType.convert(toMap(), DataType.STRING, true).toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public void a(Integer num) {
        this.f20057a = num;
    }

    public void b(String str) {
        this.g = str;
    }

    public void c(String str) {
        this.f20063h = str;
    }

    public void d(String str) {
        this.f20058b = str;
    }

    public void e(String str) {
        this.f20060d = str;
    }

    public void f(String str) {
        this.f20059c = str;
    }

    public void g(String str) {
        this.f20061e = str;
    }

    public void a(String str) {
        this.f20062f = str;
    }

    public void b(Map<String, Object> map) {
        this.l = map;
    }

    public void c(Map<String, Object> map) {
        this.f20065k = map;
    }

    public void a(Date date) {
        this.i = date;
    }

    public void a(Map<String, Object> map) {
        this.f20064j = map;
    }
}
