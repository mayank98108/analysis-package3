package com.webengage.sdk.android;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* loaded from: classes4.dex */
class v4 implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    private ScheduledThreadPoolExecutor f20364a;

    /* renamed from: b, reason: collision with root package name */
    private Messenger f20365b;

    /* renamed from: c, reason: collision with root package name */
    private Context f20366c;

    /* renamed from: d, reason: collision with root package name */
    private volatile boolean f20367d;

    /* renamed from: e, reason: collision with root package name */
    private volatile boolean f20368e;

    /* renamed from: f, reason: collision with root package name */
    private Queue<t4> f20369f;
    private Intent g;

    /* renamed from: h, reason: collision with root package name */
    private int f20370h;
    private int i;

    /* renamed from: j, reason: collision with root package name */
    private Map<Integer, t4> f20371j;

    /* renamed from: k, reason: collision with root package name */
    private String f20372k;
    private final Object l;

    /* renamed from: m, reason: collision with root package name */
    private final a f20373m;
    private Messenger n;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 2) {
                super.handleMessage(message);
                return;
            }
            synchronized (v4.this.l) {
                try {
                    int i = message.arg1;
                    try {
                        if (v4.this.f20371j.get(Integer.valueOf(i)) != null) {
                            ((t4) v4.this.f20371j.get(Integer.valueOf(i))).a();
                            v4.this.f20371j.remove(Integer.valueOf(i));
                        }
                        if (i == v4.this.i) {
                            v4.this.f20366c.unbindService(v4.this);
                            v4.this.f20367d = false;
                        }
                    } catch (Exception unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private v4() {
        this.f20364a = new ScheduledThreadPoolExecutor(1);
        this.f20365b = null;
        this.f20366c = null;
        this.f20367d = false;
        this.f20368e = false;
        this.f20369f = null;
        this.g = null;
        this.f20370h = 0;
        this.i = 0;
        this.f20371j = null;
        this.f20372k = null;
        this.l = new Object();
        a aVar = new a(Looper.getMainLooper());
        this.f20373m = aVar;
        this.n = new Messenger(aVar);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.l) {
            try {
                if (iBinder != null) {
                    this.f20365b = new Messenger(iBinder);
                    this.f20367d = true;
                    this.f20368e = false;
                    b();
                } else {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.l) {
            this.f20367d = false;
            this.f20365b = null;
            b();
        }
    }

    public v4(Context context, Intent intent) {
        this.f20364a = new ScheduledThreadPoolExecutor(1);
        this.f20365b = null;
        this.f20366c = null;
        this.f20367d = false;
        this.f20368e = false;
        this.f20369f = null;
        this.g = null;
        this.f20370h = 0;
        this.i = 0;
        this.f20371j = null;
        this.f20372k = null;
        this.l = new Object();
        a aVar = new a(Looper.getMainLooper());
        this.f20373m = aVar;
        this.n = new Messenger(aVar);
        this.f20366c = context.getApplicationContext();
        this.f20369f = new ArrayDeque();
        this.g = intent;
        this.f20371j = new HashMap();
        this.f20372k = intent.getComponent().getClassName();
    }

    private void a() {
        while (!this.f20369f.isEmpty()) {
            this.f20369f.poll().a();
        }
    }

    private void b() {
        Messenger messenger;
        while (!this.f20369f.isEmpty()) {
            if (!this.f20367d || (messenger = this.f20365b) == null || !messenger.getBinder().isBinderAlive()) {
                if (this.f20368e) {
                    return;
                }
                this.f20368e = true;
                try {
                    this.f20366c.bindService(this.g, this, 1);
                    return;
                } catch (Exception e6) {
                    Logger.e("WebEngage", "YAIS: Exception while binding to service: " + this.g, e6);
                    this.f20368e = false;
                    a();
                    return;
                }
            }
            a(this.f20369f.poll());
        }
    }

    public void a(Intent intent, BroadcastReceiver.PendingResult pendingResult) {
        synchronized (this.l) {
            this.f20369f.add(new t4(intent, this.f20364a, pendingResult));
            b();
        }
    }

    private void a(t4 t4Var) {
        synchronized (this.l) {
            Message obtain = Message.obtain();
            obtain.obj = t4Var.b();
            obtain.arg1 = this.f20370h;
            obtain.replyTo = this.n;
            try {
                this.f20365b.send(obtain);
                this.f20371j.put(Integer.valueOf(this.f20370h), t4Var);
                int i = this.f20370h;
                this.i = i;
                this.f20370h = i + 1;
            } catch (Exception e6) {
                Logger.e("WebEngage", "YAIS: Exception while sending message to service: " + t4Var.b(), e6);
            }
        }
    }
}
