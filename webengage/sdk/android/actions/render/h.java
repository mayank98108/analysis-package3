package com.webengage.sdk.android.actions.render;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.PendingIntentFactory;
import com.webengage.sdk.android.PushUtils;
import com.webengage.sdk.android.R;
import com.webengage.sdk.android.callbacks.CustomPushRender;
import com.webengage.sdk.android.callbacks.CustomPushRerender;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.gifUtils.WEGifHelper;
import com.webengage.sdk.android.utils.http.RequestMethod;
import com.webengage.sdk.android.utils.http.RequestObject;
import com.webengage.sdk.android.utils.http.WENetworkUtil;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class h extends k implements CustomPushRender, CustomPushRerender {

    /* renamed from: s, reason: collision with root package name */
    private WEGifHelper f19694s;

    /* renamed from: t, reason: collision with root package name */
    private WEGifHelper f19695t;
    g n = null;

    /* renamed from: o, reason: collision with root package name */
    private Notification.Builder f19690o = null;

    /* renamed from: p, reason: collision with root package name */
    List<Bitmap> f19691p = null;

    /* renamed from: q, reason: collision with root package name */
    List<Bitmap> f19692q = null;

    /* renamed from: r, reason: collision with root package name */
    Notification f19693r = null;

    /* renamed from: u, reason: collision with root package name */
    Boolean f19696u = Boolean.FALSE;

    private RemoteViews a(Context context, int i) {
        RemoteViews a6 = this.n.a(context, this.f19723b, this.f19728h.longValue(), i);
        int i3 = R.id.we_notification_container;
        PushNotificationData pushNotificationData = this.f19723b;
        a6.setOnClickPendingIntent(i3, PendingIntentFactory.constructPushClickPendingIntent(context, pushNotificationData, pushNotificationData.getPrimeCallToAction(), true));
        return a6;
    }

    private void e(RemoteViews remoteViews, Context context) {
        remoteViews.setViewVisibility(R.id.we_notification_half_image, 0);
        remoteViews.setViewVisibility(R.id.collapsed_half_view_flipper, 8);
        a(remoteViews, R.id.we_notification_half_image, context);
    }

    private void f(RemoteViews remoteViews, Context context) {
        remoteViews.setViewVisibility(R.id.we_notification_collapsed_bg_image, 8);
        remoteViews.setViewVisibility(R.id.collapsed_view_flipper, 8);
        if (this.f19691p.isEmpty()) {
            c(remoteViews);
            return;
        }
        this.f19695t.a(remoteViews, this.f19691p, context, R.id.we_notification_expanded_view_flipper);
        remoteViews.setViewVisibility(R.id.we_notification_expanded_view_flipper, 0);
        remoteViews.setViewVisibility(R.id.expanded_image_container, 0);
        remoteViews.setViewVisibility(R.id.we_notification_expanded_bg_image, 8);
    }

    private boolean m() {
        if (this.f19691p.isEmpty()) {
            return false;
        }
        String subStyle = this.f19723b.getOverlayStyle().getSubStyle();
        if (subStyle.equals("OVERLAY1") || subStyle.equals("OVERLAY2")) {
            return !this.f19692q.isEmpty();
        }
        return true;
    }

    public RemoteViews b(Context context, PushNotificationData pushNotificationData) {
        String subStyle = pushNotificationData.getOverlayStyle().getSubStyle() != null ? pushNotificationData.getOverlayStyle().getSubStyle() : "";
        subStyle.getClass();
        return !subStyle.equals("OVERLAY2") ? !subStyle.equals("OVERLAY3") ? a(a(context, R.layout.overlay_layout), context, pushNotificationData) : a(a(context, R.layout.overlay_layout), pushNotificationData) : b(a(context, R.layout.overlay_half_layout), context, pushNotificationData);
    }

    public RemoteViews c(Context context, PushNotificationData pushNotificationData) {
        RemoteViews a6 = this.n.a(context, pushNotificationData, this.f19728h.longValue(), R.layout.overlay_layout);
        a6.setOnClickPendingIntent(R.id.we_notification_container, PendingIntentFactory.constructPushClickPendingIntent(context, pushNotificationData, pushNotificationData.getPrimeCallToAction(), true));
        this.n.b(a6, 2);
        this.n.a(a6, 2);
        if (this.l) {
            f(a6, context);
        } else {
            d(a6);
        }
        a(a6, context);
        if (pushNotificationData.getBackgroundColor() != Color.parseColor("#00000000")) {
            a6.setInt(R.id.we_notification_container, "setBackgroundColor", pushNotificationData.getBackgroundColor());
        }
        this.n.a(a6, this.f19690o, pushNotificationData, context);
        a6.setViewVisibility(R.id.we_notification_collapsed_bg_image, 8);
        a6.setViewVisibility(R.id.large_icon, 8);
        if (Boolean.FALSE.equals(pushNotificationData.getOverlayStyle().getAppNameVisibility())) {
            a6.setViewVisibility(R.id.top_base_layout, 8);
        }
        return a6;
    }

    @Override // com.webengage.sdk.android.actions.render.k
    public void d() {
    }

    @Override // com.webengage.sdk.android.actions.render.k
    public void g() {
    }

    @Override // com.webengage.sdk.android.actions.render.k
    public boolean i() {
        boolean m6 = m();
        String stringFromHtml = PushUtils.getStringFromHtml(this.f19723b.getTitle());
        String stringFromHtml2 = PushUtils.getStringFromHtml(this.f19723b.getContentText());
        if (m6 || !TextUtils.isEmpty(stringFromHtml) || !TextUtils.isEmpty(stringFromHtml2)) {
            return true;
        }
        a(this.f19722a, WebEngageConstant.c.INVALID_PUSH_CONTENT);
        return false;
    }

    @Override // com.webengage.sdk.android.actions.render.k
    public void j() {
    }

    @Override // com.webengage.sdk.android.actions.render.k, com.webengage.sdk.android.callbacks.CustomPushRender
    public boolean onRender(Context context, PushNotificationData pushNotificationData) {
        if (!d(context, pushNotificationData)) {
            return false;
        }
        k();
        a(context);
        this.f19693r = this.n.a(this.f19690o);
        b(context);
        this.n.a(this.f19693r, context, pushNotificationData.getVariationId().hashCode());
        return true;
    }

    @Override // com.webengage.sdk.android.actions.render.k, com.webengage.sdk.android.callbacks.CustomPushRerender
    public boolean onRerender(Context context, PushNotificationData pushNotificationData, Bundle bundle) {
        if (!d(context, pushNotificationData)) {
            return false;
        }
        a(context);
        this.f19693r = this.n.a(this.f19690o);
        b(context);
        this.n.a(this.f19693r, context, pushNotificationData.getVariationId().hashCode());
        return true;
    }

    private RemoteViews a(RemoteViews remoteViews, Context context, PushNotificationData pushNotificationData) {
        if (this.f19696u.booleanValue()) {
            c(remoteViews, context);
            a(remoteViews, context);
        } else {
            d(remoteViews, context);
        }
        this.n.b(remoteViews, 1);
        this.n.a(remoteViews, 1);
        if (pushNotificationData.getBackgroundColor() != Color.parseColor("#00000000")) {
            remoteViews.setInt(R.id.we_notification_container, "setBackgroundColor", pushNotificationData.getBackgroundColor());
        }
        if (Boolean.FALSE.equals(pushNotificationData.getOverlayStyle().getAppNameVisibility())) {
            remoteViews.setViewVisibility(R.id.top_base_layout, 8);
        }
        remoteViews.setViewVisibility(R.id.large_icon, 8);
        return remoteViews;
    }

    private RemoteViews b(RemoteViews remoteViews, Context context, PushNotificationData pushNotificationData) {
        if (this.f19696u.booleanValue()) {
            b(remoteViews, context);
        } else {
            e(remoteViews, context);
        }
        if (pushNotificationData.getBackgroundColor() != Color.parseColor("#00000000")) {
            remoteViews.setInt(R.id.we_notification_container, "setBackgroundColor", pushNotificationData.getBackgroundColor());
        }
        if (Boolean.FALSE.equals(pushNotificationData.getOverlayStyle().getAppNameVisibility())) {
            remoteViews.setViewVisibility(R.id.top_base_layout, 8);
        }
        remoteViews.setViewVisibility(R.id.large_icon, 8);
        this.n.b(remoteViews, 1);
        this.n.a(remoteViews, 1);
        remoteViews.setViewVisibility(R.id.push_base_margin_view, 0);
        return remoteViews;
    }

    private void c(RemoteViews remoteViews) {
        remoteViews.setViewVisibility(R.id.we_notification_expanded_bg_image, 8);
        remoteViews.setViewVisibility(R.id.we_notification_expanded_view_flipper, 8);
        remoteViews.setViewVisibility(R.id.expanded_image_container, 8);
    }

    private void d(RemoteViews remoteViews) {
        remoteViews.setViewVisibility(R.id.we_notification_collapsed_bg_image, 8);
        remoteViews.setViewVisibility(R.id.collapsed_view_flipper, 8);
        if (this.f19691p.isEmpty() || this.f19691p.get(0) == null) {
            c(remoteViews);
        } else {
            a(this.f19691p.get(0), remoteViews, R.id.we_notification_expanded_bg_image);
            remoteViews.setViewVisibility(R.id.expanded_image_container, 0);
        }
    }

    private RemoteViews a(RemoteViews remoteViews, PushNotificationData pushNotificationData) {
        remoteViews.setViewVisibility(R.id.we_notification_expanded_bg_image, 4);
        remoteViews.setViewVisibility(R.id.we_notification_half_image, 8);
        remoteViews.setViewVisibility(R.id.we_notification_collapsed_bg_image, 8);
        remoteViews.setViewVisibility(R.id.large_icon, 0);
        this.n.b(remoteViews, 1);
        this.n.a(remoteViews, 1);
        remoteViews.setViewVisibility(R.id.push_base_margin_view, 0);
        if (pushNotificationData.getBackgroundColor() != Color.parseColor("#00000000")) {
            remoteViews.setInt(R.id.we_notification_container, "setBackgroundColor", pushNotificationData.getBackgroundColor());
        }
        if (Boolean.FALSE.equals(pushNotificationData.getOverlayStyle().getAppNameVisibility())) {
            remoteViews.setViewVisibility(R.id.top_base_layout, 8);
        }
        return remoteViews;
    }

    private void b(Context context) {
        this.f19693r = this.f19690o.setCustomBigContentView(c(context, this.f19723b)).build();
    }

    private void c(RemoteViews remoteViews, Context context) {
        int i;
        if (this.f19692q.isEmpty()) {
            remoteViews.setViewVisibility(R.id.we_notification_collapsed_bg_image, 8);
            i = R.id.collapsed_view_flipper;
        } else {
            this.f19694s.a(remoteViews, this.f19692q, context, R.id.collapsed_view_flipper);
            remoteViews.setViewVisibility(R.id.we_notification_expanded_view_flipper, 0);
            i = R.id.we_notification_expanded_bg_image;
        }
        remoteViews.setViewVisibility(i, 8);
    }

    private void d(RemoteViews remoteViews, Context context) {
        remoteViews.setViewVisibility(R.id.we_notification_expanded_bg_image, 4);
        remoteViews.setViewVisibility(R.id.we_notification_expanded_view_flipper, 8);
        remoteViews.setViewVisibility(R.id.we_notification_collapsed_bg_image, 0);
        a(remoteViews, R.id.we_notification_collapsed_bg_image, context);
        remoteViews.setViewVisibility(R.id.push_base_margin_view, 0);
    }

    private List<Bitmap> a(Context context, String str, String str2) {
        ArrayList<Bitmap> a6;
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("accept", WENetworkUtil.getAcceptHeadersForPushImages(str));
                InputStream inputStream = null;
                try {
                    Map<String, Object> makeRequest = WENetworkUtil.makeRequest(context, new RequestObject.Builder(str, RequestMethod.GET, context).setCachePolicy(6).b("landscape").setHeaders(hashMap).build(), true, true);
                    InputStream inputStream2 = (InputStream) makeRequest.get("data");
                    try {
                        if (WebEngageConstant.IMAGE_GIF_TYPE.equals(makeRequest.containsKey("content-type") ? (String) makeRequest.get("content-type") : "")) {
                            if (str2.equals("expanded")) {
                                WEGifHelper wEGifHelper = new WEGifHelper();
                                this.f19695t = wEGifHelper;
                                a6 = wEGifHelper.a(inputStream2);
                                this.l = true;
                            } else {
                                WEGifHelper wEGifHelper2 = new WEGifHelper();
                                this.f19694s = wEGifHelper2;
                                a6 = wEGifHelper2.a(inputStream2);
                                this.f19696u = Boolean.TRUE;
                            }
                            if (a6 != null) {
                                arrayList.addAll(a6);
                            }
                        } else {
                            Bitmap a7 = this.n.a(inputStream2);
                            if (a7 != null) {
                                arrayList.add(a7);
                            }
                        }
                        inputStream2.close();
                        return arrayList;
                    } catch (Exception e6) {
                        e = e6;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e7) {
                                e7.printStackTrace();
                            }
                        }
                        e.printStackTrace();
                        return arrayList;
                    }
                } catch (Exception e8) {
                    e = e8;
                }
            } catch (Exception e9) {
                Logger.e("WebEngage", "Overlay renderer can not load " + str2 + " image with exception ->" + e9);
            }
        }
        return arrayList;
    }

    private void b(RemoteViews remoteViews, Context context) {
        if (this.f19692q.isEmpty()) {
            remoteViews.setViewVisibility(R.id.we_notification_half_image, 8);
            remoteViews.setViewVisibility(R.id.collapsed_half_view_flipper, 8);
        } else {
            this.f19694s.a(remoteViews, this.f19692q, context, R.id.collapsed_half_view_flipper);
            remoteViews.setViewVisibility(R.id.we_notification_half_image, 8);
            remoteViews.setViewVisibility(R.id.collapsed_half_view_flipper, 0);
        }
    }

    private boolean d(Context context, PushNotificationData pushNotificationData) {
        Notification.Builder builder;
        if (this.n == null) {
            this.n = new g();
        }
        if (this.f19728h == null) {
            this.f19728h = Long.valueOf(System.currentTimeMillis());
        }
        this.f19723b = pushNotificationData;
        this.f19691p = new ArrayList();
        this.f19692q = new ArrayList();
        this.f19722a = context;
        this.f19726e = new ArrayList();
        a(pushNotificationData, context);
        if (!i()) {
            return false;
        }
        String a6 = this.n.a(pushNotificationData, context);
        int i = Build.VERSION.SDK_INT;
        this.f19690o = i >= 26 ? E2.n.a(context, a6) : new Notification.Builder(context);
        this.n.a(this.f19690o, pushNotificationData, context);
        if (pushNotificationData.getAutoDismissTime() != null) {
            e();
        }
        if (i < 26) {
            return true;
        }
        long j6 = this.f19730k;
        if (j6 == -1) {
            return true;
        }
        if (this.f19728h != null) {
            builder = this.f19690o;
            j6 -= System.currentTimeMillis() - this.f19728h.longValue();
        } else {
            builder = this.f19690o;
        }
        builder.setTimeoutAfter(j6);
        return true;
    }

    private void a(Context context) {
        this.f19690o.setCustomContentView(b(context, this.f19723b));
    }

    private void a(RemoteViews remoteViews, int i, Context context) {
        if (this.f19692q.isEmpty() || this.f19692q.get(0) == null) {
            remoteViews.setViewVisibility(i, 8);
        } else {
            a(this.f19692q.get(0), remoteViews, i);
            a(remoteViews, context);
        }
    }

    private void a(RemoteViews remoteViews, Context context) {
        if (Build.VERSION.SDK_INT < 31 || context.getApplicationInfo().targetSdkVersion < 31) {
            return;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.we_push_content_margin_colorbg);
        remoteViews.setViewPadding(R.id.custom_head_container, dimensionPixelSize, 0, dimensionPixelSize, 0);
    }

    private void a(PushNotificationData pushNotificationData, Context context) {
        if (pushNotificationData.getOverlayStyle() != null && !TextUtils.isEmpty(pushNotificationData.getOverlayStyle().getExpandedImageUrl())) {
            this.f19691p.addAll(a(context, pushNotificationData.getOverlayStyle().getExpandedImageUrl(), "expanded"));
        }
        if (pushNotificationData.getOverlayStyle() == null || TextUtils.isEmpty(pushNotificationData.getOverlayStyle().getCollapsedImageUrl())) {
            return;
        }
        this.f19692q.addAll(a(context, pushNotificationData.getOverlayStyle().getCollapsedImageUrl(), "collapsed"));
    }
}
