package com.webengage.sdk.android.utils.http;

import android.content.Context;
import android.net.TrafficStats;
import android.text.TextUtils;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.webengage.sdk.android.m1;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.WebEngageUtils;
import com.webengage.sdk.android.utils.http.Response;
import com.webengage.sdk.android.x;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes4.dex */
public class c extends com.webengage.sdk.android.utils.http.a {

    /* renamed from: d, reason: collision with root package name */
    String f20289d;

    /* renamed from: e, reason: collision with root package name */
    Response f20290e;

    /* renamed from: f, reason: collision with root package name */
    private Context f20291f;

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20292a;

        static {
            int[] iArr = new int[b.values().length];
            f20292a = iArr;
            try {
                iArr[b.MAX_AGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20292a[b.LAST_MODIFIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20292a[b.ETAG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20292a[b.EXPIRES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20292a[b.CACHE_CONTROL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum b {
        MAX_AGE,
        LAST_MODIFIED,
        ETAG,
        EXPIRES,
        CACHE_CONTROL
    }

    public c(Context context, RequestObject requestObject) {
        super(context, requestObject);
        this.f20289d = null;
        this.f20290e = null;
        this.f20291f = null;
        this.f20289d = a(requestObject.e());
        this.f20291f = context;
    }

    private Response h() {
        Response response;
        OutputStream outputStream;
        Response.Builder builder = new Response.Builder();
        builder.c(this.f20286b.d());
        builder.a(this.f20286b.b());
        TrafficStats.setThreadStatsTag(WebEngageConstant.f20169a);
        builder.a(this.f20289d);
        try {
            String e6 = TextUtils.isEmpty(this.f20286b.c()) ? this.f20286b.e() : this.f20286b.c();
            builder.b(e6);
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(e6).openConnection()));
            httpURLConnection.setRequestMethod(this.f20286b.getRequestMethod().toString());
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setReadTimeout(AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH);
            if (this.f20286b.getHeaders() != null) {
                for (Map.Entry<String, String> entry : this.f20286b.getHeaders().entrySet()) {
                    httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                }
                httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
            }
            RequestMethod requestMethod = RequestMethod.GET;
            if (!requestMethod.toString().equalsIgnoreCase(this.f20286b.getRequestMethod().toString())) {
                httpURLConnection.setDoOutput(true);
            }
            httpURLConnection.setDoInput(true);
            Object params = this.f20286b.getParams();
            if (params != null) {
                if (this.f20286b.getHeaders() != null && this.f20286b.getHeaders().containsKey("Content-Encoding") && "gzip".equalsIgnoreCase(this.f20286b.getHeaders().get("Content-Encoding"))) {
                    httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
                    outputStream = httpURLConnection.getOutputStream();
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                    a(new OutputStreamWriter(gZIPOutputStream), params);
                    gZIPOutputStream.close();
                } else {
                    outputStream = httpURLConnection.getOutputStream();
                    a(new OutputStreamWriter(outputStream), params);
                }
                outputStream.close();
            }
            builder.c(httpURLConnection.getResponseCode());
            if (httpURLConnection.getResponseCode() == 304 && requestMethod.equals(this.f20286b.getRequestMethod())) {
                builder.a(false);
            }
            HashMap hashMap = new HashMap();
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            if (headerFields != null) {
                for (Map.Entry<String, List<String>> entry2 : headerFields.entrySet()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(entry2.getValue());
                    if (entry2.getKey() != null) {
                        hashMap.put(entry2.getKey().toLowerCase(), arrayList);
                    }
                }
            }
            builder.setResponseHeaders(hashMap);
            response = builder.build();
            try {
                if (response.getResponseCode() != 200) {
                    if (response.getResponseCode() < 400) {
                        Response onResponse = x.a(this.f20285a).onResponse(this.f20285a, response);
                        if (onResponse != null) {
                            return onResponse;
                        }
                        return null;
                    }
                    try {
                        response = response.getCurrentState().setErrorStream(httpURLConnection.getErrorStream()).build();
                        Response onResponse2 = x.a(this.f20285a).onResponse(this.f20285a, response);
                        if (onResponse2 != null) {
                            return onResponse2;
                        }
                        return null;
                    } catch (Exception unused) {
                        return response;
                    }
                }
                response = x.a(this.f20285a).onResponse(this.f20285a, response.getCurrentState().setInputStream(WebEngageUtils.a(httpURLConnection) ? new GZIPInputStream(httpURLConnection.getInputStream()) : httpURLConnection.getInputStream()).build());
                if (response == null) {
                    return null;
                }
                List<m1> list = com.webengage.sdk.android.utils.http.a.f20284c;
                synchronized (list) {
                    try {
                        Iterator<m1> it = list.iterator();
                        while (it.hasNext()) {
                            response = it.next().a(response, this.f20291f);
                        }
                    } finally {
                    }
                }
                Response build = response.getCurrentState().a(System.currentTimeMillis()).build();
                if (this.f20286b.getCachePolicy() == 3 || !build.isReadable()) {
                    return build;
                }
                return build.getCurrentState().setInputStream(new ByteArrayInputStream(b(build))).build();
            } catch (Exception e7) {
                e = e7;
                builder.a(e);
                Response onResponse3 = x.a(this.f20285a).onResponse(this.f20285a, response);
                if (onResponse3 != null) {
                    return onResponse3;
                }
                return null;
            }
        } catch (Exception e8) {
            e = e8;
            response = null;
        }
    }

    @Override // com.webengage.sdk.android.utils.http.a
    public Response a(Response response) {
        if (this.f20290e == null) {
            this.f20290e = com.webengage.sdk.android.utils.http.b.b(this.f20291f).b(this.f20289d);
        }
        if (response != null) {
            this.f20290e = this.f20290e.getCurrentState().c(response.getResponseCode()).build();
        }
        return this.f20290e.getCurrentState().c(this.f20286b.d()).a(this.f20286b.b()).b(this.f20286b.getRequestURL()).build();
    }

    public byte[] b(Response response) {
        return com.webengage.sdk.android.utils.http.b.b(this.f20291f).a(response);
    }

    @Override // com.webengage.sdk.android.utils.http.a
    public Response c() {
        return h();
    }

    @Override // com.webengage.sdk.android.utils.http.a
    public Response d() {
        return this.f20290e;
    }

    @Override // com.webengage.sdk.android.utils.http.a
    public boolean e() {
        return false;
    }

    @Override // com.webengage.sdk.android.utils.http.a
    public boolean f() {
        Response b6 = com.webengage.sdk.android.utils.http.b.b(this.f20291f).b(this.f20289d);
        this.f20290e = b6;
        return b6.isReadable();
    }

    @Override // com.webengage.sdk.android.utils.http.a
    public Response g() {
        if (this.f20290e == null) {
            this.f20290e = com.webengage.sdk.android.utils.http.b.b(this.f20291f).b(this.f20289d);
        }
        String a6 = a(this.f20290e.getResponseHeaders(), b.ETAG);
        String a7 = a(this.f20290e.getResponseHeaders(), b.LAST_MODIFIED);
        if (a6 == null && a7 == null) {
            return h();
        }
        Map<String, String> headers = this.f20286b.getHeaders();
        if (headers == null) {
            headers = new HashMap<>();
        }
        if (a6 != null) {
            headers.put("If-None-Match", a6);
        } else {
            headers.put("If-Modified-Since", a7);
        }
        this.f20286b = this.f20286b.getCurrentState().setHeaders(headers).build();
        return h();
    }

    private String a(String str) {
        return str;
    }

    private String a(Map<String, List<String>> map, b bVar) {
        String str;
        List<String> list;
        int i = a.f20292a[bVar.ordinal()];
        if (i == 1) {
            if (map.get("cache-control") == null) {
                return null;
            }
            String str2 = map.get("cache-control").get(0);
            if (!str2.contains("max-age")) {
                return null;
            }
            int indexOf = str2.indexOf(",");
            int indexOf2 = str2.indexOf("max-age") + 8;
            if (indexOf == -1) {
                indexOf = str2.length();
            }
            return str2.substring(indexOf2, indexOf);
        }
        if (i == 2) {
            str = "last-modified";
            if (map.get("last-modified") == null) {
                return null;
            }
        } else if (i == 3) {
            str = "etag";
            if (map.get("etag") == null) {
                return null;
            }
        } else {
            if (i != 4) {
                if (i != 5 || map.get("cache-control") == null) {
                    return null;
                }
                list = map.get("cache-control");
                return list.get(0);
            }
            str = "expires";
            if (map.get("expires") == null) {
                return null;
            }
        }
        list = map.get(str);
        return list.get(0);
    }

    private void a(Writer writer, Object obj) {
        writer.write(obj instanceof Map ? WebEngageUtils.b((Map<String, String>) obj) : obj.toString());
        writer.close();
    }
}
