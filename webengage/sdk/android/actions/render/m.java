package com.webengage.sdk.android.actions.render;

import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.widget.RemoteViews;
import com.webengage.sdk.android.PendingIntentFactory;
import com.webengage.sdk.android.R;
import com.webengage.sdk.android.actions.render.PushNotificationData;
import com.webengage.sdk.android.callbacks.CustomPushRender;
import com.webengage.sdk.android.callbacks.CustomPushRerender;
import com.webengage.sdk.android.utils.gifUtils.WEGifHelper;
import com.webengage.sdk.android.utils.htmlspanner.WEHtmlParserInterface;
import com.webengage.sdk.android.utils.http.RequestMethod;
import com.webengage.sdk.android.utils.http.RequestObject;
import com.webengage.sdk.android.utils.http.WENetworkUtil;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

/* loaded from: classes4.dex */
class m extends k implements CustomPushRender, CustomPushRerender {
    private Long n;

    /* renamed from: o, reason: collision with root package name */
    private Integer f19733o = 0;

    /* renamed from: p, reason: collision with root package name */
    private boolean f19734p = false;

    /* renamed from: q, reason: collision with root package name */
    private final WEGifHelper f19735q = new WEGifHelper();

    private void a(RemoteViews remoteViews, int i, Bitmap bitmap, Icon icon) {
        a(bitmap, icon, remoteViews, i);
    }

    private void b(RemoteViews remoteViews, int i, Bitmap bitmap, Icon icon) {
        a(bitmap, icon, remoteViews, i);
    }

    private RemoteViews m() {
        RemoteViews h4 = h();
        if (this.f19734p) {
            h4.setBoolean(R.id.custom_title, "setSingleLine", false);
            h4.setBoolean(R.id.custom_title_native, "setSingleLine", false);
            h4.setInt(R.id.custom_title, "setMaxLines", 2);
            h4.setInt(R.id.custom_title_native, "setMaxLines", 2);
            h4.setInt(R.id.custom_message, "setMaxLines", 2);
            h4.setInt(R.id.custom_message_native, "setMaxLines", 2);
        }
        h4.setViewVisibility(R.id.custom_base_container, 0);
        h4.setOnClickPendingIntent(R.id.custom_base_container, null);
        PushNotificationData.RatingV1 ratingV1 = this.f19723b.getRatingV1();
        h4.setOnClickPendingIntent(R.id.custom_head_container, null);
        if (ratingV1 != null) {
            h4.setTextViewText(R.id.custom_title, new WEHtmlParserInterface().fromHtml(ratingV1.getBigContentTitle()));
            h4.setTextViewText(R.id.custom_message, new WEHtmlParserInterface().fromHtml(ratingV1.getMessage()));
            h4.setTextViewText(R.id.custom_title_native, new WEHtmlParserInterface().fromHtml(ratingV1.getBigContentTitle()));
            h4.setTextViewText(R.id.custom_message_native, new WEHtmlParserInterface().fromHtml(ratingV1.getMessage()));
            if (TextUtils.isEmpty(ratingV1.getSummary())) {
                h4.setViewVisibility(R.id.custom_summary_native, 8);
                h4.setViewVisibility(R.id.custom_summary, 8);
            } else {
                h4.setTextViewText(R.id.custom_summary, new WEHtmlParserInterface().fromHtml(ratingV1.getSummary()));
                h4.setTextViewText(R.id.custom_summary_native, new WEHtmlParserInterface().fromHtml(ratingV1.getSummary()));
            }
            h4.setInt(R.id.custom_container, "setBackgroundColor", this.f19723b.getBackgroundColor());
        }
        return h4;
    }

    private void n() {
        this.g.setViewVisibility(R.id.app_name, 8);
        this.g.setViewVisibility(R.id.custom_summary, 8);
        this.g.setViewVisibility(R.id.custom_notification_time, 8);
        this.g.setViewVisibility(R.id.custom_title, 8);
        this.g.setViewVisibility(R.id.custom_message, 8);
        this.g.setViewVisibility(R.id.rating_v1_submit, 8);
    }

