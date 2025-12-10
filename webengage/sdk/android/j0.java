package com.webengage.sdk.android;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.CoroutineLiveDataKt;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.webengage.sdk.android.actions.render.CallToAction;
import com.webengage.sdk.android.actions.render.PushNotificationData;
import com.webengage.sdk.android.utils.WebEngageUtils;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import okhttp3.internal.ws.RealWebSocket;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
class j0 extends com.webengage.sdk.android.a {

    /* renamed from: c, reason: collision with root package name */
    private Context f19966c;

    /* renamed from: d, reason: collision with root package name */
    Bundle f19967d;

    /* renamed from: e, reason: collision with root package name */
    CallToAction.TYPE f19968e;

    /* renamed from: f, reason: collision with root package name */
    boolean f19969f;
    String g;

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19970a;

        static {
            int[] iArr = new int[CallToAction.TYPE.values().length];
            f19970a = iArr;
            try {
                iArr[CallToAction.TYPE.LAUNCH_ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19970a[CallToAction.TYPE.LINK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19970a[CallToAction.TYPE.CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public j0(Context context) {
        super(context);
        this.f19966c = null;
        this.f19967d = null;
        this.f19968e = null;
        this.f19969f = false;
        this.g = null;
        this.f19966c = context.getApplicationContext();
    }

    private void f(Object obj) {
        boolean z;
        String str;
        String str2;
        String str3;
        try {
            Pair pair = (Pair) obj;
            JSONObject jSONObject = new JSONObject((String) pair.first);
            PushNotificationData pushNotificationData = new PushNotificationData(new JSONObject((String) pair.second), this.f19966c);
            if (jSONObject.optJSONArray("a") != null) {
                JSONArray optJSONArray = jSONObject.optJSONArray("a");
                Objects.requireNonNull(optJSONArray);
                if (optJSONArray.getJSONObject(0) != null) {
                    z = true;
                    str = "";
                    String string = (jSONObject.has("at") || TextUtils.isEmpty(jSONObject.getString("at"))) ? "" : jSONObject.getString("at");
                    String string2 = (jSONObject.has("v") || TextUtils.isEmpty(jSONObject.getString("v"))) ? "" : jSONObject.getString("v");
                    if (z || !a(jSONObject, "an")) {
                        str2 = "";
                    } else {
                        JSONArray optJSONArray2 = jSONObject.optJSONArray("a");
                        Objects.requireNonNull(optJSONArray2);
                        str2 = optJSONArray2.getJSONObject(0).getString("an");
                    }
                    if (z || !a(jSONObject, "av")) {
                        str3 = "";
                    } else {
                        JSONArray optJSONArray3 = jSONObject.optJSONArray("a");
                        Objects.requireNonNull(optJSONArray3);
                        str3 = optJSONArray3.getJSONObject(0).getString("av");
                    }
                    if (z && a(jSONObject, "att")) {
                        JSONArray optJSONArray4 = jSONObject.optJSONArray("a");
                        Objects.requireNonNull(optJSONArray4);
                        str = optJSONArray4.getJSONObject(0).getString("att");
                    }
                    a(string, string2, str2, str3, str, pushNotificationData, (String) pair.second);
                }
            }
            z = false;
            str = "";
            if (jSONObject.has("at")) {
            }
            if (jSONObject.has("v")) {
            }
            if (z) {
            }
            str2 = "";
            if (z) {
            }
            str3 = "";
            if (z) {
                JSONArray optJSONArray42 = jSONObject.optJSONArray("a");
                Objects.requireNonNull(optJSONArray42);
                str = optJSONArray42.getJSONObject(0).getString("att");
            }
            a(string, string2, str2, str3, str, pushNotificationData, (String) pair.second);
        } catch (Exception unused) {
        }
    }

    private long l(String str) {
        long j6;
        long j7;
        int parseInt = Integer.parseInt(str.substring(0, str.length() - 1));
        if (str.endsWith("m")) {
            j6 = parseInt;
            j7 = RealWebSocket.CANCEL_AFTER_CLOSE_MILLIS;
        } else {
            if (!str.endsWith("h")) {
                return -1L;
            }
            j6 = parseInt;
            j7 = 3600000;
        }
        return j6 * j7;
    }

    private boolean m(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean n(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    private boolean o(String str) {
        try {
            Long.parseLong(str);
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    private void v() {
        Intent launchIntentForPackage = this.f19966c.getPackageManager().getLaunchIntentForPackage(this.f19966c.getPackageName());
        Bundle bundle = this.f19967d;
        if (bundle != null && bundle.getBundle("custom_data") != null) {
            launchIntentForPackage.putExtras(this.f19967d.getBundle("custom_data"));
        }
        this.f19966c.startActivity(launchIntentForPackage);
    }

    @SuppressLint({"MissingPermission"})
    public void a(PushNotificationData pushNotificationData, long j6) {
        boolean canScheduleExactAlarms;
        if (j6 < CoroutineLiveDataKt.DEFAULT_TIMEOUT) {
            j6 = 5000;
        }
        AlarmManager alarmManager = (AlarmManager) this.f19966c.getSystemService(NotificationCompat.CATEGORY_ALARM);
        Bundle bundle = new Bundle();
        bundle.putBoolean("sn", true);
        bundle.putBoolean("we_wk_render", true);
        PendingIntent constructSnoozeReRenderPendingIntent = PendingIntentFactory.constructSnoozeReRenderPendingIntent(this.f19966c, pushNotificationData, "snooze", bundle);
        if (Build.VERSION.SDK_INT >= 31) {
            canScheduleExactAlarms = alarmManager.canScheduleExactAlarms();
            if (!canScheduleExactAlarms) {
                alarmManager.set(1, System.currentTimeMillis() + j6, constructSnoozeReRenderPendingIntent);
                return;
            }
        }
        alarmManager.setExact(1, System.currentTimeMillis() + j6, constructSnoozeReRenderPendingIntent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0024, code lost:
    
        if (r6.f19969f != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0005, code lost:
    
        if (r6.f19969f != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00fb, code lost:
    
        if (r6.f19969f != false) goto L65;
     */
    @Override // com.webengage.sdk.android.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.j0.d(java.lang.Object):java.lang.Object");
    }

    @Override // com.webengage.sdk.android.a
    public Object e(Map<String, Object> map) {
        List<String> list;
        Bundle extras = ((Intent) map.get("action_data")).getExtras();
        this.f19967d = extras;
        if (extras != null) {
            this.f19969f = extras.getBoolean("launch_app_if_invalid", false);
            String string = this.f19967d.getString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
            CallToAction.TYPE type = CallToAction.TYPE.CUSTOM;
            if (type.toString().equals(string)) {
                this.f19968e = type;
                try {
                    return new Pair(this.f19967d.getString("CUSTOM_ACTION_JSON"), this.f19967d.getString("PUSH_NOTIFICATION_DATA"));
                } catch (Exception unused) {
                    Logger.e("WebEngage", "Error while parsing custom action");
                    return null;
                }
            }
            try {
                list = Uri.parse(this.f19967d.getString("deeplink_uri")).getPathSegments();
            } catch (Exception unused2) {
                list = null;
            }
            if (list != null) {
                if (list.size() > 0) {
                    this.f19968e = CallToAction.TYPE.valueFromString(list.get(0));
                }
                if (this.f19968e != null && list.size() > 1) {
                    return list.get(1);
                }
            }
        }
        return null;
    }

    private void a(String str, String str2, String str3) {
        str3.getClass();
        switch (str3) {
            case "number":
                if (!n(str2)) {
                    if (!m(str2)) {
                        if (o(str2)) {
                            WebEngage.get().user().setAttribute(str, Long.valueOf(Long.parseLong(str2)));
                            break;
                        }
                    } else {
                        WebEngage.get().user().setAttribute(str, Double.valueOf(Double.parseDouble(str2)));
                        break;
                    }
                } else {
                    WebEngage.get().user().setAttribute(str, Integer.valueOf(Integer.parseInt(str2)));
                    break;
                }
                break;
            case "string":
                WebEngage.get().user().setAttribute(str, str2);
                break;
            case "date":
                WebEngage.get().user().setAttribute(str, new Date(Long.parseLong(str2)));
                break;
            case "boolean":
                WebEngage.get().user().setAttribute(str, Boolean.valueOf(str2));
                break;
        }
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
    }

    private void a(String str, String str2, String str3, String str4, String str5, PushNotificationData pushNotificationData, String str6) {
        str.getClass();
        switch (str) {
            case "user_a":
                a(str3, str4, str5);
                break;
            case "cl":
                WebEngageUtils.b(this.f19966c, str2);
                break;
            case "cp":
                WebEngageUtils.a(this.f19966c, str2);
                break;
            case "ev":
                WebEngage.get().analytics().track(str2, androidx.appcompat.view.a.d(str3, str4));
                break;
            case "sh":
                WebEngageUtils.c(this.f19966c, str2);
                break;
            case "sn":
                b(pushNotificationData.getVariationId(), str6);
                long l = l(str2);
                if (l != -1) {
                    a(pushNotificationData, l);
                    break;
                }
                break;
        }
    }

    private boolean a(JSONObject jSONObject, String str) {
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("a");
            Objects.requireNonNull(optJSONArray);
            if (optJSONArray.length() > 0) {
                JSONArray optJSONArray2 = jSONObject.optJSONArray("a");
                Objects.requireNonNull(optJSONArray2);
                if (optJSONArray2.getJSONObject(0).has(str)) {
                    JSONArray optJSONArray3 = jSONObject.optJSONArray("a");
                    Objects.requireNonNull(optJSONArray3);
                    if (!TextUtils.isEmpty(optJSONArray3.getJSONObject(0).getString(str))) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
