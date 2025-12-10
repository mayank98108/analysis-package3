package com.webengage.sdk.android.actions.render;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;

/* loaded from: classes4.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private final Context f19704a;

    /* renamed from: b, reason: collision with root package name */
    private final PushNotificationData f19705b;

    /* renamed from: c, reason: collision with root package name */
    private final CallToAction f19706c;

    /* renamed from: d, reason: collision with root package name */
    private final String f19707d;

    /* renamed from: e, reason: collision with root package name */
    private final String f19708e;

    /* renamed from: f, reason: collision with root package name */
    private final Bundle f19709f;
    private final Bundle g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f19710h;
    private final boolean i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f19711j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f19712k;
    private final boolean l;

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final Context f19713a;

        /* renamed from: b, reason: collision with root package name */
        private final PushNotificationData f19714b;

        /* renamed from: c, reason: collision with root package name */
        private final CallToAction f19715c;

        /* renamed from: d, reason: collision with root package name */
        private String f19716d;

        /* renamed from: e, reason: collision with root package name */
        private String f19717e;

        /* renamed from: f, reason: collision with root package name */
        private Bundle f19718f;
        private Bundle g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f19719h;
        private boolean i;

        /* renamed from: j, reason: collision with root package name */
        private boolean f19720j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f19721k;
        private boolean l;

        public b(Context context, PushNotificationData pushNotificationData, CallToAction callToAction) {
            this.f19716d = null;
            this.f19717e = null;
            this.f19718f = null;
            this.g = null;
            this.f19719h = true;
            this.i = true;
            this.f19720j = false;
            this.f19721k = false;
            this.l = false;
            this.f19713a = context;
            this.f19714b = pushNotificationData;
            this.f19715c = callToAction;
        }

        public PendingIntent a() {
            return new j(this).a();
        }

        public b c(boolean z) {
            this.f19720j = z;
            return this;
        }

        public b d(boolean z) {
            this.f19721k = z;
            return this;
        }

        public b(Context context, PushNotificationData pushNotificationData, String str) {
            this.f19717e = null;
            this.f19718f = null;
            this.g = null;
            this.f19719h = true;
            this.i = true;
            this.f19720j = false;
            this.f19721k = false;
            this.l = false;
            this.f19713a = context;
            this.f19714b = pushNotificationData;
            this.f19715c = null;
            this.f19716d = str;
        }

        public b b(Bundle bundle) {
            this.g = bundle;
            return this;
        }

        public b e(boolean z) {
            this.l = z;
            return this;
        }

        public b a(Bundle bundle) {
            this.f19718f = bundle;
            return this;
        }

        public b b(String str) {
            this.f19716d = str;
            return this;
        }

        public b a(String str) {
            this.f19717e = str;
            return this;
        }

        public b b(boolean z) {
            this.f19719h = z;
            return this;
        }

        public b a(boolean z) {
            this.i = z;
            return this;
        }
    }

    private j(b bVar) {
        this.f19704a = bVar.f19713a;
        this.f19705b = bVar.f19714b;
        this.f19706c = bVar.f19715c;
        this.f19707d = bVar.f19716d;
        this.f19708e = bVar.f19717e;
        this.f19709f = bVar.f19718f;
        this.g = bVar.g;
        this.f19710h = bVar.f19719h;
        this.i = bVar.i;
        this.f19711j = bVar.f19720j;
        this.f19712k = bVar.f19721k;
        this.l = bVar.l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0074, code lost:
    
        if (r9.f19711j != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.app.PendingIntent a() {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.render.j.a():android.app.PendingIntent");
    }
}
