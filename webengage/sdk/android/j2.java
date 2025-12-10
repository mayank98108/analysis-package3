package com.webengage.sdk.android;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import androidx.compose.ui.graphics.C0784d;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class j2 {
    private static NotificationChannel a(PushChannelConfiguration pushChannelConfiguration) {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        com.google.android.libraries.places.api.model.d.c();
        NotificationChannel a6 = com.google.android.libraries.places.internal.d.a(pushChannelConfiguration.getNotificationChannelImportance(), pushChannelConfiguration.getNotificationChannelId(), pushChannelConfiguration.getNotificationChannelName());
        if (pushChannelConfiguration.getNotificationChannelDescription() != null) {
            a6.setDescription(pushChannelConfiguration.getNotificationChannelDescription());
        }
        if (pushChannelConfiguration.getNotificationChannelGroup() != null) {
            a6.setGroup(pushChannelConfiguration.getNotificationChannelGroup());
        }
        if (pushChannelConfiguration.getNotificationChannelLightColor() != -1) {
            a6.enableLights(true);
            a6.setLightColor(pushChannelConfiguration.getNotificationChannelLightColor());
        }
        a6.setLockscreenVisibility(pushChannelConfiguration.getNotificationChannelLockScreenVisibility());
        a6.setShowBadge(pushChannelConfiguration.isNotificationChannelShowBadge());
        return a6;
    }

    public static synchronized boolean b(String str, Context context) {
        NotificationChannel notificationChannel;
        synchronized (j2.class) {
            if (Build.VERSION.SDK_INT < 26) {
                return true;
            }
            if (str != null && context != null) {
                notificationChannel = ((NotificationManager) context.getSystemService("notification")).getNotificationChannel(str);
                return notificationChannel != null;
            }
            return false;
        }
    }

    public static String a() {
        return WebEngage.get().getWebEngageConfig().getDefaultPushChannelConfiguration().getNotificationChannelId();
    }

    public static synchronized void a(PushChannelConfiguration pushChannelConfiguration, Context context) {
        Uri defaultUri;
        synchronized (j2.class) {
            try {
                if (context == null || pushChannelConfiguration == null) {
                    throw new IllegalArgumentException("Invalid Arguments");
                }
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                if (Build.VERSION.SDK_INT < 26 || (pushChannelConfiguration.isNotificationChannelIdSet() && b(pushChannelConfiguration.getNotificationChannelId(), context))) {
                    if (b(pushChannelConfiguration.getNotificationChannelId(), context)) {
                        Logger.d("WebEngage", "Not creating notification channel as a channel is already present with same channelID");
                    }
                }
                Logger.d("WebEngage", "Creating default notification channel with Channel ID = " + pushChannelConfiguration.getNotificationChannelId() + " and name = " + pushChannelConfiguration.getNotificationChannelName());
                NotificationChannel a6 = a(pushChannelConfiguration);
                if (a6 != null) {
                    if (pushChannelConfiguration.getNotificationChannelSound() != null) {
                        int identifier = context.getResources().getIdentifier(pushChannelConfiguration.getNotificationChannelSound(), "raw", context.getPackageName());
                        if (identifier != 0) {
                            defaultUri = Uri.parse("android.resource://" + context.getPackageName() + "/" + identifier);
                        } else {
                            defaultUri = RingtoneManager.getDefaultUri(2);
                            Logger.e("WebEngage", "No sound resources found in raw folder for name: " + pushChannelConfiguration.getNotificationChannelSound() + ", using default tone.");
                        }
                        a6.setSound(defaultUri, null);
                    }
                    a6.enableVibration(pushChannelConfiguration.isNotificationChannelVibration());
                    notificationManager.createNotificationChannel(a6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized boolean a(String str, Context context) {
        List notificationChannelGroups;
        String id;
        synchronized (j2.class) {
            if (Build.VERSION.SDK_INT >= 26) {
                if (str != null && context != null) {
                    notificationChannelGroups = ((NotificationManager) context.getSystemService("notification")).getNotificationChannelGroups();
                    if (notificationChannelGroups != null) {
                        Iterator it = notificationChannelGroups.iterator();
                        while (it.hasNext()) {
                            id = C0784d.a(it.next()).getId();
                            if (str.equals(id)) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            }
            return false;
        }
    }
}
