package com.webengage.sdk.android;

import android.content.Context;
import com.webengage.sdk.android.utils.WebEngageUtils;

/* loaded from: classes4.dex */
public class PushChannelConfiguration {

    /* renamed from: a, reason: collision with root package name */
    private String f19508a;

    /* renamed from: b, reason: collision with root package name */
    private String f19509b;

    /* renamed from: c, reason: collision with root package name */
    private int f19510c;

    /* renamed from: d, reason: collision with root package name */
    private String f19511d;

    /* renamed from: e, reason: collision with root package name */
    private int f19512e;

    /* renamed from: f, reason: collision with root package name */
    private int f19513f;
    private boolean g;

    /* renamed from: h, reason: collision with root package name */
    private String f19514h;
    private boolean i;

    /* renamed from: j, reason: collision with root package name */
    private String f19515j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f19516k;
    private boolean l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f19517m;
    private boolean n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f19518o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f19519p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f19520q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f19521r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f19522s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f19523t;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private String f19524a = "we_wk_push_channel";

        /* renamed from: b, reason: collision with root package name */
        private String f19525b = "Marketing";

        /* renamed from: c, reason: collision with root package name */
        private String f19526c = null;

        /* renamed from: d, reason: collision with root package name */
        private int f19527d = 3;

        /* renamed from: e, reason: collision with root package name */
        private String f19528e = null;

        /* renamed from: f, reason: collision with root package name */
        private int f19529f = -1;
        private int g = 1;

        /* renamed from: h, reason: collision with root package name */
        private boolean f19530h = true;
        private String i = null;

        /* renamed from: j, reason: collision with root package name */
        private boolean f19531j = true;

        /* renamed from: k, reason: collision with root package name */
        private boolean f19532k = false;
        private boolean l = false;

        /* renamed from: m, reason: collision with root package name */
        private boolean f19533m = false;
        private boolean n = false;

        /* renamed from: o, reason: collision with root package name */
        private boolean f19534o = false;

        /* renamed from: p, reason: collision with root package name */
        private boolean f19535p = false;

        /* renamed from: q, reason: collision with root package name */
        private boolean f19536q = false;

        /* renamed from: r, reason: collision with root package name */
        private boolean f19537r = false;

        /* renamed from: s, reason: collision with root package name */
        private boolean f19538s = false;

        /* renamed from: t, reason: collision with root package name */
        private boolean f19539t = false;

        public PushChannelConfiguration build() {
            return new PushChannelConfiguration(this);
        }

        public Builder setNotificationChannelDescription(String str) {
            this.f19526c = str;
            this.f19533m = true;
            return this;
        }

        public Builder setNotificationChannelGroup(String str) {
            this.f19528e = str;
            this.f19534o = true;
            return this;
        }

        public Builder setNotificationChannelID(String str) {
            this.f19524a = str;
            this.f19532k = true;
            return this;
        }

        public Builder setNotificationChannelImportance(int i) {
            this.f19527d = i;
            this.n = true;
            return this;
        }

        public Builder setNotificationChannelLightColor(int i) {
            this.f19529f = i;
            this.f19535p = true;
            return this;
        }

        public Builder setNotificationChannelLockScreenVisibility(int i) {
            this.g = i;
            this.f19536q = true;
            return this;
        }

        public Builder setNotificationChannelName(String str) {
            this.f19525b = str;
            this.l = true;
            return this;
        }

        public Builder setNotificationChannelShowBadge(boolean z) {
            this.f19530h = z;
            this.f19537r = true;
            return this;
        }

        public Builder setNotificationChannelSound(String str) {
            this.i = str;
            this.f19538s = true;
            return this;
        }

