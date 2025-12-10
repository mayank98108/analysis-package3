package com.webengage.sdk.android.utils.http;

import androidx.browser.trusted.sharing.ShareTarget;

/* loaded from: classes4.dex */
public enum RequestMethod {
    GET(ShareTarget.METHOD_GET),
    POST(ShareTarget.METHOD_POST),
    PUT("PUT"),
    DELETE("DELETE");


    /* renamed from: a, reason: collision with root package name */
    private String f20251a;

    RequestMethod(String str) {
        this.f20251a = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f20251a;
    }
}
