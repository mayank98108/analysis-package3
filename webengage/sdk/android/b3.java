package com.webengage.sdk.android;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

/* loaded from: classes4.dex */
public class b3 {

    /* renamed from: a, reason: collision with root package name */
    private final Stack<a3> f19801a = new Stack<>();

    /* renamed from: b, reason: collision with root package name */
    private final Set<b0> f19802b = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    private final Map<org.htmlcleaner.v, List<b0>> f19803c = new HashMap();

    public class a implements a3 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f19804a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f19805b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f19806c;

        public a(Object obj, int i, int i3) {
            this.f19804a = obj;
            this.f19805b = i;
            this.f19806c = i3;
        }

        @Override // com.webengage.sdk.android.a3
        public void a(f1 f1Var, SpannableStringBuilder spannableStringBuilder) {
            spannableStringBuilder.setSpan(this.f19804a, this.f19805b, this.f19806c, 33);
        }
    }

    public f3 a(org.htmlcleaner.v vVar, f3 f3Var) {
        if (!this.f19803c.containsKey(vVar)) {
            ArrayList arrayList = new ArrayList();
            for (b0 b0Var : this.f19802b) {
                if (b0Var.a(vVar)) {
                    arrayList.add(b0Var);
                }
            }
            this.f19803c.put(vVar, arrayList);
        }
        Iterator<b0> it = this.f19803c.get(vVar).iterator();
        while (it.hasNext()) {
            f3Var = it.next().a(f3Var);
        }
        return f3Var;
    }

    public void a(a3 a3Var) {
        this.f19801a.push(a3Var);
    }

    public void a(b0 b0Var) {
        this.f19802b.add(b0Var);
    }

    public void a(f1 f1Var, SpannableStringBuilder spannableStringBuilder) {
        while (!this.f19801a.isEmpty()) {
            this.f19801a.pop().a(f1Var, spannableStringBuilder);
        }
    }

    public void a(Object obj, int i, int i3) {
        if (i3 > i) {
            this.f19801a.push(new a(obj, i, i3));
            return;
        }
        Logger.d("WebEngage", "refusing to put span of type " + obj.getClass().getSimpleName() + " and length " + (i3 - i));
    }
}