        public Builder setNotificationChannelVibration(boolean z) {
            this.f19531j = z;
            this.f19539t = true;
            return this;
        }
    }

    private PushChannelConfiguration(Builder builder) {
        this.f19508a = builder.f19525b;
        this.f19509b = builder.f19526c;
        this.f19510c = builder.f19527d;
        this.f19511d = builder.f19528e;
        this.f19512e = builder.f19529f;
        this.f19513f = builder.g;
        this.g = builder.f19530h;
        this.f19514h = builder.i;
        this.i = builder.f19531j;
        this.f19515j = builder.f19524a;
        this.f19516k = builder.f19532k;
        this.l = builder.l;
        this.f19517m = builder.f19533m;
        this.n = builder.n;
        this.f19518o = builder.f19534o;
        this.f19519p = builder.f19535p;
        this.f19520q = builder.f19536q;
        this.f19521r = builder.f19537r;
        this.f19522s = builder.f19538s;
        this.f19523t = builder.f19539t;
    }

    public boolean equals(Object obj) {
        if (obj instanceof PushChannelConfiguration) {
            return ((PushChannelConfiguration) obj).getNotificationChannelId().equals(getNotificationChannelId());
        }
        return false;
    }

    public String getNotificationChannelDescription() {
        return this.f19509b;
    }

    public String getNotificationChannelGroup() {
        return this.f19511d;
    }

    public String getNotificationChannelId() {
        return this.f19515j;
    }

    public int getNotificationChannelImportance() {
        return this.f19510c;
    }

    public int getNotificationChannelLightColor() {
        return this.f19512e;
    }

    public int getNotificationChannelLockScreenVisibility() {
        return this.f19513f;
    }

    public String getNotificationChannelName() {
        return this.f19508a;
    }

    public String getNotificationChannelSound() {
        return this.f19514h;
    }

    public int hashCode() {
        return this.f19515j.hashCode();
    }

    public boolean isNotificationChannelDescriptionSet() {
        return this.f19517m;
    }

    public boolean isNotificationChannelGroupSet() {
        return this.f19518o;
    }

    public boolean isNotificationChannelIdSet() {
        return this.f19516k;
    }

    public boolean isNotificationChannelImportanceSet() {
        return this.n;
    }

    public boolean isNotificationChannelNameSet() {
        return this.l;
    }

    public boolean isNotificationChannelShowBadge() {
        return this.g;
    }

    public boolean isNotificationChannelShowBadgeSet() {
        return this.f19521r;
    }

    public boolean isNotificationChannelSoundSet() {
        return this.f19522s;
    }

    public boolean isNotificationChannelVibration() {
        return this.i;
    }

    public boolean isNotificationChannelVibrationSet() {
        return this.f19523t;
    }

    public boolean isNotificationLightColorSet() {
        return this.f19519p;
    }

    public boolean isNotificationLockScreenVisibilitySet() {
        return this.f19520q;
    }

    public boolean isValid(Context context) {
        String str;
        if (context == null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        if (WebEngageUtils.d(getNotificationChannelId())) {
            str = " Notification channel cannot be null or empty";
        } else if (WebEngageUtils.d(getNotificationChannelName())) {
            str = " Notification channel name cannot be null or empty";
        } else if (getNotificationChannelImportance() < 0 || getNotificationChannelImportance() > 5) {
            str = " Notification channel importance should be >=0 && <= 5";
        } else {
            if (getNotificationChannelGroup() == null || j2.a(getNotificationChannelGroup(), applicationContext)) {
                return true;
            }
            str = " Notification channel group with id: " + getNotificationChannelGroup() + " is not yet registered";
        }
        Logger.e("WebEngage", str);
        return false;
    }

    public String toString() {
        return "ChannelId: " + getNotificationChannelId() + "\nChannelName: " + getNotificationChannelName() + "\nChannelImportance: " + getNotificationChannelImportance() + "\nChannelDescription: " + getNotificationChannelDescription() + "\nChannelGroup: " + getNotificationChannelGroup() + "\nChannelColor: " + getNotificationChannelLightColor() + "\nLockScreenVisibility: " + getNotificationChannelLockScreenVisibility() + "\nShowBadge: " + isNotificationChannelShowBadge() + "\nSound: " + getNotificationChannelSound() + "\nVibration: " + isNotificationChannelVibration();
    }
}
