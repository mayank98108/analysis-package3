package com.webengage.sdk.android.actions.rules;

import android.content.Context;
import android.text.TextUtils;
import com.mobile.gro247.utility.graphql.GraphQLSchema;
import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.h0;
import com.webengage.sdk.android.h1;
import com.webengage.sdk.android.p0;
import com.webengage.sdk.android.u2;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.y0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class c extends com.webengage.sdk.android.a {

    /* renamed from: c, reason: collision with root package name */
    private Context f19787c;

    /* renamed from: d, reason: collision with root package name */
    private List<WebEngageConstant.d> f19788d;

    /* renamed from: e, reason: collision with root package name */
    String f19789e;

    public c(Context context) {
        super(context);
        this.f19787c = null;
        this.f19788d = null;
        this.f19789e = null;
        this.f19787c = context.getApplicationContext();
    }

    private List<String> b(List<String> list) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (String str : list) {
            if (DataHolder.get().n() == null || DataHolder.get().n().get(str) == null) {
                arrayList.add(str);
            } else {
                HashMap hashMap2 = (HashMap) DataHolder.get().n().get(str);
                String str2 = (String) hashMap2.get("targetView");
                List list2 = (List) hashMap.get(str2);
                if (!TextUtils.isEmpty(str2)) {
                    if (list2 == null) {
                        list2 = new ArrayList();
                    }
                    list2.add(hashMap2);
                    hashMap.put(str2, list2);
                    arrayList2.add(str);
                }
            }
        }
        h1 h1Var = new h1(this.f19787c);
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        hashMap4.put(GraphQLSchema.IDS, arrayList2);
        hashMap4.put("qEntities", hashMap);
        hashMap3.put("action_data", hashMap4);
        h1Var.d((Map<String, Object>) hashMap3);
        DataHolder.get().b(arrayList2);
        return arrayList;
    }

    public boolean a(p0 p0Var) {
        String d6 = p0Var.d();
        boolean z = false;
        if (d6 != null) {
            if ("system".equals(p0Var.b()) && !d6.startsWith("we_")) {
                d6 = "we_".concat(d6);
            }
            List<b> eventCriteriasForEvent = u2.b().getEventCriteriasForEvent(d6);
            if (eventCriteriasForEvent != null) {
                for (b bVar : eventCriteriasForEvent) {
                    Object a6 = bVar.c().a();
                    if (a6 != null && ((Boolean) a6).booleanValue()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(h0.EVENT.toString());
                        arrayList.add(d6);
                        if ("system".equals(bVar.b())) {
                            arrayList.add("we_wk_sys");
                        }
                        arrayList.add(bVar.a());
                        Object a7 = DataHolder.get().a(arrayList);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(a7);
                        arrayList2.add(DataHolder.get().e(bVar.e()));
                        y0 function = u2.b().getFunction(bVar.d());
                        Object a8 = function != null ? function.a(arrayList2) : null;
                        if (a8 != null) {
                            DataHolder.get().a(this.f19789e, bVar.e(), (Map<String, Object>) a8);
                            z = true;
                        }
                    }
                }
            }
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0171, code lost:
    
        if (com.webengage.sdk.android.n4.b().a(r4, r7, r12) != false) goto L68;
     */
    @Override // com.webengage.sdk.android.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 730
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.rules.c.d(java.lang.Object):java.lang.Object");
    }

    @Override // com.webengage.sdk.android.a
    public Object e(Map<String, Object> map) {
        return map;
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
        List<String> list = (List) obj;
        c(b(list != null ? u2.b().filterRenderingIds(list, (WebEngageConstant.d) androidx.appcompat.view.menu.a.a(1, this.f19788d)) : null));
    }
}
