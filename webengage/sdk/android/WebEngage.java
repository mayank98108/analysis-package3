package com.webengage.sdk.android;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.location.LocationRequestCompat;
import androidx.work.PeriodicWorkRequest;
import com.mobile.gro247.service.impl.notification.PushMessagingService;
import com.mobile.gro247.utility.graphql.GraphQLSchema;
import com.webengage.sdk.android.PushChannelConfiguration;
import com.webengage.sdk.android.WebEngageConfig;
import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.actions.database.ReportingStrategy;
import com.webengage.sdk.android.actions.rules.RuleExecutor;
import com.webengage.sdk.android.callbacks.CustomPushRender;
import com.webengage.sdk.android.callbacks.CustomPushRerender;
import com.webengage.sdk.android.callbacks.InAppNotificationCallbacks;
import com.webengage.sdk.android.callbacks.LifeCycleCallbacks;
import com.webengage.sdk.android.callbacks.PushNotificationCallbacks;
import com.webengage.sdk.android.callbacks.StateChangeCallbacks;
import com.webengage.sdk.android.callbacks.WENetworkInterceptor;
import com.webengage.sdk.android.callbacks.WESecurityCallback;
import com.webengage.sdk.android.t1;
import com.webengage.sdk.android.utils.Provider;
import com.webengage.sdk.android.utils.WebEngageUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/* loaded from: classes4.dex */
public class WebEngage extends AbstractWebEngage {

    /* renamed from: b, reason: collision with root package name */
    private static Context f19542b = null;

    /* renamed from: c, reason: collision with root package name */
    private static c0 f19543c = null;

    /* renamed from: d, reason: collision with root package name */
    private static WebEngageConfig f19544d = null;

    /* renamed from: e, reason: collision with root package name */
    private static volatile AbstractWebEngage f19545e = null;

    /* renamed from: f, reason: collision with root package name */
    private static m2 f19546f = null;
    private static final Object g = new Object();

    /* renamed from: h, reason: collision with root package name */
    private static boolean f19547h = false;

    /* renamed from: a, reason: collision with root package name */
    private Boolean f19548a;

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19549a;

