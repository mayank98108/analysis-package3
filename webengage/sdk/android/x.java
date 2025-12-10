package com.webengage.sdk.android;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.webengage.sdk.android.actions.render.InAppNotificationData;
import com.webengage.sdk.android.actions.render.PushNotificationData;
import com.webengage.sdk.android.callbacks.CustomPushRender;
import com.webengage.sdk.android.callbacks.CustomPushRerender;
import com.webengage.sdk.android.callbacks.InAppNotificationCallbacks;
import com.webengage.sdk.android.callbacks.LifeCycleCallbacks;
import com.webengage.sdk.android.callbacks.PushNotificationCallbacks;
import com.webengage.sdk.android.callbacks.StateChangeCallbacks;
import com.webengage.sdk.android.callbacks.WENetworkInterceptor;
import com.webengage.sdk.android.callbacks.WESecurityCallback;
import com.webengage.sdk.android.utils.http.RequestObject;
import com.webengage.sdk.android.utils.http.Response;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class x extends StateChangeCallbacks implements PushNotificationCallbacks, LifeCycleCallbacks, InAppNotificationCallbacks, CustomPushRender, CustomPushRerender, InLinePersonalizationListener, WESecurityCallback, WENetworkInterceptor {

    /* renamed from: c, reason: collision with root package name */
    static volatile x f20388c;

    /* renamed from: d, reason: collision with root package name */
    static List<LifeCycleCallbacks> f20389d;

    /* renamed from: e, reason: collision with root package name */
    static List<PushNotificationCallbacks> f20390e;

    /* renamed from: f, reason: collision with root package name */
    static CustomPushRender f20391f;
    static CustomPushRerender g;

    /* renamed from: h, reason: collision with root package name */
    static List<InAppNotificationCallbacks> f20392h;
    static List<StateChangeCallbacks> i;

    /* renamed from: j, reason: collision with root package name */
    static InLinePersonalizationListener f20393j;

    /* renamed from: k, reason: collision with root package name */
    static WESecurityCallback f20394k;
    static WENetworkInterceptor l;

    /* renamed from: a, reason: collision with root package name */
    Context f20395a;

    /* renamed from: b, reason: collision with root package name */
    Handler f20396b;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LifeCycleCallbacks f20397a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f20398b;

        public a(LifeCycleCallbacks lifeCycleCallbacks, String str) {
            this.f20397a = lifeCycleCallbacks;
            this.f20398b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            LifeCycleCallbacks lifeCycleCallbacks = this.f20397a;
            if (lifeCycleCallbacks != null) {
                lifeCycleCallbacks.onGCMRegistered(x.this.f20395a, this.f20398b);
            }
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LifeCycleCallbacks f20400a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Intent f20401b;

        public b(LifeCycleCallbacks lifeCycleCallbacks, Intent intent) {
            this.f20400a = lifeCycleCallbacks;
            this.f20401b = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            LifeCycleCallbacks lifeCycleCallbacks = this.f20400a;
            if (lifeCycleCallbacks != null) {
                lifeCycleCallbacks.onGCMMessageReceived(x.this.f20395a, this.f20401b);
            }
        }
    }

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LifeCycleCallbacks f20403a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Intent f20404b;

        public c(LifeCycleCallbacks lifeCycleCallbacks, Intent intent) {
            this.f20403a = lifeCycleCallbacks;
            this.f20404b = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            LifeCycleCallbacks lifeCycleCallbacks = this.f20403a;
            if (lifeCycleCallbacks != null) {
                lifeCycleCallbacks.onAppInstalled(x.this.f20395a, this.f20404b);
            }
        }
    }

    public class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LifeCycleCallbacks f20406a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f20407b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f20408c;

        public d(LifeCycleCallbacks lifeCycleCallbacks, int i, int i3) {
            this.f20406a = lifeCycleCallbacks;
            this.f20407b = i;
            this.f20408c = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            LifeCycleCallbacks lifeCycleCallbacks = this.f20406a;
            if (lifeCycleCallbacks != null) {
                lifeCycleCallbacks.onAppUpgraded(x.this.f20395a, this.f20407b, this.f20408c);
            }
        }
    }

    public class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ PushNotificationCallbacks f20410a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ PushNotificationData f20411b;

        public e(PushNotificationCallbacks pushNotificationCallbacks, PushNotificationData pushNotificationData) {
            this.f20410a = pushNotificationCallbacks;
            this.f20411b = pushNotificationData;
        }

        @Override // java.lang.Runnable
        public void run() {
            PushNotificationCallbacks pushNotificationCallbacks = this.f20410a;
            if (pushNotificationCallbacks != null) {
                pushNotificationCallbacks.onPushNotificationShown(x.this.f20395a, this.f20411b);
            }
        }
    }

    public class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ PushNotificationCallbacks f20413a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ PushNotificationData f20414b;

        public f(PushNotificationCallbacks pushNotificationCallbacks, PushNotificationData pushNotificationData) {
            this.f20413a = pushNotificationCallbacks;
            this.f20414b = pushNotificationData;
        }

        @Override // java.lang.Runnable
        public void run() {
            PushNotificationCallbacks pushNotificationCallbacks = this.f20413a;
            if (pushNotificationCallbacks != null) {
                pushNotificationCallbacks.onPushNotificationDismissed(x.this.f20395a, this.f20414b);
            }
        }
    }

    public class g implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InAppNotificationCallbacks f20416a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ InAppNotificationData f20417b;

        public g(InAppNotificationCallbacks inAppNotificationCallbacks, InAppNotificationData inAppNotificationData) {
            this.f20416a = inAppNotificationCallbacks;
            this.f20417b = inAppNotificationData;
        }

        @Override // java.lang.Runnable
        public void run() {
            InAppNotificationCallbacks inAppNotificationCallbacks = this.f20416a;
            if (inAppNotificationCallbacks != null) {
                inAppNotificationCallbacks.onInAppNotificationShown(x.this.f20395a, this.f20417b);
            }
        }
    }

    public class h implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InAppNotificationCallbacks f20419a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ InAppNotificationData f20420b;

        public h(InAppNotificationCallbacks inAppNotificationCallbacks, InAppNotificationData inAppNotificationData) {
            this.f20419a = inAppNotificationCallbacks;
            this.f20420b = inAppNotificationData;
        }

        @Override // java.lang.Runnable
        public void run() {
            InAppNotificationCallbacks inAppNotificationCallbacks = this.f20419a;
            if (inAppNotificationCallbacks != null) {
                inAppNotificationCallbacks.onInAppNotificationDismissed(x.this.f20395a, this.f20420b);
            }
        }
    }

    public class i implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ StateChangeCallbacks f20422a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f20423b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f20424c;

        public i(StateChangeCallbacks stateChangeCallbacks, Context context, String str) {
            this.f20422a = stateChangeCallbacks;
            this.f20423b = context;
            this.f20424c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20422a.onAnonymousIdChanged(this.f20423b, this.f20424c);
        }
    }

    private x(Context context) {
        this.f20395a = null;
        this.f20396b = null;
        this.f20395a = context.getApplicationContext();
        this.f20396b = new Handler(Looper.getMainLooper());
    }

    public static x a(Context context) {
        if (f20388c == null) {
            synchronized (x.class) {
                try {
                    if (f20388c == null) {
                        f20388c = new x(context);
                    }
                } finally {
                }
            }
        }
        return f20388c;
    }

    public static void b() {
        l = null;
    }

    public static void c(LifeCycleCallbacks lifeCycleCallbacks) {
        List<LifeCycleCallbacks> list = f20389d;
        if (list != null) {
            list.remove(lifeCycleCallbacks);
        }
    }

    @Override // com.webengage.sdk.android.callbacks.StateChangeCallbacks
    public void onAnonymousIdChanged(Context context, String str) {
        List<StateChangeCallbacks> list = i;
        if (list != null) {
            for (StateChangeCallbacks stateChangeCallbacks : list) {
                if (stateChangeCallbacks != null) {
                    this.f20396b.post(new i(stateChangeCallbacks, context, str));
                }
            }
        }
    }

    @Override // com.webengage.sdk.android.callbacks.LifeCycleCallbacks
    public void onAppInstalled(Context context, Intent intent) {
        if (f20389d != null) {
            for (int i3 = 0; i3 < f20389d.size(); i3++) {
                this.f20396b.post(new c(f20389d.get(i3), intent));
            }
        }
    }

    @Override // com.webengage.sdk.android.callbacks.LifeCycleCallbacks
    public void onAppUpgraded(Context context, int i3, int i6) {
        if (f20389d != null) {
            for (int i7 = 0; i7 < f20389d.size(); i7++) {
                this.f20396b.post(new d(f20389d.get(i7), i3, i6));
            }
        }
    }

    @Override // com.webengage.sdk.android.callbacks.LifeCycleCallbacks
    public void onGCMMessageReceived(Context context, Intent intent) {
        if (f20389d != null) {
            for (int i3 = 0; i3 < f20389d.size(); i3++) {
                this.f20396b.post(new b(f20389d.get(i3), intent));
            }
        }
    }

    @Override // com.webengage.sdk.android.callbacks.LifeCycleCallbacks
    public void onGCMRegistered(Context context, String str) {
        if (f20389d != null) {
            for (int i3 = 0; i3 < f20389d.size(); i3++) {
                this.f20396b.post(new a(f20389d.get(i3), str));
            }
        }
    }

    @Override // com.webengage.sdk.android.callbacks.InAppNotificationCallbacks
    public boolean onInAppNotificationClicked(Context context, InAppNotificationData inAppNotificationData, String str) {
        if (f20392h == null) {
            return false;
        }
        boolean z = false;
        for (int i3 = 0; i3 < f20392h.size(); i3++) {
            InAppNotificationCallbacks inAppNotificationCallbacks = f20392h.get(i3);
            if (inAppNotificationCallbacks != null) {
                z |= inAppNotificationCallbacks.onInAppNotificationClicked(this.f20395a, inAppNotificationData, str);
            }
        }
        return z;
    }

    @Override // com.webengage.sdk.android.callbacks.InAppNotificationCallbacks
    public void onInAppNotificationDismissed(Context context, InAppNotificationData inAppNotificationData) {
        if (f20392h != null) {
            for (int i3 = 0; i3 < f20392h.size(); i3++) {
                this.f20396b.post(new h(f20392h.get(i3), inAppNotificationData));
            }
        }
    }

    @Override // com.webengage.sdk.android.callbacks.InAppNotificationCallbacks
    public InAppNotificationData onInAppNotificationPrepared(Context context, InAppNotificationData inAppNotificationData) {
        if (f20392h != null) {
            for (int i3 = 0; i3 < f20392h.size(); i3++) {
                InAppNotificationCallbacks inAppNotificationCallbacks = f20392h.get(i3);
                if (inAppNotificationCallbacks != null) {
                    inAppNotificationData = inAppNotificationCallbacks.onInAppNotificationPrepared(this.f20395a, inAppNotificationData);
                }
            }
        }
        return inAppNotificationData;
    }

    @Override // com.webengage.sdk.android.callbacks.InAppNotificationCallbacks
    public void onInAppNotificationShown(Context context, InAppNotificationData inAppNotificationData) {
        if (f20392h != null) {
            for (int i3 = 0; i3 < f20392h.size(); i3++) {
                this.f20396b.post(new g(f20392h.get(i3), inAppNotificationData));
            }
        }
    }

    @Override // com.webengage.sdk.android.callbacks.LifeCycleCallbacks
    public void onNewSessionStarted() {
        if (f20389d != null) {
            for (int i3 = 0; i3 < f20389d.size(); i3++) {
                final LifeCycleCallbacks lifeCycleCallbacks = f20389d.get(i3);
                this.f20396b.post(new Runnable() { // from class: com.webengage.sdk.android.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        x.a(LifeCycleCallbacks.this);
                    }
                });
            }
        }
    }

    @Override // com.webengage.sdk.android.callbacks.PushNotificationCallbacks
    public boolean onPushNotificationActionClicked(Context context, PushNotificationData pushNotificationData, String str) {
        if (f20390e == null) {
            return false;
        }
        boolean z = false;
        for (int i3 = 0; i3 < f20390e.size(); i3++) {
            PushNotificationCallbacks pushNotificationCallbacks = f20390e.get(i3);
            if (pushNotificationCallbacks != null) {
                z |= pushNotificationCallbacks.onPushNotificationActionClicked(this.f20395a, pushNotificationData, str);
            }
        }
        return z;
    }

    @Override // com.webengage.sdk.android.callbacks.PushNotificationCallbacks
    public boolean onPushNotificationClicked(Context context, PushNotificationData pushNotificationData) {
        if (f20390e == null) {
            return false;
        }
        boolean z = false;
        for (int i3 = 0; i3 < f20390e.size(); i3++) {
            PushNotificationCallbacks pushNotificationCallbacks = f20390e.get(i3);
            if (pushNotificationCallbacks != null) {
                z |= pushNotificationCallbacks.onPushNotificationClicked(this.f20395a, pushNotificationData);
            }
        }
        return z;
    }

    @Override // com.webengage.sdk.android.callbacks.PushNotificationCallbacks
    public void onPushNotificationDismissed(Context context, PushNotificationData pushNotificationData) {
        if (f20390e != null) {
            for (int i3 = 0; i3 < f20390e.size(); i3++) {
                this.f20396b.post(new f(f20390e.get(i3), pushNotificationData));
            }
        }
    }

    @Override // com.webengage.sdk.android.callbacks.PushNotificationCallbacks
    public PushNotificationData onPushNotificationReceived(Context context, PushNotificationData pushNotificationData) {
        if (f20390e != null) {
            for (int i3 = 0; i3 < f20390e.size(); i3++) {
                PushNotificationCallbacks pushNotificationCallbacks = f20390e.get(i3);
                if (pushNotificationCallbacks != null) {
                    pushNotificationData = pushNotificationCallbacks.onPushNotificationReceived(this.f20395a, pushNotificationData);
                }
            }
        }
        return pushNotificationData;
    }

    @Override // com.webengage.sdk.android.callbacks.PushNotificationCallbacks
    public void onPushNotificationShown(Context context, PushNotificationData pushNotificationData) {
        if (f20390e != null) {
            for (int i3 = 0; i3 < f20390e.size(); i3++) {
                this.f20396b.post(new e(f20390e.get(i3), pushNotificationData));
            }
        }
    }

    @Override // com.webengage.sdk.android.callbacks.CustomPushRender
    public boolean onRender(Context context, PushNotificationData pushNotificationData) {
        CustomPushRender customPushRender = f20391f;
        if (customPushRender != null) {
            return customPushRender.onRender(context, pushNotificationData);
        }
        return false;
    }

    @Override // com.webengage.sdk.android.callbacks.WENetworkInterceptor
    public RequestObject onRequest(Context context, RequestObject requestObject) {
        WENetworkInterceptor wENetworkInterceptor = l;
        return wENetworkInterceptor != null ? wENetworkInterceptor.onRequest(context, requestObject) : requestObject;
    }

    @Override // com.webengage.sdk.android.callbacks.CustomPushRerender
    public boolean onRerender(Context context, PushNotificationData pushNotificationData, Bundle bundle) {
        CustomPushRerender customPushRerender = g;
        if (customPushRerender != null) {
            return customPushRerender.onRerender(context, pushNotificationData, bundle);
        }
        return false;
    }

    @Override // com.webengage.sdk.android.callbacks.WENetworkInterceptor
    public Response onResponse(Context context, Response response) {
        WENetworkInterceptor wENetworkInterceptor = l;
        return wENetworkInterceptor != null ? wENetworkInterceptor.onResponse(context, response) : response;
    }

    @Override // com.webengage.sdk.android.callbacks.WESecurityCallback
    public void onSecurityException(Map<String, Object> map) {
        WESecurityCallback wESecurityCallback = f20394k;
        if (wESecurityCallback != null) {
            wESecurityCallback.onSecurityException(map);
        } else {
            Logger.e("WebEngage", "CallbackDispatcher  onSecurityException: no call back set");
        }
    }

    @Override // com.webengage.sdk.android.InLinePersonalizationListener
    public void propertiesReceived(WeakReference<Activity> weakReference, HashMap<String, Object> hashMap) {
        InLinePersonalizationListener inLinePersonalizationListener = f20393j;
        if (inLinePersonalizationListener != null) {
            inLinePersonalizationListener.propertiesReceived(weakReference, hashMap);
        } else {
            Logger.d("WebEngage", "In callback propertiesReceived: No callback set");
        }
    }

    @Override // com.webengage.sdk.android.InLinePersonalizationListener
    public void screenNavigated(String str) {
        InLinePersonalizationListener inLinePersonalizationListener = f20393j;
        if (inLinePersonalizationListener != null) {
            inLinePersonalizationListener.screenNavigated(str);
        } else {
            Logger.d("WebEngage", "In callback propertiesReceived: No callback set");
        }
    }

    public static void a(InLinePersonalizationListener inLinePersonalizationListener) {
        f20393j = inLinePersonalizationListener;
    }

    public static void b(InAppNotificationCallbacks inAppNotificationCallbacks) {
        List<InAppNotificationCallbacks> list = f20392h;
        if (list != null) {
            list.remove(inAppNotificationCallbacks);
        }
    }

    public static void a(CustomPushRender customPushRender) {
        if (customPushRender != null) {
            f20391f = customPushRender;
        }
    }

    public static void b(LifeCycleCallbacks lifeCycleCallbacks) {
        if (lifeCycleCallbacks != null) {
            if (f20389d == null) {
                f20389d = new ArrayList();
            }
            if (f20389d.contains(lifeCycleCallbacks)) {
                return;
            }
            f20389d.add(lifeCycleCallbacks);
        }
    }

    public static void a(CustomPushRerender customPushRerender) {
        if (customPushRerender != null) {
            g = customPushRerender;
        }
    }

    public static void b(PushNotificationCallbacks pushNotificationCallbacks) {
        List<PushNotificationCallbacks> list = f20390e;
        if (list != null) {
            list.remove(pushNotificationCallbacks);
        }
    }

    public static void a(InAppNotificationCallbacks inAppNotificationCallbacks) {
        if (inAppNotificationCallbacks != null) {
            if (f20392h == null) {
                f20392h = new ArrayList();
            }
            if (f20392h.contains(inAppNotificationCallbacks)) {
                return;
            }
            f20392h.add(inAppNotificationCallbacks);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(LifeCycleCallbacks lifeCycleCallbacks) {
        if (lifeCycleCallbacks != null) {
            lifeCycleCallbacks.onNewSessionStarted();
        }
    }

    public static void a(PushNotificationCallbacks pushNotificationCallbacks) {
        if (pushNotificationCallbacks != null) {
            if (f20390e == null) {
                f20390e = new ArrayList();
            }
            if (f20390e.contains(pushNotificationCallbacks)) {
                return;
            }
            f20390e.add(pushNotificationCallbacks);
        }
    }

    public static void a(StateChangeCallbacks stateChangeCallbacks) {
        List<StateChangeCallbacks> list = i;
        if (list != null) {
            list.remove(stateChangeCallbacks);
        }
    }

    public static void a(StateChangeCallbacks stateChangeCallbacks, Analytics analytics, Context context) {
        if (stateChangeCallbacks != null) {
            if (i == null) {
                i = new ArrayList();
            }
            if (i.contains(stateChangeCallbacks)) {
                return;
            }
            i.add(stateChangeCallbacks);
            if (analytics == null || !(analytics instanceof com.webengage.sdk.android.g) || context == null) {
                return;
            }
            String h4 = analytics.a().h();
            if (h4.isEmpty()) {
                h4 = null;
            }
            stateChangeCallbacks.onAnonymousIdChanged(context, h4);
        }
    }

    public static void a(WENetworkInterceptor wENetworkInterceptor) {
        if (wENetworkInterceptor != null) {
            l = wENetworkInterceptor;
        }
    }

    public static void a(WESecurityCallback wESecurityCallback) {
        if (wESecurityCallback != null) {
            f20394k = wESecurityCallback;
        }
    }

    public boolean a() {
        return f20391f != null;
    }
}
