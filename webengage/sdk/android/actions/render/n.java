package com.webengage.sdk.android.actions.render;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.NotificationClickHandlerService;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.actions.exception.WebViewException;
import com.webengage.sdk.android.actions.render.InAppNotificationData;
import com.webengage.sdk.android.l1;
import com.webengage.sdk.android.n0;
import com.webengage.sdk.android.n4;
import com.webengage.sdk.android.u2;
import com.webengage.sdk.android.utils.DataType;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.v1;
import com.webengage.sdk.android.x;
import com.webengage.sdk.android.y3;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class n extends DialogFragment {

    /* renamed from: a, reason: collision with root package name */
    private f f19736a = null;

    /* renamed from: b, reason: collision with root package name */
    private JSONObject f19737b = null;

    /* renamed from: c, reason: collision with root package name */
    private boolean f19738c = false;

    /* renamed from: d, reason: collision with root package name */
    private String f19739d = "";

    /* renamed from: e, reason: collision with root package name */
    private InAppNotificationData f19740e = null;

    /* renamed from: f, reason: collision with root package name */
    private RelativeLayout f19741f = null;
    private Animation g = null;

    /* renamed from: h, reason: collision with root package name */
    private Animation f19742h = null;
    private Handler i = null;

    /* renamed from: j, reason: collision with root package name */
    private int f19743j = 0;

    /* renamed from: k, reason: collision with root package name */
    private int f19744k = 1;
    private int l = 2;

    /* renamed from: m, reason: collision with root package name */
    private int f19745m = 3;
    private int n = -1;

    /* renamed from: o, reason: collision with root package name */
    private String f19746o = "";

    /* renamed from: p, reason: collision with root package name */
    private String f19747p = "";

    /* renamed from: q, reason: collision with root package name */
    private boolean f19748q = false;

    /* renamed from: r, reason: collision with root package name */
    private String f19749r = "";

    /* renamed from: s, reason: collision with root package name */
    private Context f19750s = null;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                n.this.f19736a.getWindow().getDecorView().setVisibility(0);
                n.this.f19736a.getWindow().getDecorView().setEnabled(false);
                if (n.this.g == null) {
                    n.this.e();
                } else {
                    if (n.this.g.hasStarted()) {
                        return;
                    }
                    n.this.f19741f.startAnimation(n.this.g);
                }
            } catch (Exception unused) {
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (n.this.f19736a == null || n.this.f19736a.getWindow() == null || n.this.f19736a.getWindow().getDecorView() == null) {
                    return;
                }
                if (n.this.f19736a.getWindow().getDecorView().getVisibility() == 8) {
                    n.this.a();
                    return;
                }
                if (n.this.f19742h == null) {
                    n.this.dismissAllowingStateLoss();
                    n.this.e();
                } else {
                    if (n.this.f19742h.hasStarted()) {
                        return;
                    }
                    n.this.f19741f.startAnimation(n.this.f19742h);
                }
            } catch (Exception e6) {
                Logger.e("Render", e6.toString());
            }
        }
    }

    public static /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19753a;

        static {
            int[] iArr = new int[InAppNotificationData.InAppType.values().length];
            f19753a = iArr;
            try {
                iArr[InAppNotificationData.InAppType.HEADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19753a[InAppNotificationData.InAppType.FOOTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public final class d implements Animation.AnimationListener {
        private d() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            try {
                n.this.e();
            } catch (Exception unused) {
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        public /* synthetic */ d(n nVar, a aVar) {
            this();
        }
    }

    public final class e implements Animation.AnimationListener {
        private e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            try {
                n.this.dismissAllowingStateLoss();
                n.this.e();
            } catch (Exception unused) {
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        public /* synthetic */ e(n nVar, a aVar) {
            this();
        }
    }

    public final class f extends Dialog {

        /* renamed from: a, reason: collision with root package name */
        private com.webengage.sdk.android.actions.render.f f19756a;

        public f(Context context, int i) {
            super(context, i);
            this.f19756a = null;
            try {
                requestWindowFeature(1);
                getWindow().setBackgroundDrawable(new ColorDrawable(0));
                if (n.this.f19738c) {
                    getWindow().setFlags(1024, 1024);
                }
                n.this.f19741f = new RelativeLayout(getContext());
                n.this.f19741f.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                this.f19756a = new com.webengage.sdk.android.actions.render.f(n.this.f19740e, n.this);
                n.this.a(getWindow(), n.this.getActivity().getResources().getConfiguration().orientation);
                if (n.this.g != null) {
                    getWindow().getDecorView().setVisibility(8);
                }
                WebView a6 = new q(n.this.f19739d, "text/html", "UTF-8", this.f19756a, n.this.getActivity(), n.this.f19737b).a();
                a6.setTag("TAG_WE_WEB_VIEW");
                n.this.f19741f.addView(a6);
                a6.setOnTouchListener(new v());
                setContentView(n.this.f19741f);
            } catch (Exception e6) {
                Logger.e("ExceptionDialog", e6.toString());
                WebEngage.startService(l1.a(y3.f20437h, new WebViewException(e6.getMessage()), n.this.getActivity().getApplicationContext()), n.this.getActivity().getApplicationContext());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
            return true;
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            n.this.c();
        }
    }

    public void d() {
        this.n = this.f19745m;
        if (this.f19740e.isTestInApp() || g()) {
            h();
        } else {
            a();
        }
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        Logger.d("WebEngage", "Attach RenderDialogFragment");
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Logger.d("RenderDialogFragment", "Configuration Changed");
        a(this.f19736a.getWindow(), configuration.orientation);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        Logger.d("WebEngage", "Create");
        super.onCreate(bundle);
        try {
            this.f19750s = getActivity().getApplicationContext();
            Bundle arguments = getArguments();
            this.i = new Handler(Looper.myLooper());
            arguments.setClassLoader(InAppNotificationData.class.getClassLoader());
            InAppNotificationData inAppNotificationData = (InAppNotificationData) arguments.getParcelable("notificationData");
            this.f19740e = inAppNotificationData;
            this.f19737b = inAppNotificationData.getData().optJSONObject("layoutAttributes");
            this.f19739d = arguments.getString("baseUrl");
            this.f19738c = arguments.getBoolean("fullscreen", false);
            a aVar = null;
            this.g = com.webengage.sdk.android.k.a(this.f19737b.optString("entryAnimation", "FADE_IN"), new d(this, aVar), this.f19737b.optInt("animDuration", 1000));
            this.f19742h = com.webengage.sdk.android.k.a(this.f19737b.optString("exitAnimation", "FADE_OUT"), new e(this, aVar), this.f19737b.optInt("animDuration", 1000));
            this.f19736a = new f(getActivity(), R.style.Theme);
        } catch (Exception unused) {
        }
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Logger.d("WebEngage", "CreateDialog");
        return this.f19736a;
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Logger.d("WebEngage", "CreateView");
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Logger.d("WebEngage", "Destroy");
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onDestroyView() {
        Logger.d("RenderDialogFragment", "DestroyView");
        if (getDialog() != null && getRetainInstance()) {
            getDialog().setDismissMessage(null);
        }
        super.onDestroyView();
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onDetach() {
        super.onDetach();
        Logger.d("WebEngage", "Detach");
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        DataHolder.get().c(false);
        Logger.d("WebEngage", "Pause");
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        Logger.d("WebEngage", "Resume");
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStart() {
        super.onStart();
        Logger.d("WebEngage", "Start");
        DataHolder.get().c(true);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStop() {
        super.onStop();
        Logger.d("WebEngage", "Stop");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        try {
            dismissAllowingStateLoss();
        } catch (Exception unused) {
        }
        DataHolder.get().c(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void e() {
        VibrationEffect createOneShot;
        int i = this.n;
        if (i == 0) {
            DataHolder.get().c(false);
            HashMap hashMap = new HashMap();
            hashMap.put("id", this.f19740e.getVariationId());
            hashMap.put("call_to_action", this.f19746o);
            hashMap.put("experiment_id", this.f19740e.getExperimentId());
            WebEngage.startService(l1.a(y3.f20433c, n0.b("notification_click", hashMap, null, null, this.f19750s), this.f19750s), this.f19750s);
            boolean onInAppNotificationClicked = x.a(this.f19750s).onInAppNotificationClicked(this.f19750s, this.f19740e, this.f19746o);
            String str = this.f19747p;
            if (str == null || str.isEmpty() || "null".equals(this.f19747p) || onInAppNotificationClicked) {
                return;
            }
            Intent intent = new Intent(this.f19750s, (Class<?>) NotificationClickHandlerService.class);
            intent.setAction("com.webengage.sdk.android.intent.ACTION");
            Bundle bundle = new Bundle();
            bundle.putString("action", "WebEngageDeeplink");
            bundle.putString("deeplink_uri", this.f19747p);
            intent.putExtras(bundle);
            this.f19750s.startService(intent);
            return;
        }
        if (i == 1) {
            DataHolder.get().c(false);
            HashMap hashMap2 = new HashMap();
            hashMap2.put("id", this.f19740e.getVariationId());
            hashMap2.put("experiment_id", this.f19740e.getExperimentId());
            WebEngage.startService(l1.a(y3.f20433c, n0.b("notification_close", hashMap2, null, null, this.f19750s), this.f19750s), this.f19750s);
            x.a(this.f19750s).onInAppNotificationDismissed(this.f19750s, this.f19740e);
            return;
        }
        if (i == 2) {
            DataHolder.get().c(false);
            WebEngage.startService(l1.a(y3.f20437h, new WebViewException(this.f19749r), this.f19750s), this.f19750s);
            return;
        }
        if (i != 3) {
            return;
        }
        WebView webView = (WebView) this.f19741f.findViewWithTag("TAG_WE_WEB_VIEW");
        if (webView != null) {
            webView.setOnTouchListener(new u());
        }
        if (v1.a("android.permission.VIBRATE", this.f19750s)) {
            Vibrator vibrator = (Vibrator) this.f19750s.getSystemService("vibrator");
            if (Build.VERSION.SDK_INT >= 26) {
                createOneShot = VibrationEffect.createOneShot(20L, -1);
                vibrator.vibrate(createOneShot);
            } else {
                vibrator.vibrate(20L);
            }
        }
        HashMap hashMap3 = new HashMap();
        hashMap3.put("experiment_id", this.f19740e.getExperimentId());
        hashMap3.put("id", this.f19740e.getVariationId());
        WebEngage.startService(l1.a(y3.f20433c, n0.b("notification_view", hashMap3, null, null, this.f19750s), this.f19750s), this.f19750s);
        x.a(this.f19750s).onInAppNotificationShown(this.f19750s, this.f19740e);
    }

    private boolean f() {
        try {
            String experimentId = this.f19740e.getExperimentId();
            com.webengage.sdk.android.actions.rules.a aVar = new com.webengage.sdk.android.actions.rules.a(this.f19750s);
            WebEngageConstant.a aVar2 = WebEngageConstant.a.NOTIFICATION;
            Map<String, Object> a6 = aVar.a(experimentId, aVar2);
            return n4.b().a(aVar2, a6, aVar.a(this.f19740e.getVariationId(), a6));
        } catch (Exception e6) {
            Logger.e("WebEngage", "Exception while performing in-app base checks", e6);
            return true;
        }
    }

    private boolean g() {
        return f() && u2.b().evaluateRule(this.f19740e.getExperimentId(), WebEngageConstant.d.PAGE_RULE);
    }

    public InAppNotificationData b() {
        return this.f19740e;
    }

    public void c() {
        this.n = this.f19744k;
        i();
    }

    public void h() {
        this.i.post(new a());
    }

    public void i() {
        this.i.post(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0133, code lost:
    
        if (r8 != 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0157, code lost:
    
        r11 = (int) ((r16.f19737b.optInt("logoHeight", 0) * r2.density) + (r8 * r2.density));
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0155, code lost:
    
        if (r8 != 0) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.view.Window r17, int r18) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.render.n.a(android.view.Window, int):void");
    }

    public void a(String str) {
        this.n = this.l;
        this.f19749r = str;
        i();
    }

    public void a(String str, String str2) {
        Map<String, Object> map;
        try {
            map = (Map) DataType.convert(str2, DataType.MAP, false);
        } catch (Exception unused) {
            Logger.e("WebEngage", "Unable to parse event data for the InApp event " + str + ". Tracking event without event data.");
            map = null;
        }
        a(str, map);
    }

    public void a(String str, String str2, boolean z) {
        this.n = this.f19743j;
        this.f19746o = str;
        this.f19747p = str2;
        this.f19748q = z;
        i();
    }

    public void a(String str, Map<String, Object> map) {
        HashMap hashMap = new HashMap();
        hashMap.put("id", this.f19740e.getVariationId());
        hashMap.put("experiment_id", this.f19740e.getExperimentId());
        if (map != null) {
            hashMap.putAll(map);
        }
        WebEngage.get().analytics().track(str, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        return false;
    }
}
