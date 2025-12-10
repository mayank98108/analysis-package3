package com.webengage.sdk.android;

import android.content.Context;
import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.utils.http.RequestMethod;
import com.webengage.sdk.android.utils.http.RequestObject;
import com.webengage.sdk.android.utils.http.WENetworkUtil;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
class d0 extends com.webengage.sdk.android.a {

    /* renamed from: c, reason: collision with root package name */
    private Context f19821c;

    /* renamed from: d, reason: collision with root package name */
    private y3 f19822d;

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19823a;

        static {
            int[] iArr = new int[y3.values().length];
            f19823a = iArr;
            try {
                iArr[y3.f20432b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19823a[y3.f20435e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public d0(Context context) {
        super(context);
        this.f19821c = null;
        this.f19822d = null;
        this.f19821c = context.getApplicationContext();
    }

    private void a(com.webengage.sdk.android.actions.rules.a aVar) {
        List<String> i = aVar.i();
        Map<String, Set<String>> f6 = com.webengage.sdk.android.actions.database.e.b(this.f19821c).f();
        if (f6 != null) {
            for (Map.Entry<String, Set<String>> entry : f6.entrySet()) {
                String key = entry.getKey();
                Set<String> value = entry.getValue();
                value.removeAll(i);
                if (value.size() > 0) {
                    Iterator<String> it = value.iterator();
                    while (it.hasNext()) {
                        DataHolder.get().a(key, it.next(), (Object) null);
                    }
                }
            }
        }
    }

    private void f(Map<String, Object> map) {
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                Map map2 = (Map) entry.getValue();
                if (map2 != null) {
                    s1.a(this.f19821c).a(((Double) map2.get("lat")).doubleValue(), ((Double) map2.get("long")).doubleValue(), Float.parseFloat(map2.get("radius").toString()), entry.getKey(), WebEngage.get().getWebEngageConfig());
                }
            }
        }
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Object obj) {
        Map hashMap = new HashMap();
        try {
            hashMap = WENetworkUtil.makeRequest(this.f19821c, (RequestObject) obj, true, true);
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        int intValue = ((Integer) hashMap.get("status")).intValue();
        if (hashMap.get("data") == null) {
            Logger.e("WebEngage", "ConfigurationAction result data is null");
            return null;
        }
        InputStream inputStream = (InputStream) hashMap.get("data");
        int i = a.f19823a[this.f19822d.ordinal()];
        try {
        } catch (Exception e7) {
            b(e7);
        }
        if (i != 1) {
            if (i == 2 && intValue == 200) {
                DataHolder.get().b("refreshSessionPageRule", Boolean.TRUE);
                Map<String, Object> k6 = DataHolder.get().k();
                com.webengage.sdk.android.actions.rules.a aVar = new com.webengage.sdk.android.actions.rules.a(com.webengage.sdk.android.utils.b.a(inputStream, false));
                a(aVar, aVar.a(u2.b(), DataHolder.get()));
                com.webengage.sdk.android.utils.b.a(aVar.h(), this.f19821c);
                a(k6, DataHolder.get().k());
                b(aVar.j());
            }
            return inputStream;
        }
        com.webengage.sdk.android.actions.rules.a aVar2 = new com.webengage.sdk.android.actions.rules.a(com.webengage.sdk.android.utils.b.a(inputStream, false));
        aVar2.a(u2.b(), DataHolder.get());
        f(DataHolder.get().k());
        b(aVar2.j());
        inputStream.close();
        return inputStream;
    }

    @Override // com.webengage.sdk.android.a
    public Object e(Map<String, Object> map) {
        String str = (String) map.get("config_url");
        y3 y3Var = (y3) map.get("topic");
        this.f19822d = y3Var;
        return new RequestObject.Builder(str, RequestMethod.GET, this.f19821c).setCachePolicy(a.f19823a[y3Var.ordinal()] != 1 ? 2 : 4).setHeaders(androidx.appcompat.view.a.d("Content-Type", "application/transit+json")).build();
    }

    private void a(com.webengage.sdk.android.actions.rules.a aVar, Set<String> set) {
        Set<String> b6 = aVar.b();
        Set<String> d6 = com.webengage.sdk.android.utils.http.b.b(this.f19821c).d();
        d6.removeAll(b6);
        com.webengage.sdk.android.utils.http.b.b(this.f19821c).a(d6);
        Set<String> e6 = aVar.e();
        Map<String, Set<String>> d7 = com.webengage.sdk.android.actions.database.e.b(this.f19821c).d();
        if (d7 != null) {
            for (Map.Entry<String, Set<String>> entry : d7.entrySet()) {
                String key = entry.getKey();
                Set<String> value = entry.getValue();
                value.removeAll(e6);
                if (value.size() > 0) {
                    Iterator<String> it = value.iterator();
                    while (it.hasNext()) {
                        DataHolder.get().a(key, it.next(), (Map<String, Object>) null);
                    }
                }
            }
        }
        Map<String, Set<String>> e7 = com.webengage.sdk.android.actions.database.e.b(this.f19821c).e();
        if (e7 != null) {
            for (Map.Entry<String, Set<String>> entry2 : e7.entrySet()) {
                String key2 = entry2.getKey();
                Set<String> value2 = entry2.getValue();
                HashSet hashSet = new HashSet();
                for (String str : value2) {
                    int indexOf = str.indexOf(91);
                    if (indexOf == -1) {
                        indexOf = str.indexOf(95);
                    }
                    if (indexOf != -1) {
                        hashSet.add(str.substring(0, indexOf));
                    }
                }
                hashSet.removeAll(set);
                if (hashSet.size() > 0) {
                    Iterator it2 = hashSet.iterator();
                    while (it2.hasNext()) {
                        String str2 = (String) it2.next();
                        for (String str3 : value2) {
                            if (str3.startsWith(str2)) {
                                DataHolder.get().a(key2, str3, (Object) null, h0.SCOPES);
                            }
                        }
                    }
                }
            }
        }
        a(aVar);
    }

    private void a(Map<String, Object> map, Map<String, Object> map2) {
        f(map2);
        if (map != null) {
            ArrayList arrayList = new ArrayList(map.keySet());
            if (map2 != null) {
                arrayList.removeAll(map2.keySet());
            }
            if (arrayList.isEmpty()) {
                return;
            }
            s1.a(this.f19821c).a(arrayList);
        }
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
        if (obj != null) {
            try {
                ((InputStream) obj).close();
            } catch (IOException e6) {
                e6.printStackTrace();
            }
        }
    }
}
