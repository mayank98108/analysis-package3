package com.webengage.sdk.android.utils.http;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import java.util.Map;

/* loaded from: classes4.dex */
public class RequestObject {

    /* renamed from: a, reason: collision with root package name */
    private String f20252a;

    /* renamed from: b, reason: collision with root package name */
    private final String f20253b;

    /* renamed from: c, reason: collision with root package name */
    private final RequestMethod f20254c;

    /* renamed from: d, reason: collision with root package name */
    private Map<String, String> f20255d;

    /* renamed from: e, reason: collision with root package name */
    private final Object f20256e;

    /* renamed from: f, reason: collision with root package name */
    private final String f20257f;
    private int g;

    /* renamed from: h, reason: collision with root package name */
    private final int f20258h;
    private Context i;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private String f20259a;

        /* renamed from: b, reason: collision with root package name */
        private final String f20260b;

        /* renamed from: c, reason: collision with root package name */
        private final RequestMethod f20261c;
        private Context g;

        /* renamed from: d, reason: collision with root package name */
        private Map<String, String> f20262d = null;

        /* renamed from: e, reason: collision with root package name */
        private Object f20263e = null;

        /* renamed from: f, reason: collision with root package name */
        private String f20264f = null;

        /* renamed from: h, reason: collision with root package name */
        private int f20265h = 0;
        private int i = 3;

        public Builder(String str, RequestMethod requestMethod, Context context) {
            this.g = null;
            this.f20260b = str;
            this.f20261c = requestMethod;
            this.g = context.getApplicationContext();
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public Builder a(int i) {
            this.f20265h = i | this.f20265h;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public Builder b(String str) {
            this.f20264f = str;
            return this;
        }

        public RequestObject build() {
            return new RequestObject(this);
        }

        public Builder setCachePolicy(int i) {
            this.i = i;
            return this;
        }

        public Builder setHeaders(Map<String, String> map) {
            this.f20262d = map;
            return this;
        }

        public Builder setParams(Object obj) {
            this.f20263e = obj;
            return this;
        }

        public Builder a(String str) {
            this.f20259a = str;
            return this;
        }
    }

    private RequestObject(Builder builder) {
        this.f20252a = builder.f20259a;
        this.f20253b = builder.f20260b;
        this.f20254c = builder.f20261c;
        this.f20255d = builder.f20262d;
        this.f20256e = builder.f20263e;
        this.f20257f = builder.f20264f;
        this.g = builder.f20265h;
        this.f20258h = builder.i;
        this.i = builder.g;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.webengage.sdk.android.utils.http.Response a() {
        /*
            r5 = this;
            java.util.List<com.webengage.sdk.android.m1> r0 = com.webengage.sdk.android.utils.http.a.f20284c
            monitor-enter(r0)
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L1c
            r2 = 1
        L8:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> L1c
            if (r3 == 0) goto L1e
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L1c
            com.webengage.sdk.android.m1 r3 = (com.webengage.sdk.android.m1) r3     // Catch: java.lang.Throwable -> L1c
            android.content.Context r4 = r5.i     // Catch: java.lang.Throwable -> L1c
            boolean r3 = r3.a(r5, r4)     // Catch: java.lang.Throwable -> L1c
            r2 = r2 & r3
            goto L8
        L1c:
            r1 = move-exception
            goto L67
        L1e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            android.content.Context r0 = r5.i
            com.webengage.sdk.android.x r0 = com.webengage.sdk.android.x.a(r0)
            if (r2 == 0) goto L52
            android.content.Context r1 = r5.i
            com.webengage.sdk.android.utils.http.RequestObject r0 = r0.onRequest(r1, r5)
            if (r0 == 0) goto L3b
            com.webengage.sdk.android.utils.http.c r1 = new com.webengage.sdk.android.utils.http.c
            android.content.Context r2 = r5.i
            r1.<init>(r2, r0)
            com.webengage.sdk.android.utils.http.Response r0 = r1.a()
            goto L53
        L3b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Error while processing network request as request object is null for url "
            r0.<init>(r1)
            java.lang.String r1 = r5.getRequestURL()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "WebEngage"
            com.webengage.sdk.android.Logger.e(r1, r0)
        L52:
            r0 = 0
        L53:
            if (r0 != 0) goto L66
            com.webengage.sdk.android.utils.http.Response$Builder r0 = new com.webengage.sdk.android.utils.http.Response$Builder
            r0.<init>()
            java.lang.String r1 = r5.getRequestURL()
            com.webengage.sdk.android.utils.http.Response$Builder r0 = r0.b(r1)
            com.webengage.sdk.android.utils.http.Response r0 = r0.build()
        L66:
            return r0
        L67:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.utils.http.RequestObject.a():com.webengage.sdk.android.utils.http.Response");
    }

    public int b() {
        return this.g;
    }

    public String c() {
        return this.f20252a;
    }

    public String d() {
        return this.f20257f;
    }

    public String e() {
        return this.f20253b;
    }

    public int getCachePolicy() {
        return this.f20258h;
    }

    public Builder getCurrentState() {
        return new Builder(this.f20253b, this.f20254c, this.i).b(this.f20257f).a(this.g).setCachePolicy(this.f20258h).setHeaders(this.f20255d).setParams(this.f20256e).a(this.f20252a);
    }

    public Map<String, String> getHeaders() {
        return this.f20255d;
    }

    public Object getParams() {
        return this.f20256e;
    }

    public RequestMethod getRequestMethod() {
        return this.f20254c;
    }

    public String getRequestURL() {
        return !TextUtils.isEmpty(this.f20252a) ? this.f20252a : this.f20253b;
    }

    public void a(String str) {
        this.f20252a = str;
    }
}
