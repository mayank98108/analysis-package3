package com.webengage.sdk.android;

import android.content.Context;
import java.lang.Thread;

/* loaded from: classes4.dex */
class q4 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f20089a;

    /* renamed from: b, reason: collision with root package name */
    private Context f20090b;

    /* renamed from: c, reason: collision with root package name */
    private i f20091c;

    public q4(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Context context, i iVar) {
        this.f20090b = null;
        this.f20091c = null;
        this.f20089a = uncaughtExceptionHandler;
        this.f20090b = context.getApplicationContext();
        this.f20091c = iVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        Logger.e("WebEngage", "App has crashed\n" + th);
        i iVar = this.f20091c;
        if (iVar != null) {
            iVar.a(true);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f20089a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
