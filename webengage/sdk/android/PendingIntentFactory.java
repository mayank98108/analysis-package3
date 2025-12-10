package com.webengage.sdk.android;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.webengage.sdk.android.actions.render.CallToAction;
import com.webengage.sdk.android.actions.render.PushNotificationData;
import com.webengage.sdk.android.actions.render.j;
import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes4.dex */
public class PendingIntentFactory {
    public static PendingIntent a(long j6, Context context) {
        Intent intent = new Intent(context.getApplicationContext(), (Class<?>) WebEngageReceiver.class);
        intent.setAction("com.webengage.sdk.android.intent.ACTION");
        intent.putExtra("action", "page_delay_event");
        intent.putExtra("delay_value", j6);
        return PendingIntent.getBroadcast(context.getApplicationContext(), ("we_wk_page_delay" + j6).hashCode(), intent, 201326592);
    }

    public static PendingIntent b(long j6, Context context) {
        Intent intent = new Intent(context.getApplicationContext(), (Class<?>) WebEngageReceiver.class);
        intent.setAction("com.webengage.sdk.android.intent.ACTION");
        intent.putExtra("action", "session_delay_event");
        intent.putExtra("delay_value", j6);
        return PendingIntent.getBroadcast(context.getApplicationContext(), ("we_wk_session_delay" + j6).hashCode(), intent, 201326592);
    }

    public static PendingIntent c(Context context) {
        Intent intent = new Intent(context.getApplicationContext(), (Class<?>) WebEngageReceiver.class);
        intent.setAction("com.webengage.sdk.android.intent.ACTION");
        return PendingIntent.getBroadcast(context.getApplicationContext(), -332307830, intent, 33554432);
    }

    public static PendingIntent constructCarouselBrowsePendingIntent(Context context, PushNotificationData pushNotificationData, int i, String str, String str2, Bundle bundle) {
        pushNotificationData.setCurrentIndex(i);
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("navigation", str);
        bundle.putInt("current", i);
        bundle.putBoolean("autcarousel_activated", false);
        return constructRerenderPendingIntent(context, pushNotificationData, str2, bundle);
    }

    public static PendingIntent constructProgressBarRerenderPendingIntent(Context context, PushNotificationData pushNotificationData, String str, Bundle bundle) {
        return new j.b(context, pushNotificationData, str).b(bundle).c(true).d(true).a();
    }

    public static PendingIntent constructPushClickPendingIntent(Context context, PushNotificationData pushNotificationData, CallToAction callToAction, boolean z) {
        return new j.b(context, pushNotificationData, callToAction).b(z).a("push_notification_click").a();
    }

    public static PendingIntent constructPushDeletePendingIntent(Context context, PushNotificationData pushNotificationData) {
        return new j.b(context, pushNotificationData, "push_notification_close").a();
    }

    public static PendingIntent constructPushRatingSubmitPendingIntent(Context context, PushNotificationData pushNotificationData, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("we_wk_rating", i);
        return new j.b(context, pushNotificationData, pushNotificationData.getRatingV1().getSubmitCTA()).a("push_notification_rating_submitted").a(bundle).b("rating_v1_submit").a(false).a();
    }

    public static PendingIntent constructRerenderPendingIntent(Context context, PushNotificationData pushNotificationData, String str, Bundle bundle) {
        return new j.b(context, pushNotificationData, str).b(bundle).c(true).a();
    }

    public static PendingIntent constructSnoozeReRenderPendingIntent(Context context, PushNotificationData pushNotificationData, String str, Bundle bundle) {
        return new j.b(context, pushNotificationData, str).b(bundle).c(true).e(true).a();
    }

    public static PendingIntent d(Context context) {
        Intent intent = new Intent(context.getApplicationContext(), (Class<?>) WebEngageReceiver.class);
        intent.setAction("com.webengage.sdk.android.intent.ACTION");
        intent.putExtra("action", "sync");
        return PendingIntent.getBroadcast(context.getApplicationContext(), 1217210471, intent, 201326592);
    }

    public static PendingIntent e(Context context) {
        Intent intent = new Intent(context.getApplicationContext(), (Class<?>) WebEngageReceiver.class);
        intent.setAction("com.webengage.sdk.android.intent.ACTION");
        intent.putExtra("action", "session_destroy");
        return PendingIntent.getBroadcast(context.getApplicationContext(), -965361532, intent, 201326592);
    }

    public static PendingIntent f(Context context) {
        Intent intent = new Intent(context.getApplicationContext(), (Class<?>) WebEngageReceiver.class);
        intent.setAction("com.webengage.sdk.android.intent.ACTION");
        intent.putExtra("action", "user_profile");
        intent.putExtra("data", new HashSet(Arrays.asList("fetch_profile", "jcx", "static_list")));
        return PendingIntent.getBroadcast(context.getApplicationContext(), 1216225589, intent, 201326592);
    }

    public static boolean g(Context context) {
        Intent intent = new Intent(context.getApplicationContext(), (Class<?>) WebEngageReceiver.class);
        intent.setAction("com.webengage.sdk.android.intent.ACTION");
        return PendingIntent.getBroadcast(context.getApplicationContext(), -332307830, intent, 33554432) != null;
    }

    public static PendingIntent a(Context context) {
        Intent intent = new Intent(context.getApplicationContext(), (Class<?>) WebEngageReceiver.class);
        intent.setAction("com.webengage.sdk.android.intent.ACTION");
        intent.putExtra("action", "config_refresh");
        return PendingIntent.getBroadcast(context.getApplicationContext(), 200497886, intent, 201326592);
    }

    public static PendingIntent b(Context context) {
        Intent intent = new Intent(context.getApplicationContext(), (Class<?>) WebEngageReceiver.class);
        intent.setAction("com.webengage.sdk.android.intent.ACTION");
        return PendingIntent.getBroadcast(context.getApplicationContext(), -393802155, intent, 33554432);
    }

    public static PendingIntent a(Context context, int i, int i3) {
        Intent intent = new Intent(context.getApplicationContext(), (Class<?>) WebEngageReceiver.class);
        intent.setAction("com.webengage.sdk.android.intent.ACTION");
        intent.putExtra("action", "amplify");
        return PendingIntent.getBroadcast(context, i, intent, i3);
    }

    public static PendingIntent a(String str, long j6, Context context) {
        if (str.equals("we_wk_page_delay")) {
            return a(j6, context);
        }
        if (str.equals("we_wk_session_delay")) {
            return b(j6, context);
        }
        return null;
    }
}
