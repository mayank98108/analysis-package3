package com.webengage.sdk.android;

import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.text.TextUtils;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.fragment.app.FragmentTransaction;
import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.actions.render.PushNotificationData;
import com.webengage.sdk.android.utils.htmlspanner.WEHtmlParserInterface;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class PushUtils {
    public static boolean checkForPushOptIn(Context context) {
        try {
            return ((NotificationManager) context.getSystemService("notification")).areNotificationsEnabled();
        } catch (Exception unused) {
            return true;
        }
    }

    public static String getStringFromHtml(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return removeEmptyAndSpecialChars(new WEHtmlParserInterface().fromHtml(str).toString());
        } catch (Exception e6) {
            StringBuilder c6 = androidx.appcompat.view.a.c("Error processing HTML content: ", str, "\n");
            c6.append(e6.getMessage());
            Logger.e("WebEngage", c6.toString());
            return "";
        }
    }

    public static TimeZone getTimeZone(PushNotificationData pushNotificationData) {
        String sb;
        if (pushNotificationData.getTimerStyleData().getTimeZone().equals("USER")) {
            sb = TimeZone.getDefault().getID();
        } else {
            if (!pushNotificationData.getTimerStyleData().getTimeZone().equals("ACCOUNT")) {
                return null;
            }
            long longValue = DataHolder.get().G().longValue();
            StringBuilder sb2 = new StringBuilder("GMT");
            sb2.append(longValue >= 0 ? "+" : "");
            sb2.append(longValue / 3600);
            sb2.append(":");
            sb2.append((longValue % 3600) / 60);
            sb = sb2.toString();
        }
        return TimeZone.getTimeZone(sb);
    }

    public static boolean isForegroundServiceTypeAdded(Context context) {
        String str;
        int foregroundServiceType;
        try {
            Integer num = null;
            for (ServiceInfo serviceInfo : context.getPackageManager().getPackageInfo(context.getPackageName(), FragmentTransaction.TRANSIT_FRAGMENT_MATCH_ACTIVITY_OPEN).services) {
                if (serviceInfo.name.equals("com.webengage.sdk.android.actions.render.TimerService") && Build.VERSION.SDK_INT >= 29) {
                    foregroundServiceType = serviceInfo.getForegroundServiceType();
                    num = Integer.valueOf(foregroundServiceType);
                }
            }
            if (num != null) {
                int intValue = num.intValue();
                if (intValue == 1) {
                    str = "android.permission.FOREGROUND_SERVICE_DATA_SYNC";
                } else if (intValue != 2) {
                    switch (intValue) {
                        case 4:
                            str = "android.permission.FOREGROUND_SERVICE_PHONE_CALL";
                            break;
                        case 8:
                            str = "android.permission.FOREGROUND_SERVICE_LOCATION";
                            break;
                        case 16:
                            str = "android.permission.FOREGROUND_SERVICE_CONNECTED_DEVICE";
                            break;
                        case 32:
                            str = "android.permission.FOREGROUND_SERVICE_MEDIA_PROJECTION";
                            break;
                        case 64:
                            str = "android.permission.FOREGROUND_SERVICE_CAMERA";
                            break;
                        case 128:
                            str = "android.permission.FOREGROUND_SERVICE_MICROPHONE";
                            break;
                        case 256:
                            str = "android.permission.FOREGROUND_SERVICE_HEALTH";
                            break;
                        case 512:
                            str = "android.permission.FOREGROUND_SERVICE_REMOTE_MESSAGING";
                            break;
                        case 1024:
                            str = "android.permission.FOREGROUND_SERVICE_SYSTEM_EXEMPTED";
                            break;
                        case 2048:
                            return true;
                        case BasicMeasure.EXACTLY /* 1073741824 */:
                            str = "android.permission.FOREGROUND_SERVICE_SPECIAL_USE";
                            break;
                    }
                } else {
                    str = "android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK";
                }
                return v1.a(str, context);
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            Logger.d("WebEngage", "Foreground service type name not found");
            return false;
        }
    }

    public static Map<String, String> prepareMap(String str) {
        HashMap hashMap = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jSONObject.getString(next));
            }
        } catch (Exception unused) {
        }
        return hashMap;
    }

    public static String removeEmptyAndSpecialChars(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replaceAll("[\\u200B-\\u200F\\u00A0\\uFEFF\\p{C}]", "").trim();
    }
}
