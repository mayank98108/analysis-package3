package com.webengage.sdk.android;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;

/* loaded from: classes4.dex */
public class k1 implements InstallReferrerStateListener {

    /* renamed from: a, reason: collision with root package name */
    private Context f19991a;

    /* renamed from: b, reason: collision with root package name */
    private InstallReferrerClient f19992b;

    public k1(Context context) {
        this.f19991a = context;
    }

    public void a() {
        Context context = this.f19991a;
        if (context == null) {
            throw new IllegalArgumentException("Please provide a valid Context.");
        }
        J.a aVar = new J.a(context);
        this.f19992b = aVar;
        aVar.b(this);
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public void onInstallReferrerServiceDisconnected() {
        Logger.w("WebEngage", "onInstallReferrerService Disconnected");
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public void onInstallReferrerSetupFinished(int i) {
        String str;
        if (i != 0) {
            if (i == 1) {
                str = "Install referrer Connection couldn't be established";
            } else if (i != 2) {
                return;
            } else {
                str = "Install referrer API not available on the current Play Store app";
            }
            Logger.d("WebEngage", str);
            return;
        }
        try {
            String string = this.f19992b.a().f9469a.getString("install_referrer");
            Logger.d("WebEngage", "Referrer Url: " + string);
            Intent intent = new Intent();
            intent.putExtra("referrer", string);
            WebEngage.get().analytics().installed(intent);
        } catch (RemoteException e6) {
            Logger.d("WebEngage", "Exception while getting install-referrer " + e6);
        }
        J.a aVar = (J.a) this.f19992b;
        aVar.f1154a = 3;
        if (aVar.f1157d != null) {
            Log.isLoggable("InstallReferrerClient", 2);
            aVar.f1155b.unbindService(aVar.f1157d);
            aVar.f1157d = null;
        }
        aVar.f1156c = null;
    }
}
