package com.webengage.sdk.android.actions.database;

import android.content.Context;
import android.text.TextUtils;
import com.mobile.gro247.utility.graphql.GraphQLSchema;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.c2;
import com.webengage.sdk.android.g4;
import com.webengage.sdk.android.h0;
import com.webengage.sdk.android.utils.DataType;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.http.RequestMethod;
import com.webengage.sdk.android.utils.http.RequestObject;
import com.webengage.sdk.android.utils.http.WENetworkUtil;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes4.dex */
class f extends com.webengage.sdk.android.a {

    /* renamed from: c, reason: collision with root package name */
    Context f19650c;

    /* renamed from: d, reason: collision with root package name */
    String f19651d;

    /* renamed from: e, reason: collision with root package name */
    com.webengage.sdk.android.actions.rules.a f19652e;

    /* renamed from: f, reason: collision with root package name */
    Set<String> f19653f;

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19654a;

        static {
            int[] iArr = new int[h0.values().length];
            f19654a = iArr;
            try {
                iArr[h0.USER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19654a[h0.EVENT_CRITERIA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19654a[h0.ATTR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19654a[h0.ANDROID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19654a[h0.IOS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19654a[h0.WEB.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public f(Context context) {
        super(context);
        this.f19650c = null;
        this.f19651d = null;
        this.f19652e = null;
        this.f19653f = new HashSet();
        this.f19650c = context;
    }

    private String a(Set<String> set, String str, String str2, String str3, Map<String, Object> map, Map<String, Object> map2) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        try {
            if (!TextUtils.isEmpty(str3)) {
                hashMap2.put("cuid", str3);
            }
            hashMap2.put("luid", str2);
            hashMap2.put("licenseCode", str);
            if (set.contains("jcx")) {
                hashMap2.put("jids", map);
            }
            if (set.contains("static_list")) {
                Map<String, Object> f6 = f(map2);
                if (!f6.isEmpty()) {
                    hashMap2.put("sids", f6);
                }
            }
            hashMap2.put("upf", Boolean.valueOf(set.contains("fetch_profile")));
            if (!hashMap2.containsKey("sids") && !hashMap2.containsKey("jids") && !((Boolean) hashMap2.get("upf")).booleanValue()) {
                return null;
            }
            hashMap.put("upfc", hashMap2);
            return DataType.convert(hashMap, DataType.STRING, true).toString();
        } catch (Exception unused) {
            return null;
        }
    }

    private Map<String, Object> f(Map<String, Object> map) {
        HashMap hashMap = new HashMap();
        Map<String, Object> a6 = a(map, DataHolder.get().E());
        if (a6.isEmpty()) {
            return hashMap;
        }
        hashMap.put(GraphQLSchema.IDS, a6);
        Object h4 = DataHolder.get().h("ts");
        hashMap.put("ts", h4 != null ? (Long) h4 : JSONObject.NULL);
        return hashMap;
    }

    private void g(Map<String, Object> map) {
        try {
            if (!map.containsKey("journey") || map.get("journey") == null) {
                return;
            }
            DataHolder.get().b(h0.JOURNEY.toString(), map.get("journey"));
        } catch (Exception unused) {
        }
    }

    private void h(Map<String, Object> map) {
        Map map2;
        try {
            if (!map.containsKey("static_list") || map.get("static_list") == null || (map2 = (Map) map.get("static_list")) == null) {
                return;
            }
            if (map2.containsKey("ts") && map2.get("ts") != null) {
                Long l = (Long) map2.get("ts");
                l.longValue();
                DataHolder.get().a(this.f19651d, "ts", l);
            }
            if (!map2.containsKey(GraphQLSchema.IDS) || map2.get(GraphQLSchema.IDS) == null) {
                return;
            }
            DataHolder.get().e(this.f19651d, (Map<String, Object>) map2.get(GraphQLSchema.IDS));
        } catch (Exception unused) {
        }
    }

    private void i(Map<String, Object> map) {
        Map map2;
        if (!map.containsKey("user_profile") || (map2 = (Map) map.get("user_profile")) == null) {
            return;
        }
        Map<String, Object> map3 = (Map) map2.get("upf");
        int i = 0;
        if (!d().isEmpty()) {
            if (map3 == null || !d().equals(map3.get("cuid"))) {
                return;
            }
            h0[] values = h0.values();
            int length = values.length;
            while (i < length) {
                h0 h0Var = values[i];
                if (h0Var.d()) {
                    a(h0Var, map3);
                }
                i++;
            }
            return;
        }
        h0[] values2 = h0.values();
        int length2 = values2.length;
        while (i < length2) {
            h0 h0Var2 = values2[i];
            if (h0Var2.c()) {
                a(h0Var2, map3);
            }
            i++;
        }
        a(g4.f19925s, map3);
        a(g4.f19926t, map3);
        a(g4.f19927u, map3);
        a(g4.f19929w, map3);
        a(g4.f19928v, map3);
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Object obj) {
        Map<String, Object> map = null;
        if (obj != null) {
            RequestObject build = new RequestObject.Builder(WebEngageConstant.e.USER_PROFILE_2_BASE.toString(), RequestMethod.POST, this.f19650c).setHeaders(androidx.appcompat.view.a.d("Content-Type", "application/transit+json")).setCachePolicy(3).setParams(obj).build();
            new HashMap();
            try {
                InputStream inputStream = (InputStream) WENetworkUtil.makeRequest(this.f19650c, build, true, true).get("data");
                if (inputStream != null) {
                    this.f19651d = d().isEmpty() ? h() : d();
                    try {
                        map = com.webengage.sdk.android.utils.b.a(inputStream, true);
                    } catch (Exception e6) {
                        b(e6);
                    }
                    if (map != null) {
                        g(map);
                        h(map);
                        i(map);
                    }
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                    return inputStream;
                }
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        return null;
    }

    @Override // com.webengage.sdk.android.a
    public Object e(Map<String, Object> map) {
        List<Object> f6;
        Map<String, Object> hashMap = new HashMap<>();
        Map<String, Object> hashMap2 = new HashMap<>();
        try {
            this.f19652e = new com.webengage.sdk.android.actions.rules.a(this.f19650c);
            HashSet hashSet = (HashSet) map.get("data");
            this.f19653f = hashSet;
            if (hashSet.contains("fetch_profile") && (((f6 = this.f19652e.f()) == null || f6.isEmpty()) && d().isEmpty())) {
                this.f19653f.remove("fetch_profile");
            }
            if (DataHolder.get().L()) {
                if (this.f19653f.contains("jcx") && ((hashMap2 = DataHolder.get().p()) == null || hashMap2.isEmpty())) {
                    this.f19653f.remove("jcx");
                }
                if (this.f19653f.contains("static_list") && ((hashMap = DataHolder.get().y()) == null || hashMap.isEmpty())) {
                    this.f19653f.remove("static_list");
                }
            }
            Map<String, Object> map2 = hashMap;
            Map<String, Object> map3 = hashMap2;
            if (!this.f19653f.isEmpty()) {
                return a(this.f19653f, WebEngage.get().getWebEngageConfig().getWebEngageKey(), h(), d(), map3, map2);
            }
            Logger.d("WebEngage", "Cancelling UPF request as no data is required");
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private Map<String, Object> a(Map<String, Object> map, Map<String, Object> map2) {
        String str;
        Object obj;
        HashMap hashMap = new HashMap();
        try {
            List list = (List) map.get(GraphQLSchema.IDS);
            if (list != null && list.size() > 0) {
                for (int i = 0; i < list.size(); i++) {
                    if (map2.containsKey(list.get(i))) {
                        str = (String) list.get(i);
                        Boolean bool = (Boolean) map2.get(list.get(i));
                        bool.booleanValue();
                        obj = bool;
                    } else {
                        str = (String) list.get(i);
                        obj = JSONObject.NULL;
                    }
                    hashMap.put(str, obj);
                }
            }
        } catch (Exception unused) {
        }
        return hashMap;
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
    }

    private void a(g4 g4Var, Map<String, Object> map) {
        String g4Var2;
        Object obj;
        if (map == null || g4Var == null || (obj = map.get((g4Var2 = g4Var.toString()))) == null) {
            return;
        }
        DataHolder.get().a(this.f19651d, g4Var2, obj, h0.USER, c2.FORCE_UPDATE);
    }

    private void a(h0 h0Var, Map<String, Object> map) {
        int i = a.f19654a[h0Var.ordinal()];
        if (i == 1) {
            for (String str : map.keySet()) {
                g4 a6 = g4.a(str);
                if (!"event_criterias".equals(str) && !"devices".equals(str) && !"user_attributes".equals(str) && !"journey".equals(str) && !"static_list".equals(str)) {
                    try {
                        if (str.equals(g4.f19915e.toString())) {
                            DataHolder.get().a(this.f19651d, g4.f19914d.toString(), null, h0Var, c2.FORCE_UPDATE);
                        }
                        if (str.equals(g4.i.toString())) {
                            DataHolder.get().a(this.f19651d, g4.f19917h.toString(), null, h0Var, c2.FORCE_UPDATE);
                        }
                        DataHolder.get().a(this.f19651d, str, map.get(str), h0Var, a6 == null ? c2.FORCE_UPDATE : a6.a());
                    } catch (Exception unused) {
                    }
                }
            }
            return;
        }
        if (i != 2) {
            if (i == 3) {
                try {
                    DataHolder.get().f(this.f19651d, (Map) map.get("user_attributes"));
                    return;
                } catch (Exception unused2) {
                    return;
                }
            } else {
                if (i == 5 || i == 6) {
                    a(map, h0Var);
                    return;
                }
                return;
            }
        }
        Set<String> e6 = this.f19652e.e();
        List list = (List) map.get("event_criterias");
        if (list != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                Map<String, Object> map2 = (Map) list.get(i3);
                if (map2 != null) {
                    try {
                        String str2 = (String) map2.get("criteria_id");
                        if (e6 != null && e6.contains(str2)) {
                            DataHolder.get().a(this.f19651d, str2, map2);
                        }
                    } catch (Exception unused3) {
                    }
                }
            }
        }
    }

    private void a(Map<String, Object> map, h0 h0Var) {
        List list;
        Map map2;
        Map map3 = (Map) map.get("devices");
        if (map3 == null || (list = (List) map3.get(h0Var.b())) == null || list.size() <= 0 || (map2 = (Map) list.get(0)) == null) {
            return;
        }
        for (String str : map2.keySet()) {
            try {
                DataHolder.get().a(this.f19651d, str, map2.get(str), h0Var);
            } catch (Exception unused) {
            }
        }
    }
}
