package com.webengage.sdk.android.actions.render;

import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.RemoteViews;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.PendingIntentFactory;
import com.webengage.sdk.android.PushUtils;
import com.webengage.sdk.android.R;
import com.webengage.sdk.android.actions.render.PushNotificationData;
import com.webengage.sdk.android.callbacks.CustomPushRender;
import com.webengage.sdk.android.callbacks.CustomPushRerender;
import com.webengage.sdk.android.utils.htmlspanner.WEHtmlParserInterface;
import com.webengage.sdk.android.utils.http.RequestMethod;
import com.webengage.sdk.android.utils.http.RequestObject;
import com.webengage.sdk.android.utils.http.WENetworkUtil;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
class d extends k implements CustomPushRender, CustomPushRerender {
    private Long n = null;

    /* renamed from: o, reason: collision with root package name */
    private int f19671o = 0;

    /* renamed from: p, reason: collision with root package name */
    private String f19672p = "right";

    /* renamed from: q, reason: collision with root package name */
    private int f19673q = 0;

    /* renamed from: r, reason: collision with root package name */
    private int f19674r = 0;

    /* renamed from: s, reason: collision with root package name */
    private int f19675s = 0;

    /* renamed from: t, reason: collision with root package name */
    private int f19676t = 0;

    /* renamed from: u, reason: collision with root package name */
    private boolean f19677u = false;

    /* renamed from: v, reason: collision with root package name */
    private boolean f19678v = false;

