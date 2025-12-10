package com.webengage.sdk.android.utils.http;

import android.content.Context;
import android.text.TextUtils;
import com.mobile.gro247.service.impl.notification.PushMessagingService;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.WebEngageConfig;
import com.webengage.sdk.android.l1;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.x;
import com.webengage.sdk.android.y3;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes4.dex */
public class WENetworkUtil {
    private static String a(String str) {
        return WebEngage.get().getWebEngageConfig().getProxyURL();
    }

    private static boolean b(String str, String str2) {
        return (TextUtils.isEmpty(str2) || str.startsWith(str2)) ? false : true;
    }

    public static String getAcceptHeadersForPushImages(String str) {
        return str.endsWith(".gif") ? WebEngageConstant.IMAGE_GIF_TYPE : "image/gif, image/webp";
    }

    public static Map<String, Object> makeRequest(Context context, RequestObject requestObject, boolean z, boolean z6) {
        return makeRequest(context, requestObject, z, z6, WebEngage.get().getCUID());
    }

    public static String readEntireStream(InputStream inputStream) {
        return com.webengage.sdk.android.utils.b.a(inputStream);
    }

    private static Map<String, Object> a(Context context, RequestObject requestObject, boolean z) {
        List<String> list;
        HashMap hashMap = new HashMap();
        Response a6 = requestObject.a();
        int responseCode = a6.getResponseCode();
        hashMap.put("status", Integer.valueOf(a6.getResponseCode()));
        Map<String, List<String>> responseHeaders = a6.getResponseHeaders();
        String str = (responseHeaders == null || !responseHeaders.containsKey("content-type") || (list = responseHeaders.get("content-type")) == null || list.isEmpty()) ? "" : list.get(0);
        try {
            if (!a6.isReadable()) {
                a(a6, hashMap, responseCode, context, z);
                a6.a();
                return hashMap;
            }
            if (responseCode < 200 || responseCode >= 400) {
                a(a6, hashMap, responseCode, context, z);
                return hashMap;
            }
            hashMap.put("data", a6.getInputStream());
            hashMap.put("content-type", str);
            return hashMap;
        } catch (Exception e6) {
            e6.printStackTrace();
            return hashMap;
        }
    }

    public static Map<String, Object> makeRequest(Context context, RequestObject requestObject, boolean z, boolean z6, String str) {
        Map<String, String> headers = requestObject.getHeaders();
        if (headers == null) {
            headers = new HashMap<>();
        }
        WebEngageConfig webEngageConfig = WebEngage.get().getWebEngageConfig();
        if (a(requestObject.e(), webEngageConfig.getEnvironment())) {
            headers.put("lc", webEngageConfig.getWebEngageKey());
            if (z && !TextUtils.isEmpty(str)) {
                headers.put("cuid", str);
                headers.put("Authorization", "Bearer " + WebEngage.get().getSecurityToken(str));
            }
        }
        if (!webEngageConfig.getShouldTrackIPLocation()) {
            headers.put("x-geo-ignore", "true");
        }
        String a6 = a(webEngageConfig.getWebEngageKey());
        if (b(requestObject.getRequestURL(), a6)) {
            requestObject.a(WebEngageConstant.e.b(requestObject.getRequestURL(), a6));
        }
        return a(context, requestObject, z6);
    }

    private static Map<String, Object> a(InputStream inputStream) {
        return com.webengage.sdk.android.utils.b.a(inputStream, false);
    }

    private static void a(Response response, Map<String, Object> map, int i, Context context, boolean z) {
        Logger.e("WebEngage", "Error " + response.getResponseCode() + " while fetching response from url " + response.getRequestURL());
        try {
            if (i == 503) {
                map.put("error", new HashMap().put(PushMessagingService.MESSAGE_KEY, "503 service Temporarily Unavailable"));
                return;
            }
            if (response.getErrorStream() == null) {
                map.put("error", null);
            } else {
                try {
                    map.put("error", a(response.getErrorStream()));
                } catch (Exception unused) {
                    map.put("error", "");
                }
            }
            if (response.getException() != null) {
                map.put("exception", response.getException());
                if (i != -1) {
                    Objects.toString(response.getException());
                    response.getRequestURL();
                    response.getResponseCode();
                    response.getInputStream();
                    StringBuilder sb = new StringBuilder("Exception: ");
                    sb.append(response.getException());
                    sb.append("\nURL: ");
                    sb.append(response.getRequestURL());
                    sb.append("\nResponseCode: ");
                    sb.append(response.getResponseCode());
                    sb.append("\nIsInputStreamNull: ");
                    sb.append(response.getInputStream() == null);
                    a(new Exception(sb.toString()), context);
                }
            }
            if (i == 401 && z) {
                x.a(context).onSecurityException(map);
            }
        } catch (Exception e6) {
            e6.printStackTrace();
        }
    }

    private static void a(Object obj, Context context) {
        WebEngage.startService(l1.a(y3.f20437h, obj, context), context);
    }

    private static boolean a(String str, String str2) {
        return str.startsWith(WebEngageConstant.e.URL_BASE.toString()) && !str.startsWith(WebEngageConstant.e.EXCEPTION_END_POINT.toString());
    }
}
