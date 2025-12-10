package com.webengage.sdk.android;

import android.content.BroadcastReceiver;
import android.content.Intent;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
class t4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private boolean f20147a;

    /* renamed from: b, reason: collision with root package name */
    private ScheduledFuture f20148b;

    /* renamed from: c, reason: collision with root package name */
    private BroadcastReceiver.PendingResult f20149c;

    /* renamed from: d, reason: collision with root package name */
    private Intent f20150d;

    private t4() {
        this.f20147a = false;
        this.f20148b = null;
        this.f20149c = null;
        this.f20150d = null;
    }

    public synchronized void a() {
        BroadcastReceiver.PendingResult pendingResult = this.f20149c;
        if (pendingResult != null && !this.f20147a) {
            try {
                pendingResult.finish();
                this.f20148b.cancel(false);
                this.f20147a = true;
            } catch (Exception e6) {
                Logger.e("WebEngage", e6.toString());
            }
        }
    }

    public Intent b() {
        return this.f20150d;
    }

    @Override // java.lang.Runnable
    public void run() {
        a();
    }

    public t4(Intent intent, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, BroadcastReceiver.PendingResult pendingResult) {
        this.f20147a = false;
        this.f20148b = null;
        this.f20149c = null;
        this.f20150d = intent;
        this.f20148b = scheduledThreadPoolExecutor.schedule(this, 8000L, TimeUnit.MILLISECONDS);
        this.f20149c = pendingResult;
    }
}