    /* renamed from: w, reason: collision with root package name */
    private boolean f19679w = false;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.util.Pair<java.lang.Integer, android.graphics.Bitmap>] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.util.Pair] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    private Pair<Integer, Bitmap> a(int i, int i3, int i6) {
        List<CarouselV1CallToAction> callToActions;
        InputStream inputStream;
        ?? r12 = 0;
        r12 = 0;
        r12 = 0;
        if (this.f19723b.getCarouselV1Data() != null && (callToActions = this.f19723b.getCarouselV1Data().getCallToActions()) != null) {
            int i7 = i;
            do {
                try {
                    inputStream = (InputStream) WENetworkUtil.makeRequest(this.f19722a, new RequestObject.Builder(callToActions.get(i7).getImageURL(), RequestMethod.GET, this.f19722a).setCachePolicy(4).build(), true, true).get("data");
                    try {
                        Bitmap a6 = a(inputStream);
                        if (a6 != null) {
                            r12 = Pair.create(Integer.valueOf(i7), a6);
                            break;
                        }
                        i7 = (i3 == 1 ? i7 + 1 : (i7 - 1) + i6) % i6;
                        inputStream.close();
                    } catch (Exception unused) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                            }
                        }
                    }
                } catch (Exception unused2) {
                    inputStream = r12;
                }
            } while (i7 != i);
        }
        return r12;
    }

    private RemoteViews m() {
        RemoteViews h4 = h();
        if (this.f19679w) {
            h4.setInt(R.id.custom_message, "setMaxLines", 2);
            h4.setInt(R.id.custom_message_native, "setMaxLines", 2);
            h4.setBoolean(R.id.custom_title, "setSingleLine", false);
            h4.setBoolean(R.id.custom_title_native, "setSingleLine", false);
            h4.setInt(R.id.custom_title, "setMaxLines", 2);
            h4.setInt(R.id.custom_title_native, "setMaxLines", 2);
        }
        h4.setViewVisibility(R.id.custom_base_container, 0);
        h4.setOnClickPendingIntent(R.id.custom_base_container, null);
        PushNotificationData.CarouselV1 carouselV1Data = this.f19723b.getCarouselV1Data();
        if (carouselV1Data != null) {
            h4.setTextViewText(R.id.custom_title, new WEHtmlParserInterface().fromHtml(carouselV1Data.getBigContentTitle()));
            h4.setTextViewText(R.id.custom_message, new WEHtmlParserInterface().fromHtml(carouselV1Data.getMessage()));
            h4.setTextViewText(R.id.custom_title_native, new WEHtmlParserInterface().fromHtml(carouselV1Data.getBigContentTitle()));
            h4.setTextViewText(R.id.custom_message_native, new WEHtmlParserInterface().fromHtml(carouselV1Data.getMessage()));
            if (TextUtils.isEmpty(carouselV1Data.getSummary())) {
                h4.setViewVisibility(R.id.custom_summary, 8);
                h4.setViewVisibility(R.id.custom_summary_native, 8);
            } else {
                h4.setTextViewText(R.id.custom_summary, new WEHtmlParserInterface().fromHtml(carouselV1Data.getSummary()));
                h4.setTextViewText(R.id.custom_summary_native, new WEHtmlParserInterface().fromHtml(carouselV1Data.getSummary()));
            }
        }
        if (this.f19679w) {
            h4.setViewVisibility(R.id.custom_small_head_container, 8);
            h4.setViewPadding(R.id.custom_head_container, this.f19678v ? this.f19722a.getResources().getDimensionPixelSize(R.dimen.we_push_content_margin_colorbg) : 0, 0, 0, 0);
        }
        if (this.f19678v) {
            h4.setInt(R.id.push_base_container, "setBackgroundColor", this.f19723b.getBackgroundColor());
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
        String text;
        int i;
        int i3;
        if (this.f19726e.size() != this.f19676t) {
            this.g = m();
            RemoteViews remoteViews = new RemoteViews(this.f19722a.getPackageName(), R.layout.carousel_v1);
            remoteViews.setViewVisibility(R.id.carousel_body_portrait, 8);
            remoteViews.setViewVisibility(R.id.carousel_body_landscape, 8);
            remoteViews.setViewVisibility(R.id.next, 8);
            remoteViews.setViewVisibility(R.id.prev, 8);
            this.g.removeAllViews(R.id.custom_base_container);
            if (this.f19678v) {
                n();
                remoteViews.setInt(R.id.carousel_v1_body, "setBackgroundColor", this.f19723b.getBackgroundColor());
                this.g.setInt(R.id.custom_small_head_container, "setBackgroundColor", this.f19723b.getBackgroundColor());
                this.g.setInt(R.id.custom_head_container, "setBackgroundColor", this.f19723b.getBackgroundColor());
                this.g.setInt(R.id.custom_container, "setBackgroundColor", this.f19723b.getBackgroundColor());
            } else {
                o();
            }
            this.g.addView(R.id.custom_base_container, remoteViews);
            return;
        }
        PushNotificationData.CarouselV1 carouselV1Data = this.f19723b.getCarouselV1Data();
        if (carouselV1Data != null) {
            Bundle customData = this.f19723b.getCustomData();
            if (this.n == null) {
                this.n = Long.valueOf(System.currentTimeMillis());
            }
            this.f19727f.setWhen(this.n.longValue());
            int i6 = 0;
            boolean parseBoolean = customData != null ? Boolean.parseBoolean(customData.getString("we_dismiss")) : false;
            List<CarouselV1CallToAction> callToActions = carouselV1Data.getCallToActions();
            this.g = m();
            RemoteViews remoteViews2 = new RemoteViews(this.f19722a.getPackageName(), R.layout.carousel_v1);
            Bundle bundle = new Bundle();
            bundle.putLong("when", this.n.longValue());
            bundle.putBoolean("we_wk_render", true);
            PendingIntent constructCarouselBrowsePendingIntent = PendingIntentFactory.constructCarouselBrowsePendingIntent(this.f19722a, this.f19723b, this.f19673q, "right", "carousel_v1_right", bundle);
            PendingIntent constructCarouselBrowsePendingIntent2 = PendingIntentFactory.constructCarouselBrowsePendingIntent(this.f19722a, this.f19723b, this.f19673q, "left", "carousel_v1_left", bundle);
            remoteViews2.setOnClickPendingIntent(R.id.next, constructCarouselBrowsePendingIntent);
            remoteViews2.setOnClickPendingIntent(R.id.prev, constructCarouselBrowsePendingIntent2);
            remoteViews2.setOnClickPendingIntent(R.id.carousel_portrait_2_container, constructCarouselBrowsePendingIntent);
            remoteViews2.setOnClickPendingIntent(R.id.carousel_portrait_0_container, constructCarouselBrowsePendingIntent2);
            String str = "setFlipInterval";
            String str2 = "WebEngage";
            if ("portrait".equals(carouselV1Data.getMODE())) {
                Logger.d("WebEngage", "rendering manual carousel portrait mode ");
                if (this.f19723b.getCarouselV1Data().getAutoScrollTime() == -1 || !this.f19677u) {
                    while (i6 < this.f19676t) {
                        if (i6 != 0) {
                            if (i6 == 1) {
                                a(this.f19726e.get(i6), remoteViews2, R.id.carousel_portrait_1_image);
                                a(remoteViews2, callToActions.get(this.f19673q).getText(), R.id.carousel_portrait_1_desc, R.id.carousel_portrait_1_desc_container);
                                PendingIntent constructPushClickPendingIntent = PendingIntentFactory.constructPushClickPendingIntent(this.f19722a, this.f19723b, callToActions.get(this.f19673q), parseBoolean);
                                remoteViews2.setOnClickPendingIntent(R.id.carousel_portrait_1_container, constructPushClickPendingIntent);
                                this.g.setOnClickPendingIntent(R.id.custom_head_container, constructPushClickPendingIntent);
                            } else if (i6 == 2) {
                                a(this.f19726e.get(i6), remoteViews2, R.id.carousel_portrait_2_image);
                                text = callToActions.get(this.f19674r).getText();
                                i = R.id.carousel_portrait_2_desc;
                                i3 = R.id.carousel_portrait_2_desc_container;
                            }
                            i6++;
                        } else {
                            a(this.f19726e.get(i6), remoteViews2, R.id.carousel_portrait_0_image);
                            text = callToActions.get(this.f19675s).getText();
                            i = R.id.carousel_portrait_0_desc;
                            i3 = R.id.carousel_portrait_0_desc_container;
                        }
                        a(remoteViews2, text, i, i3);
                        i6++;
                    }
                    remoteViews2.setViewVisibility(R.id.carousel_body_landscape, 8);
                } else {
                    Logger.d("WebEngage", "rendering auto carousel portrait mode ");
                    remoteViews2 = new RemoteViews(this.f19722a.getPackageName(), R.layout.autocarousel);
                    int i7 = 0;
                    while (i7 < this.f19726e.size()) {
                        int size = (this.f19726e.size() + (i7 - 1)) % this.f19726e.size();
                        int i8 = i7 + 1;
                        int size2 = i8 % this.f19726e.size();
                        RemoteViews remoteViews3 = new RemoteViews(this.f19722a.getPackageName(), R.layout.autocarousel_item);
                        remoteViews3.setViewVisibility(R.id.carousel_body_landscape, 8);
                        a(this.f19726e.get(i7), remoteViews3, R.id.carousel_portrait_1_image);
                        a(remoteViews3, callToActions.get(i7).getText(), R.id.carousel_portrait_1_desc, R.id.carousel_portrait_1_desc_container);
                        a(this.f19726e.get(size), remoteViews3, R.id.carousel_portrait_0_image);
                        a(remoteViews3, callToActions.get(size).getText(), R.id.carousel_portrait_0_desc, R.id.carousel_portrait_0_desc_container);
                        a(this.f19726e.get(size2), remoteViews3, R.id.carousel_portrait_2_image);
                        a(remoteViews3, callToActions.get(size2).getText(), R.id.carousel_portrait_2_desc, R.id.carousel_portrait_2_desc_container);
                        String str3 = str;
                        PendingIntent constructCarouselBrowsePendingIntent3 = PendingIntentFactory.constructCarouselBrowsePendingIntent(this.f19722a, this.f19723b, i7, "left", "autocarousel_v1_left", bundle);
                        PendingIntent constructCarouselBrowsePendingIntent4 = PendingIntentFactory.constructCarouselBrowsePendingIntent(this.f19722a, this.f19723b, i7, "right", "autocarousel_v1_right", bundle);
                        PendingIntent constructPushClickPendingIntent2 = PendingIntentFactory.constructPushClickPendingIntent(this.f19722a, this.f19723b, callToActions.get(i7), parseBoolean);
                        remoteViews3.setOnClickPendingIntent(R.id.prev, constructCarouselBrowsePendingIntent3);
                        remoteViews3.setOnClickPendingIntent(R.id.next, constructCarouselBrowsePendingIntent4);
                        remoteViews3.setOnClickPendingIntent(R.id.carousel_portrait_1_container, constructPushClickPendingIntent2);
                        this.g.setOnClickPendingIntent(R.id.custom_head_container, constructPushClickPendingIntent2);
                        remoteViews2.addView(R.id.carousel_v1_viewflipper, remoteViews3);
                        remoteViews2.setInt(R.id.carousel_v1_viewflipper, str3, this.f19723b.getCarouselV1Data().getAutoScrollTime());
                        i7 = i8;
                        str = str3;
                    }
                }
            } else if ("landscape".equals(carouselV1Data.getMODE())) {
                if (this.f19723b.getCarouselV1Data().getAutoScrollTime() == -1 || !this.f19677u) {
                    Logger.d("WebEngage", "rendering manual carousel landscape mode ");
                    remoteViews2.setViewVisibility(R.id.carousel_body_portrait, 8);
                    a(this.f19726e.get(0), remoteViews2, R.id.carousel_landscape_image);
                    a(remoteViews2, callToActions.get(this.f19673q).getText(), R.id.carousel_landscape_desc, R.id.carousel_landscape_desc_container);
                    PendingIntent constructPushClickPendingIntent3 = PendingIntentFactory.constructPushClickPendingIntent(this.f19722a, this.f19723b, callToActions.get(this.f19673q), parseBoolean);
                    remoteViews2.setOnClickPendingIntent(R.id.carousel_landscape_container, constructPushClickPendingIntent3);
                    this.g.setOnClickPendingIntent(R.id.custom_head_container, constructPushClickPendingIntent3);
                } else {
                    Logger.d("WebEngage", "rendering auto carousel landscape mode ");
                    remoteViews2 = new RemoteViews(this.f19722a.getPackageName(), R.layout.autocarousel);
                    Logger.d("WebEngage", "validImageSize " + this.f19726e.size());
                    while (i6 < this.f19726e.size()) {
                        Logger.d(str2, "adding text - " + callToActions.get(i6));
                        RemoteViews remoteViews4 = new RemoteViews(this.f19722a.getPackageName(), R.layout.autocarousel_item);
                        remoteViews4.setViewVisibility(R.id.carousel_body_portrait, 8);
                        a(this.f19726e.get(i6), remoteViews4, R.id.carousel_landscape_image);
                        a(remoteViews4, callToActions.get(i6).getText(), R.id.carousel_landscape_desc, R.id.carousel_landscape_desc_container);
                        String str4 = str2;
                        int i9 = i6;
                        PendingIntent constructCarouselBrowsePendingIntent5 = PendingIntentFactory.constructCarouselBrowsePendingIntent(this.f19722a, this.f19723b, i9, "left", "autocarousel_v1_left", bundle);
                        PendingIntent constructCarouselBrowsePendingIntent6 = PendingIntentFactory.constructCarouselBrowsePendingIntent(this.f19722a, this.f19723b, i9, "right", "autocarousel_v1_right", bundle);
                        PendingIntent constructPushClickPendingIntent4 = PendingIntentFactory.constructPushClickPendingIntent(this.f19722a, this.f19723b, callToActions.get(i9), parseBoolean);
                        remoteViews4.setOnClickPendingIntent(R.id.prev, constructCarouselBrowsePendingIntent5);
                        remoteViews4.setOnClickPendingIntent(R.id.next, constructCarouselBrowsePendingIntent6);
                        remoteViews4.setOnClickPendingIntent(R.id.carousel_landscape_container, constructPushClickPendingIntent4);
                        this.g.setOnClickPendingIntent(R.id.custom_head_container, constructPushClickPendingIntent4);
                        remoteViews2.addView(R.id.carousel_v1_viewflipper, remoteViews4);
                        remoteViews2.setInt(R.id.carousel_v1_viewflipper, "setFlipInterval", this.f19723b.getCarouselV1Data().getAutoScrollTime());
                        i6 = i9 + 1;
                        str2 = str4;
                    }
                }
            }
            this.g.removeAllViews(R.id.custom_base_container);
            if (this.f19678v) {
                n();
                remoteViews2.setInt(R.id.carousel_v1_body, "setBackgroundColor", this.f19723b.getBackgroundColor());
                this.g.setInt(R.id.custom_small_head_container, "setBackgroundColor", this.f19723b.getBackgroundColor());
                this.g.setInt(R.id.custom_head_container, "setBackgroundColor", this.f19723b.getBackgroundColor());
                this.g.setInt(R.id.custom_container, "setBackgroundColor", this.f19723b.getBackgroundColor());
            } else {
                o();
            }
            this.g.addView(R.id.custom_base_container, remoteViews2);
        }
    }

    @Override // com.webengage.sdk.android.actions.render.k
    public void g() {
        if (this.f19723b.getCarouselV1Data() != null) {
            String mode = this.f19723b.getCarouselV1Data().getMODE();
            List<CarouselV1CallToAction> callToActions = this.f19723b.getCarouselV1Data().getCallToActions();
            if (callToActions != null) {
                Iterator<CarouselV1CallToAction> it = callToActions.iterator();
                while (it.hasNext()) {
                    String imageURL = it.next().getImageURL();
                    if (imageURL != null && !imageURL.isEmpty()) {
                        try {
                            ((InputStream) WENetworkUtil.makeRequest(this.f19722a, new RequestObject.Builder(imageURL, RequestMethod.GET, this.f19722a).setCachePolicy(6).b(mode).setHeaders(androidx.appcompat.view.a.d("accept", "image/webp")).a(1).build(), true, true).get("data")).close();
                        } catch (Exception e6) {
                            e6.printStackTrace();
                        }
                    }
                }
            }
            this.f19671o = this.f19723b.getCarouselV1Data().getSize() - 1;
        }
    }

    @Override // com.webengage.sdk.android.actions.render.k
    public void j() {
        Pair<Integer, Bitmap> a6;
        String mode = this.f19723b.getCarouselV1Data().getMODE();
        int size = this.f19723b.getCarouselV1Data().getSize();
        if (this.f19677u) {
            for (int i = 0; i < size; i++) {
                this.f19676t = size;
                Pair<Integer, Bitmap> a7 = a(i, -1, size);
                if (a7 != null) {
                    this.f19726e.add((Bitmap) a7.second);
                }
            }
            return;
        }
        if (!"portrait".equals(mode)) {
            if ("landscape".equals(mode)) {
                this.f19676t = 1;
                if ("left".equals(this.f19672p)) {
                    a6 = a(((this.f19671o - 1) + size) % size, -1, size);
                    if (a6 == null) {
                        return;
                    }
                } else if (!"right".equals(this.f19672p) || (a6 = a((this.f19671o + 1) % size, 1, size)) == null) {
                    return;
                }
                this.f19673q = ((Integer) a6.first).intValue();
                this.f19726e.add((Bitmap) a6.second);
                return;
            }
            return;
        }
        this.f19676t = 3;
        if (this.f19672p.equals("left")) {
            Pair<Integer, Bitmap> a8 = a(this.f19671o, -1, size);
            if (a8 != null) {
                this.f19674r = ((Integer) a8.first).intValue();
            }
            Pair<Integer, Bitmap> a9 = a(((this.f19674r - 1) + size) % size, -1, size);
            if (a9 != null) {
                this.f19673q = ((Integer) a9.first).intValue();
            }
            Pair<Integer, Bitmap> a10 = a(((this.f19673q - 1) + size) % size, -1, size);
            if (a10 != null) {
                this.f19675s = ((Integer) a10.first).intValue();
                this.f19726e.add((Bitmap) a10.second);
            }
            if (a9 != null) {
                this.f19726e.add((Bitmap) a9.second);
            }
            if (a8 != null) {
                this.f19726e.add((Bitmap) a8.second);
                return;
            }
            return;
        }
        if (this.f19672p.equals("right")) {
            Pair<Integer, Bitmap> a11 = a(this.f19671o, 1, size);
            if (a11 != null) {
                this.f19675s = ((Integer) a11.first).intValue();
            }
            Pair<Integer, Bitmap> a12 = a((this.f19675s + 1) % size, 1, size);
            if (a12 != null) {
                this.f19673q = ((Integer) a12.first).intValue();
            }
            Pair<Integer, Bitmap> a13 = a((this.f19673q + 1) % size, 1, size);
            if (a11 != null) {
                this.f19726e.add((Bitmap) a11.second);
            }
            if (a12 != null) {
                this.f19726e.add((Bitmap) a12.second);
            }
            if (a13 != null) {
                this.f19726e.add((Bitmap) a13.second);
                this.f19674r = ((Integer) a13.first).intValue();
            }
        }
    }

    @Override // com.webengage.sdk.android.actions.render.k, com.webengage.sdk.android.callbacks.CustomPushRender
    public boolean onRender(Context context, PushNotificationData pushNotificationData) {
        if (pushNotificationData.getCarouselV1Data().getAutoScrollTime() != -1) {
            this.f19677u = true;
        }
        if (pushNotificationData.getBackgroundColor() != Color.parseColor("#00000000")) {
            this.f19678v = true;
        }
        if (Build.VERSION.SDK_INT >= 31 && context.getApplicationInfo().targetSdkVersion >= 31) {
            this.f19679w = true;
        }
        return super.onRender(context, pushNotificationData);
    }

    @Override // com.webengage.sdk.android.actions.render.k, com.webengage.sdk.android.callbacks.CustomPushRerender
    public boolean onRerender(Context context, PushNotificationData pushNotificationData, Bundle bundle) {
        if (bundle != null) {
            this.n = Long.valueOf(bundle.getLong("when"));
            this.f19671o = bundle.getInt("current");
            this.f19672p = bundle.getString("navigation");
            this.f19677u = bundle.getBoolean("autcarousel_activated");
        }
        if (pushNotificationData.getBackgroundColor() != Color.parseColor("#00000000")) {
            this.f19678v = true;
        }
        if (Build.VERSION.SDK_INT >= 31 && context.getApplicationInfo().targetSdkVersion >= 31) {
            this.f19679w = true;
        }
        return super.onRerender(context, pushNotificationData, bundle);
    }

    private void a(RemoteViews remoteViews, String str, int i, int i3) {
        int i6;
        String removeEmptyAndSpecialChars = PushUtils.removeEmptyAndSpecialChars(new WEHtmlParserInterface().fromHtml(str).toString());
        if (TextUtils.isEmpty(removeEmptyAndSpecialChars)) {
            i6 = 8;
        } else {
            remoteViews.setTextViewText(i, removeEmptyAndSpecialChars);
            i6 = 0;
        }
        remoteViews.setViewVisibility(i, i6);
        remoteViews.setViewVisibility(i3, i6);
    }
}
