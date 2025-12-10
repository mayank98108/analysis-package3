package com.webengage.sdk.android;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
class w1 extends Handler {

    /* renamed from: a, reason: collision with root package name */
    private WeakReference<u4> f20383a;

    public w1(Looper looper, WeakReference<u4> weakReference) {
        super(looper);
        this.f20383a = weakReference;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        this.f20383a.get().a((Intent) message.obj);
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                return;
            }
            this.f20383a.get().stopSelf(message.arg1);
        } else if (message.replyTo != null) {
            try {
                Message obtain = Message.obtain();
                obtain.what = 2;
                obtain.arg1 = message.arg1;
                message.replyTo.send(obtain);
            } catch (Exception e6) {
                Logger.e("WebEngage", "YAIS: Exception while replying to remote service", e6);
            }
        }
    }
}