    private void o() {
        this.g.setViewVisibility(R.id.app_name_native, 8);
        this.g.setViewVisibility(R.id.custom_summary_native, 8);
        this.g.setViewVisibility(R.id.custom_notification_time_native, 8);
        this.g.setViewVisibility(R.id.custom_title_native, 8);
        this.g.setViewVisibility(R.id.custom_message_native, 8);
        this.g.setViewVisibility(R.id.rating_v1_submit_native, 8);
    }

    @Override // com.webengage.sdk.android.actions.render.k
    public void d() {
        int i;
        int i3;
        int i6 = Build.VERSION.SDK_INT;
        PushNotificationData.RatingV1 ratingV1 = this.f19723b.getRatingV1();
        this.g = m();
        RemoteViews remoteViews = new RemoteViews(this.f19722a.getPackageName(), R.layout.rating_v1);
        remoteViews.setInt(R.id.rating_v1_star_body, "setBackgroundColor", this.f19723b.getBackgroundColor());
        if (this.n == null) {
            this.n = Long.valueOf(System.currentTimeMillis());
        }
        this.f19727f.setWhen(this.n.longValue());
        int applyDimension = (int) TypedValue.applyDimension(1, this.f19734p ? 4 : 16, this.f19722a.getResources().getDisplayMetrics());
        if (!this.f19726e.isEmpty() || this.f19723b.getRatingV1().getContentMessage() != null || this.f19723b.getRatingV1().getContentTitle() != null) {
            remoteViews.setViewVisibility(R.id.rating_v1_frame, 0);
        }
        if (this.l) {
            remoteViews.setViewVisibility(R.id.rating_v1_image, 8);
            this.f19735q.a(remoteViews, this.f19726e, this.f19722a, R.id.rating_viewflipper);
        } else if (this.f19726e.size() == 1) {
            remoteViews.setViewVisibility(R.id.rating_v1_image, 0);
            a(this.f19726e.get(0), remoteViews, R.id.rating_v1_image);
        } else {
            remoteViews.setInt(R.id.rating_v1_frame, "setBackgroundColor", ratingV1.getContentBackgroundColor());
        }
        if (this.f19723b.getRatingV1().getContentTitle() != null) {
            remoteViews.setViewVisibility(R.id.rating_v1_title, 0);
            remoteViews.setTextViewText(R.id.rating_v1_title, new WEHtmlParserInterface().fromHtml(ratingV1.getContentTitle()));
            remoteViews.setTextColor(R.id.rating_v1_title, this.f19723b.getRatingV1().getContentTextColor());
            remoteViews.setViewPadding(R.id.rating_v1_title, applyDimension, 0, applyDimension, 0);
        }
        if (this.f19723b.getRatingV1().getContentMessage() != null) {
            remoteViews.setViewVisibility(R.id.rating_v1_message, 0);
            remoteViews.setTextViewText(R.id.rating_v1_message, new WEHtmlParserInterface().fromHtml(ratingV1.getContentMessage()));
            remoteViews.setTextColor(R.id.rating_v1_message, this.f19723b.getRatingV1().getContentTextColor());
            remoteViews.setViewPadding(R.id.rating_v1_message, applyDimension, 0, applyDimension, 0);
        }
        if (TextUtils.isEmpty(ratingV1.getSummary())) {
            remoteViews.setViewVisibility(R.id.custom_summary, 8);
            remoteViews.setViewVisibility(R.id.custom_summary_native, 8);
        } else {
            remoteViews.setTextViewText(R.id.custom_summary, new WEHtmlParserInterface().fromHtml(ratingV1.getSummary()));
            remoteViews.setTextViewText(R.id.custom_summary_native, new WEHtmlParserInterface().fromHtml(ratingV1.getSummary()));
            if (i6 >= 31) {
                this.f19727f.setSubText(new WEHtmlParserInterface().fromHtml(ratingV1.getSummary()));
            }
        }
        remoteViews.setTextViewText(R.id.rating_v1_submit, new WEHtmlParserInterface().fromHtml(this.f19723b.getRatingV1().getSubmitCTA().getText()));
        remoteViews.setTextViewText(R.id.rating_v1_submit_native, new WEHtmlParserInterface().fromHtml(this.f19723b.getRatingV1().getSubmitCTA().getText()));
        if (this.f19733o.intValue() <= 0) {
            remoteViews.setOnClickPendingIntent(R.id.rating_v1_submit, null);
            remoteViews.setOnClickPendingIntent(R.id.rating_v1_submit_native, null);
        } else {
            PendingIntent constructPushRatingSubmitPendingIntent = PendingIntentFactory.constructPushRatingSubmitPendingIntent(this.f19722a, this.f19723b, this.f19733o.intValue());
            remoteViews.setOnClickPendingIntent(R.id.rating_v1_submit, constructPushRatingSubmitPendingIntent);
            remoteViews.setOnClickPendingIntent(R.id.rating_v1_submit_native, constructPushRatingSubmitPendingIntent);
        }
        Bitmap decodeResource = BitmapFactory.decodeResource(this.f19722a.getResources(), R.drawable.star_selected);
        Bitmap decodeResource2 = BitmapFactory.decodeResource(this.f19722a.getResources(), R.drawable.star_unselected);
        Icon createWithResource = Icon.createWithResource(this.f19722a, R.drawable.star_selected);
        Icon createWithResource2 = Icon.createWithResource(this.f19722a, R.drawable.star_unselected);
        for (int i7 = 1; i7 <= this.f19723b.getRatingV1().getRateScale(); i7++) {
            Bundle bundle = new Bundle();
            bundle.putInt("current", i7);
            bundle.putLong("when", this.n.longValue());
            bundle.putBoolean("we_wk_render", true);
            PendingIntent constructRerenderPendingIntent = PendingIntentFactory.constructRerenderPendingIntent(this.f19722a, this.f19723b, "rating_v1_star" + i7, bundle);
            switch (i7) {
                case 1:
                    remoteViews.setViewVisibility(R.id.rating_v1_star1, 0);
                    remoteViews.setOnClickPendingIntent(R.id.rating_v1_star1, constructRerenderPendingIntent);
                    if (i7 <= this.f19733o.intValue()) {
                        i3 = R.id.rating_v1_star1;
                        a(remoteViews, i3, decodeResource, createWithResource);
                        break;
                    } else {
                        i = R.id.rating_v1_star1;
                        b(remoteViews, i, decodeResource2, createWithResource2);
                        break;
                    }
                case 2:
                    remoteViews.setViewVisibility(R.id.rating_v1_star2, 0);
                    remoteViews.setOnClickPendingIntent(R.id.rating_v1_star2, constructRerenderPendingIntent);
                    if (i7 <= this.f19733o.intValue()) {
                        i3 = R.id.rating_v1_star2;
                        a(remoteViews, i3, decodeResource, createWithResource);
                        break;
                    } else {
                        i = R.id.rating_v1_star2;
                        b(remoteViews, i, decodeResource2, createWithResource2);
                        break;
                    }
                case 3:
                    remoteViews.setViewVisibility(R.id.rating_v1_star3, 0);
                    remoteViews.setOnClickPendingIntent(R.id.rating_v1_star3, constructRerenderPendingIntent);
                    if (i7 <= this.f19733o.intValue()) {
                        i3 = R.id.rating_v1_star3;
                        a(remoteViews, i3, decodeResource, createWithResource);
                        break;
                    } else {
                        i = R.id.rating_v1_star3;
                        b(remoteViews, i, decodeResource2, createWithResource2);
                        break;
                    }
                case 4:
                    remoteViews.setViewVisibility(R.id.rating_v1_star4, 0);
                    remoteViews.setOnClickPendingIntent(R.id.rating_v1_star4, constructRerenderPendingIntent);
                    if (i7 <= this.f19733o.intValue()) {
                        i3 = R.id.rating_v1_star4;
                        a(remoteViews, i3, decodeResource, createWithResource);
                        break;
                    } else {
                        i = R.id.rating_v1_star4;
                        b(remoteViews, i, decodeResource2, createWithResource2);
                        break;
                    }
                case 5:
                    remoteViews.setViewVisibility(R.id.rating_v1_star5, 0);
                    remoteViews.setOnClickPendingIntent(R.id.rating_v1_star5, constructRerenderPendingIntent);
                    if (i7 <= this.f19733o.intValue()) {
                        i3 = R.id.rating_v1_star5;
                        a(remoteViews, i3, decodeResource, createWithResource);
                        break;
                    } else {
                        i = R.id.rating_v1_star5;
                        b(remoteViews, i, decodeResource2, createWithResource2);
                        break;
                    }
                case 6:
                    remoteViews.setViewVisibility(R.id.rating_v1_star6, 0);
                    remoteViews.setOnClickPendingIntent(R.id.rating_v1_star6, constructRerenderPendingIntent);
                    if (i7 <= this.f19733o.intValue()) {
                        i3 = R.id.rating_v1_star6;
                        a(remoteViews, i3, decodeResource, createWithResource);
                        break;
                    } else {
                        i = R.id.rating_v1_star6;
                        b(remoteViews, i, decodeResource2, createWithResource2);
                        break;
                    }
                case 7:
                    remoteViews.setViewVisibility(R.id.rating_v1_star7, 0);
                    remoteViews.setOnClickPendingIntent(R.id.rating_v1_star7, constructRerenderPendingIntent);
                    if (i7 <= this.f19733o.intValue()) {
                        i3 = R.id.rating_v1_star7;
                        a(remoteViews, i3, decodeResource, createWithResource);
                        break;
                    } else {
                        i = R.id.rating_v1_star7;
                        b(remoteViews, i, decodeResource2, createWithResource2);
                        break;
                    }
                case 8:
                    remoteViews.setViewVisibility(R.id.rating_v1_star8, 0);
                    remoteViews.setOnClickPendingIntent(R.id.rating_v1_star8, constructRerenderPendingIntent);
                    if (i7 <= this.f19733o.intValue()) {
                        i3 = R.id.rating_v1_star8;
                        a(remoteViews, i3, decodeResource, createWithResource);
                        break;
                    } else {
                        i = R.id.rating_v1_star8;
                        b(remoteViews, i, decodeResource2, createWithResource2);
                        break;
                    }
                case 9:
                    remoteViews.setViewVisibility(R.id.rating_v1_star9, 0);
                    remoteViews.setOnClickPendingIntent(R.id.rating_v1_star9, constructRerenderPendingIntent);
                    if (i7 <= this.f19733o.intValue()) {
                        i3 = R.id.rating_v1_star9;
                        a(remoteViews, i3, decodeResource, createWithResource);
                        break;
                    } else {
                        i = R.id.rating_v1_star9;
                        b(remoteViews, i, decodeResource2, createWithResource2);
                        break;
                    }
                case 10:
                    remoteViews.setViewVisibility(R.id.rating_v1_star10, 0);
                    remoteViews.setOnClickPendingIntent(R.id.rating_v1_star10, constructRerenderPendingIntent);
                    if (i7 <= this.f19733o.intValue()) {
                        i3 = R.id.rating_v1_star10;
                        a(remoteViews, i3, decodeResource, createWithResource);
                        break;
                    } else {
                        i = R.id.rating_v1_star10;
                        b(remoteViews, i, decodeResource2, createWithResource2);
                        break;
                    }
            }
        }
        this.g.removeAllViews(R.id.custom_base_container);
        this.g.addView(R.id.custom_base_container, remoteViews);
        this.g.setInt(R.id.custom_base_container, "setBackgroundColor", this.f19723b.getBackgroundColor());
        if (Color.parseColor("#00000000") == this.f19723b.getBackgroundColor()) {
            o();
        } else {
            n();
        }
    }