        static {
            int[] iArr = new int[LocationTrackingStrategy.values().length];
            f19549a = iArr;
            try {
                iArr[LocationTrackingStrategy.ACCURACY_BEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19549a[LocationTrackingStrategy.ACCURACY_CITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19549a[LocationTrackingStrategy.ACCURACY_COUNTRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19549a[LocationTrackingStrategy.DISABLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:0|1|(1:5)|6|(1:8)|9|(3:11|(1:13)|14)|15|(1:17)|18|(1:20)|21|(2:23|(10:25|26|(1:28)|29|(2:31|32)|36|37|(1:39)(1:49)|40|(1:47)(2:44|45)))(2:55|(11:57|54|26|(0)|29|(0)|36|37|(0)(0)|40|(2:42|47)(1:48)))|53|54|26|(0)|29|(0)|36|37|(0)(0)|40|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01cc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01d4, code lost:
    
        com.webengage.sdk.android.Logger.e("WebEngage", "Error during channel registration: " + r0.toString());
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0186 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01bb A[Catch: Exception -> 0x01cc, TryCatch #1 {Exception -> 0x01cc, blocks: (B:37:0x01b3, B:39:0x01bb, B:49:0x01ce), top: B:36:0x01b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ce A[Catch: Exception -> 0x01cc, TRY_LEAVE, TryCatch #1 {Exception -> 0x01cc, blocks: (B:37:0x01b3, B:39:0x01bb, B:49:0x01ce), top: B:36:0x01b3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private WebEngage(android.content.Context r8) {
        /*
            Method dump skipped, instructions count: 772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.WebEngage.<init>(android.content.Context):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0260  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.webengage.sdk.android.WebEngageConfig a(com.webengage.sdk.android.WebEngageConfig r5, com.webengage.sdk.android.WebEngageConfig r6, com.webengage.sdk.android.c0 r7) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.WebEngage.a(com.webengage.sdk.android.WebEngageConfig, com.webengage.sdk.android.WebEngageConfig, com.webengage.sdk.android.c0):com.webengage.sdk.android.WebEngageConfig");
    }

    public static WebEngageConfig b(Context context) {
        Object obj;
        WebEngageConfig.Builder builder = new WebEngageConfig.Builder();
        Bundle c6 = WebEngageUtils.c(context);
        if (c6 != null) {
            if (c6.containsKey("com.webengage.sdk.android.environment")) {
                builder.a(c6.getString("com.webengage.sdk.android.environment"));
            }
            if (c6.containsKey("com.webengage.sdk.android.alternate_interface_id")) {
                builder.a(c6.getBoolean("com.webengage.sdk.android.alternate_interface_id"));
            }
            if (c6.containsKey("com.webengage.sdk.android.small_icon")) {
                builder.setPushSmallIcon(c6.getInt("com.webengage.sdk.android.small_icon"));
            }
            if (c6.containsKey("com.webengage.sdk.android.large_icon")) {
                builder.setPushLargeIcon(c6.getInt("com.webengage.sdk.android.large_icon"));
            }
            if (c6.containsKey("com.webengage.sdk.android.accent_color")) {
                builder.setPushAccentColor(c6.getInt("com.webengage.sdk.android.accent_color"));
            }
            if (c6.containsKey("com.webengage.sdk.android.proxy_url")) {
                builder.setProxyURL(c6.getString("com.webengage.sdk.android.proxy_url"));
            }
            String string = c6.containsKey("com.webengage.sdk.android.push.channel.name") ? c6.getString("com.webengage.sdk.android.push.channel.name") : "Marketing";
            int i = c6.containsKey("com.webengage.sdk.android.push.channel.importance") ? c6.getInt("com.webengage.sdk.android.push.channel.importance") : 3;
            PushChannelConfiguration.Builder builder2 = new PushChannelConfiguration.Builder();
            builder2.setNotificationChannelName(string);
            builder2.setNotificationChannelImportance(i);
            if (c6.containsKey("com.webengage.sdk.android.push.channel.id")) {
                builder2.setNotificationChannelID(c6.getString("com.webengage.sdk.android.push.channel.id"));
            }
            if (c6.containsKey("com.webengage.sdk.android.push.channel.description")) {
                builder2.setNotificationChannelDescription(c6.getString("com.webengage.sdk.android.push.channel.description"));
            }
            if (c6.containsKey("com.webengage.sdk.android.push.channel.group")) {
                builder2.setNotificationChannelGroup(c6.getString("com.webengage.sdk.android.push.channel.group"));
            }
            if (c6.containsKey("com.webengage.sdk.android.push.channel.light_color")) {
                builder2.setNotificationChannelLightColor(c6.getInt("com.webengage.sdk.android.push.channel.light_color"));
            }
            if (c6.containsKey("com.webengage.sdk.android.push.channel.lock_screen_visibility")) {
                builder2.setNotificationChannelLockScreenVisibility(c6.getInt("com.webengage.sdk.android.push.channel.lock_screen_visibility"));
            }
            if (c6.containsKey("com.webengage.sdk.android.push.channel.show_badge")) {
                builder2.setNotificationChannelShowBadge(c6.getBoolean("com.webengage.sdk.android.push.channel.show_badge"));
            }
            if (c6.containsKey("com.webengage.sdk.android.push.channel.sound")) {
                builder2.setNotificationChannelSound(c6.getString("com.webengage.sdk.android.push.channel.sound"));
            }
            if (c6.containsKey("com.webengage.sdk.android.push.channel.vibration")) {
                builder2.setNotificationChannelVibration(c6.getBoolean("com.webengage.sdk.android.push.channel.vibration"));
            }
            PushChannelConfiguration build = builder2.build();
            if (build != null) {
                builder.setDefaultPushChannelConfiguration(build);
            }
            if (c6.containsKey("com.webengage.sdk.android.session_destroy_time")) {
                builder.setSessionDestroyTime(c6.getInt("com.webengage.sdk.android.session_destroy_time", -1));
            }
            if (c6.containsKey("com.webengage.sdk.android.ip_location_tracking")) {
                builder.shouldTrackIPLocation(c6.getBoolean("com.webengage.sdk.android.ip_location_tracking"));
            }
            if (c6.containsKey("com.webengage.sdk.android.location_tracking")) {
                builder.setLocationTracking(c6.getBoolean("com.webengage.sdk.android.location_tracking"));
            }
            if (c6.containsKey("com.webengage.sdk.android.auto_gcm_registration")) {
                builder.setAutoGCMRegistrationFlag(c6.getBoolean("com.webengage.sdk.android.auto_gcm_registration"));
            }
            if (c6.containsKey("com.webengage.sdk.android.project_number")) {
                Object obj2 = c6.get("com.webengage.sdk.android.project_number");
                if (obj2 instanceof String) {
                    String str = (String) obj2;
                    if (str.length() > 0) {
                        builder.setGCMProjectNumber(str.substring(1));
                    }
                }
            }
            if (c6.containsKey("com.webengage.sdk.android.key") && (obj = c6.get("com.webengage.sdk.android.key")) != null) {
                builder.setWebEngageKey(obj.toString());
            }
            if (c6.containsKey("com.webengage.sdk.android.debug")) {
                builder.setDebugMode(c6.getBoolean("com.webengage.sdk.android.debug"));
            }
            if (c6.containsKey("com.webengage.sdk.android.crash_tracking")) {
                builder.b(c6.getBoolean("com.webengage.sdk.android.crash_tracking"));
            }
            if (c6.containsKey("com.webengage.sdk.android.encrypt_user_storage")) {
                builder.shouldEncryptUserStorage(c6.getBoolean("com.webengage.sdk.android.encrypt_user_storage"));
            }
            a(c6);
        }
        return builder.build();
    }

    public static void engage(Context context) {
        engage(context, null);
    }

    public static AbstractWebEngage get() {
        AbstractWebEngage abstractWebEngage;
        synchronized (g) {
            try {
                if (f19545e != null) {
                    abstractWebEngage = f19545e;
                } else if (f19547h) {
                    Logger.d("WebEngage", "Returning no-op implementation of WebEngage");
                    if (f19544d == null) {
                        f19544d = new WebEngageConfig.Builder().build();
                    }
                    f19545e = new o4(f19544d);
                    abstractWebEngage = f19545e;
                } else {
                    Logger.d("WebEngage", "Returning queued implementation of WebEngage");
                    if (f19546f == null) {
                        f19546f = new m2(new WebEngageConfig.Builder().build());
                    }
                    abstractWebEngage = f19546f;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractWebEngage;
    }

    public static Context getApplicationContext() {
        return f19542b;
    }

    public static boolean isEngaged() {
        boolean z;
        synchronized (g) {
            try {
                z = f19547h && f19545e != null && (f19545e instanceof WebEngage);
            } finally {
            }
        }
        return z;
    }

    public static void registerCustomPushRenderCallback(CustomPushRender customPushRender) {
        x.a(customPushRender);
    }

    public static void registerCustomPushRerenderCallback(CustomPushRerender customPushRerender) {
        x.a(customPushRerender);
    }

    public static void registerInAppNotificationCallback(InAppNotificationCallbacks inAppNotificationCallbacks) {
        x.a(inAppNotificationCallbacks);
    }

    public static void registerLifeCycleCallback(LifeCycleCallbacks lifeCycleCallbacks) {
        x.b(lifeCycleCallbacks);
    }

    public static void registerNetworkInterceptor(WENetworkInterceptor wENetworkInterceptor) {
        x.a(wENetworkInterceptor);
    }

    public static void registerPushNotificationCallback(PushNotificationCallbacks pushNotificationCallbacks) {
        x.a(pushNotificationCallbacks);
    }

    public static void registerStateChangeCallback(StateChangeCallbacks stateChangeCallbacks) {
        if (isEngaged()) {
            x.a(stateChangeCallbacks, f.a(f19542b), f19542b);
        } else {
            x.a(stateChangeCallbacks, null, null);
        }
    }

    public static void registerWESecurityCallback(WESecurityCallback wESecurityCallback) {
        x.a(wESecurityCallback);
    }

    public static void setInlinePersonalizationListener(InLinePersonalizationListener inLinePersonalizationListener) {
        Logger.d("WebEngage", " setInlinePersonalizationListener ");
        x.a(inLinePersonalizationListener);
    }

    public static void startService(Intent intent, Context context) {
        startService(intent, context, null);
    }

    public static void unregisterInAppNotificationCallback(InAppNotificationCallbacks inAppNotificationCallbacks) {
        x.b(inAppNotificationCallbacks);
    }

    public static void unregisterLifeCycleCallback(LifeCycleCallbacks lifeCycleCallbacks) {
        x.c(lifeCycleCallbacks);
    }

    public static void unregisterNetworkInterceptor() {
        x.b();
    }

    public static void unregisterPushNotificationCallback(PushNotificationCallbacks pushNotificationCallbacks) {
        x.b(pushNotificationCallbacks);
    }

    public static void unregisterStateChangeCallback(StateChangeCallbacks stateChangeCallbacks) {
        x.a(stateChangeCallbacks);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public Analytics analytics() {
        return f.a(f19542b);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void c(BroadcastReceiver broadcastReceiver) {
        startService(l1.a(y3.n, null, f19542b), f19542b, broadcastReceiver);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void d(BroadcastReceiver broadcastReceiver) {
        Intent intent = new Intent(f19542b, (Class<?>) ExecutorService.class);
        intent.putExtra("action_name", 1);
        startService(intent, f19542b, broadcastReceiver);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void filterCustomEvents(boolean z) {
        f19544d = f19544d.getCurrentState().c(z).build();
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public String getCUID() {
        return analytics().a().d();
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public String getSecurityToken(String str) {
        return analytics().a().c(str);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public String getWEInstanceID() {
        String q5 = get().analytics().a().q();
        return !TextUtils.isEmpty(q5) ? q5 : "";
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public WebEngageConfig getWebEngageConfig() {
        return f19544d;
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public boolean isAdvertisingIDTrackingEnabled() {
        if (getWebEngageConfig().isAutoGAIDTrackingEnabled()) {
            return true;
        }
        return analytics().a().t();
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void receive(Intent intent) {
        if (intent == null) {
            Logger.e("WebEngage", "Push intent is null");
        } else {
            a(intent);
        }
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public RuleExecutor ruleExecutor() {
        return u2.b();
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void setEventReportingStrategy(ReportingStrategy reportingStrategy) {
        if (reportingStrategy == null) {
            Logger.e("WebEngage", "Reporting Strategy is null");
        } else {
            f19544d = f19544d.getCurrentState().setEventReportingStrategy(reportingStrategy).build();
            f19543c.a(reportingStrategy);
        }
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void setEveryActivityIsScreen(boolean z) {
        f19544d = f19544d.getCurrentState().setEveryActivityIsScreen(z).build();
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void setHuaweiRegistrationID(String str) {
        if (str == null || str.isEmpty()) {
            Logger.e("WebEngage", "Invalid Huawei Token");
            return;
        }
        if (str.equals(analytics().a().f())) {
            return;
        }
        analytics().a().g(str);
        HashMap hashMap = new HashMap();
        hashMap.put("gcm_regId", str);
        hashMap.put("provider", Provider.HW.name());
        a(hashMap);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void setLocationTracking(boolean z) {
        WebEngageConfig webEngageConfig = f19544d;
        if (webEngageConfig == null) {
            return;
        }
        try {
            f19544d = webEngageConfig.getCurrentState().setLocationTracking(z).build();
            if (z) {
                s1.a(f19542b).a(10800000L, 3600000L, 20000.0f, LocationRequestCompat.QUALITY_LOW_POWER);
            } else {
                s1.a(f19542b).b();
            }
            f19543c.a(z);
        } catch (Exception e6) {
            Logger.e("WebEngage", "Some error occurred during changing location tracking flag : " + e6.toString());
        }
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void setLocationTrackingStrategy(LocationTrackingStrategy locationTrackingStrategy) {
        WebEngageConfig webEngageConfig = f19544d;
        if (webEngageConfig == null || locationTrackingStrategy == null) {
            return;
        }
        try {
            f19544d = webEngageConfig.getCurrentState().setLocationTrackingStrategy(locationTrackingStrategy).build();
            int i = a.f19549a[locationTrackingStrategy.ordinal()];
            if (i == 1) {
                s1.a(f19542b).a(PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS, PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS, 1000.0f, 100);
            } else if (i == 2) {
                s1.a(f19542b).a(10800000L, 3600000L, 20000.0f, LocationRequestCompat.QUALITY_LOW_POWER);
            } else if (i == 3) {
                s1.a(f19542b).a(43200000L, 43200000L, 100000.0f, LocationRequestCompat.QUALITY_LOW_POWER);
            } else if (i == 4) {
                s1.a(f19542b).b();
            }
            f19543c.a(locationTrackingStrategy);
        } catch (Exception e6) {
            Logger.e("WebEngage", "Some error occurred while setting location tracking strategy: " + e6.toString());
        }
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void setLogLevel(int i) {
        Logger.setLogLevel(i);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void setRegistrationID(String str) {
        setRegistrationID(str, null);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void setSecurityToken(String str, String str2) {
        analytics().a().a(str, str2);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void setXiaomiRegistrationID(String str) {
        if (str == null || str.isEmpty()) {
            Logger.e("WebEngage", "Invalid Xiaomi Token");
            return;
        }
        if (str.equals(analytics().a().s())) {
            return;
        }
        analytics().a().k(str);
        HashMap hashMap = new HashMap();
        hashMap.put("gcm_regId", str);
        hashMap.put("provider", Provider.MI.name());
        a(hashMap);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void startGAIDTracking() {
        analytics().a().a(Boolean.TRUE);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public User user() {
        return d4.a(f19542b, analytics());
    }

    public static void engage(Context context, WebEngageConfig webEngageConfig) {
        Queue<v3> a6;
        if (context == null) {
            throw new IllegalArgumentException("Context found null while initializing WebEngage SDK");
        }
        if (f19545e == null) {
            synchronized (g) {
                try {
                    if (f19545e == null) {
                        f19547h = true;
                        f19542b = context.getApplicationContext();
                        f19543c = new c0(f19542b);
                        Logger.setLogLevel(-1);
                        WebEngageConfig a7 = a(b(f19542b), webEngageConfig, f19543c);
                        f19544d = a7;
                        if (a7.getDebugMode()) {
                            Logger.setLogLevel(1);
                        } else {
                            Logger.setLogLevel(-1);
                        }
                        Logger.d("WebEngage", "Initializing WebEngage SDK");
                        if (f19544d.isValid(f19542b)) {
                            f19545e = new WebEngage(f19542b);
                        } else {
                            f19545e = new o4(f19544d);
                            Logger.e("WebEngage", "Invalid WebEngage config");
                            Logger.e("WebEngage", "WebEngage Initialization failed");
                        }
                        try {
                            m2 m2Var = f19546f;
                            if (m2Var != null && (a6 = m2Var.a()) != null && a6.size() > 0) {
                                Logger.d("WebEngage", "Executing tasks that have been submitted before webengage initialization, count: " + a6.size());
                                while (!a6.isEmpty()) {
                                    v3 poll = a6.poll();
                                    if (poll != null) {
                                        if (poll instanceof p4) {
                                            ((p4) poll).a(f19545e);
                                        } else if (poll instanceof j) {
                                            ((j) poll).a(f.a(f19542b));
                                        } else if (poll instanceof h4) {
                                            Context context2 = f19542b;
                                            ((h4) poll).a(d4.a(context2, f.a(context2)));
                                        }
                                    }
                                }
                            }
                        } catch (Exception e6) {
                            Logger.e("WebEngage", "Some error occurred while executing all queued tasks: " + e6.toString());
                        }
                    }
                } catch (Exception e7) {
                    Logger.e("WebEngage", "Some Error occurred during initialization : " + e7.toString());
                    Logger.e("WebEngage", "WebEngage Initialization Failed");
                } finally {
                }
            }
        }
    }

    public static void startService(Intent intent, Context context, BroadcastReceiver broadcastReceiver) {
        if (context == null || intent == null) {
            Logger.e("WebEngage", "Invalid Parameters to start a service");
        } else {
            w4.b(context, intent, broadcastReceiver);
        }
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void a(BroadcastReceiver broadcastReceiver) {
        startService(l1.a(y3.f20441o, null, f19542b), f19542b, broadcastReceiver);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void b(BroadcastReceiver broadcastReceiver) {
        startService(l1.a(y3.f20435e, null, f19542b), f19542b, broadcastReceiver);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void c(Intent intent) {
        Map<String, Object> map;
        Map<String, Object> map2;
        HashMap hashMap;
        Bundle extras = intent.getExtras();
        if (extras != null) {
            String string = extras.getString("id");
            String string2 = extras.getString("experiment_id");
            hashMap = new HashMap();
            hashMap.put("id", string);
            hashMap.put("experiment_id", string2);
            map2 = WebEngageUtils.a(extras.getBundle("event_data"));
            map = WebEngageUtils.a(extras.getBundle("extra_data"));
        } else {
            map = null;
            map2 = null;
            hashMap = null;
        }
        startService(l1.a(y3.i, n0.b("we_wk_progress_bar_push_notification_rerender", hashMap, map2, map, f19542b), f19542b), f19542b, null);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void d(Intent intent) {
        Map<String, Object> map;
        Map<String, Object> map2;
        HashMap hashMap;
        Bundle extras = intent.getExtras();
        if (extras != null) {
            String string = extras.getString("id");
            String string2 = extras.getString("experiment_id");
            hashMap = new HashMap();
            hashMap.put("id", string);
            hashMap.put("experiment_id", string2);
            map2 = WebEngageUtils.a(extras.getBundle("event_data"));
            map = WebEngageUtils.a(extras.getBundle("extra_data"));
        } else {
            map = null;
            map2 = null;
            hashMap = null;
        }
        startService(l1.a(y3.i, n0.b("we_wk_push_notification_rerender", hashMap, map2, map, f19542b), f19542b), f19542b, null);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void receive(Bundle bundle) {
        if (bundle == null) {
            Logger.e("WebEngage", "Push bundle is null");
            return;
        }
        Intent intent = new Intent();
        intent.putExtras(bundle);
        receive(intent);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void setRegistrationID(String str, String str2) {
        if (str == null || str.isEmpty()) {
            Logger.e("WebEngage", "Invalid GCM Parameters");
            return;
        }
        if (str.equals(analytics().a().i())) {
            return;
        }
        analytics().a().h(str);
        f19544d = f19544d.getCurrentState().setGCMProjectNumber(str2).build();
        HashMap d6 = androidx.appcompat.view.a.d("gcm_regId", str);
        if (str2 != null) {
            d6.put("gcm_project_number", str2);
        }
        d6.put("provider", Provider.FCM.name());
        a(d6);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void setXiaomiRegistrationID(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            Logger.e("WebEngage", "Invalid Xiaomi Token or region");
            return;
        }
        if (str.equals(analytics().a().s()) && str2.equalsIgnoreCase(analytics().a().r())) {
            return;
        }
        analytics().a().k(str);
        analytics().a().j(str2);
        HashMap hashMap = new HashMap();
        hashMap.put("gcm_regId", str);
        hashMap.put("provider", Provider.MI.name());
        hashMap.put(GraphQLSchema.REGION, str2);
        a(hashMap);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void a(BroadcastReceiver broadcastReceiver, HashSet<String> hashSet) {
        startService(l1.a(y3.f20440m, hashSet, f19542b), f19542b, broadcastReceiver);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void b(Intent intent) {
        HashMap hashMap = new HashMap();
        hashMap.put(PushMessagingService.VALUE, Boolean.TRUE);
        startService(l1.a(y3.i, n0.b("we_wk_leave_intent", null, hashMap, null, f19542b), f19542b), f19542b);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void c(Intent intent, BroadcastReceiver broadcastReceiver) {
        long longExtra = intent.getLongExtra("delay_value", 0L);
        HashMap hashMap = new HashMap();
        hashMap.put(PushMessagingService.VALUE, Long.valueOf(longExtra + 1));
        startService(l1.a(y3.i, n0.b("we_wk_session_delay", null, hashMap, null, f19542b), f19542b), f19542b, broadcastReceiver);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void receive(Map<String, String> map) {
        if (map == null) {
            Logger.e("WebEngage", "Push data is null");
            return;
        }
        Bundle a6 = WebEngageUtils.a(map);
        if (a6 != null) {
            receive(a6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0034 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(android.content.Context r6) {
        /*
            r5 = this;
            java.lang.String r0 = "WebEngage"
            java.lang.String r1 = "webengage_prefs.txt"
            boolean r1 = r6.deleteSharedPreferences(r1)     // Catch: java.lang.Exception -> L3e
            java.lang.String r2 = "webengage_volatile_prefs.txt"
            boolean r2 = r6.deleteSharedPreferences(r2)     // Catch: java.lang.Exception -> L3e
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L17
            if (r1 == 0) goto L15
            goto L17
        L15:
            r1 = r4
            goto L18
        L17:
            r1 = r3
        L18:
            boolean r2 = com.webengage.sdk.android.m0.a(r6)     // Catch: java.lang.Exception -> L3e
            if (r2 != 0) goto L23
            if (r1 == 0) goto L21
            goto L23
        L21:
            r1 = r4
            goto L24
        L23:
            r1 = r3
        L24:
            boolean r2 = com.webengage.sdk.android.actions.database.e.a(r6)     // Catch: java.lang.Exception -> L3e
            if (r2 != 0) goto L2e
            if (r1 == 0) goto L2d
            goto L2e
        L2d:
            r3 = r4
        L2e:
            boolean r6 = com.webengage.sdk.android.utils.http.b.a(r6)     // Catch: java.lang.Exception -> L3e
            if (r6 != 0) goto L38
            if (r3 == 0) goto L37
            goto L38
        L37:
            return
        L38:
            java.lang.String r6 = "Deleted all saved data"
            com.webengage.sdk.android.Logger.w(r0, r6)     // Catch: java.lang.Exception -> L3e
            return
        L3e:
            r6 = move-exception
            java.lang.String r1 = "Some error occurred while clearing data"
            com.webengage.sdk.android.Logger.e(r0, r1, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.WebEngage.a(android.content.Context):void");
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void b(Intent intent, BroadcastReceiver broadcastReceiver) {
        long longExtra = intent.getLongExtra("delay_value", 0L);
        HashMap hashMap = new HashMap();
        hashMap.put(PushMessagingService.VALUE, Long.valueOf(longExtra + 1));
        startService(l1.a(y3.i, n0.b("we_wk_page_delay", null, hashMap, null, f19542b), f19542b), f19542b, broadcastReceiver);
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void a(Intent intent) {
        startService(l1.a(y3.f20434d, intent.getExtras(), f19542b), f19542b);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0067 A[Catch: Exception -> 0x004c, TryCatch #2 {Exception -> 0x004c, blocks: (B:4:0x0010, B:6:0x0016, B:15:0x001c, B:17:0x0038, B:19:0x003e, B:21:0x0061, B:23:0x0067, B:25:0x006d, B:27:0x0073, B:30:0x008e, B:32:0x007f, B:114:0x0055), top: B:3:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0237  */
    @Override // com.webengage.sdk.android.AbstractWebEngage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.content.Intent r21, android.content.BroadcastReceiver r22) {
        /*
            Method dump skipped, instructions count: 777
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.WebEngage.a(android.content.Intent, android.content.BroadcastReceiver):void");
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void a(Location location, BroadcastReceiver broadcastReceiver) {
        HashMap hashMap = new HashMap();
        hashMap.put("latitude", Double.valueOf(location.getLatitude()));
        hashMap.put("longitude", Double.valueOf(location.getLongitude()));
        startService(l1.a(y3.f20433c, n0.b("user_update_geo_info", hashMap, null, null, f19542b), f19542b), f19542b, broadcastReceiver);
    }

    private static void a(Bundle bundle) {
        Set<String> keySet = bundle.keySet();
        StringBuilder sb = new StringBuilder();
        for (String str : keySet) {
            if (str.contains("com.webengage.child")) {
                sb.append(bundle.getString(str));
                sb.append(";");
            }
        }
        if (sb.toString().isEmpty()) {
            return;
        }
        DataHolder.get().j(sb.substring(0, sb.length() - 1));
    }

    @Override // com.webengage.sdk.android.AbstractWebEngage
    public void a(t1.a aVar, BroadcastReceiver broadcastReceiver) {
        if (aVar != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("geofence_id", aVar.a());
            hashMap.put("transition_type", Integer.valueOf(aVar.c()));
            if (aVar.b() != null) {
                hashMap.put("latitude", Double.valueOf(aVar.b().getLatitude()));
                hashMap.put("longitude", Double.valueOf(aVar.b().getLongitude()));
            }
            startService(l1.a(y3.f20433c, n0.b("geofence_transition", hashMap, null, null, f19542b), f19542b), f19542b, broadcastReceiver);
        }
    }

    private void a(Map<String, Object> map) {
        startService(l1.a(y3.f20433c, n0.b("gcm_registered", null, map, null, f19542b), f19542b), f19542b);
    }
}
