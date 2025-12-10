package com.webengage.sdk.android;

import android.content.Context;
import com.webengage.sdk.android.m3;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class p2 implements m3 {

    /* renamed from: b, reason: collision with root package name */
    protected static e3 f20066b;

    /* renamed from: c, reason: collision with root package name */
    private static p2 f20067c;

    /* renamed from: d, reason: collision with root package name */
    public static final m3.a f20068d = new a();

    /* renamed from: a, reason: collision with root package name */
    private Context f20069a;

    public class a implements m3.a {
        @Override // com.webengage.sdk.android.m3.a
        public m3 a(Context context) {
            if (p2.f20067c == null) {
                p2 unused = p2.f20067c = new p2(context, null);
            }
            return p2.f20067c;
        }
    }

    private p2(Context context) {
        this.f20069a = null;
        this.f20069a = context.getApplicationContext();
        if (f20066b == null) {
            f20066b = new e3(new q2(), this.f20069a);
        }
    }

    public Map<String, Object> b(y3 y3Var, Object obj) {
        d3 c6;
        HashMap hashMap = new HashMap();
        if (obj != null) {
            hashMap.put("action_data", obj);
            c6 = f20066b.b((p0) obj);
        } else {
            hashMap.put("action_data", null);
            c6 = f20066b.c();
        }
        hashMap.put("strategy", c6);
        return hashMap;
    }

    public /* synthetic */ p2(Context context, a aVar) {
        this(context);
    }

    @Override // com.webengage.sdk.android.m3
    public void a(y3 y3Var, Object obj) {
        if (obj == null || a(obj)) {
            new o2(this.f20069a).d(b(y3Var, obj));
        }
    }

    public boolean a(Object obj) {
        if (obj instanceof p0) {
            return (WebEngage.get().getWebEngageConfig().getFilterCustomEvents() && "application".equals(((p0) obj).b())) ? false : true;
        }
        return false;
    }
}
