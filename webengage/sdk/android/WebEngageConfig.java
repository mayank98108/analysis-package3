package com.webengage.sdk.android;

import android.content.Context;
import android.os.Build;
import com.webengage.sdk.android.PushChannelConfiguration;
import com.webengage.sdk.android.actions.database.ReportingStrategy;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.WebEngageUtils;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class WebEngageConfig {

    /* renamed from: A, reason: collision with root package name */
    private boolean f19550A;

    /* renamed from: B, reason: collision with root package name */
    private boolean f19551B;

    /* renamed from: C, reason: collision with root package name */
    private boolean f19552C;

    /* renamed from: D, reason: collision with root package name */
    private boolean f19553D;

    /* renamed from: E, reason: collision with root package name */
    private boolean f19554E;

    /* renamed from: F, reason: collision with root package name */
    private boolean f19555F;

    /* renamed from: G, reason: collision with root package name */
    private boolean f19556G;

    /* renamed from: H, reason: collision with root package name */
    private long f19557H;

    /* renamed from: I, reason: collision with root package name */
    private boolean f19558I;

    /* renamed from: J, reason: collision with root package name */
    private boolean f19559J;

    /* renamed from: K, reason: collision with root package name */
    private String f19560K;

    /* renamed from: L, reason: collision with root package name */
    private boolean f19561L;

    /* renamed from: M, reason: collision with root package name */
    private boolean f19562M;

    /* renamed from: N, reason: collision with root package name */
    private boolean f19563N;

    /* renamed from: O, reason: collision with root package name */
    private boolean f19564O;

    /* renamed from: P, reason: collision with root package name */
    private boolean f19565P;

    /* renamed from: a, reason: collision with root package name */
    private boolean f19566a;

    /* renamed from: b, reason: collision with root package name */
    private LocationTrackingStrategy f19567b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f19568c;

    /* renamed from: d, reason: collision with root package name */
    private String f19569d;

    /* renamed from: e, reason: collision with root package name */
    private String f19570e;

    /* renamed from: f, reason: collision with root package name */
    private ReportingStrategy f19571f;
    private String g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f19572h;
    private boolean i;

    /* renamed from: j, reason: collision with root package name */
    private String f19573j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f19574k;
    private int l;

    /* renamed from: m, reason: collision with root package name */
    private int f19575m;
    private int n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f19576o;

    /* renamed from: p, reason: collision with root package name */
    private PushChannelConfiguration f19577p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f19578q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f19579r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f19580s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f19581t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f19582u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f19583v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f19584w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f19585x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f19586y;
    private boolean z;

    public static class Builder {

        /* renamed from: A, reason: collision with root package name */
        private boolean f19587A;

        /* renamed from: B, reason: collision with root package name */
        private boolean f19588B;

        /* renamed from: C, reason: collision with root package name */
        private boolean f19589C;

        /* renamed from: D, reason: collision with root package name */
        private boolean f19590D;

        /* renamed from: E, reason: collision with root package name */
        private boolean f19591E;

        /* renamed from: F, reason: collision with root package name */
        private boolean f19592F;

        /* renamed from: G, reason: collision with root package name */
        private boolean f19593G;

        /* renamed from: H, reason: collision with root package name */
        private long f19594H;

        /* renamed from: I, reason: collision with root package name */
        private boolean f19595I;

        /* renamed from: J, reason: collision with root package name */
        private boolean f19596J;

        /* renamed from: K, reason: collision with root package name */
        private String f19597K;

        /* renamed from: L, reason: collision with root package name */
        private boolean f19598L;

        /* renamed from: M, reason: collision with root package name */
        private boolean f19599M;

        /* renamed from: N, reason: collision with root package name */
        private boolean f19600N;

        /* renamed from: O, reason: collision with root package name */
        private boolean f19601O;

        /* renamed from: P, reason: collision with root package name */
        private boolean f19602P;

        /* renamed from: a, reason: collision with root package name */
        private AtomicBoolean f19603a;

        /* renamed from: b, reason: collision with root package name */
        private LocationTrackingStrategy f19604b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f19605c;

        /* renamed from: d, reason: collision with root package name */
        private String f19606d;

        /* renamed from: e, reason: collision with root package name */
        private String f19607e;

        /* renamed from: f, reason: collision with root package name */
        private String f19608f;
        private ReportingStrategy g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f19609h;
        private boolean i;

        /* renamed from: j, reason: collision with root package name */
        private String f19610j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f19611k;
        private int l;

        /* renamed from: m, reason: collision with root package name */
        private int f19612m;
        private int n;

        /* renamed from: o, reason: collision with root package name */
        private boolean f19613o;

        /* renamed from: p, reason: collision with root package name */
        private PushChannelConfiguration f19614p;

        /* renamed from: q, reason: collision with root package name */
        private boolean f19615q;

        /* renamed from: r, reason: collision with root package name */
        private boolean f19616r;

        /* renamed from: s, reason: collision with root package name */
        private boolean f19617s;

        /* renamed from: t, reason: collision with root package name */
        private boolean f19618t;

        /* renamed from: u, reason: collision with root package name */
        private boolean f19619u;

        /* renamed from: v, reason: collision with root package name */
        private boolean f19620v;

        /* renamed from: w, reason: collision with root package name */
        private boolean f19621w;

        /* renamed from: x, reason: collision with root package name */
        private boolean f19622x;

        /* renamed from: y, reason: collision with root package name */
        private boolean f19623y;
        private boolean z;

        public Builder() {
            this.f19603a = new AtomicBoolean(false);
            this.f19604b = LocationTrackingStrategy.ACCURACY_CITY;
            this.f19605c = false;
            this.f19606d = null;
            this.f19607e = null;
            this.f19608f = "4.19.0";
            this.g = ReportingStrategy.BUFFER;
            this.f19609h = false;
            this.i = false;
            this.f19610j = WebEngageConstant.AWS;
            this.f19611k = false;
            this.l = -1;
            this.f19612m = -1;
            this.n = -1;
            this.f19613o = false;
            this.f19614p = new PushChannelConfiguration.Builder().build();
            this.f19615q = false;
            this.f19616r = false;
            this.f19617s = false;
            this.f19618t = false;
            this.f19619u = false;
            this.f19620v = false;
            this.f19621w = false;
            this.f19622x = false;
            this.f19623y = false;
            this.z = false;
            this.f19587A = false;
            this.f19588B = false;
            this.f19589C = false;
            this.f19590D = false;
            this.f19591E = false;
            this.f19592F = false;
            this.f19593G = true;
            this.f19594H = -1L;
            this.f19595I = true;
            this.f19596J = false;
            this.f19597K = null;
            this.f19598L = false;
            this.f19599M = true;
            this.f19600N = false;
            this.f19601O = false;
            this.f19602P = false;
        }

        public Builder a(String str) {
            String str2 = WebEngageConstant.IN;
            if (!WebEngageConstant.IN.equalsIgnoreCase(str)) {
                str2 = WebEngageConstant.GCE;
                if (!WebEngageConstant.GCE.equalsIgnoreCase(str)) {
                    str2 = WebEngageConstant.IR0;
                    if (!WebEngageConstant.IR0.equalsIgnoreCase(str)) {
                        str2 = WebEngageConstant.UNL;
                        if (!WebEngageConstant.UNL.equalsIgnoreCase(str)) {
                            str2 = WebEngageConstant.KSA;
                            if (!WebEngageConstant.KSA.equalsIgnoreCase(str)) {
                                this.f19610j = WebEngageConstant.AWS;
                                this.z = true;
                                return this;
                            }
                        }
                    }
                }
            }
            this.f19610j = str2;
            this.z = true;
            return this;
        }

        public WebEngageConfig build() {
            return new WebEngageConfig(this);
        }

        public Builder c(boolean z) {
            this.f19613o = z;
            this.f19591E = true;
            return this;
        }

        public Builder setAutoGAIDTracking(boolean z) {
            this.f19596J = true;
            this.f19595I = z;
            return this;
        }

        public Builder setAutoGCMRegistrationFlag(boolean z) {
            this.f19605c = z;
            this.f19617s = true;
            return this;
        }

        public Builder setDebugMode(boolean z) {
            this.f19609h = z;
            this.f19622x = true;
            return this;
        }

        public Builder setDefaultPushChannelConfiguration(PushChannelConfiguration pushChannelConfiguration) {
            this.f19614p = pushChannelConfiguration;
            this.f19592F = true;
            return this;
        }

        public Builder setEventReportingStrategy(ReportingStrategy reportingStrategy) {
            this.g = reportingStrategy;
            this.f19621w = true;
            return this;
        }

        public Builder setEveryActivityIsScreen(boolean z) {
            this.i = z;
            this.f19623y = true;
            return this;
        }

        public Builder setGCMProjectNumber(String str) {
            this.f19607e = str;
            this.f19619u = true;
            return this;
        }

        @Deprecated
        public Builder setLocationTracking(boolean z) {
            this.f19603a.set(z);
            this.f19615q = true;
            return this;
        }

        public Builder setLocationTrackingStrategy(LocationTrackingStrategy locationTrackingStrategy) {
            this.f19604b = locationTrackingStrategy;
            this.f19616r = true;
            return this;
        }

        public Builder setProxyURL(String str) {
            this.f19597K = str;
            this.f19598L = true;
            return this;
        }

        public Builder setPushAccentColor(int i) {
            this.n = i;
            this.f19590D = true;
            return this;
        }

        public Builder setPushLargeIcon(int i) {
            this.f19612m = i;
            this.f19589C = true;
            return this;
        }

        public Builder setPushSmallIcon(int i) {
            this.l = i;
            this.f19588B = true;
            return this;
        }

        public Builder setSessionDestroyTime(long j6) {
            this.f19594H = j6;
            return this;
        }

        public Builder setWebEngageKey(String str) {
            this.f19606d = str;
            this.f19618t = true;
            return this;
        }

        public Builder shouldEncryptUserStorage(boolean z) {
            this.f19601O = z;
            this.f19602P = true;
            return this;
        }

        public Builder shouldTrackIPLocation(boolean z) {
            this.f19599M = z;
            this.f19600N = true;
            return this;
        }

        public Builder(c0 c0Var) {
            this.f19603a = new AtomicBoolean(false);
            this.f19604b = LocationTrackingStrategy.ACCURACY_CITY;
            this.f19605c = false;
            this.f19606d = null;
            this.f19607e = null;
            this.f19608f = "4.19.0";
            this.g = ReportingStrategy.BUFFER;
            this.f19609h = false;
            this.i = false;
            this.f19610j = WebEngageConstant.AWS;
            this.f19611k = false;
            this.l = -1;
            this.f19612m = -1;
            this.n = -1;
            this.f19613o = false;
            this.f19614p = new PushChannelConfiguration.Builder().build();
            this.f19615q = false;
            this.f19616r = false;
            this.f19617s = false;
            this.f19618t = false;
            this.f19619u = false;
            this.f19620v = false;
            this.f19621w = false;
            this.f19622x = false;
            this.f19623y = false;
            this.z = false;
            this.f19587A = false;
            this.f19588B = false;
            this.f19589C = false;
            this.f19590D = false;
            this.f19591E = false;
            this.f19592F = false;
            this.f19593G = true;
            this.f19594H = -1L;
            this.f19595I = true;
            this.f19596J = false;
            this.f19597K = null;
            this.f19598L = false;
            this.f19599M = true;
            this.f19600N = false;
            this.f19601O = false;
            this.f19602P = false;
            this.f19603a.set(c0Var.x());
            this.f19615q = c0Var.b("webengage_prefs.txt").contains("location_tracking_flag");
            this.f19604b = c0Var.y();
            this.f19616r = c0Var.b("webengage_prefs.txt").contains("location_tracking_strategy");
            this.g = c0Var.v();
            this.f19621w = c0Var.b("webengage_prefs.txt").contains("event_reporting_strategy");
        }

        @Deprecated
        public Builder a(boolean z) {
            this.f19611k = z;
            this.f19587A = true;
            return this;
        }

        public Builder b(String str) {
            this.f19608f = str;
            this.f19620v = true;
            return this;
        }

        public Builder b(boolean z) {
            this.f19593G = z;
            return this;
        }
    }

    private WebEngageConfig(Builder builder) {
        this.f19557H = -1L;
        this.f19560K = "";
        this.f19561L = false;
        this.f19562M = true;
        this.f19563N = false;
        this.f19564O = false;
        this.f19565P = false;
        this.f19566a = builder.f19603a.get();
        this.f19567b = builder.f19604b;
        this.f19568c = builder.f19605c;
        this.f19569d = builder.f19606d;
        this.f19570e = builder.f19607e;
        this.f19571f = builder.g;
        this.g = builder.f19608f;
        this.f19572h = builder.f19609h;
        this.i = builder.i;
        this.f19573j = builder.f19610j;
        this.f19574k = builder.f19611k;
        this.l = builder.l;
        this.f19575m = builder.f19612m;
        this.n = builder.n;
        this.f19576o = builder.f19613o;
        this.f19577p = builder.f19614p;
        this.f19560K = builder.f19597K;
        this.f19562M = builder.f19599M;
        this.f19564O = builder.f19601O;
        this.f19578q = builder.f19615q;
        this.f19579r = builder.f19616r;
        this.f19580s = builder.f19617s;
        this.f19581t = builder.f19618t;
        this.f19582u = builder.f19619u;
        this.f19583v = builder.f19620v;
        this.f19584w = builder.f19621w;
        this.f19585x = builder.f19622x;
        this.f19586y = builder.f19623y;
        this.z = builder.z;
        this.f19550A = builder.f19587A;
        this.f19551B = builder.f19588B;
        this.f19552C = builder.f19589C;
        this.f19553D = builder.f19590D;
        this.f19554E = builder.f19591E;
        this.f19555F = builder.f19592F;
        this.f19556G = builder.f19593G;
        this.f19557H = builder.f19594H;
        this.f19558I = builder.f19595I;
        this.f19559J = builder.f19596J;
        this.f19561L = builder.f19598L;
        this.f19563N = builder.f19600N;
        this.f19565P = builder.f19602P;
    }

    public boolean a() {
        return this.f19553D;
    }

    public boolean b() {
        return this.f19550A;
    }

    public boolean c() {
        return this.f19559J;
    }

    public boolean d() {
        return this.f19580s;
    }

    public boolean e() {
        return this.f19585x;
    }

    public boolean f() {
        return this.f19555F;
    }

    public boolean g() {
        return this.z;
    }

    public int getAccentColor() {
        return this.n;
    }

    public boolean getAlternateInterfaceIdFlag() {
        return this.f19574k;
    }

    public boolean getAutoGCMRegistrationFlag() {
        return this.f19568c;
    }

    public Builder getCurrentState() {
        Builder builder = new Builder();
        if (k()) {
            builder.setLocationTracking(getLocationTrackingFlag());
        }
        if (l()) {
            builder.setLocationTrackingStrategy(getLocationTrackingStrategy());
        }
        if (d()) {
            builder.setAutoGCMRegistrationFlag(getAutoGCMRegistrationFlag());
        }
        if (p()) {
            builder.setWebEngageKey(getWebEngageKey());
        }
        if (j()) {
            builder.setGCMProjectNumber(getGcmProjectNumber());
        }
        if (q()) {
            builder.b(getWebEngageVersion());
        }
        if (o()) {
            builder.setEventReportingStrategy(getEventReportingStrategy());
        }
        if (e()) {
            builder.setDebugMode(getDebugMode());
        }
        if (h()) {
            builder.setEveryActivityIsScreen(getEveryActivityIsScreen());
        }
        if (g()) {
            builder.a(getEnvironment());
        }
        if (b()) {
            builder.a(getAlternateInterfaceIdFlag());
        }
        if (n()) {
            builder.setPushSmallIcon(getPushSmallIcon());
        }
        if (m()) {
            builder.setPushLargeIcon(getPushLargeIcon());
        }
        if (a()) {
            builder.setPushAccentColor(getAccentColor());
        }
        if (i()) {
            builder.c(getFilterCustomEvents());
        }
        if (f()) {
            builder.setDefaultPushChannelConfiguration(getDefaultPushChannelConfiguration());
        }
        builder.b(isEnableCrashTracking());
        builder.setSessionDestroyTime(this.f19557H);
        if (c()) {
            builder.setAutoGAIDTracking(isAutoGAIDTrackingEnabled());
        }
        if (isProxyURLSet()) {
            builder.setProxyURL(getProxyURL());
        }
        if (isShouldTrackIPLocationSet()) {
            builder.shouldTrackIPLocation(getShouldTrackIPLocation());
        }
        if (isShouldEncryptUserStorageSet()) {
            builder.shouldEncryptUserStorage(getShouldEncryptUserStorage());
        }
        return builder;
    }

    public boolean getDebugMode() {
        return this.f19572h;
    }

    public PushChannelConfiguration getDefaultPushChannelConfiguration() {
        return this.f19577p;
    }

    public String getEnvironment() {
        return this.f19573j;
    }

    public ReportingStrategy getEventReportingStrategy() {
        return this.f19571f;
    }

    public boolean getEveryActivityIsScreen() {
        return this.i;
    }

    public boolean getFilterCustomEvents() {
        return this.f19576o;
    }

    public String getGcmProjectNumber() {
        return this.f19570e;
    }

    @Deprecated
    public boolean getLocationTrackingFlag() {
        return this.f19566a;
    }

    public LocationTrackingStrategy getLocationTrackingStrategy() {
        return this.f19567b;
    }

    public String getProxyURL() {
        return this.f19560K;
    }

    public int getPushLargeIcon() {
        return this.f19575m;
    }

    public int getPushSmallIcon() {
        return this.l;
    }

    public long getSessionDestroyTime() {
        return this.f19557H;
    }

    public boolean getShouldEncryptUserStorage() {
        return this.f19564O;
    }

    public boolean getShouldTrackIPLocation() {
        return this.f19562M;
    }

    public String getWebEngageKey() {
        return this.f19569d;
    }

    public String getWebEngageVersion() {
        return this.g;
    }

    public boolean h() {
        return this.f19586y;
    }

    public boolean i() {
        return this.f19554E;
    }

    public boolean isAutoGAIDTrackingEnabled() {
        return this.f19558I;
    }

    public boolean isEnableCrashTracking() {
        return this.f19556G;
    }

    public boolean isLocationTrackingEnabled() {
        return l() ? getLocationTrackingStrategy() != LocationTrackingStrategy.DISABLED : getLocationTrackingFlag();
    }

    public boolean isProxyURLSet() {
        return this.f19561L;
    }

    public boolean isShouldEncryptUserStorageSet() {
        return this.f19565P;
    }

    public boolean isShouldTrackIPLocationSet() {
        return this.f19563N;
    }

    public boolean isValid(Context context) {
        String str;
        if (context == null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        if (WebEngageUtils.d(getWebEngageKey())) {
            str = "WebEngage key not found";
        } else if (getAutoGCMRegistrationFlag() && WebEngageUtils.d(getGcmProjectNumber())) {
            str = "GCM project number not found";
        } else if (!WebEngageConstant.GCE.equals(getEnvironment()) && !WebEngageConstant.AWS.equals(getEnvironment()) && !WebEngageConstant.IN.equals(getEnvironment()) && !WebEngageConstant.IR0.equals(getEnvironment()) && !WebEngageConstant.UNL.equals(getEnvironment()) && !WebEngageConstant.KSA.equals(getEnvironment())) {
            str = "Invalid value for Environment provided";
        } else {
            if (Build.VERSION.SDK_INT < 26 || getDefaultPushChannelConfiguration().isValid(applicationContext)) {
                return true;
            }
            str = "Invalid Push channel configuration found";
        }
        Logger.e("WebEngage", str);
        return false;
    }

    public boolean j() {
        return this.f19582u;
    }

    public boolean k() {
        return this.f19578q;
    }

    public boolean l() {
        return this.f19579r;
    }

    public boolean m() {
        return this.f19552C;
    }

    public boolean n() {
        return this.f19551B;
    }

    public boolean o() {
        return this.f19584w;
    }

    public boolean p() {
        return this.f19581t;
    }

    public boolean q() {
        return this.f19583v;
    }

    public String toString() {
        return "LocationTracking: " + getLocationTrackingFlag() + "\nLocationTrackingStrategy: " + getLocationTrackingStrategy() + "\nShouldTrackIPLocation: " + getShouldTrackIPLocation() + "\nAutoGCMRegistration: " + getAutoGCMRegistrationFlag() + "\nWebEngageKey: " + getWebEngageKey() + "\nGCMProjectNumber: " + getGcmProjectNumber() + "\nWebEngageVersion: " + getWebEngageVersion() + "\nReportingStrategy: " + getEventReportingStrategy() + "\nDebugMode: " + getDebugMode() + "\nEveryActivityIsScreen: " + getEveryActivityIsScreen() + "\nEnvironment: " + getEnvironment() + "\nAlternateInterfaceId: " + getAlternateInterfaceIdFlag() + "\nPushSmallIcon: " + getPushSmallIcon() + "\nPushLargeIcon: " + getPushLargeIcon() + "\nAccentColor: " + getAccentColor() + "\nFilterCustomEvent: " + getFilterCustomEvents() + "\nSessionDestroyTime: " + getSessionDestroyTime() + "\nDefaultPushChannelConfiguration: " + getDefaultPushChannelConfiguration() + "\nAutoGAIDTracking: " + isAutoGAIDTrackingEnabled() + "\nProxyURL: " + isProxyURLSet() + "\nShouldEncryptUserStorage: " + getShouldEncryptUserStorage();
    }
}
