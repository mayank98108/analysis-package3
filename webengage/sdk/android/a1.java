package com.webengage.sdk.android;

import android.content.Context;
import com.google.android.gms.gcm.GoogleCloudMessaging;
import com.webengage.sdk.android.actions.exception.GCMRegistrationException;
import java.util.HashMap;
import java.util.Map;
import n1.C1789d;
import n1.C1790e;

/* loaded from: classes4.dex */
class a1 extends a {

    /* renamed from: c, reason: collision with root package name */
    private Context f19627c;

    public a1(Context context) {
        super(context);
        this.f19627c = null;
        this.f19627c = context.getApplicationContext();
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Object obj) {
        String str;
        if (obj == null) {
            return null;
        }
        if (!n2.g()) {
            Logger.e("WebEngage", "GoogleCloudMessaging class not found");
            return null;
        }
        int c6 = C1789d.f22072d.c(this.f19627c, C1790e.f22073a);
        if (c6 == 0 || c6 == 2) {
            if (c6 == 2) {
                Logger.w("WebEngage", "Please update your google play service");
                b(new GCMRegistrationException("Google play service update required"));
            }
            try {
                String register = GoogleCloudMessaging.getInstance(this.f19627c).register(new String[]{(String) obj});
                if (register == null || register.isEmpty() || i().equals(register)) {
                    return null;
                }
                h(register);
                return register;
            } catch (Exception e6) {
                return e6;
            }
        }
        StringBuilder sb = new StringBuilder("Google play services ");
        if (c6 == 1) {
            str = "is missing ";
        } else if (c6 == 3) {
            str = "is disabled ";
        } else {
            if (c6 != 9) {
                if (c6 == 18) {
                    str = "is currently updating ";
                }
                sb.append("on this device");
                Logger.e("WebEngage", sb.toString());
                b(new GCMRegistrationException(sb.toString()));
                return null;
            }
            str = "version is invalid ";
        }
        sb.append(str);
        sb.append("on this device");
        Logger.e("WebEngage", sb.toString());
        b(new GCMRegistrationException(sb.toString()));
        return null;
    }

    @Override // com.webengage.sdk.android.a
    public Object e(Map<String, Object> map) {
        String gcmProjectNumber = WebEngage.get().getWebEngageConfig().getGcmProjectNumber();
        if (gcmProjectNumber != null) {
            return gcmProjectNumber;
        }
        Logger.e("WebEngage", "AndroidManifest : GCM Project Number is not set,unable to register");
        return null;
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
        if (obj != null) {
            if (obj instanceof String) {
                String str = (String) obj;
                HashMap d6 = androidx.appcompat.view.a.d("gcm_regId", str);
                d6.put("gcm_project_number", WebEngage.get().getWebEngageConfig().getGcmProjectNumber());
                a(n0.b("gcm_registered", null, d6, null, this.f19627c));
                a(this.f19627c).onGCMRegistered(this.f19627c, str);
            } else if (obj instanceof Exception) {
                StringBuilder sb = new StringBuilder("GCM Register Error : ");
                Exception exc = (Exception) obj;
                sb.append(exc.getMessage());
                Logger.e("WebEngage", sb.toString());
                b(new GCMRegistrationException(exc.getMessage()));
            }
        }
        b1.f19797b.set(false);
    }
}
