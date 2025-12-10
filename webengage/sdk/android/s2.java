package com.webengage.sdk.android;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class s2 {

    /* renamed from: a, reason: collision with root package name */
    private final List<y2> f20109a;

    /* renamed from: b, reason: collision with root package name */
    private final List<h2> f20110b;

    public s2() {
        this(new ArrayList());
    }

    private String a(List<y2> list) {
        StringBuilder sb = new StringBuilder();
        Iterator<y2> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    public List<y2> b() {
        return this.f20109a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(a(this.f20109a));
        sb.append(" {\n");
        for (h2 h2Var : this.f20110b) {
            sb.append("\t");
            sb.append(h2Var);
            sb.append(";\n");
        }
        sb.append("}\n");
        return sb.toString();
    }

    public s2(List<y2> list) {
        this.f20109a = list;
        this.f20110b = new ArrayList();
    }

    public List<h2> a() {
        return this.f20110b;
    }

    public void a(h2 h2Var) {
        this.f20110b.add(h2Var);
    }

    public void a(y2 y2Var) {
        this.f20109a.add(y2Var);
    }
}
