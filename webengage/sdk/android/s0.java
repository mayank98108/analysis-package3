package com.webengage.sdk.android;

import com.webengage.sdk.android.actions.database.DataHolder;
import java.util.List;

/* loaded from: classes4.dex */
public class s0 {

    /* renamed from: a, reason: collision with root package name */
    private String f20105a;

    /* renamed from: b, reason: collision with root package name */
    private List<String> f20106b;

    public s0(String str) {
        this.f20106b = null;
        this.f20105a = str;
        this.f20106b = l0.a().a(this.f20105a, DataHolder.get().Q());
    }

    public Object a() {
        boolean Q5 = DataHolder.get().Q();
        if (this.f20106b == null) {
            this.f20106b = l0.a().a(this.f20105a, Q5);
        }
        try {
            return l0.a().a(this.f20106b, Q5);
        } catch (Exception unused) {
            return null;
        }
    }

    public String toString() {
        return this.f20105a;
    }

    public s0(List<String> list) {
        this.f20105a = null;
        this.f20106b = list;
    }
}
