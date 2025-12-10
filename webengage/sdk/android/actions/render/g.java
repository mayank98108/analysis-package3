package com.webengage.sdk.android.actions.render;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.lifecycle.CoroutineLiveDataKt;
import com.google.logging.type.LogSeverity;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.PendingIntentFactory;
import com.webengage.sdk.android.R;
import com.webengage.sdk.android.actions.render.CallToAction;
import com.webengage.sdk.android.j2;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.htmlspanner.WEHtmlParserInterface;
import com.webengage.sdk.android.utils.http.RequestMethod;
import com.webengage.sdk.android.utils.http.RequestObject;
import com.webengage.sdk.android.utils.http.WENetworkUtil;
import com.webengage.sdk.android.v1;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import okhttp3.internal.ws.RealWebSocket;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class g {
    public int a(long j6) {
        int currentTimeMillis = ((int) (((j6 - System.currentTimeMillis()) % RealWebSocket.CANCEL_AFTER_CLOSE_MILLIS) / 1000)) % 10;
        if (currentTimeMillis != 9) {
            return currentTimeMillis < 5 ? (currentTimeMillis + 1) * (-1) : 9 - currentTimeMillis;
        }
        return 0;
    }

    public void b(RemoteViews remoteViews) {
        remoteViews.setViewVisibility(R.id.app_name_native, 8);
        remoteViews.setViewVisibility(R.id.custom_summary_native, 8);
        remoteViews.setViewVisibility(R.id.custom_notification_time_native, 8);
        remoteViews.setViewVisibility(R.id.custom_title_native, 8);
        remoteViews.setViewVisibility(R.id.custom_message_native, 8);
    }

    public void c(RemoteViews remoteViews, Integer num) {
        if (Build.VERSION.SDK_INT < 31 || num == null) {
            return;
        }
        remoteViews.setColorStateList(R.id.we_notification_progressBar, "setProgressTintList", ColorStateList.valueOf(num.intValue()));
    }

    public Notification a(Notification.Builder builder) {
        builder.setAutoCancel(true);
        builder.setOnlyAlertOnce(true);
        builder.setShowWhen(true);
        return builder.build();
    }

    public void b(RemoteViews remoteViews, int i) {
        remoteViews.setBoolean(R.id.custom_title, "setSingleLine", false);
        remoteViews.setBoolean(R.id.custom_title_native, "setSingleLine", false);
        remoteViews.setInt(R.id.custom_title, "setMaxLines", i);
        remoteViews.setInt(R.id.custom_title_native, "setMaxLines", i);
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

    public void b(RemoteViews remoteViews, Integer num) {
        if (Build.VERSION.SDK_INT < 31 || num == null) {
            return;
        }
        remoteViews.setColorStateList(R.id.we_notification_progressBar, "setProgressBackgroundTintList", ColorStateList.valueOf(num.intValue()));
    }

    public Bitmap a(String str, Context context) {
        InputStream inputStream;
        if (str != null) {
            try {
                inputStream = (InputStream) WENetworkUtil.makeRequest(context, new RequestObject.Builder(str, RequestMethod.GET, context).setCachePolicy(6).b("landscape").setHeaders(androidx.appcompat.view.a.d("accept", "image/webp")).build(), true, true).get("data");
            } catch (Exception e6) {
                e = e6;
                inputStream = null;
            }
            try {
                Bitmap a6 = a(inputStream);
                inputStream.close();
                if (a6 != null) {
                    return a6;
                }
            } catch (Exception e7) {
                e = e7;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e8) {
                        e8.printStackTrace();
                    }
                }
                e.printStackTrace();
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.widget.RemoteViews a(android.content.Context r9, com.webengage.sdk.android.actions.render.PushNotificationData r10, long r11, int r13) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.render.g.a(android.content.Context, com.webengage.sdk.android.actions.render.PushNotificationData, long, int):android.widget.RemoteViews");
    }

    public String a(PushNotificationData pushNotificationData, Context context) {
        String channelId = pushNotificationData.getChannelId();
        return (Build.VERSION.SDK_INT < 26 || (channelId != null && j2.b(channelId, context))) ? channelId : j2.a();
    }

    public void a(Notification.Builder builder, PushNotificationData pushNotificationData, Context context) {
        int i = Build.VERSION.SDK_INT;
        builder.setVisibility(0);
        builder.setSmallIcon(pushNotificationData.getSmallIcon());
        if (!TextUtils.isEmpty(pushNotificationData.getTitle())) {
            builder.setContentTitle(new WEHtmlParserInterface().fromHtml(pushNotificationData.getTitle()));
        }
        if (!TextUtils.isEmpty(pushNotificationData.getContentText()) && !pushNotificationData.getContentText().equals("null")) {
            builder.setContentText(new WEHtmlParserInterface().fromHtml(pushNotificationData.getContentText()));
        }
        if (pushNotificationData.getContentSummary() != null) {
            builder.setSubText(new WEHtmlParserInterface().fromHtml(pushNotificationData.getContentSummary()));
        }
        if (pushNotificationData.getLargeIcon() != null) {
            builder.setLargeIcon(pushNotificationData.getLargeIcon());
        } else {
            builder.setLargeIcon(Icon.createWithResource(context, context.getApplicationInfo().icon));
        }
        if (pushNotificationData.isSticky()) {
            builder.setOngoing(true);
        }
        if (i < 26) {
            int[] iArr = {-2, -1, 0, 1, 2};
            if (5 < pushNotificationData.getPriority() + 2) {
                builder.setPriority(iArr[pushNotificationData.getPriority() + 2]);
            }
        }
        if (i < 26) {
            if (pushNotificationData.getVibrateFlag() && v1.a("android.permission.VIBRATE", context)) {
                builder.setDefaults(2);
            }
            if (pushNotificationData.getSound() != null) {
                builder.setSound(pushNotificationData.getSound());
            }
            if (pushNotificationData.getLedColor() != 0) {
                builder.setLights(pushNotificationData.getLedColor(), LogSeverity.ERROR_VALUE, 1000);
            }
        }
    }

    public void a(Notification notification, Context context, int i) {
        ((NotificationManager) context.getSystemService("notification")).notify(i, notification);
    }

    public void a(Notification notification, Context context, long j6, int i) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (System.currentTimeMillis() < j6) {
            notificationManager.notify(i, notification);
        }
    }

    @SuppressLint({"MissingPermission"})
    public void a(Context context, PushNotificationData pushNotificationData, long j6, long j7, boolean z) {
        long j8 = (j7 - j6) / 100;
        if (j8 < CoroutineLiveDataKt.DEFAULT_TIMEOUT) {
            j8 = 5000;
        }
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        Bundle bundle = new Bundle();
        bundle.putLong("when", j6);
        bundle.putBoolean("we_wk_render", true);
        if (z) {
            Logger.d("WebEngage", "Schedule Progress Bar Notification using Alarm due to Service Failure");
            bundle.putBoolean("SERVICE_FAILED", true);
        }
        PendingIntent constructProgressBarRerenderPendingIntent = PendingIntentFactory.constructProgressBarRerenderPendingIntent(context, pushNotificationData, "progressbar_update", bundle);
        if (Build.VERSION.SDK_INT < 31 || (v1.a("android.permission.SCHEDULE_EXACT_ALARM", context) && context.checkSelfPermission("android.permission.SCHEDULE_EXACT_ALARM") == 0)) {
            alarmManager.setExact(1, System.currentTimeMillis() + j8, constructProgressBarRerenderPendingIntent);
        } else {
            alarmManager.set(1, System.currentTimeMillis() + j8, constructProgressBarRerenderPendingIntent);
        }
    }

    public void a(Bitmap bitmap, RemoteViews remoteViews, int i) {
        remoteViews.setImageViewIcon(i, Icon.createWithBitmap(bitmap));
    }

    public void a(RemoteViews remoteViews) {
        remoteViews.setViewVisibility(R.id.app_name, 8);
        remoteViews.setViewVisibility(R.id.custom_summary, 8);
        remoteViews.setViewVisibility(R.id.custom_notification_time, 8);
        remoteViews.setViewVisibility(R.id.custom_title, 8);
        remoteViews.setViewVisibility(R.id.custom_message, 8);
    }

    public void a(RemoteViews remoteViews, int i) {
        remoteViews.setInt(R.id.custom_message, "setMaxLines", i);
        remoteViews.setInt(R.id.custom_message_native, "setMaxLines", i);
    }

    public void a(RemoteViews remoteViews, long j6, int i) {
        remoteViews.setChronometer(i, SystemClock.elapsedRealtime() + (j6 - System.currentTimeMillis()), "%s", true);
    }

    public void a(RemoteViews remoteViews, long j6, long j7) {
        remoteViews.setViewVisibility(R.id.we_notification_progressBar, 0);
        remoteViews.setProgressBar(R.id.we_notification_progressBar, (int) (j6 - j7), (int) (System.currentTimeMillis() - j7), false);
    }

    public void a(RemoteViews remoteViews, long j6, PushNotificationData pushNotificationData) {
        int i;
        if (WebEngageConstant.STYLE.PROGRESS_BAR.equals(pushNotificationData.getStyle())) {
            remoteViews.setViewVisibility(R.id.we_push_right_layout, 8);
            remoteViews.setViewVisibility(R.id.we_progress_bar_timer, 0);
            i = R.id.we_progress_bar_timer;
        } else {
            remoteViews.setViewVisibility(R.id.large_icon, 8);
            remoteViews.setViewVisibility(R.id.we_notification_timer, 0);
            i = R.id.we_notification_timer;
        }
        a(remoteViews, j6, i);
    }

    public void a(RemoteViews remoteViews, Notification.Builder builder, PushNotificationData pushNotificationData, Context context) {
        int i;
        List<CallToAction> callToActions = pushNotificationData.getCallToActions();
        if (callToActions != null && callToActions.size() > 0) {
            int i3 = 0;
            for (CallToAction callToAction : callToActions) {
                if (!callToAction.isPrimeAction() && callToAction.isNative()) {
                    PendingIntent constructPushClickPendingIntent = PendingIntentFactory.constructPushClickPendingIntent(context, pushNotificationData, callToAction, true);
                    try {
                        if (callToAction.getType() != null && callToAction.getType().equals(CallToAction.TYPE.CUSTOM) && callToAction.getCustomActionJSON() != null && "dismiss".equals(callToAction.getCustomActionJSON().getString("at"))) {
                            constructPushClickPendingIntent = PendingIntentFactory.constructPushDeletePendingIntent(context, pushNotificationData);
                        }
                    } catch (JSONException unused) {
                    }
                    i3++;
                    if (i3 != 1) {
                        i = i3 != 2 ? i3 != 3 ? -1 : pushNotificationData.getBackgroundColor() != Color.parseColor("#00000000") ? R.id.action3_native : R.id.action3_adaptive : pushNotificationData.getBackgroundColor() != Color.parseColor("#00000000") ? R.id.action2_native : R.id.action2_adaptive;
                    } else {
                        if (Build.VERSION.SDK_INT <= 27) {
                            remoteViews.setInt(R.id.action_list, "setBackgroundColor", Color.parseColor("#e8e8e8"));
                        }
                        remoteViews.setViewVisibility(R.id.action_list, 0);
                        i = pushNotificationData.getBackgroundColor() != Color.parseColor("#00000000") ? R.id.action1_native : R.id.action1_adaptive;
                    }
                    if (i != -1) {
                        remoteViews.setViewVisibility(i, 0);
                        remoteViews.setTextViewText(i, new WEHtmlParserInterface().fromHtml(callToAction.getText()));
                        remoteViews.setOnClickPendingIntent(i, constructPushClickPendingIntent);
                    }
                }
            }
        }
        builder.setDeleteIntent(PendingIntentFactory.constructPushDeletePendingIntent(context, pushNotificationData));
    }

    public void a(RemoteViews remoteViews, Integer num) {
        if (num != null) {
            remoteViews.setInt(R.id.we_hr_1, "setTextColor", num.intValue());
            remoteViews.setInt(R.id.we_hr_2, "setTextColor", num.intValue());
            remoteViews.setInt(R.id.hr_min_delimiter, "setTextColor", num.intValue());
            remoteViews.setInt(R.id.we_min_1, "setTextColor", num.intValue());
            remoteViews.setInt(R.id.we_min_2, "setTextColor", num.intValue());
            remoteViews.setInt(R.id.min_sec_delimiter, "setTextColor", num.intValue());
            remoteViews.setInt(R.id.we_sec_1, "setTextColor", num.intValue());
        }
    }

    public void a(RemoteViews remoteViews, Integer num, int i) {
        if (num != null) {
            remoteViews.setInt(i, "setTextColor", num.intValue());
        }
    }

    public void a(RemoteViews remoteViews, boolean z, long j6, Context context, PushNotificationData pushNotificationData) {
        long currentTimeMillis = j6 - System.currentTimeMillis();
        int i = (int) (currentTimeMillis / 3600000);
        int i3 = (int) ((currentTimeMillis % 3600000) / RealWebSocket.CANCEL_AFTER_CLOSE_MILLIS);
        int i6 = (int) ((currentTimeMillis % RealWebSocket.CANCEL_AFTER_CLOSE_MILLIS) / 1000);
        int i7 = R.id.we_hr_1;
        if (i > 0) {
            remoteViews.setTextViewText(i7, Integer.toString(i / 10));
            remoteViews.setTextViewText(R.id.we_hr_2, Integer.toString(i % 10));
        } else {
            remoteViews.setViewVisibility(i7, 8);
            remoteViews.setViewVisibility(R.id.we_hr_2, 8);
            remoteViews.setViewVisibility(R.id.hr_min_delimiter, 8);
        }
        remoteViews.setTextViewText(R.id.we_min_1, Integer.toString(i3 / 10));
        remoteViews.setTextViewText(R.id.we_min_2, Integer.toString(i3 % 10));
        remoteViews.setTextViewText(R.id.we_sec_1, Integer.toString(i6 / 10));
        a(z, remoteViews, R.id.we_sec_2, context, pushNotificationData);
    }

    private void a(boolean z, RemoteViews remoteViews, int i, Context context, PushNotificationData pushNotificationData) {
        for (int i3 = 9; i3 >= 0; i3--) {
            RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), R.layout.vf_expanded_layout);
            remoteViews2.setTextViewText(R.id.tv_item, String.valueOf(i3));
            if (z) {
                remoteViews2.setTextViewTextSize(R.id.tv_item, 2, 25.0f);
            }
            if (pushNotificationData.getTimerStyleData().getTimerColor() != Color.parseColor("#00000000")) {
                remoteViews2.setInt(R.id.tv_item, "setTextColor", pushNotificationData.getTimerStyleData().getTimerColor());
            }
            remoteViews.addView(i, remoteViews2);
        }
        remoteViews.setInt(i, "setFlipInterval", 1000);
    }

    public boolean a(Context context, String str) {
        NotificationChannel notificationChannel;
        int importance;
        if (Build.VERSION.SDK_INT < 26) {
            return NotificationManagerCompat.from(context).areNotificationsEnabled();
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        notificationChannel = ((NotificationManager) context.getSystemService("notification")).getNotificationChannel(str);
        importance = notificationChannel.getImportance();
        return importance != 0;
    }

    public boolean a(PushNotificationData pushNotificationData) {
        List<CallToAction> callToActions = pushNotificationData.getCallToActions();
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
}
