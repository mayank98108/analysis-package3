package com.webengage.sdk.android;

import android.content.Context;
import com.webengage.sdk.android.actions.database.ReportingStrategy;
import com.webengage.sdk.android.utils.WebEngageConstant;

/* loaded from: classes4.dex */
class e3 {

    /* renamed from: a, reason: collision with root package name */
    q2 f19839a;

    /* renamed from: c, reason: collision with root package name */
    private Context f19841c;

    /* renamed from: b, reason: collision with root package name */
    private int f19840b = 5;

    /* renamed from: d, reason: collision with root package name */
    private u f19842d = null;

    /* renamed from: e, reason: collision with root package name */
    private z1 f19843e = null;

    /* renamed from: f, reason: collision with root package name */
    private t0 f19844f = null;

    public e3(q2 q2Var, Context context) {
        this.f19839a = q2Var;
        this.f19841c = context;
    }

    private int a(p0 p0Var) {
        if (p0Var == null) {
            return 1;
        }
        if ("application".equals(p0Var.b())) {
            return (p0Var.f() == null || !((Boolean) p0Var.f().get("high_reporting_priority")).booleanValue()) ? 1 : 2;
        }
        Integer num = WebEngageConstant.f20172d.get(p0Var.d());
        if (num == null) {
            return 1;
        }
        return num.intValue();
    }

    private ReportingStrategy b() {
        return WebEngage.get().getWebEngageConfig().getEventReportingStrategy();
    }

    private z1 d() {
        if (this.f19843e == null) {
            this.f19843e = new z1(this.f19841c);
        }
        return this.f19843e;
    }

    public t0 c() {
        if (this.f19844f == null) {
            this.f19844f = new t0(this.f19841c, d());
        }
        return this.f19844f;
    }

    public q2 e() {
        return this.f19839a;
    }

    private d3 a(int i) {
        return (this.f19839a.a() || this.f19839a.b() <= this.f19840b) ? (i >= 2 || b() == ReportingStrategy.FORCE_SYNC) ? new s(a(), c()) : new t(a(), d(), this.f19841c) : a();
    }

    public d3 b(p0 p0Var) {
        return a(a(p0Var));
    }

    private u a() {
        if (this.f19842d == null) {
            this.f19842d = new u(this.f19841c);
        }
        return this.f19842d;
    }
}
