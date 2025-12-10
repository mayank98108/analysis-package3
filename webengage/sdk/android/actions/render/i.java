package com.webengage.sdk.android.actions.render;

import android.app.AlarmManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.PendingIntentFactory;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.l1;
import com.webengage.sdk.android.n0;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.x;
import com.webengage.sdk.android.y3;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
class i extends com.webengage.sdk.android.a {

    /* renamed from: c, reason: collision with root package name */
    private final Context f19697c;

    /* renamed from: d, reason: collision with root package name */
    private PushNotificationData f19698d;

    /* renamed from: e, reason: collision with root package name */
    private String f19699e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f19700f;
    private boolean g;

    /* renamed from: h, reason: collision with root package name */
    private Map<String, Object> f19701h;
    private Map<String, Object> i;

    /* renamed from: j, reason: collision with root package name */
    private Map<String, Object> f19702j;

    /* renamed from: k, reason: collision with root package name */
    private Boolean f19703k;

    public i(Context context) {
        super(context);
        this.f19698d = null;
        this.f19699e = "";
        this.f19700f = true;
        this.g = false;
        this.f19701h = null;
        this.i = null;
        this.f19702j = null;
        this.f19703k = Boolean.FALSE;
        this.f19697c = context.getApplicationContext();
    }

    private void a(PushNotificationData pushNotificationData) {
        if (pushNotificationData != null) {
            v();
            b(pushNotificationData);
        }
    }

