package com.webengage.sdk.android.actions.render;

import android.content.Context;
import android.webkit.JavascriptInterface;

/* loaded from: classes4.dex */
class f {

    /* renamed from: a, reason: collision with root package name */
    InAppNotificationData f19687a;

    /* renamed from: b, reason: collision with root package name */
    n f19688b;

    /* renamed from: c, reason: collision with root package name */
    Context f19689c;

    public f(InAppNotificationData inAppNotificationData, n nVar) {
        this.f19687a = inAppNotificationData;
        this.f19688b = nVar;
        this.f19689c = nVar.getActivity().getApplicationContext();
    }

    @JavascriptInterface
    public String getData() {
        return this.f19687a.getData().toString();
    }

    @JavascriptInterface
    public String getLayoutId() {
        return this.f19687a.getLayoutId();
    }

    @JavascriptInterface
    public void onClick(String str, String str2, boolean z) {
        this.f19688b.a(str, str2, z);
    }

    @JavascriptInterface
    public void onClose() {
        this.f19688b.c();
    }

    @JavascriptInterface
    public void onError(String str) {
        this.f19688b.a(str);
    }

    @JavascriptInterface
    public void onOpen() {
        try {
            this.f19688b.d();
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public void trackEvent(String str, String str2) {
        this.f19688b.a(str, str2);
    }
}
