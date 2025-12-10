package com.webengage.sdk.android.actions.render;

import android.app.Notification;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.webengage.sdk.android.R;
import com.webengage.sdk.android.actions.render.PushNotificationData;
import com.webengage.sdk.android.callbacks.CustomPushRender;
import com.webengage.sdk.android.callbacks.CustomPushRerender;
import com.webengage.sdk.android.utils.htmlspanner.WEHtmlParserInterface;

/* loaded from: classes4.dex */
public class c extends k implements CustomPushRender, CustomPushRerender {
    private boolean n = false;

    /* renamed from: o, reason: collision with root package name */
    private boolean f19670o = false;

    private RemoteViews m() {
        RemoteViews h4 = h();
        if (this.n) {
            h4.setBoolean(R.id.custom_title, "setSingleLine", false);
            h4.setBoolean(R.id.custom_title_native, "setSingleLine", false);
            h4.setInt(R.id.custom_title, "setMaxLines", 2);
            h4.setInt(R.id.custom_title_native, "setMaxLines", 2);
        }
        h4.setInt(R.id.custom_message, "setMaxLines", 7);
        h4.setInt(R.id.custom_message_native, "setMaxLines", 7);
        h4.setViewVisibility(R.id.custom_base_container, 0);
        PushNotificationData.BigTextStyle bigTextStyleData = this.f19723b.getBigTextStyleData();
        if (bigTextStyleData != null) {
            h4.setTextViewText(R.id.custom_title, new WEHtmlParserInterface().fromHtml(this.f19723b.getTitle()));
            h4.setTextViewText(R.id.custom_message, new WEHtmlParserInterface().fromHtml(bigTextStyleData.getBigText()));
            h4.setTextViewText(R.id.custom_title_native, new WEHtmlParserInterface().fromHtml(this.f19723b.getTitle()));
            h4.setTextViewText(R.id.custom_message_native, new WEHtmlParserInterface().fromHtml(bigTextStyleData.getBigText()));
            if (TextUtils.isEmpty(this.f19723b.getContentSummary())) {
                h4.setViewVisibility(R.id.custom_summary, 8);
                h4.setViewVisibility(R.id.custom_summary_native, 8);
            } else {
                h4.setTextViewText(R.id.custom_summary, new WEHtmlParserInterface().fromHtml(bigTextStyleData.getSummary()));
                h4.setTextViewText(R.id.custom_summary_native, new WEHtmlParserInterface().fromHtml(bigTextStyleData.getSummary()));
            }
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
        if (this.f19723b.getBigTextStyleData() != null) {
            if (!this.f19725d && this.f19723b.getBackgroundColor() == Color.parseColor("#00000000")) {
                Notification.BigTextStyle bigTextStyle = new Notification.BigTextStyle();
                bigTextStyle.setBigContentTitle(new WEHtmlParserInterface().fromHtml(this.f19723b.getBigTextStyleData().getBigContentTitle()));
                bigTextStyle.bigText(new WEHtmlParserInterface().fromHtml(this.f19723b.getBigTextStyleData().getBigText()));
                if (!TextUtils.isEmpty(this.f19723b.getBigTextStyleData().getSummary())) {
                    bigTextStyle.setSummaryText(new WEHtmlParserInterface().fromHtml(this.f19723b.getBigTextStyleData().getSummary()));
                }
                this.f19727f.setStyle(bigTextStyle);
                return;
            }
            this.g = m();
            RemoteViews remoteViews = new RemoteViews(this.f19722a.getPackageName(), R.layout.big_text);
            this.g.removeAllViews(R.id.custom_base_container);
            this.g.addView(R.id.custom_base_container, remoteViews);
            if (Color.parseColor("#00000000") == this.f19723b.getBackgroundColor()) {
                o();
            } else {
                n();
            }
        }
    }

    @Override // com.webengage.sdk.android.actions.render.k
    public void g() {
    }

    @Override // com.webengage.sdk.android.actions.render.k
    public void j() {
    }

    @Override // com.webengage.sdk.android.actions.render.k, com.webengage.sdk.android.callbacks.CustomPushRender
    public boolean onRender(Context context, PushNotificationData pushNotificationData) {
        if (pushNotificationData.getBackgroundColor() != Color.parseColor("#00000000")) {
            this.f19670o = true;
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
}