    private void b(PushNotificationData pushNotificationData) {
        if (pushNotificationData != null) {
            ((AlarmManager) this.f19697c.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(PendingIntentFactory.constructProgressBarRerenderPendingIntent(this.f19697c, pushNotificationData, "progressbar_update", null));
        } else {
            Logger.d("WebEngage", "Previous push notification data is null, Unable to cancel Alarm");
        }
    }

    private void l(String str) {
        if (str.isEmpty()) {
            return;
        }
        ((NotificationManager) this.f19697c.getSystemService("notification")).cancel(str.hashCode());
    }

    private void m(String str) {
        if (TextUtils.isEmpty(this.f19698d.getCollapseKey())) {
            return;
        }
        String d6 = d(this.f19698d.getCollapseKey());
        if (d6.isEmpty() || !d6.equals(this.f19698d.getVariationId())) {
            b(this.f19698d.getCollapseKey(), this.f19698d.getVariationId());
            if (!str.equals(d6)) {
                f(d6);
            }
            if (d6.equals(d("PREVIOUS_PROGRESS_NOTIFICATION_ID"))) {
                f("PREVIOUS_PROGRESS_NOTIFICATION_ID");
            }
        }
    }

    private void v() {
        Intent intent = new Intent(this.f19697c, (Class<?>) TimerService.class);
        intent.setAction("STOP_SERVICE_CANCEL_NOTIFICATION");
        this.f19697c.startService(intent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001a, code lost:
    
        if (r6 != false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.webengage.sdk.android.callbacks.CustomPushRender] */
    @Override // com.webengage.sdk.android.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(java.lang.Object r6) {
        /*
            r5 = this;
            if (r6 == 0) goto Lb4
            com.webengage.sdk.android.actions.render.PushNotificationData r6 = r5.f19698d
            boolean r6 = r6.isCustomRender()
            boolean r0 = r5.f19700f
            java.lang.String r1 = "WebEngage"
            if (r0 == 0) goto L7f
            android.content.Context r0 = r5.f19697c
            com.webengage.sdk.android.x r0 = r5.a(r0)
            if (r6 == 0) goto L1d
            boolean r6 = r0.a()
            if (r6 == 0) goto L1d
            goto L65
        L1d:
            java.lang.Boolean r6 = r5.f19703k
            boolean r6 = r6.booleanValue()
            java.lang.String r0 = ""
            if (r6 == 0) goto L58
            java.lang.String r6 = "PREVIOUS_PROGRESS_NOTIFICATION_ID"
            java.lang.String r2 = r5.d(r6)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r0)
            com.webengage.sdk.android.actions.render.PushNotificationData r4 = r5.f19698d
            java.lang.String r4 = r4.getVariationId()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r5.b(r6, r3)
            boolean r6 = r2.isEmpty()
            if (r6 != 0) goto L58
            com.webengage.sdk.android.actions.render.PushNotificationData r6 = r5.f19698d
            java.lang.String r6 = r6.getVariationId()
            boolean r6 = r2.equals(r6)
            if (r6 != 0) goto L58
            r5.f(r2)
            r0 = r2
        L58:
            r5.m(r0)
            com.webengage.sdk.android.actions.render.PushNotificationData r6 = r5.f19698d
            com.webengage.sdk.android.utils.WebEngageConstant$STYLE r6 = r6.getStyle()
            com.webengage.sdk.android.callbacks.CustomPushRender r0 = com.webengage.sdk.android.actions.render.l.a(r6)
        L65:
            if (r0 == 0) goto L74
            android.content.Context r6 = r5.f19697c
            com.webengage.sdk.android.actions.render.PushNotificationData r1 = r5.f19698d
            boolean r6 = r0.onRender(r6, r1)
        L6f:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        L74:
            com.webengage.sdk.android.utils.WebEngageConstant$c r6 = com.webengage.sdk.android.utils.WebEngageConstant.c.UNKNOWN_SDK_FAILURE
            r5.a(r6)
            java.lang.String r6 = "CustomPushRender is null"
        L7b:
            com.webengage.sdk.android.Logger.e(r1, r6)
            goto Lb4
        L7f:
            java.util.Map<java.lang.String, java.lang.Object> r6 = r5.f19702j
            android.os.Bundle r6 = com.webengage.sdk.android.utils.WebEngageUtils.c(r6)
            r0 = 0
            if (r6 == 0) goto L91
            java.lang.String r2 = "we_wk_render"
            boolean r2 = r6.getBoolean(r2, r0)
            if (r2 == 0) goto L91
            r0 = 1
        L91:
            r5.g = r0
            if (r0 == 0) goto La0
            com.webengage.sdk.android.actions.render.PushNotificationData r0 = r5.f19698d
            com.webengage.sdk.android.utils.WebEngageConstant$STYLE r0 = r0.getStyle()
            com.webengage.sdk.android.callbacks.CustomPushRerender r0 = com.webengage.sdk.android.actions.render.l.b(r0)
            goto La6
        La0:
            android.content.Context r0 = r5.f19697c
            com.webengage.sdk.android.x r0 = r5.a(r0)
        La6:
            if (r0 == 0) goto Lb1
            android.content.Context r1 = r5.f19697c
            com.webengage.sdk.android.actions.render.PushNotificationData r2 = r5.f19698d
            boolean r6 = r0.onRerender(r1, r2, r6)
            goto L6f
        Lb1:
            java.lang.String r6 = "CustomPushRerender is null"
            goto L7b
        Lb4:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.render.i.d(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.webengage.sdk.android.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(java.util.Map<java.lang.String, java.lang.Object> r10) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.render.i.e(java.util.Map):java.lang.Object");
    }

    private void a(WebEngageConstant.c cVar) {
        this.i.put("error_code", Integer.valueOf(cVar.a()));
        this.i.put("reason", cVar.toString());
        this.i.put("error_message", cVar.b());
        a(n0.b("push_notification_failed", this.f19701h, this.i, null, this.f19697c));
        Logger.e("WebEngage", "Push failed to render with reason : " + cVar.b());
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
        if (obj != null) {
            x a6 = a(this.f19697c);
            if (!((Boolean) obj).booleanValue()) {
                if (this.f19698d.isCustomRender() && a6.a()) {
                    a(WebEngageConstant.c.CUSTOM_PUSH_RENDER_FAILURE);
                }
                Logger.e("WebEngage", "Push notification is not rendered.");
                return;
            }
            if (this.f19700f) {
                a(n0.b("push_notification_view", this.f19701h, this.i, null, this.f19697c));
                a6.onPushNotificationShown(this.f19697c, this.f19698d);
                return;
            }
            if (this.f19698d.getStyle() != WebEngageConstant.STYLE.CAROUSEL_V1 || this.f19698d.getCarouselV1Data() == null) {
                if (this.f19698d.getStyle() == WebEngageConstant.STYLE.RATING_V1 || this.g) {
                    return;
                }
                Map<String, Object> map = this.f19702j;
                if (map != null) {
                    this.i.putAll(map);
                }
                WebEngage.startService(l1.a(y3.f20433c, n0.b("push_notification_rerender", this.f19701h, this.i, this.f19702j, this.f19697c), this.f19697c), this.f19697c, null);
                return;
            }
            List<CarouselV1CallToAction> callToActions = this.f19698d.getCarouselV1Data().getCallToActions();
            int currentIndex = this.f19698d.getCurrentIndex();
            Map<String, Object> map2 = this.f19702j;
            int intValue = (map2 == null || !map2.containsKey("current") || this.f19702j.get("current") == null) ? 0 : ((Integer) this.f19702j.get("current")).intValue();
            Map<String, Object> map3 = this.f19702j;
            String str = (map3 == null || !map3.containsKey("navigation") || this.f19702j.get("navigation") == null) ? "right" : (String) this.f19702j.get("navigation");
            this.f19701h.put("call_to_action", callToActions.get(currentIndex).getId());
            this.f19701h.put("navigated_from", callToActions.get(intValue).getId());
            this.f19701h.put("navigation", str);
            Map<String, Object> map4 = this.f19702j;
            if (map4 != null) {
                this.i.putAll(map4);
            }
            WebEngage.startService(l1.a(y3.f20433c, n0.b("push_notification_item_view", this.f19701h, this.i, null, this.f19697c), this.f19697c), this.f19697c, null);
        }
    }
}
