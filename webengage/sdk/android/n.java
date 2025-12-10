package com.webengage.sdk.android;

import android.content.Context;
import com.webengage.sdk.android.actions.database.DataHolder;
import java.util.Map;

/* loaded from: classes4.dex */
class n extends a {

    /* renamed from: c, reason: collision with root package name */
    private Context f20036c;

    public n(Context context) {
        super(context);
        this.f20036c = null;
        this.f20036c = context.getApplicationContext();
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Object obj) {
        String d6 = d();
        com.webengage.sdk.android.actions.database.e b6 = com.webengage.sdk.android.actions.database.e.b(this.f20036c);
        if (d6.isEmpty()) {
            d6 = h();
        }
        Map<String, Object> a6 = b6.a(d6);
        if (a6 == null || a6.size() <= 0) {
            return null;
        }
        DataHolder.get().c(a6);
        return null;
    }

    @Override // com.webengage.sdk.android.a
    public Object e(Map<String, Object> map) {
        return null;
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
    }
}
