package com.webengage.sdk.android;

import androidx.exifinterface.media.ExifInterface;

/* loaded from: classes4.dex */
public enum h0 {
    PAGE,
    EVENT,
    LATEST_EVENT,
    USER,
    ANDROID,
    WEB,
    IOS,
    EVENT_CRITERIA,
    JOURNEY,
    ATTR,
    SCOPES,
    STATIC_LIST;

    public static h0 a(String str) {
        try {
            return valueOf(str.toUpperCase());
        } catch (Exception unused) {
            return null;
        }
    }

    public String b() {
        if (equals(WEB)) {
            return "1";
        }
        if (equals(ANDROID)) {
            return ExifInterface.GPS_MEASUREMENT_2D;
        }
        if (equals(IOS)) {
            return ExifInterface.GPS_MEASUREMENT_3D;
        }
        return null;
    }

    public boolean c() {
        return equals(EVENT_CRITERIA) || equals(JOURNEY) || equals(SCOPES) || equals(STATIC_LIST);
    }

    public boolean d() {
        return equals(USER) || equals(ANDROID) || equals(WEB) || equals(IOS) || equals(EVENT_CRITERIA) || equals(ATTR) || equals(JOURNEY) || equals(SCOPES) || equals(STATIC_LIST);
    }

    public boolean e() {
        return equals(ATTR) || equals(USER);
    }

    @Override // java.lang.Enum
    public String toString() {
        return name().toLowerCase();
    }

    public boolean a() {
        return equals(USER) || equals(ANDROID) || equals(WEB) || equals(IOS) || equals(EVENT_CRITERIA) || equals(ATTR) || equals(SCOPES) || equals(STATIC_LIST);
    }
}
