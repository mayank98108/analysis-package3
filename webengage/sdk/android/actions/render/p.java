package com.webengage.sdk.android.actions.render;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.widget.RemoteViews;
import com.mobile.gro247.utility.DateUtils;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.PushUtils;
import com.webengage.sdk.android.R;
import com.webengage.sdk.android.actions.render.PushNotificationData;
import com.webengage.sdk.android.callbacks.CustomPushRender;
import com.webengage.sdk.android.callbacks.CustomPushRerender;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.htmlspanner.WEHtmlParserInterface;
import com.webengage.sdk.android.v1;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import okhttp3.internal.ws.RealWebSocket;

/* loaded from: classes4.dex */
public class p extends k implements CustomPushRender, CustomPushRerender {
    private long n = 0;

    /* renamed from: o, reason: collision with root package name */
    long f19762o = 0;

    /* renamed from: p, reason: collision with root package name */
    g f19763p = null;

    private void a(RemoteViews remoteViews, int i) {
        this.f19763p.a(remoteViews, Integer.valueOf(this.f19723b.getTimerStyleData().getTimerColor()), i);
    }

    private void m() {
        StringBuilder sb;
        String str;
        PushNotificationData.TimerStyle timerStyleData = this.f19723b.getTimerStyleData();
        if (timerStyleData.getFutureTime() != null && !timerStyleData.getFutureTime().isEmpty()) {
            String futureTime = timerStyleData.getFutureTime();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtils.DATE_FORMAT, Locale.US);
            try {
                TimeZone timeZone = PushUtils.getTimeZone(this.f19723b);
                Objects.requireNonNull(timeZone);
                simpleDateFormat.setTimeZone(timeZone);
                this.n = simpleDateFormat.parse(futureTime).getTime();
                return;
            } catch (Exception unused) {
                a(this.f19722a, WebEngageConstant.c.UNKNOWN_SDK_FAILURE);
                sb = new StringBuilder();
                str = "Could not parse futureTime format, push with experimentId = ";
            }
        } else if (timerStyleData.getDuration() == null || timerStyleData.getDuration().isEmpty()) {
            a(this.f19722a, WebEngageConstant.c.UNKNOWN_SDK_FAILURE);
            sb = new StringBuilder();
            str = "FutureTime & Duration not found, push with experimentId = ";
        } else {
            String[] split = timerStyleData.getDuration().split(":");
            if (split.length == 2) {
                try {
                    this.n = (((Integer.parseInt(split[0]) * 60) + Integer.parseInt(split[1])) * RealWebSocket.CANCEL_AFTER_CLOSE_MILLIS) + this.f19728h.longValue();
                    return;
                } catch (NumberFormatException unused2) {
                    a(this.f19722a, WebEngageConstant.c.UNKNOWN_SDK_FAILURE);
                    sb = new StringBuilder();
                }
            } else {
                a(this.f19722a, WebEngageConstant.c.UNKNOWN_SDK_FAILURE);
                sb = new StringBuilder();
            }
            str = "Could not parse duration format, push with experimentId = ";
        }
        sb.append(str);
        sb.append(this.f19723b.getExperimentId());
        sb.append(" will not render");
        Logger.e("WebEngage", sb.toString());
    }

    private RemoteViews n() {
        RemoteViews a6 = this.f19763p.a(this.f19722a, this.f19723b, this.f19728h.longValue(), R.layout.timer_push_base);
        this.f19763p.b(a6, 1);
        this.f19763p.a(a6, 2);
        a6.setViewVisibility(R.id.custom_base_container, 0);
        PushNotificationData.TimerStyle timerStyleData = this.f19723b.getTimerStyleData();
        if (!WebEngageConstant.STYLE.TIMER.equals(this.f19723b.getStyle()) && !WebEngageConstant.STYLE.PROGRESS_BAR.equals(this.f19723b.getStyle())) {
            return a6;
        }
        a6.setViewVisibility(R.id.large_icon, 8);
        a6.setViewVisibility(R.id.we_notification_timer, 0);
        a(timerStyleData, a6);
        return a6;
    }

    private void o() {
        Intent intent = new Intent(this.f19722a, (Class<?>) TimerService.class);
        intent.setAction("com.webengage.sdk.android.intent.PROGRESS_BAR");
        intent.putExtra("data", this.f19723b.getPushPayloadJSON().toString());
        intent.putExtra("when", this.f19728h);
        intent.putExtra("epochTime", this.n);
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f19722a.startForegroundService(intent);
            } else {
                this.f19722a.startService(intent);
            }
        } catch (Exception unused) {
            this.f19763p.a(this.f19722a, this.f19723b, this.f19728h.longValue(), this.n, true);
        }
    }

    @Override // com.webengage.sdk.android.actions.render.k
    public void c() {
        Notification.Builder builder;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            builder = E2.n.a(this.f19722a, this.f19763p.a(this.f19723b, this.f19722a));
        } else {
            builder = new Notification.Builder(this.f19722a);
        }
        this.f19727f = builder;
        this.f19727f.setSmallIcon(this.f19723b.getSmallIcon());
        if (this.f19723b.getContentSummary() != null) {
            this.f19727f.setSubText(new WEHtmlParserInterface().fromHtml(this.f19723b.getContentSummary()));
        }
        RemoteViews a6 = this.f19763p.a(this.f19722a, this.f19723b, this.f19728h.longValue(), R.layout.timer_push_base);
        PushNotificationData.TimerStyle timerStyleData = this.f19723b.getTimerStyleData();
        this.f19763p.b(a6, 1);
        this.f19763p.a(a6, 1);
        if (timerStyleData != null) {
            if (WebEngageConstant.STYLE.TIMER.equals(this.f19723b.getStyle()) || WebEngageConstant.STYLE.PROGRESS_BAR.equals(this.f19723b.getStyle())) {
                if (WebEngageConstant.STYLE.PROGRESS_BAR.equals(this.f19723b.getStyle())) {
                    a6.setViewVisibility(R.id.custom_message, 8);
                    a6.setViewVisibility(R.id.custom_message_native, 8);
                }
                a(timerStyleData, a6);
            } else {
                a6.setViewVisibility(R.id.large_icon, 8);
                a6.setViewVisibility(R.id.we_notification_big_timer_collapsed, 0);
                a(a6, R.id.we_notification_big_timer_collapsed);
                if (i >= 26 && this.n - System.currentTimeMillis() > 0) {
                    this.f19727f.setTimeoutAfter(this.n - System.currentTimeMillis());
                }
                this.f19763p.a(a6, this.n, R.id.we_notification_big_timer_collapsed);
            }
        }
        this.f19727f.setCustomContentView(a6);
        this.f19727f.setContentTitle(new WEHtmlParserInterface().fromHtml(this.f19723b.getTitle())).setContentText(new WEHtmlParserInterface().fromHtml(this.f19723b.getContentText()));
        if (this.f19723b.isSticky()) {
            this.f19727f.setOngoing(true);
        }
        this.f19727f.setVisibility(0);
    }

    @Override // com.webengage.sdk.android.actions.render.k
    public void d() {
        RemoteViews remoteViews;
        if (this.f19723b.getStyle() == null || this.f19723b.getTimerStyleData() == null) {
            return;
        }
        this.f19727f.setWhen(this.f19728h.longValue());
        this.g = n();
        if (WebEngageConstant.STYLE.TIMER.equals(this.f19723b.getStyle()) || WebEngageConstant.STYLE.PROGRESS_BAR.equals(this.f19723b.getStyle())) {
            remoteViews = new RemoteViews(this.f19722a.getPackageName(), R.layout.timer_layout);
            if (this.f19726e.size() > 0) {
                remoteViews.setViewVisibility(R.id.big_picture_image, 0);
                a(this.f19726e.get(0), remoteViews, R.id.big_picture_image);
            }
            if (WebEngageConstant.STYLE.PROGRESS_BAR.equals(this.f19723b.getStyle())) {
                this.f19763p.a(this.g, 1);
            }
        } else if (WebEngageConstant.STYLE.BIG_TIMER.equals(this.f19723b.getStyle())) {
            remoteViews = new RemoteViews(this.f19722a.getPackageName(), R.layout.big_timer);
            if (this.f19726e.size() > 0) {
                a(this.f19726e.get(0), this.g, R.id.large_icon);
                if (this.f19722a.getApplicationInfo().targetSdkVersion >= 31 && Build.VERSION.SDK_INT >= 31 && this.f19723b.getTimerStyleData().getProgressBarColor() != Color.parseColor("#00000000")) {
                    this.g.setViewPadding(R.id.large_icon, 0, this.f19722a.getResources().getDimensionPixelSize(R.dimen.we_push_image_margin_colorbg), 0, 0);
                }
            }
            remoteViews.setViewVisibility(R.id.we_big_timer_expanded_layout, 8);
            remoteViews.setViewVisibility(R.id.we_notification_big_timer_expanded, 0);
            this.f19763p.a(remoteViews, this.n, R.id.we_notification_big_timer_expanded);
            a(remoteViews, R.id.we_notification_big_timer_expanded);
            if (Build.VERSION.SDK_INT >= 26 && this.n - System.currentTimeMillis() > 0) {
                this.f19727f.setTimeoutAfter(this.n - System.currentTimeMillis());
            }
        } else {
            remoteViews = null;
        }
        if (remoteViews != null) {
            if (!b()) {
                remoteViews.setViewVisibility(R.id.push_action_margin_view, 0);
            }
            this.g.removeAllViews(R.id.custom_base_container);
            this.g.addView(R.id.custom_base_container, remoteViews);
        }
        this.f19763p.a(this.g, this.f19727f, this.f19723b, this.f19722a);
    }

    @Override // com.webengage.sdk.android.actions.render.k
    public void g() {
    }

    @Override // com.webengage.sdk.android.actions.render.k
    public void j() {
        if (this.f19723b.getTimerStyleData() == null || this.f19723b.getTimerStyleData().getImageUrl() == null) {
            return;
        }
        try {
            Bitmap a6 = this.f19763p.a(this.f19723b.getTimerStyleData().getImageUrl(), this.f19722a);
            if (a6 != null) {
                this.f19726e.add(a6);
            }
        } catch (Exception e6) {
            Logger.d("WebEngage", "Timer renderer can not load image with exception ->" + e6);
        }
    }

    @Override // com.webengage.sdk.android.actions.render.k
    public void l() {
        if (this.f19723b.getTimerStyleData() != null) {
            WebEngageConstant.STYLE style = WebEngageConstant.STYLE.PROGRESS_BAR;
            if (style.equals(this.f19723b.getStyle()) || WebEngageConstant.STYLE.BIG_TIMER.equals(this.f19723b.getStyle())) {
                int i = Build.VERSION.SDK_INT;
                int i3 = this.f19722a.getApplicationInfo().targetSdkVersion;
                boolean a6 = v1.a("android.permission.FOREGROUND_SERVICE", this.f19722a);
                boolean z = false;
                boolean z6 = i < 28;
                boolean z7 = i < 34 && a6;
                if (i3 >= 34 && a6 && PushUtils.isForegroundServiceTypeAdded(this.f19722a)) {
                    z = true;
                }
                if (z6 || z7 || z) {
                    o();
                    return;
                } else if (style.equals(this.f19723b.getStyle())) {
                    this.f19763p.a(this.f19722a, this.f19723b, this.f19728h.longValue(), this.n, false);
                }
            }
        }
        super.l();
    }

    @Override // com.webengage.sdk.android.actions.render.k, com.webengage.sdk.android.callbacks.CustomPushRender
    public boolean onRender(Context context, PushNotificationData pushNotificationData) {
        a(pushNotificationData, (Bundle) null);
        if (this.n - System.currentTimeMillis() > 0) {
            return super.onRender(context, pushNotificationData);
        }
        a(context, WebEngageConstant.c.TIMER_DATE_EXPIRED);
        return false;
    }

    @Override // com.webengage.sdk.android.actions.render.k, com.webengage.sdk.android.callbacks.CustomPushRerender
    public boolean onRerender(Context context, PushNotificationData pushNotificationData, Bundle bundle) {
        a(pushNotificationData, bundle);
        if (this.f19763p == null) {
            this.f19763p = new g();
        }
        if (this.n - System.currentTimeMillis() > 0) {
            if (System.currentTimeMillis() - this.f19728h.longValue() < 0) {
                return true;
            }
            super.onRerender(context, pushNotificationData, null);
            if (bundle.getBoolean("sn", false) || !WebEngageConstant.STYLE.PROGRESS_BAR.equals(pushNotificationData.getStyle())) {
                return true;
            }
            this.f19763p.a(this.f19722a, pushNotificationData, this.f19728h.longValue(), this.n, false);
            return true;
        }
        Logger.e("WebEngage", "Timer end time (" + this.n + ") has passed current time (" + System.currentTimeMillis() + ")push with experimentId = " + pushNotificationData.getExperimentId() + " will not render");
        return false;
    }

    private void a(PushNotificationData.TimerStyle timerStyle, RemoteViews remoteViews) {
        RemoteViews remoteViews2;
        long currentTimeMillis = this.n - System.currentTimeMillis();
        this.f19762o = currentTimeMillis;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f19727f.setTimeoutAfter(currentTimeMillis);
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() + this.f19762o;
        int i = R.id.we_notification_timer;
        if (WebEngageConstant.STYLE.PROGRESS_BAR.equals(this.f19723b.getStyle())) {
            i = R.id.we_progress_bar_timer;
            remoteViews.setViewVisibility(R.id.we_push_right_layout, 8);
            remoteViews.setViewVisibility(R.id.we_progress_bar_timer, 0);
            remoteViews2 = remoteViews;
            remoteViews2.setChronometer(R.id.we_progress_bar_timer, elapsedRealtime, "%s", true);
            remoteViews2.setViewVisibility(R.id.we_notification_progressBar, 0);
            this.f19763p.c(remoteViews2, Integer.valueOf(timerStyle.getProgressBarColor()));
            this.f19763p.b(remoteViews2, Integer.valueOf(timerStyle.getProgressBarBackgroundColor()));
            remoteViews2.setProgressBar(R.id.we_notification_progressBar, (int) (this.n - this.f19728h.longValue()), (int) (System.currentTimeMillis() - this.f19728h.longValue()), false);
        } else {
            remoteViews2 = remoteViews;
            if (WebEngageConstant.STYLE.TIMER.equals(this.f19723b.getStyle())) {
                remoteViews2.setViewVisibility(R.id.large_icon, 8);
                remoteViews2.setViewVisibility(R.id.we_notification_timer, 0);
                remoteViews2.setChronometer(R.id.we_notification_timer, elapsedRealtime, "%s", true);
            }
        }
        a(remoteViews2, i);
    }

    private void a(PushNotificationData pushNotificationData, Bundle bundle) {
        if (this.f19763p == null) {
            this.f19763p = new g();
        }
        this.f19723b = pushNotificationData;
        if (bundle != null) {
            this.f19728h = Long.valueOf(bundle.getLong("when", System.currentTimeMillis()));
        }
        if (this.f19728h == null) {
            this.f19728h = Long.valueOf(System.currentTimeMillis());
        }
        m();
    }
}
