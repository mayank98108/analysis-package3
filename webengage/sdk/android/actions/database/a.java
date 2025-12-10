package com.webengage.sdk.android.actions.database;

import android.content.Context;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.mobile.gro247.utility.restservice.RESTServiceFilePath;
import com.webengage.sdk.android.m3;
import com.webengage.sdk.android.p0;
import com.webengage.sdk.android.y3;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class a implements m3 {

    /* renamed from: b, reason: collision with root package name */
    private static volatile a f19639b;

    /* renamed from: c, reason: collision with root package name */
    public static final m3.a f19640c = new C0175a();

    /* renamed from: a, reason: collision with root package name */
    private Context f19641a;

    /* renamed from: com.webengage.sdk.android.actions.database.a$a, reason: collision with other inner class name */
    public class C0175a implements m3.a {
        @Override // com.webengage.sdk.android.m3.a
        public m3 a(Context context) {
            if (a.f19639b == null) {
                a unused = a.f19639b = new a(context, null);
            }
            return a.f19639b;
        }
    }

    public static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19642a;

        static {
            int[] iArr = new int[y3.values().length];
            f19642a = iArr;
            try {
                iArr[y3.f20434d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19642a[y3.f20433c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19642a[y3.i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19642a[y3.f20438j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private a(Context context) {
        this.f19641a = null;
        this.f19641a = context.getApplicationContext();
    }

    public Map<String, Object> b(y3 y3Var, Object obj) {
        String str;
        HashMap hashMap = new HashMap();
        hashMap.put("action_data", obj);
        int i = b.f19642a[y3Var.ordinal()];
        if (i == 1) {
            str = "gcm";
        } else if (i == 2) {
            str = NotificationCompat.CATEGORY_EVENT;
        } else if (i == 3) {
            str = "internal_event";
        } else {
            if (i != 4) {
                return hashMap;
            }
            str = "change_data";
        }
        hashMap.put("action_type", str);
        return hashMap;
    }

    public /* synthetic */ a(Context context, C0175a c0175a) {
        this(context);
    }

    @Override // com.webengage.sdk.android.m3
    public void a(y3 y3Var, Object obj) {
        com.webengage.sdk.android.actions.database.b bVar;
        Object obj2;
        int i = b.f19642a[y3Var.ordinal()];
        if (i == 1) {
            Bundle bundle = (Bundle) obj;
            if (bundle == null || !bundle.containsKey(RESTServiceFilePath.SOURCE) || !"webengage".equalsIgnoreCase(bundle.getString(RESTServiceFilePath.SOURCE)) || !bundle.containsKey("message_data") || !bundle.containsKey("message_action")) {
                return;
            }
            bVar = new com.webengage.sdk.android.actions.database.b(this.f19641a);
            obj2 = bundle;
        } else {
            if (i != 2 && i != 3 && i != 4) {
                return;
            }
            if ((obj instanceof p0) && ((p0) obj).d().equals("we_wk_progress_bar_push_notification_rerender")) {
                return;
            }
            bVar = new com.webengage.sdk.android.actions.database.b(this.f19641a);
            obj2 = obj;
        }
        bVar.d(b(y3Var, obj2));
    }
}
