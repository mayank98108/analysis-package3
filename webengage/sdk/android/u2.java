package com.webengage.sdk.android;

import com.webengage.sdk.android.actions.rules.RuleExecutor;

/* loaded from: classes4.dex */
public class u2 {

    /* renamed from: a, reason: collision with root package name */
    static RuleExecutor f20157a;

    /* renamed from: b, reason: collision with root package name */
    static RuleExecutor f20158b;

    public static RuleExecutor a() {
        if (f20158b == null) {
            f20158b = new w2();
        }
        return f20158b;
    }

    public static RuleExecutor b() {
        if (f20157a == null) {
            synchronized (u2.class) {
                try {
                    if (f20157a == null) {
                        f20157a = new v2();
                    }
                } finally {
                }
            }
        }
        return f20157a;
    }
}
