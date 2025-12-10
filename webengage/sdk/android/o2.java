package com.webengage.sdk.android;

import android.content.Context;
import java.util.Map;

/* loaded from: classes4.dex */
class o2 extends a {

    /* renamed from: c, reason: collision with root package name */
    Context f20051c;

    public o2(Context context) {
        super(context);
        this.f20051c = null;
        this.f20051c = context.getApplicationContext();
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Object obj) {
        p0 p0Var;
        Map map = (Map) obj;
        if (map == null) {
            return null;
        }
        Object obj2 = map.get("action_data");
        if (obj2 instanceof p0) {
            p0Var = (p0) obj2;
            p0Var.f(WebEngage.get().getWebEngageConfig().getWebEngageKey());
            p0Var.d(g());
        } else {
            p0Var = null;
        }
        ((d3) map.get("strategy")).a(p0Var);
        return null;
    }

    @Override // com.webengage.sdk.android.a
    public Object e(Map<String, Object> map) {
        return map;
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
    }
}
