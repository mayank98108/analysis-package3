package com.webengage.sdk.android;

import com.webengage.sdk.android.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class b0 {

    /* renamed from: a, reason: collision with root package name */
    private List<List<v.a0>> f19793a;

    /* renamed from: b, reason: collision with root package name */
    private List<v.y> f19794b;

    /* renamed from: c, reason: collision with root package name */
    private final f1 f19795c;

    /* renamed from: d, reason: collision with root package name */
    private final String f19796d;

    public b0(f1 f1Var, List<List<v.a0>> list, List<v.y> list2, String str) {
        this.f19793a = new ArrayList();
        new ArrayList();
        this.f19795c = f1Var;
        this.f19793a = list;
        this.f19794b = list2;
        this.f19796d = str;
    }

    public f3 a(f3 f3Var) {
        Iterator<v.y> it = this.f19794b.iterator();
        while (it.hasNext()) {
            f3Var = it.next().a(f3Var, this.f19795c);
        }
        return f3Var;
    }

    public String toString() {
        return this.f19796d;
    }

    private static boolean a(List<v.a0> list, org.htmlcleaner.v vVar) {
        Iterator<v.a0> it = list.iterator();
        while (it.hasNext()) {
            if (!it.next().a(vVar)) {
                return false;
            }
            vVar = vVar.a();
        }
        return true;
    }

    public boolean a(org.htmlcleaner.v vVar) {
        Iterator<List<v.a0>> it = this.f19793a.iterator();
        while (it.hasNext()) {
            if (a(it.next(), vVar)) {
                return true;
            }
        }
        return false;
    }
}
