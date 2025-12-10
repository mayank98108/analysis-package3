package com.webengage.sdk.android.actions.render;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.widget.RemoteViews;
import com.google.logging.type.LogSeverity;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.PendingIntentFactory;
import com.webengage.sdk.android.PushUtils;
import com.webengage.sdk.android.R;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.actions.render.CallToAction;
import com.webengage.sdk.android.j2;
import com.webengage.sdk.android.l1;
import com.webengage.sdk.android.n0;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.htmlspanner.WEHtmlParserInterface;
import com.webengage.sdk.android.utils.http.RequestMethod;
import com.webengage.sdk.android.utils.http.RequestObject;
import com.webengage.sdk.android.utils.http.WENetworkUtil;
import com.webengage.sdk.android.v1;
import com.webengage.sdk.android.y3;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.internal.ws.RealWebSocket;
import org.json.JSONException;

/* loaded from: classes4.dex */
public abstract class k {

    /* renamed from: c, reason: collision with root package name */
    protected int f19724c;

    /* renamed from: h, reason: collision with root package name */
    protected Long f19728h;

    /* renamed from: a, reason: collision with root package name */
    protected Context f19722a = null;

    /* renamed from: b, reason: collision with root package name */
    protected PushNotificationData f19723b = null;

    /* renamed from: d, reason: collision with root package name */
    protected boolean f19725d = false;

    /* renamed from: e, reason: collision with root package name */
    protected List<Bitmap> f19726e = null;

    /* renamed from: f, reason: collision with root package name */
    protected Notification.Builder f19727f = null;
    protected RemoteViews g = null;
    private boolean i = false;

    /* renamed from: j, reason: collision with root package name */
    private boolean f19729j = false;

    /* renamed from: k, reason: collision with root package name */
    protected long f19730k = -1;
    protected boolean l = false;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f19731m = true;

    private RemoteViews b(RemoteViews remoteViews) {
        remoteViews.setViewVisibility(R.id.app_name_native, 8);
        remoteViews.setViewVisibility(R.id.custom_summary_native, 8);
        remoteViews.setViewVisibility(R.id.custom_notification_time_native, 8);
        remoteViews.setViewVisibility(R.id.custom_title_native, 8);
        remoteViews.setViewVisibility(R.id.custom_message_native, 8);
        return remoteViews;
    }

    private RemoteViews f() {
        RemoteViews h4 = h();
        h4.setViewVisibility(R.id.push_base_margin_view, 0);
        h4.setTextViewText(R.id.custom_title, new WEHtmlParserInterface().fromHtml(this.f19723b.getTitle()));
        h4.setTextViewText(R.id.custom_message, new WEHtmlParserInterface().fromHtml(this.f19723b.getContentText()));
        h4.setTextViewText(R.id.custom_title_native, new WEHtmlParserInterface().fromHtml(this.f19723b.getTitle()));
        h4.setTextViewText(R.id.custom_message_native, new WEHtmlParserInterface().fromHtml(this.f19723b.getContentText()));
        if (TextUtils.isEmpty(this.f19723b.getContentSummary())) {
            h4.setViewVisibility(R.id.custom_summary, 8);
            h4.setViewVisibility(R.id.custom_summary_native, 8);
        } else {
            h4.setTextViewText(R.id.custom_summary, new WEHtmlParserInterface().fromHtml(this.f19723b.getContentSummary()));
            h4.setTextViewText(R.id.custom_summary_native, new WEHtmlParserInterface().fromHtml(this.f19723b.getContentSummary()));
        }
        h4.setImageViewResource(R.id.small_icon, this.f19723b.getSmallIcon());
        if (this.f19728h == null) {
            this.f19728h = Long.valueOf(System.currentTimeMillis());
        }
        String format = DateFormat.getTimeFormat(this.f19722a).format(new Date());
        h4.setTextViewText(R.id.custom_notification_time, format);
        h4.setTextViewText(R.id.custom_notification_time_native, format);
        if (this.i) {
            a(h4);
            return h4;
        }
        b(h4);
        return h4;
    }

