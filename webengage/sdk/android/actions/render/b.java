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
import com.webengage.sdk.android.R;
import com.webengage.sdk.android.actions.render.PushNotificationData;
import com.webengage.sdk.android.callbacks.CustomPushRender;
import com.webengage.sdk.android.callbacks.CustomPushRerender;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.WebEngageUtils;
import com.webengage.sdk.android.utils.gifUtils.WEGifHelper;
import com.webengage.sdk.android.utils.htmlspanner.WEHtmlParserInterface;
import com.webengage.sdk.android.utils.http.RequestMethod;
import com.webengage.sdk.android.utils.http.RequestObject;
import com.webengage.sdk.android.utils.http.WENetworkUtil;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class b extends k implements CustomPushRender, CustomPushRerender {
    private boolean n = false;

    /* renamed from: o, reason: collision with root package name */
    private boolean f19668o = false;

    /* renamed from: p, reason: collision with root package name */
    private final WEGifHelper f19669p = new WEGifHelper();

    private void c(RemoteViews remoteViews) {
        remoteViews.setViewVisibility(R.id.big_picture_image, 0);
        remoteViews.setViewVisibility(R.id.big_picture_viewflipper, 8);
        a(this.f19726e.get(0), remoteViews, R.id.big_picture_image);
    }

    private RemoteViews m() {
        RemoteViews h4 = h();
        if (this.n) {
            h4.setBoolean(R.id.custom_title, "setSingleLine", false);
            h4.setBoolean(R.id.custom_title_native, "setSingleLine", false);
            h4.setInt(R.id.custom_title, "setMaxLines", 2);
            h4.setInt(R.id.custom_title_native, "setMaxLines", 2);
            h4.setInt(R.id.custom_message, "setMaxLines", 2);
            h4.setInt(R.id.custom_message_native, "setMaxLines", 2);
        }
        h4.setViewVisibility(R.id.custom_base_container, 0);
        PushNotificationData.BigPictureStyle bigPictureStyleData = this.f19723b.getBigPictureStyleData();
        if (bigPictureStyleData != null) {
            h4.setTextViewText(R.id.custom_title, new WEHtmlParserInterface().fromHtml(bigPictureStyleData.getBigContentTitle()));
            h4.setTextViewText(R.id.custom_message, new WEHtmlParserInterface().fromHtml(bigPictureStyleData.getMessage()));
            h4.setTextViewText(R.id.custom_title_native, new WEHtmlParserInterface().fromHtml(bigPictureStyleData.getBigContentTitle()));
            h4.setTextViewText(R.id.custom_message_native, new WEHtmlParserInterface().fromHtml(bigPictureStyleData.getMessage()));
            if (TextUtils.isEmpty(bigPictureStyleData.getSummary())) {
                h4.setViewVisibility(R.id.custom_summary, 8);
                h4.setViewVisibility(R.id.custom_summary_native, 8);
            } else {
                h4.setTextViewText(R.id.custom_summary, new WEHtmlParserInterface().fromHtml(bigPictureStyleData.getSummary()));
                h4.setTextViewText(R.id.custom_summary_native, new WEHtmlParserInterface().fromHtml(bigPictureStyleData.getSummary()));
            }
            h4.setImageViewResource(R.id.small_icon, this.f19723b.getSmallIcon());
        }
        if (!b()) {
            h4.setViewVisibility(R.id.push_base_margin_view, 0);
        }
        return h4;
    }

    private void n() {
        this.g.setViewVisibility(R.id.app_name, 8);
        this.g.setViewVisibility(R.id.custom_summary, 8);
        this.g.setViewVisibility(R.id.custom_notification_time, 8);
        this.g.setViewVisibility(R.id.custom_title, 8);
        this.g.setViewVisibility(R.id.custom_message, 8);
    }

    private void o() {
        this.g.setViewVisibility(R.id.app_name_native, 8);
        this.g.setViewVisibility(R.id.custom_summary_native, 8);
        this.g.setViewVisibility(R.id.custom_notification_time_native, 8);
        this.g.setViewVisibility(R.id.custom_title_native, 8);
        this.g.setViewVisibility(R.id.custom_message_native, 8);
    }

    @Override // com.webengage.sdk.android.actions.render.k
    public void d() {
        if (!this.f19723b.isBigNotification() || this.f19723b.getStyle() == null || this.f19723b.getBigPictureStyleData() == null) {
            return;
        }
        PushNotificationData.BigPictureStyle bigPictureStyleData = this.f19723b.getBigPictureStyleData();
        if (!this.f19725d && this.f19723b.getBackgroundColor() == Color.parseColor("#00000000") && !this.l) {
            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle();
            bigPictureStyle.setBigContentTitle(new WEHtmlParserInterface().fromHtml(bigPictureStyleData.getBigContentTitle()));
            bigPictureStyle.setSummaryText(new WEHtmlParserInterface().fromHtml(bigPictureStyleData.getMessage()));
            try {
                bigPictureStyle.bigPicture(this.f19726e.get(0));
                this.f19727f.setStyle(bigPictureStyle);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        this.g = m();
        RemoteViews remoteViews = new RemoteViews(this.f19722a.getPackageName(), R.layout.big_picture);
        if (!this.f19726e.isEmpty()) {
            if (this.l) {
                d(remoteViews);
            } else {
                c(remoteViews);
            }
        }
        this.g.removeAllViews(R.id.custom_base_container);
        this.g.addView(R.id.custom_base_container, remoteViews);
        if (b()) {
            this.g.setInt(R.id.big_picture_image, "setMaxHeight", WebEngageUtils.a(161.0f, this.f19722a));
        }
        if (this.f19668o) {
            n();
        } else {
            o();
        }
    }

    @Override // com.webengage.sdk.android.actions.render.k
    public void g() {
    }

    @Override // com.webengage.sdk.android.actions.render.k
    public void j() {
        String bigPictureUrl;
        if (this.f19723b.getBigPictureStyleData() == null || (bigPictureUrl = this.f19723b.getBigPictureStyleData().getBigPictureUrl()) == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("accept", WENetworkUtil.getAcceptHeadersForPushImages(bigPictureUrl));
        InputStream inputStream = null;
        try {
            Map<String, Object> makeRequest = WENetworkUtil.makeRequest(this.f19722a, new RequestObject.Builder(bigPictureUrl, RequestMethod.GET, this.f19722a).setCachePolicy(3).b("landscape").setHeaders(hashMap).build(), true, true);
            InputStream inputStream2 = (InputStream) makeRequest.get("data");
            try {
                String str = (String) makeRequest.get("content-type");
                if (WebEngageConstant.IMAGE_GIF_TYPE.equals(str)) {
                    this.l = true;
                    this.f19726e.addAll(this.f19669p.a(inputStream2));
                } else {
                    if (bigPictureUrl.endsWith(".gif")) {
                        Logger.d("WebEngage", "URL ending with .gif but content-type found is " + str + " ,hence rendering normal notification");
                    }
                    Bitmap a6 = a(inputStream2);
                    if (a6 != null) {
                        this.f19726e.add(a6);
                    }
                }
                inputStream2.close();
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
            }
        } catch (Exception e8) {
            e = e8;
        }
    }

    @Override // com.webengage.sdk.android.actions.render.k, com.webengage.sdk.android.callbacks.CustomPushRender
    public boolean onRender(Context context, PushNotificationData pushNotificationData) {
        if (pushNotificationData.getBackgroundColor() != Color.parseColor("#00000000")) {
            this.f19668o = true;
        }
        if (Build.VERSION.SDK_INT >= 31 && context.getApplicationInfo().targetSdkVersion >= 31) {
            this.n = true;
        }
        return super.onRender(context, pushNotificationData);
    }

    @Override // com.webengage.sdk.android.actions.render.k, com.webengage.sdk.android.callbacks.CustomPushRerender
    public boolean onRerender(Context context, PushNotificationData pushNotificationData, Bundle bundle) {
        super.onRerender(context, pushNotificationData, bundle);
        return true;
    }

    private void d(RemoteViews remoteViews) {
        remoteViews.setViewVisibility(R.id.big_picture_viewflipper, 0);
        remoteViews.setViewVisibility(R.id.big_picture_image, 8);
        this.f19669p.a(remoteViews, this.f19726e, this.f19722a, R.id.big_picture_viewflipper);
    }
}
