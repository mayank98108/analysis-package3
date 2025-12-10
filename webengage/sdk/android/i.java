package com.webengage.sdk.android;

import android.content.Context;
import java.util.List;

/* loaded from: classes4.dex */
class i extends m implements b2 {
    public i(Context context) {
        super(context);
    }

    public void a(int i) {
        a("com.webengage.static.version_code", Integer.valueOf(i));
    }

    public void b(boolean z) {
        a("install_referrer_set", Boolean.valueOf(z));
    }

    public void l(String str) {
        a("com.webengage.static.cuid", (Object) str);
    }

    public void m(String str) {
        a("com.webengage.static.interfaceID", (Object) str);
    }

    public void n(String str) {
        a("com.webengage.static.luid", (Object) str);
    }

    public void o(String str) {
        a("com.webengage.session.suid", (Object) str);
    }

    public void p(String str) {
        a("com.webengage.static.we_instance_id", (Object) str);
    }

    @Override // com.webengage.sdk.android.b2
    public void a(List<Object> list, Object obj, String str, c2 c2Var) {
    }

    public void a(boolean z) {
        a("webengage_volatile_prefs.txt", "com.webengage.static.app_crashed", (Object) Boolean.valueOf(z), true);
    }
}
