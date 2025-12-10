package com.webengage.sdk.android.utils.http;

import androidx.annotation.RestrictTo;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class Response {

    /* renamed from: a, reason: collision with root package name */
    private int f20266a;

    /* renamed from: b, reason: collision with root package name */
    private Exception f20267b;

    /* renamed from: c, reason: collision with root package name */
    private Map<String, List<String>> f20268c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f20269d;

    /* renamed from: e, reason: collision with root package name */
    private InputStream f20270e;

    /* renamed from: f, reason: collision with root package name */
    private InputStream f20271f;
    private int g;

    /* renamed from: h, reason: collision with root package name */
    private String f20272h;
    private int i;

    /* renamed from: j, reason: collision with root package name */
    private String f20273j;

    /* renamed from: k, reason: collision with root package name */
    private long f20274k;
    private String l;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private int f20275a = -1;

        /* renamed from: b, reason: collision with root package name */
        private Exception f20276b = null;

        /* renamed from: c, reason: collision with root package name */
        private Map<String, List<String>> f20277c = null;

        /* renamed from: d, reason: collision with root package name */
        private boolean f20278d = true;

        /* renamed from: e, reason: collision with root package name */
        private InputStream f20279e = null;

        /* renamed from: f, reason: collision with root package name */
        private InputStream f20280f = null;
        private int g = -1;

        /* renamed from: h, reason: collision with root package name */
        private String f20281h = "";
        private int i = 0;

        /* renamed from: j, reason: collision with root package name */
        private String f20282j = null;

        /* renamed from: k, reason: collision with root package name */
        private long f20283k = 0;
        private String l = null;

        public Builder a(int i) {
            this.i = i | this.i;
            return this;
        }

        public Builder b(int i) {
            this.f20275a = i;
            return this;
        }

        public Response build() {
            return new Response(this);
        }

        public Builder setErrorStream(InputStream inputStream) {
            this.f20280f = inputStream;
            return this;
        }

        public Builder setInputStream(InputStream inputStream) {
            this.f20279e = inputStream;
            return this;
        }

        public Builder setResponseHeaders(Map<String, List<String>> map) {
            this.f20277c = map;
            return this;
        }

        public Builder a(long j6) {
            this.f20283k = j6;
            return this;
        }

        public Builder b(String str) {
            this.l = str;
            return this;
        }

        public Builder c(int i) {
            this.g = i;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public Builder a(Exception exc) {
            this.f20276b = exc;
            return this;
        }

        public Builder c(String str) {
            this.f20281h = str;
            return this;
        }

        public Builder a(String str) {
            this.f20282j = str;
            return this;
        }

        public Builder a(boolean z) {
            this.f20278d = z;
            return this;
        }
    }

    private Response(Builder builder) {
        this.f20267b = builder.f20276b;
        this.f20268c = builder.f20277c;
        this.f20269d = builder.f20278d;
        this.f20270e = builder.f20279e;
        this.f20271f = builder.f20280f;
        this.g = builder.g;
        this.f20272h = builder.f20281h;
        this.i = builder.i;
        this.f20273j = builder.f20282j;
        this.f20274k = builder.f20283k;
        this.f20266a = builder.f20275a;
        this.l = builder.l;
    }

    public void a() {
        InputStream inputStream = this.f20271f;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception unused) {
            }
        }
    }

    public void b() {
        InputStream inputStream = this.f20270e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception unused) {
            }
        }
    }

    public String c() {
        return this.f20273j;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int d() {
        return this.i;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public String e() {
        return this.f20272h;
    }

    public long f() {
        return this.f20274k;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean g() {
        return this.f20269d;
    }

    public Builder getCurrentState() {
        return new Builder().b(this.f20266a).a(this.f20267b).setResponseHeaders(this.f20268c).a(this.f20269d).c(this.g).setInputStream(this.f20270e).setErrorStream(this.f20271f).c(this.f20272h).a(this.i).a(this.f20273j).a(this.f20274k).b(this.l);
    }

    public InputStream getErrorStream() {
        return this.f20271f;
    }

    public Exception getException() {
        return this.f20267b;
    }

    public InputStream getInputStream() {
        return this.f20270e;
    }

    public String getRequestURL() {
        return this.l;
    }

    public int getResponseCode() {
        return this.g;
    }

    public Map<String, List<String>> getResponseHeaders() {
        return this.f20268c;
    }

    public boolean isReadable() {
        return this.f20267b == null && this.f20270e != null && this.f20271f == null;
    }
}
