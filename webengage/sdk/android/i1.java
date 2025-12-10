package com.webengage.sdk.android;

/* loaded from: classes4.dex */
public class i1 extends Exception {

    /* renamed from: a, reason: collision with root package name */
    private final a f19956a;

    public enum a {
        FOUND_SEMICOLON_WHEN_READING_PROPERTY_NAME,
        FOUND_END_BRACKET_BEFORE_SEMICOLON,
        FOUND_COLON_WHEN_READING_SELECTOR_NAME,
        FOUND_COLON_WHILE_READING_VALUE
    }

    public i1(a aVar, String str) {
        super(android.support.v4.media.b.c(androidx.browser.browseractions.a.b(str, " Line number "), ".", w.i));
        this.f19956a = aVar;
    }
}