    @Override // com.webengage.sdk.android.actions.render.k
    public void g() {
        HashMap hashMap = new HashMap();
        if (this.f19723b.getRatingV1() != null) {
            if (this.f19723b.getRatingV1().getImageUrl() != null) {
                hashMap.put("accept", WENetworkUtil.getAcceptHeadersForPushImages(this.f19723b.getRatingV1().getImageUrl()));
                InputStream a6 = a(new RequestObject.Builder(this.f19723b.getRatingV1().getImageUrl(), RequestMethod.GET, this.f19722a).setCachePolicy(6).b("landscape").setHeaders(hashMap).a(1).build());
                if (a6 != null) {
                    try {
                        a6.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
            }
            if (this.f19723b.getRatingV1().getIconUrl() != null) {
                hashMap.put("accept", WENetworkUtil.getAcceptHeadersForPushImages(this.f19723b.getRatingV1().getIconUrl()));
                InputStream a7 = a(new RequestObject.Builder(this.f19723b.getRatingV1().getIconUrl(), RequestMethod.GET, this.f19722a).setCachePolicy(6).b("portrait").setHeaders(hashMap).a(1).build());
                if (a7 != null) {
                    try {
                        a7.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    @Override // com.webengage.sdk.android.actions.render.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j() {
        /*
            r8 = this;
            com.webengage.sdk.android.actions.render.PushNotificationData r0 = r8.f19723b
            com.webengage.sdk.android.actions.render.PushNotificationData$RatingV1 r0 = r0.getRatingV1()
            java.lang.String r0 = r0.getImageUrl()
            java.lang.String r1 = "data"
            r2 = 0
            r3 = 4
            r4 = 1
            if (r0 == 0) goto L72
            com.webengage.sdk.android.utils.http.RequestObject$Builder r0 = new com.webengage.sdk.android.utils.http.RequestObject$Builder
            com.webengage.sdk.android.actions.render.PushNotificationData r5 = r8.f19723b
            com.webengage.sdk.android.actions.render.PushNotificationData$RatingV1 r5 = r5.getRatingV1()
            java.lang.String r5 = r5.getImageUrl()
            com.webengage.sdk.android.utils.http.RequestMethod r6 = com.webengage.sdk.android.utils.http.RequestMethod.GET
            android.content.Context r7 = r8.f19722a
            r0.<init>(r5, r6, r7)
            com.webengage.sdk.android.utils.http.RequestObject$Builder r0 = r0.setCachePolicy(r3)
            com.webengage.sdk.android.utils.http.RequestObject r0 = r0.build()
            android.content.Context r5 = r8.f19722a     // Catch: java.lang.Exception -> L67
            java.util.Map r0 = com.webengage.sdk.android.utils.http.WENetworkUtil.makeRequest(r5, r0, r4, r4)     // Catch: java.lang.Exception -> L67
            java.lang.Object r5 = r0.get(r1)     // Catch: java.lang.Exception -> L67
            java.io.InputStream r5 = (java.io.InputStream) r5     // Catch: java.lang.Exception -> L67
            java.lang.String r6 = "content-type"
            java.lang.Object r0 = r0.get(r6)     // Catch: java.lang.Exception -> L68
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L68
            java.lang.String r6 = "image/gif"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Exception -> L68
            if (r0 == 0) goto L58
            r8.l = r4     // Catch: java.lang.Exception -> L68
            com.webengage.sdk.android.utils.gifUtils.WEGifHelper r0 = r8.f19735q     // Catch: java.lang.Exception -> L68
            java.util.ArrayList r0 = r0.a(r5)     // Catch: java.lang.Exception -> L68
            if (r0 == 0) goto L63
            java.util.List<android.graphics.Bitmap> r6 = r8.f19726e     // Catch: java.lang.Exception -> L68
            r6.addAll(r0)     // Catch: java.lang.Exception -> L68
            goto L63
        L58:
            android.graphics.Bitmap r0 = r8.a(r5)     // Catch: java.lang.Exception -> L68
            if (r0 == 0) goto L63
            java.util.List<android.graphics.Bitmap> r6 = r8.f19726e     // Catch: java.lang.Exception -> L68
            r6.add(r0)     // Catch: java.lang.Exception -> L68
        L63:
            r5.close()     // Catch: java.lang.Exception -> L68
            goto L72
        L67:
            r5 = r2
        L68:
            if (r5 == 0) goto L72
            r5.close()     // Catch: java.io.IOException -> L6e
            goto L72
        L6e:
            r0 = move-exception
            r0.printStackTrace()
        L72:
            com.webengage.sdk.android.actions.render.PushNotificationData r0 = r8.f19723b
            com.webengage.sdk.android.actions.render.PushNotificationData$RatingV1 r0 = r0.getRatingV1()
            java.lang.String r0 = r0.getIconUrl()
            if (r0 == 0) goto Lc6
            com.webengage.sdk.android.utils.http.RequestObject$Builder r0 = new com.webengage.sdk.android.utils.http.RequestObject$Builder
            com.webengage.sdk.android.actions.render.PushNotificationData r5 = r8.f19723b
            com.webengage.sdk.android.actions.render.PushNotificationData$RatingV1 r5 = r5.getRatingV1()
            java.lang.String r5 = r5.getIconUrl()
            com.webengage.sdk.android.utils.http.RequestMethod r6 = com.webengage.sdk.android.utils.http.RequestMethod.GET
            android.content.Context r7 = r8.f19722a
            r0.<init>(r5, r6, r7)
            com.webengage.sdk.android.utils.http.RequestObject$Builder r0 = r0.setCachePolicy(r3)
            com.webengage.sdk.android.utils.http.RequestObject r0 = r0.build()
            android.content.Context r3 = r8.f19722a     // Catch: java.lang.Exception -> Lb8
            java.util.Map r0 = com.webengage.sdk.android.utils.http.WENetworkUtil.makeRequest(r3, r0, r4, r4)     // Catch: java.lang.Exception -> Lb8
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Exception -> Lb8
            java.io.InputStream r0 = (java.io.InputStream) r0     // Catch: java.lang.Exception -> Lb8
            android.graphics.Bitmap r1 = r8.a(r0)     // Catch: java.lang.Exception -> Lb1
            if (r1 == 0) goto Lb4
            java.util.List<android.graphics.Bitmap> r2 = r8.f19726e     // Catch: java.lang.Exception -> Lb1
            r2.add(r1)     // Catch: java.lang.Exception -> Lb1
            goto Lb4
        Lb1:
            r1 = move-exception
            r2 = r0
            goto Lb9
        Lb4:
            r0.close()     // Catch: java.lang.Exception -> Lb1
            goto Lc6
        Lb8:
            r1 = move-exception
        Lb9:
            if (r2 == 0) goto Lc3
            r2.close()     // Catch: java.io.IOException -> Lbf
            goto Lc3
        Lbf:
            r0 = move-exception
            r0.printStackTrace()
        Lc3:
            r1.printStackTrace()
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.render.m.j():void");
    }

    @Override // com.webengage.sdk.android.actions.render.k, com.webengage.sdk.android.callbacks.CustomPushRender
    public boolean onRender(Context context, PushNotificationData pushNotificationData) {
        if (Build.VERSION.SDK_INT >= 31 && context.getApplicationInfo().targetSdkVersion >= 31) {
            this.f19734p = true;
        }
        return super.onRender(context, pushNotificationData);
    }

    @Override // com.webengage.sdk.android.actions.render.k, com.webengage.sdk.android.callbacks.CustomPushRerender
    public boolean onRerender(Context context, PushNotificationData pushNotificationData, Bundle bundle) {
        if (bundle != null) {
            this.n = Long.valueOf(bundle.getLong("when"));
            this.f19733o = Integer.valueOf(bundle.getInt("current"));
        }
        if (Build.VERSION.SDK_INT >= 31 && context.getApplicationInfo().targetSdkVersion >= 31) {
            this.f19734p = true;
        }
        return super.onRerender(context, pushNotificationData, bundle);
    }
}
