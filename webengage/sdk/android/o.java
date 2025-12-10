package com.webengage.sdk.android;

import android.content.Context;
import com.webengage.sdk.android.m3;
import java.util.Map;

/* loaded from: classes4.dex */
public class o implements m3 {

    /* renamed from: b, reason: collision with root package name */
    private static volatile o f20047b;

    /* renamed from: c, reason: collision with root package name */
    public static final m3.a f20048c = new a();

    /* renamed from: a, reason: collision with root package name */
    private Context f20049a;

    public class a implements m3.a {
        @Override // com.webengage.sdk.android.m3.a
        public m3 a(Context context) {
            if (o.f20047b == null) {
                o unused = o.f20047b = new o(context, null);
            }
            return o.f20047b;
        }
    }

    private o(Context context) {
        this.f20049a = null;
        this.f20049a = context.getApplicationContext();
    }

    public /* synthetic */ o(Context context, a aVar) {
        this(context);
    }

    @Override // com.webengage.sdk.android.m3
    public void a(y3 y3Var, Object obj) {
        new n(this.f20049a).d((Map<String, Object>) null);
    }
}
