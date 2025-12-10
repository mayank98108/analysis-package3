package com.webengage.sdk.android;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
class z0 {

    /* renamed from: a, reason: collision with root package name */
    Map<String, String> f20452a;

    public z0() {
        this.f20452a = null;
        HashMap hashMap = new HashMap();
        this.f20452a = hashMap;
        hashMap.put("utm_campaign", g4.f19904D.toString());
        this.f20452a.put("utm_source", g4.f19905E.toString());
        this.f20452a.put("utm_medium", g4.f19906F.toString());
        this.f20452a.put("utm_term", g4.f19907G.toString());
        this.f20452a.put("utm_content", g4.f19908H.toString());
        this.f20452a.put("gclid", g4.f19909I.toString());
    }

    public Map<String, Object> a(String str) {
        HashMap hashMap = new HashMap();
        for (String str2 : str.split("&")) {
            String[] split = str2.split("=");
            if (this.f20452a.containsKey(split[0]) && split.length > 1) {
                hashMap.put(this.f20452a.get(split[0]), split[1]);
            }
        }
        return hashMap;
    }
}
