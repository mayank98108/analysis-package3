package com.webengage.sdk.android;

import android.content.Context;
import com.webengage.sdk.android.m3;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class k0 implements m3 {

    /* renamed from: b, reason: collision with root package name */
    private static volatile k0 f19988b;

    /* renamed from: c, reason: collision with root package name */
    public static final m3.a f19989c = new a();

    /* renamed from: a, reason: collision with root package name */
    private Context f19990a;

    public class a implements m3.a {
        @Override // com.webengage.sdk.android.m3.a
        public m3 a(Context context) {
            if (k0.f19988b == null) {
                k0 unused = k0.f19988b = new k0(context, null);
            }
            return k0.f19988b;
        }
    }

    private k0(Context context) {
        this.f19990a = null;
        this.f19990a = context.getApplicationContext();
    }

    public Map<String, Object> b(y3 y3Var, Object obj) {
        HashMap hashMap = new HashMap();
        hashMap.put("action_data", obj);
        return hashMap;
    }

    public /* synthetic */ k0(Context context, a aVar) {
        this(context);
    }

    @Override // com.webengage.sdk.android.m3
    public void a(y3 y3Var, Object obj) {
        if (obj == null) {
            return;
        }
        new j0(this.f19990a).d(b(y3Var, obj));
    }
}