    public Bitmap a(InputStream inputStream) {
        String str;
        if (inputStream == null) {
            return null;
        }
        try {
            return BitmapFactory.decodeStream(inputStream);
        } catch (Exception e6) {
            e = e6;
            str = "Exception while decoding input stream to bitmap.";
            Logger.e("WebEngage", str, e);
            return null;
        } catch (OutOfMemoryError e7) {
            e = e7;
            str = "Error while decoding input stream to bitmap.";
            Logger.e("WebEngage", str, e);
            return null;
        }
    }

    public void c() {
        Notification.Builder builder;
        Notification.Builder builder2;
        String channelId = this.f19723b.getChannelId();
        String a6 = j2.a();
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            if (channelId == null || !j2.b(channelId, this.f19722a)) {
                channelId = a6;
            }
            builder = E2.n.a(this.f19722a, channelId);
        } else {
            builder = new Notification.Builder(this.f19722a);
        }
        this.f19727f = builder;
        this.f19727f.setVisibility(0);
        this.f19727f.setSmallIcon(this.f19723b.getSmallIcon());
        if (this.f19725d || this.i) {
            this.f19727f.setCustomContentView(f());
        }
        this.f19727f.setContentTitle(new WEHtmlParserInterface().fromHtml(this.f19723b.getTitle())).setContentText(new WEHtmlParserInterface().fromHtml(this.f19723b.getContentText()));
        if (this.f19723b.getContentSummary() != null) {
            this.f19727f.setSubText(new WEHtmlParserInterface().fromHtml(this.f19723b.getContentSummary()));
        }
        if (this.f19723b.getLargeIcon() != null) {
            this.f19727f.setLargeIcon(this.f19723b.getLargeIcon());
        } else {
            Notification.Builder builder3 = this.f19727f;
            Context context = this.f19722a;
            builder3.setLargeIcon(Icon.createWithResource(context, context.getApplicationInfo().icon));
        }
        if (this.f19723b.isSticky()) {
            this.f19727f.setOngoing(true);
        }
        if (i >= 26) {
            long j6 = this.f19730k;
            if (j6 != -1) {
                if (this.f19728h != null) {
                    builder2 = this.f19727f;
                    j6 -= System.currentTimeMillis() - this.f19728h.longValue();
                } else {
                    builder2 = this.f19727f;
                }
                builder2.setTimeoutAfter(j6);
            }
        }
    }

    public abstract void d();

    public void e() {
        if (this.f19723b.getAutoDismissTime().split(":").length == 2) {
            try {
                this.f19730k = ((Integer.parseInt(r0[0]) * 60) + Integer.parseInt(r0[1])) * RealWebSocket.CANCEL_AFTER_CLOSE_MILLIS;
                return;
            } catch (NumberFormatException unused) {
            }
        }
        Logger.e("WebEngage", "Could not parse auto dismiss time");
    }

    public abstract void g();

    public RemoteViews h() {
        RemoteViews remoteViews = new RemoteViews(this.f19722a.getPackageName(), R.layout.push_base);
        if (this.f19722a.getApplicationInfo().targetSdkVersion >= 24) {
            if (this.f19729j) {
                remoteViews.setViewVisibility(R.id.custom_small_head_container, 8);
            } else {
                remoteViews.setViewVisibility(R.id.custom_small_head_container, 0);
                int smallIcon = this.f19723b.getSmallIcon();
                if (smallIcon != -1) {
                    remoteViews.setImageViewResource(R.id.small_icon, smallIcon);
                } else {
                    int i = R.id.small_icon;
                    Context context = this.f19722a;
                    remoteViews.setImageViewIcon(i, Icon.createWithResource(context, context.getApplicationInfo().icon));
                }
                String appName = this.f19723b.getAppName();
                if (appName != null) {
                    remoteViews.setTextViewText(R.id.app_name, appName);
                    remoteViews.setTextViewText(R.id.app_name_native, appName);
                }
                if (this.f19728h == null) {
                    this.f19728h = Long.valueOf(System.currentTimeMillis());
                }
                this.f19727f.setWhen(this.f19728h.longValue());
                String format = DateFormat.getTimeFormat(this.f19722a).format(new Date());
                remoteViews.setTextViewText(R.id.custom_notification_time, format);
                remoteViews.setTextViewText(R.id.custom_notification_time_native, format);
            }
            if (this.f19729j) {
                remoteViews.setViewPadding(R.id.custom_head_container, this.i ? this.f19722a.getResources().getDimensionPixelSize(R.dimen.we_push_content_margin_colorbg) : 0, 0, 0, 0);
            }
            if (this.i) {
                remoteViews.setInt(R.id.push_base_container, "setBackgroundColor", this.f19723b.getBackgroundColor());
            }
        } else {
            remoteViews.setViewVisibility(R.id.custom_small_head_container, 8);
        }
        if (this.f19723b.getLargeIcon() != null) {
            a(this.f19723b.getLargeIcon(), remoteViews, R.id.custom_icon);
        } else {
            int i3 = R.id.custom_icon;
            Context context2 = this.f19722a;
            remoteViews.setImageViewIcon(i3, Icon.createWithResource(context2, context2.getApplicationInfo().icon));
        }
        int dimensionPixelSize = this.f19722a.getResources().getDimensionPixelSize(R.dimen.we_push_content_margin_colorbg);
        if (this.i) {
            remoteViews.setViewPadding(R.id.custom_icon, 0, dimensionPixelSize, dimensionPixelSize, 0);
        }
        remoteViews.setViewVisibility(R.id.push_base_margin_view, 8);
        return remoteViews;
    }

    public boolean i() {
        String stringFromHtml = PushUtils.getStringFromHtml(this.f19723b.getTitle());
        String stringFromHtml2 = PushUtils.getStringFromHtml(this.f19723b.getContentText());
        if (!this.f19726e.isEmpty() || !TextUtils.isEmpty(stringFromHtml) || !TextUtils.isEmpty(stringFromHtml2)) {
            return true;
        }
        a(this.f19722a, WebEngageConstant.c.INVALID_PUSH_CONTENT);
        return false;
    }

    public abstract void j();

    public void k() {
        String largeIconUrl;
        InputStream inputStream;
        if (this.f19723b.getLargeIconUrl() == null || (largeIconUrl = this.f19723b.getLargeIconUrl()) == null) {
            return;
        }
        try {
            inputStream = (InputStream) WENetworkUtil.makeRequest(this.f19722a, new RequestObject.Builder(largeIconUrl, RequestMethod.GET, this.f19722a).setCachePolicy(2).b("large_icon").setHeaders(androidx.appcompat.view.a.d("accept", "image/webp")).build(), true, true).get("data");
            try {
                Bitmap a6 = a(inputStream);
                if (a6 != null) {
                    this.f19723b.setLargerIcon(a6);
                }
                inputStream.close();
            } catch (Exception unused) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                this.f19723b.createLargeIconFromAsset(this.f19722a);
            }
        } catch (Exception unused2) {
            inputStream = null;
        }
    }

    public void l() {
        Notification build = this.f19727f.build();
        this.f19727f.setShowWhen(true);
        RemoteViews remoteViews = this.g;
        if (remoteViews != null) {
            build = this.f19727f.setCustomBigContentView(remoteViews).build();
        }
        if (this.f19723b.getAccentColor() != -1) {
            build.color = this.f19723b.getAccentColor();
        }
        build.flags |= 24;
        NotificationManager notificationManager = (NotificationManager) this.f19722a.getSystemService("notification");
        try {
            notificationManager.notify(this.f19724c, build);
        } catch (SecurityException unused) {
            build.defaults = 5;
            notificationManager.notify(this.f19724c, build);
        }
    }

    public boolean onRender(Context context, PushNotificationData pushNotificationData) {
        a(context, pushNotificationData);
        g();
        j();
        boolean i = i();
        this.f19731m = i;
        if (!i) {
            return false;
        }
        k();
        c();
        d();
        a();
        l();
        return true;
    }

    public boolean onRerender(Context context, PushNotificationData pushNotificationData, Bundle bundle) {
        if (bundle != null) {
            this.f19728h = Long.valueOf(bundle.getLong("when"));
        }
        a(context, pushNotificationData);
        k();
        j();
        c();
        d();
        a();
        l();
        return true;
    }

    private RemoteViews a(RemoteViews remoteViews) {
        remoteViews.setViewVisibility(R.id.app_name, 8);
        remoteViews.setViewVisibility(R.id.custom_summary, 8);
        remoteViews.setViewVisibility(R.id.custom_notification_time, 8);
        remoteViews.setViewVisibility(R.id.custom_title, 8);
        remoteViews.setViewVisibility(R.id.custom_message, 8);
        return remoteViews;
    }

    public boolean b() {
        List<CallToAction> callToActions = this.f19723b.getCallToActions();
        if (callToActions == null || callToActions.size() <= 0) {
            return false;
        }
        for (CallToAction callToAction : callToActions) {
            if (!callToAction.isPrimeAction() && callToAction.isNative()) {
                return true;
            }
        }
        return false;
    }

    public InputStream a(RequestObject requestObject) {
        InputStream inputStream;
        Exception e6;
        Map<String, Object> makeRequest;
        InputStream inputStream2 = null;
        for (int i = 0; i < 5; i++) {
            try {
                makeRequest = WENetworkUtil.makeRequest(this.f19722a, requestObject, true, true);
                inputStream = (InputStream) makeRequest.get("data");
            } catch (Exception e7) {
                inputStream = inputStream2;
                e6 = e7;
            }
            try {
                inputStream.close();
                int intValue = ((Integer) makeRequest.get("status")).intValue();
                if (intValue >= 400 || intValue == 200 || intValue == 304) {
                    return inputStream;
                }
            } catch (Exception e8) {
                e6 = e8;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e9) {
                        e9.printStackTrace();
                    }
                }
                e6.printStackTrace();
                inputStream2 = inputStream;
            }
            inputStream2 = inputStream;
        }
        return inputStream2;
    }

    private void a() {
        int i;
        List<CallToAction> callToActions = this.f19723b.getCallToActions();
        if (callToActions != null && callToActions.size() > 0) {
            int i3 = 0;
            for (CallToAction callToAction : callToActions) {
                if (callToAction.isPrimeAction()) {
                    this.f19727f.setContentIntent(PendingIntentFactory.constructPushClickPendingIntent(this.f19722a, this.f19723b, callToAction, true));
                } else if (callToAction.isNative()) {
                    PendingIntent constructPushClickPendingIntent = PendingIntentFactory.constructPushClickPendingIntent(this.f19722a, this.f19723b, callToAction, true);
                    try {
                        if (callToAction.getType() != null && callToAction.getType().equals(CallToAction.TYPE.CUSTOM) && callToAction.getCustomActionJSON() != null && "dismiss".equals(callToAction.getCustomActionJSON().getString("at"))) {
                            constructPushClickPendingIntent = PendingIntentFactory.constructPushDeletePendingIntent(this.f19722a, this.f19723b);
                        }
                    } catch (JSONException unused) {
                    }
                    if (this.f19725d || this.i || this.l) {
                        if (this.g != null && ((!WebEngageConstant.STYLE.PROGRESS_BAR.equals(this.f19723b.getStyle()) && !WebEngageConstant.STYLE.TIMER.equals(this.f19723b.getStyle()) && !WebEngageConstant.STYLE.BIG_TIMER.equals(this.f19723b.getStyle())) || this.l)) {
                            i3++;
                            if (i3 != 1) {
                                i = i3 != 2 ? i3 != 3 ? -1 : R.id.action3_native : R.id.action2_native;
                            } else {
                                int i6 = Build.VERSION.SDK_INT;
                                if (i6 <= 27) {
                                    this.g.setInt(R.id.action_list, "setBackgroundColor", Color.parseColor("#e8e8e8"));
                                }
                                if (this.f19722a.getApplicationInfo().targetSdkVersion >= 31 && i6 >= 31) {
                                    this.g.setViewPadding(R.id.actions, this.f19722a.getResources().getDimensionPixelSize(R.dimen.we_push_content_margin_colorbg), 0, 0, 0);
                                    this.g.setViewLayoutHeight(R.id.actions, this.f19722a.getResources().getDimension(R.dimen.we_push_action_list_height_template), 0);
                                }
                                this.g.setViewVisibility(R.id.action_list, 0);
                                i = R.id.action1_native;
                            }
                            if (i != -1) {
                                this.g.setViewVisibility(i, 0);
                                this.g.setTextViewText(i, new WEHtmlParserInterface().fromHtml(callToAction.getText()));
                                this.g.setOnClickPendingIntent(i, constructPushClickPendingIntent);
                            }
                        }
                    } else {
                        this.f19727f.addAction(new Notification.Action.Builder((Icon) null, new WEHtmlParserInterface().fromHtml(callToAction.getText()), constructPushClickPendingIntent).build());
                    }
                }
            }
        }
        this.f19727f.setDeleteIntent(PendingIntentFactory.constructPushDeletePendingIntent(this.f19722a, this.f19723b));
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 26) {
            int[] iArr = {-2, -1, 0, 1, 2};
            if (5 < this.f19723b.getPriority() + 2) {
                this.f19727f.setPriority(iArr[this.f19723b.getPriority() + 2]);
            }
        }
        if (i7 < 26) {
            if (this.f19723b.getVibrateFlag() && v1.a("android.permission.VIBRATE", this.f19722a)) {
                this.f19727f.setDefaults(2);
            }
            if (this.f19723b.getSound() != null) {
                this.f19727f.setSound(this.f19723b.getSound());
            }
            if (this.f19723b.getLedColor() != 0) {
                this.f19727f.setLights(this.f19723b.getLedColor(), LogSeverity.ERROR_VALUE, 1000);
            }
        }
    }

    private void a(Context context, PushNotificationData pushNotificationData) {
        this.f19722a = context.getApplicationContext();
        this.f19723b = pushNotificationData;
        this.f19724c = pushNotificationData.getVariationId().hashCode();
        this.f19726e = new ArrayList();
        Bundle customData = pushNotificationData.getCustomData();
        this.f19725d = customData != null && customData.containsKey("we_push_custom") && Boolean.parseBoolean(customData.getString("we_push_custom"));
        if (pushNotificationData.getBackgroundColor() != Color.parseColor("#00000000")) {
            this.i = true;
        }
        if (Build.VERSION.SDK_INT >= 31 && context.getApplicationInfo().targetSdkVersion >= 31) {
            this.f19729j = true;
        }
        if (pushNotificationData.getAutoDismissTime() != null) {
            e();
        }
    }

    public void a(Context context, WebEngageConstant.c cVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("error_code", Integer.valueOf(cVar.a()));
        hashMap.put("reason", cVar.toString());
        hashMap.put("error_message", cVar.b());
        hashMap.put("amplified", Boolean.valueOf(this.f19723b.isAmplified()));
        HashMap hashMap2 = new HashMap();
        hashMap2.put("experiment_id", this.f19723b.getExperimentId());
        hashMap2.put("id", this.f19723b.getVariationId());
        WebEngage.startService(l1.a(y3.f20433c, n0.b("push_notification_failed", hashMap2, hashMap, null, context), context), context);
    }

    public void a(Bitmap bitmap, Icon icon, RemoteViews remoteViews, int i) {
        remoteViews.setImageViewIcon(i, icon);
    }

    public void a(Bitmap bitmap, RemoteViews remoteViews, int i) {
        remoteViews.setImageViewIcon(i, Icon.createWithBitmap(bitmap));
    }
}
