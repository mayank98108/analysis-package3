package com.webengage.sdk.android;

import android.app.Service;
import android.content.Intent;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
abstract class u4 extends Service {

    /* renamed from: a, reason: collision with root package name */
    private w1 f20160a = null;

    /* renamed from: b, reason: collision with root package name */
    private HandlerThread f20161b = null;

    /* renamed from: c, reason: collision with root package name */
    private Messenger f20162c = null;

    /* renamed from: d, reason: collision with root package name */
    private a0 f20163d = null;

    public abstract void a(Intent intent);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f20162c.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        HandlerThread handlerThread = new HandlerThread(getClass().getSimpleName());
        this.f20161b = handlerThread;
        handlerThread.start();
        this.f20160a = new w1(this.f20161b.getLooper(), new WeakReference(this));
        this.f20163d = new a0(new WeakReference(this.f20160a), Looper.getMainLooper());
        this.f20162c = new Messenger(this.f20163d);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f20161b.quit();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        super.onRebind(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i3) {
        Message obtain = Message.obtain();
        obtain.arg1 = i3;
        obtain.obj = intent;
        obtain.what = 1;
        this.f20160a.sendMessage(obtain);
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return super.onUnbind(intent);
    }
}
