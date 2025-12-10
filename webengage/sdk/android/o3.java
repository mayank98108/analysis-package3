package com.webengage.sdk.android;

import android.content.Context;
import com.webengage.sdk.android.m3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
class o3 {

    /* renamed from: d, reason: collision with root package name */
    private static volatile o3 f20052d;

    /* renamed from: a, reason: collision with root package name */
    Map<y3, LinkedHashSet<m3>> f20053a;

    /* renamed from: b, reason: collision with root package name */
    private Context f20054b;

    /* renamed from: c, reason: collision with root package name */
    private List<z3> f20055c = null;

    private o3(Context context) {
        this.f20053a = null;
        this.f20054b = null;
        this.f20054b = context.getApplicationContext();
        this.f20053a = new HashMap();
        a();
    }

    public static o3 a(Context context) {
        if (f20052d == null) {
            synchronized (o3.class) {
                try {
                    if (f20052d == null) {
                        f20052d = new o3(context);
                    }
                } finally {
                }
            }
        }
        return f20052d;
    }

    public List<z3> b() {
        return this.f20055c;
    }

    public LinkedHashSet<m3> a(y3 y3Var) {
        return this.f20053a.get(y3Var);
    }

    public boolean b(y3 y3Var, Object obj, List<z3> list) {
        boolean z;
        if (list == null) {
            return true;
        }
        while (true) {
            for (z3 z3Var : list) {
                z = z && z3Var.b(y3Var, obj);
            }
            return z;
        }
    }

    private LinkedHashSet<m3> a(m3.a[] aVarArr) {
        LinkedHashSet<m3> linkedHashSet = new LinkedHashSet<>();
        if (aVarArr != null) {
            for (m3.a aVar : aVarArr) {
                if (aVar != null) {
                    linkedHashSet.add(aVar.a(this.f20054b));
                }
            }
        }
        return linkedHashSet;
    }

    private void a() {
        for (y3 y3Var : y3.values()) {
            this.f20053a.put(y3Var, a(y3Var.a()));
        }
    }

    public void a(y3 y3Var, Object obj) {
        List<z3> b6 = a(this.f20054b).b();
        if (b(y3Var, obj, b6)) {
            LinkedHashSet<m3> a6 = a(this.f20054b).a(y3Var);
            if (a6 != null) {
                Iterator<m3> it = a6.iterator();
                while (it.hasNext()) {
                    it.next().a(y3Var, obj);
                }
            }
            a(y3Var, obj, b6);
        }
    }

    public void a(y3 y3Var, Object obj, List<z3> list) {
        if (list != null) {
            Iterator<z3> it = list.iterator();
            while (it.hasNext()) {
                it.next().a(y3Var, obj);
            }
        }
    }

    public void a(z3 z3Var) {
        if (this.f20055c == null) {
            this.f20055c = new ArrayList();
        }
        this.f20055c.add(z3Var);
    }
}
