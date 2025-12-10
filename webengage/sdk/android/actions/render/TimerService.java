package com.webengage.sdk.android.actions.render;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.os.CountDownTimer;
import android.os.IBinder;
import android.widget.RemoteViews;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.PendingIntentFactory;
import com.webengage.sdk.android.R;
import com.webengage.sdk.android.utils.WebEngageConstant;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class TimerService extends Service {

    /* renamed from: c, reason: collision with root package name */
    private PushNotificationData f19661c;

    /* renamed from: d, reason: collision with root package name */
    private long f19662d;

    /* renamed from: a, reason: collision with root package name */
    private long f19659a = 0;

    /* renamed from: b, reason: collision with root package name */
    private CountDownTimer f19660b = null;

    /* renamed from: e, reason: collision with root package name */
    private Notification.Builder f19663e = null;

    /* renamed from: f, reason: collision with root package name */
    private Context f19664f = null;
    private g g = null;

    /* renamed from: h, reason: collision with root package name */
    boolean f19665h = false;
    Notification i = null;

    public class a extends CountDownTimer {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ PendingIntent f19666a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j6, long j7, PendingIntent pendingIntent) {
            super(j6, j7);
            this.f19666a = pendingIntent;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            try {
                this.f19666a.send();
            } catch (PendingIntent.CanceledException unused) {
            }
            TimerService.this.stopSelf();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j6) {
            if (System.currentTimeMillis() - TimerService.this.f19662d <= 0) {
                try {
                    this.f19666a.send();
                } catch (PendingIntent.CanceledException unused) {
                }
                TimerService.this.stopSelf();
            } else {
                TimerService.this.c();
                g gVar = TimerService.this.g;
                TimerService timerService = TimerService.this;
                gVar.a(timerService.i, timerService.f19664f, TimerService.this.f19659a, TimerService.this.f19661c.getVariationId().hashCode());
            }
        }
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        stopForeground(2);
        CountDownTimer countDownTimer = this.f19660b;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i3) {
        if (intent != null && intent.getAction() != null) {
            String action = intent.getAction();
            action.getClass();
            if (!action.equals("com.webengage.sdk.android.intent.PROGRESS_BAR")) {
                if (!action.equals("STOP_SERVICE_CANCEL_NOTIFICATION")) {
                    Logger.e("WebEngage", "Unknown action received");
                    return 1;
                }
                stopForeground(1);
                CountDownTimer countDownTimer = this.f19660b;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                    this.f19660b = null;
                }
                stopSelf(i3);
                return 1;
            }
            if (this.f19660b != null && this.f19661c != null) {
                stopForeground(1);
                if (this.f19661c != null) {
                    ((NotificationManager) getSystemService("notification")).cancel(this.f19661c.getVariationId().hashCode());
                }
                this.f19660b.cancel();
            }
            this.f19664f = getApplicationContext();
            try {
                this.f19661c = new PushNotificationData(new JSONObject(intent.getExtras().getString("data")), this.f19664f);
                if (this.g == null) {
                    this.g = new g();
                }
                String a6 = this.g.a(this.f19661c, this.f19664f);
                int i6 = Build.VERSION.SDK_INT;
                this.f19663e = i6 >= 26 ? E2.n.a(this.f19664f, a6) : new Notification.Builder(this.f19664f);
                this.f19662d = intent.getExtras().getLong("when");
                this.f19659a = intent.getLongExtra("epochTime", 0L);
                this.f19665h = this.f19661c.getBackgroundColor() != Color.parseColor("#00000000");
                if (this.f19659a - System.currentTimeMillis() > 0) {
                    d();
                    if (i6 >= 31) {
                        this.f19663e.setForegroundServiceBehavior(1);
                    }
                    this.f19663e.setAutoCancel(true);
                    this.f19663e.setOnlyAlertOnce(true);
                    try {
                        startForeground(this.f19661c.getVariationId().hashCode(), this.f19663e.build());
                        e();
                        return 1;
                    } catch (IllegalStateException unused) {
                        new g().a(this.f19664f, this.f19661c, this.f19662d, this.f19659a, true);
                        return 1;
                    }
                }
            } catch (JSONException unused2) {
                Logger.e("WebEngage", "TimerService : Failed to parse pushNotificationData json");
            }
        }
        return 1;
    }

    private RemoteViews a() {
        RemoteViews a6 = this.g.a(this.f19664f, this.f19661c, this.f19662d, R.layout.timer_push_base);
        int i = R.id.push_base_container;
        Context context = this.f19664f;
        PushNotificationData pushNotificationData = this.f19661c;
        a6.setOnClickPendingIntent(i, PendingIntentFactory.constructPushClickPendingIntent(context, pushNotificationData, pushNotificationData.getPrimeCallToAction(), true));
        if (WebEngageConstant.STYLE.PROGRESS_BAR.equals(this.f19661c.getStyle())) {
            a6.setViewVisibility(R.id.custom_message, 8);
            a6.setViewVisibility(R.id.custom_message_native, 8);
            this.g.a(a6, this.f19659a, this.f19662d);
            this.g.a(a6, this.f19659a, this.f19661c);
            this.g.a(a6, Integer.valueOf(this.f19661c.getTimerStyleData().getTimerColor()), R.id.we_progress_bar_timer);
            this.g.c(a6, Integer.valueOf(this.f19661c.getTimerStyleData().getProgressBarColor()));
            this.g.b(a6, Integer.valueOf(this.f19661c.getTimerStyleData().getProgressBarBackgroundColor()));
        } else if (WebEngageConstant.STYLE.BIG_TIMER.equals(this.f19661c.getStyle())) {
            a6.setViewVisibility(R.id.we_big_timer_collapsed, 0);
            a6.setViewVisibility(R.id.large_icon, 8);
            long a7 = (this.g.a(this.f19659a) * 1000) + this.f19659a;
            this.f19659a = a7;
            this.g.a(a6, true, a7, this.f19664f, this.f19661c);
            this.g.a(a6, Integer.valueOf(this.f19661c.getTimerStyleData().getTimerColor()));
        }
        this.g.b(a6, 1);
        this.g.a(a6, 1);
        a6.setViewVisibility(R.id.push_base_margin_view, 0);
        return a6;
    }

    private RemoteViews b() {
        RemoteViews a6 = this.g.a(this.f19664f, this.f19661c, this.f19662d, R.layout.timer_push_base);
        int i = R.id.push_base_container;
        Context context = this.f19664f;
        PushNotificationData pushNotificationData = this.f19661c;
        a6.setOnClickPendingIntent(i, PendingIntentFactory.constructPushClickPendingIntent(context, pushNotificationData, pushNotificationData.getPrimeCallToAction(), true));
        this.g.b(a6, 1);
        Bitmap a7 = this.g.a(this.f19661c.getTimerStyleData().getImageUrl(), this.f19664f);
        RemoteViews remoteViews = new RemoteViews(this.f19664f.getPackageName(), R.layout.timer_layout);
        WebEngageConstant.STYLE style = WebEngageConstant.STYLE.PROGRESS_BAR;
        if (style.equals(this.f19661c.getStyle())) {
            this.g.a(a6, 1);
            a6.setViewVisibility(R.id.custom_base_container, 0);
            if (a7 != null) {
                remoteViews.setViewVisibility(R.id.big_picture_image, 0);
                this.g.a(a7, remoteViews, R.id.big_picture_image);
            }
        } else if (WebEngageConstant.STYLE.BIG_TIMER.equals(this.f19661c.getStyle())) {
            this.g.a(a6, 2);
            a6.setViewVisibility(R.id.custom_base_container, 0);
            RemoteViews remoteViews2 = new RemoteViews(this.f19664f.getPackageName(), R.layout.big_timer);
            if (a7 != null) {
                this.g.a(a7, a6, R.id.large_icon);
                if (this.f19664f.getApplicationInfo().targetSdkVersion >= 31 && Build.VERSION.SDK_INT >= 31 && this.f19661c.getTimerStyleData().getProgressBarColor() != Color.parseColor("#00000000")) {
                    a6.setViewPadding(R.id.large_icon, 0, this.f19664f.getResources().getDimensionPixelSize(R.dimen.we_push_image_margin_colorbg), 0, 0);
                }
            }
            long a8 = (this.g.a(this.f19659a) * 1000) + this.f19659a;
            this.f19659a = a8;
            this.g.a(remoteViews2, false, a8, this.f19664f, this.f19661c);
            this.g.a(remoteViews2, Integer.valueOf(this.f19661c.getTimerStyleData().getTimerColor()));
            remoteViews = remoteViews2;
        }
        if (!this.g.a(this.f19661c)) {
            remoteViews.setViewVisibility(R.id.push_action_margin_view, 0);
        }
        a6.removeAllViews(R.id.custom_base_container);
        a6.addView(R.id.custom_base_container, remoteViews);
        this.g.a(remoteViews, this.f19663e, this.f19661c, this.f19664f);
        if (!style.equals(this.f19661c.getStyle())) {
            return a6;
        }
        this.g.a(a6, this.f19659a, this.f19662d);
        this.g.c(a6, Integer.valueOf(this.f19661c.getTimerStyleData().getProgressBarColor()));
        this.g.b(a6, Integer.valueOf(this.f19661c.getTimerStyleData().getProgressBarBackgroundColor()));
        this.g.a(a6, this.f19659a, this.f19661c);
        this.g.a(a6, Integer.valueOf(this.f19661c.getTimerStyleData().getTimerColor()), R.id.we_progress_bar_timer);
        return a6;
    }

    private void e() {
        long currentTimeMillis = this.f19659a - System.currentTimeMillis();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f19663e.setTimeoutAfter(currentTimeMillis);
        }
        a aVar = new a(currentTimeMillis, WebEngageConstant.STYLE.BIG_TIMER.equals(this.f19661c.getStyle()) ? WorkRequest.MIN_BACKOFF_MILLIS : 1000L, PendingIntentFactory.constructPushDeletePendingIntent(this.f19664f, this.f19661c));
        this.f19660b = aVar;
        aVar.start();
    }

    public void c() {
        this.f19663e.setProgress((int) (this.f19659a - this.f19662d), (int) (System.currentTimeMillis() - this.f19662d), false);
        this.g.a(this.f19663e, this.f19661c, this.f19664f);
        this.f19663e.setOngoing(true);
        this.f19663e.setWhen(this.f19662d);
        this.f19663e.setCustomContentView(a());
        this.i = this.g.a(this.f19663e);
        this.i = this.f19663e.setCustomBigContentView(b()).build();
    }

    public void d() {
        c();
    }
}
