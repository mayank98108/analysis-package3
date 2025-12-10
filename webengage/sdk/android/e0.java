package com.webengage.sdk.android;

import android.content.Context;
import com.webengage.sdk.android.m3;
import com.webengage.sdk.android.utils.WebEngageConstant;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class e0 implements m3 {

    /* renamed from: b, reason: collision with root package name */
    private static e0 f19833b;

    /* renamed from: c, reason: collision with root package name */
    public static final m3.a f19834c = new a();

    /* renamed from: a, reason: collision with root package name */
    private Context f19835a;

    public class a implements m3.a {
        @Override // com.webengage.sdk.android.m3.a
        public m3 a(Context context) {
            if (e0.f19833b == null) {
                e0 unused = e0.f19833b = new e0(context, null);
            }
            return e0.f19833b;
        }
    }

    private e0(Context context) {
        this.f19835a = null;
        this.f19835a = context.getApplicationContext();
    }

    public Map<String, Object> b(y3 y3Var, Object obj) {
        HashMap hashMap = new HashMap();
        hashMap.put("config_url", WebEngageConstant.e.a(WebEngage.get().getWebEngageConfig().getWebEngageKey()));
        hashMap.put("topic", y3Var);
        return hashMap;
    }

    public /* synthetic */ e0(Context context, a aVar) {
        this(context);
    }

    @Override // com.webengage.sdk.android.m3
    public void a(y3 y3Var, Object obj) {
        new d0(this.f19835a).d(b(y3Var, obj));
    }
}
