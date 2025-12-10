package com.webengage.sdk.android;

import android.content.Context;
import com.webengage.sdk.android.m3;
import java.util.Map;

/* loaded from: classes4.dex */
public class e implements m3 {

    /* renamed from: b, reason: collision with root package name */
    private static e f19830b;

    /* renamed from: c, reason: collision with root package name */
    public static final m3.a f19831c = new a();

    /* renamed from: a, reason: collision with root package name */
    private Context f19832a;

    public class a implements m3.a {
        @Override // com.webengage.sdk.android.m3.a
        public m3 a(Context context) {
            if (e.f19830b == null) {
                e unused = e.f19830b = new e(context, null);
            }
            return e.f19830b;
        }
    }

    private e(Context context) {
        this.f19832a = null;
        this.f19832a = context.getApplicationContext();
    }

    public Map<String, Object> b(y3 y3Var, Object obj) {
        return null;
    }

    public /* synthetic */ e(Context context, a aVar) {
        this(context);
    }

    @Override // com.webengage.sdk.android.m3
    public void a(y3 y3Var, Object obj) {
        if (y3Var.equals(y3.f20441o) && a(obj)) {
            new i2(this.f19832a).d(b(y3Var, obj));
        }
    }

    public boolean a(Object obj) {
        return true;
    }
}
