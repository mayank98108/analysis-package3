package com.webengage.sdk.android.utils;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* loaded from: classes4.dex */
class a {

    /* renamed from: d, reason: collision with root package name */
    static int f20205d = 24;

    /* renamed from: a, reason: collision with root package name */
    JsonReader f20206a;

    /* renamed from: b, reason: collision with root package name */
    Object f20207b;

    /* renamed from: c, reason: collision with root package name */
    boolean f20208c;

    /* renamed from: com.webengage.sdk.android.utils.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0178a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20209a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f20209a = iArr;
            try {
                iArr[JsonToken.BEGIN_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20209a[JsonToken.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20209a[JsonToken.END_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20209a[JsonToken.END_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20209a[JsonToken.NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20209a[JsonToken.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20209a[JsonToken.NUMBER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20209a[JsonToken.NULL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20209a[JsonToken.BOOLEAN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public a(InputStream inputStream, boolean z) {
        this.f20206a = null;
        this.f20207b = null;
        this.f20208c = false;
        this.f20206a = new JsonReader(new InputStreamReader(inputStream));
        this.f20208c = z;
        this.f20207b = c();
        this.f20206a.close();
    }

    private Object a(String str) {
        if (!str.startsWith("~t")) {
            return (!str.startsWith("~") || str.length() <= 1) ? str : str.substring(1);
        }
        try {
            return DataType.convert(str, DataType.DATE, true);
        } catch (Exception unused) {
            return null;
        }
    }

    private Object b(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() != f20205d) {
            return str;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            return simpleDateFormat.parse(str);
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private Object c() {
        switch (C0178a.f20209a[this.f20206a.peek().ordinal()]) {
            case 1:
                this.f20206a.beginObject();
                HashMap hashMap = new HashMap();
                while (this.f20206a.hasNext()) {
                    hashMap.put((String) c(), c());
                }
                c();
                return hashMap;
            case 2:
                this.f20206a.beginArray();
                ArrayList arrayList = new ArrayList();
                while (this.f20206a.hasNext()) {
                    arrayList.add(c());
                }
                c();
                return arrayList;
            case 3:
                this.f20206a.endArray();
                return null;
            case 4:
                this.f20206a.endObject();
                return null;
            case 5:
                String nextName = this.f20206a.nextName();
                return this.f20208c ? a(nextName) : b(nextName);
            case 6:
                String nextString = this.f20206a.nextString();
                return this.f20208c ? a(nextString) : b(nextString);
            case 7:
                String nextString2 = this.f20206a.nextString();
                try {
                    return Long.valueOf(Long.parseLong(nextString2));
                } catch (NumberFormatException unused) {
                    return Double.valueOf(Double.parseDouble(nextString2));
                }
            case 8:
                this.f20206a.nextNull();
                return null;
            case 9:
                return Boolean.valueOf(this.f20206a.nextBoolean());
            default:
                return null;
        }
    }

    public List<Object> a() {
        Object obj = this.f20207b;
        if (obj instanceof List) {
            return (List) obj;
        }
        return null;
    }

    public Map<String, Object> b() {
        Object obj = this.f20207b;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }
}
