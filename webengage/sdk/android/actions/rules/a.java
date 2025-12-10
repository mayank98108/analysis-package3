package com.webengage.sdk.android.actions.rules;

import android.content.Context;
import com.mobile.gro247.utility.graphql.GraphQLSchema;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.actions.rules.b;
import com.webengage.sdk.android.k4;
import com.webengage.sdk.android.n4;
import com.webengage.sdk.android.s0;
import com.webengage.sdk.android.t2;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.http.RequestMethod;
import com.webengage.sdk.android.utils.http.RequestObject;
import com.webengage.sdk.android.utils.http.WENetworkUtil;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Map<String, Object> f19773a;

    /* renamed from: b, reason: collision with root package name */
    private Context f19774b;

    /* renamed from: c, reason: collision with root package name */
    private long f19775c = -1;

    /* renamed from: com.webengage.sdk.android.actions.rules.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0176a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19776a;

        static {
            int[] iArr = new int[WebEngageConstant.a.values().length];
            f19776a = iArr;
            try {
                iArr[WebEngageConstant.a.INLINE_PERSONALIZATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19776a[WebEngageConstant.a.NOTIFICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19776a[WebEngageConstant.a.SURVEY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public a(Context context) {
        Exception e6;
        InputStream inputStream;
        this.f19774b = context.getApplicationContext();
        RequestObject build = new RequestObject.Builder(WebEngageConstant.e.a(WebEngage.get().getWebEngageConfig().getWebEngageKey()), RequestMethod.GET, context.getApplicationContext()).setHeaders(androidx.appcompat.view.a.d("Content-Type", "application/transit+json")).setCachePolicy(4).build();
        new HashMap();
        try {
            inputStream = (InputStream) WENetworkUtil.makeRequest(this.f19774b, build, true, true).get("data");
            if (inputStream != null) {
                try {
                    this.f19773a = com.webengage.sdk.android.utils.b.a(inputStream, false);
                    inputStream.close();
                } catch (Exception e7) {
                    e6 = e7;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e8) {
                            e8.printStackTrace();
                        }
                    }
                    Logger.e("WebEngage", "Error while fetching config");
                    e6.printStackTrace();
                }
            }
        } catch (Exception e9) {
            e6 = e9;
            inputStream = null;
        }
    }

    private t2 a(Map<String, Object> map) {
        Map map2 = (Map) map.get("rules");
        if (map2 == null) {
            return new t2("true", "true", "true");
        }
        String str = (String) map2.get(WebEngageConstant.d.SESSION_RULE.toString());
        String str2 = (String) map2.get(WebEngageConstant.d.PAGE_RULE.toString());
        String str3 = (String) map2.get(WebEngageConstant.d.EVENT_RULE.toString());
        if (str == null) {
            str = "true";
        }
        if (str2 == null) {
            str2 = "true";
        }
        return new t2(str, str2, str3 != null ? str3 : "true");
    }

    private Set<String> c() {
        return new HashSet();
    }

    private Map<String, List<b>> g() {
        HashMap hashMap = new HashMap();
        List<Object> f6 = f();
        if (f6 != null) {
            for (int i = 0; i < f6.size(); i++) {
                Map map = (Map) f6.get(i);
                if (map != null && map.get("function") != null) {
                    b a6 = new b.C0177b().d((String) map.get("criteria_id")).c(map.get("function").toString()).a((String) map.get("attribute")).b((String) map.get("attributeCategory")).a(new s0((String) map.get("rule"))).a();
                    String str = (String) map.get("eventName");
                    if (hashMap.get(str) == null) {
                        hashMap.put(str, new ArrayList());
                    }
                    ((List) hashMap.get(str)).add(a6);
                }
            }
        }
        return hashMap;
    }

    public Set<String> b() {
        Set<String> h4 = h();
        h4.addAll(a());
        h4.addAll(c());
        h4.add(WebEngageConstant.e.a(WebEngage.get().getWebEngageConfig().getWebEngageKey()));
        return h4;
    }

    public String d() {
        return (String) this.f19773a.get("gbp");
    }

    public Set<String> e() {
        HashSet hashSet = new HashSet();
        List<Object> f6 = f();
        if (f6 != null) {
            for (int i = 0; i < f6.size(); i++) {
                Map map = (Map) f6.get(i);
                if (map != null) {
                    hashSet.add((String) map.get("criteria_id"));
                }
            }
        }
        return hashSet;
    }

    public List<Object> f() {
        return (List) this.f19773a.get("ecl");
    }

    public Set<String> h() {
        List list;
        HashSet hashSet = new HashSet();
        String d6 = d();
        if (d6 != null && (list = (List) this.f19773a.get("grs")) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                hashSet.add(d6 + ((String) it.next()));
            }
        }
        return hashSet;
    }

    public List<String> i() {
        Map map;
        ArrayList arrayList = new ArrayList();
        Map<String, Object> k6 = k();
        if (k6 != null && k6.containsKey("sids") && k6.get("sids") != null && (map = (Map) k6.get("sids")) != null && map.containsKey(GraphQLSchema.IDS) && map.get(GraphQLSchema.IDS) != null) {
            arrayList.addAll((List) map.get(GraphQLSchema.IDS));
        }
        return arrayList;
    }

    public long j() {
        return this.f19775c;
    }

    public Map<String, Object> k() {
        return (Map) this.f19773a.get("upfc");
    }

    public boolean l() {
        if (this.f19773a.containsKey("applyUCGToExistingCampaigns")) {
            return ((Boolean) this.f19773a.get("applyUCGToExistingCampaigns")).booleanValue();
        }
        return false;
    }

    public String a(String str) {
        return WebEngageConstant.e.a(d(), str);
    }

    public Set<String> b(String str, Map<String, Object> map) {
        HashSet hashSet = new HashSet();
        hashSet.add(a((String) map.get("layout")));
        hashSet.addAll(b(map));
        return hashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.Object> a(java.lang.String r9, com.webengage.sdk.android.utils.WebEngageConstant.a r10) {
        /*
            r8 = this;
            int[] r0 = com.webengage.sdk.android.actions.rules.a.C0176a.f19776a
            int r10 = r10.ordinal()
            r10 = r0[r10]
            r0 = 0
            r1 = 0
            r2 = 1
            if (r10 == r2) goto L25
            r3 = 2
            if (r10 == r3) goto L1e
            r2 = 3
            if (r10 == r2) goto L15
            r10 = r1
            goto L2c
        L15:
            java.util.List<com.webengage.sdk.android.utils.WebEngageConstant$b> r10 = com.webengage.sdk.android.utils.WebEngageConstant.f20170b
            java.lang.Object r10 = r10.get(r3)
        L1b:
            com.webengage.sdk.android.utils.WebEngageConstant$b r10 = (com.webengage.sdk.android.utils.WebEngageConstant.b) r10
            goto L2c
        L1e:
            java.util.List<com.webengage.sdk.android.utils.WebEngageConstant$b> r10 = com.webengage.sdk.android.utils.WebEngageConstant.f20170b
            java.lang.Object r10 = r10.get(r2)
            goto L1b
        L25:
            java.util.List<com.webengage.sdk.android.utils.WebEngageConstant$b> r10 = com.webengage.sdk.android.utils.WebEngageConstant.f20170b
            java.lang.Object r10 = r10.get(r0)
            goto L1b
        L2c:
            java.util.Map<java.lang.String, java.lang.Object> r2 = r8.f19773a
            java.lang.String r3 = r10.f20179a
            java.lang.Object r2 = r2.get(r3)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L75
            if (r9 == 0) goto L75
            boolean r3 = r9.isEmpty()
            if (r3 != 0) goto L75
            r3 = r0
        L41:
            int r4 = r2.size()
            if (r3 >= r4) goto L75
            java.lang.Object r4 = r2.get(r3)
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L72
            r5 = r0
        L50:
            int r6 = r4.size()
            if (r5 >= r6) goto L72
            java.lang.Object r6 = r4.get(r5)
            java.util.Map r6 = (java.util.Map) r6
            if (r6 == 0) goto L6f
            java.lang.String r7 = r10.f20180b
            java.lang.Object r7 = r6.get(r7)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L6f
            boolean r7 = r7.equals(r9)
            if (r7 == 0) goto L6f
            return r6
        L6f:
            int r5 = r5 + 1
            goto L50
        L72:
            int r3 = r3 + 1
            goto L41
        L75:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.rules.a.a(java.lang.String, com.webengage.sdk.android.utils.WebEngageConstant$a):java.util.Map");
    }

    public Set<String> b(Map<String, Object> map) {
        HashSet hashSet = new HashSet();
        try {
            ArrayList arrayList = (ArrayList) map.get("resources");
            if (arrayList != null) {
                hashSet.addAll(arrayList);
            }
        } catch (Exception unused) {
        }
        return hashSet;
    }

    public Map<String, Object> a(String str, Map<String, Object> map) {
        List list = (List) map.get("variations");
        if (str == null || list == null) {
            return null;
        }
        for (int i = 0; i < list.size(); i++) {
            Map<String, Object> map2 = (Map) list.get(i);
            if (map2 != null && str.equals((String) map2.get("id"))) {
                return map2;
            }
        }
        return null;
    }

    private Set<String> a() {
        HashSet hashSet = new HashSet();
        List list = (List) this.f19773a.get(WebEngageConstant.f20170b.get(1).f20179a);
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                List list2 = (List) list.get(i);
                if (list2 != null) {
                    for (int i3 = 0; i3 < list2.size(); i3++) {
                        Map<String, Object> map = (Map) list2.get(i3);
                        if (map != null) {
                            hashSet.addAll(a(map, WebEngageConstant.a.NOTIFICATION));
                        }
                    }
                }
            }
        }
        return hashSet;
    }

    public a(Map<String, Object> map) {
        this.f19773a = map;
    }

    public Set<String> a(RuleExecutor ruleExecutor, DataHolder dataHolder) {
        List list;
        int i;
        HashMap hashMap = new HashMap();
        hashMap.put("tzo", this.f19773a.get("tzo"));
        hashMap.put("events", this.f19773a.get("events"));
        hashMap.put("gbp", d());
        hashMap.put("geoFences", this.f19773a.get("geoFences"));
        hashMap.put("upfc", this.f19773a.get("upfc"));
        if (this.f19773a.get("fc") != null) {
            n4.b().a((HashMap) this.f19773a.get("fc"));
        }
        if (this.f19773a.get("cgDetails") != null) {
            HashMap hashMap2 = (HashMap) this.f19773a.get("cgDetails");
            k4 b6 = k4.b();
            if (hashMap2.get("UNIVERSAL") != null) {
                b6.b((HashMap<String, Object>) hashMap2.get("UNIVERSAL"));
            }
            if (hashMap2.get("CUSTOM") != null) {
                b6.a((HashMap<String, Object>) hashMap2.get("CUSTOM"));
            }
        }
        Object obj = this.f19773a.get("useLegacyRuleCompiler");
        DataHolder.get().e(obj != null ? Boolean.parseBoolean(obj.toString()) : false);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap hashMap3 = new HashMap();
        HashSet hashSet = new HashSet();
        HashMap hashMap4 = new HashMap();
        HashMap hashMap5 = new HashMap();
        Iterator<WebEngageConstant.b> it = WebEngageConstant.f20170b.iterator();
        while (it.hasNext()) {
            WebEngageConstant.b next = it.next();
            String str = next.f20179a;
            String str2 = next.f20180b;
            List list2 = (List) this.f19773a.get(str);
            if (list2 != null) {
                int i3 = 0;
                while (i3 < list2.size()) {
                    List list3 = (List) list2.get(i3);
                    Iterator<WebEngageConstant.b> it2 = it;
                    List list4 = list2;
                    if (list3 != null) {
                        int i6 = 0;
                        while (i6 < list3.size()) {
                            Map<String, Object> map = (Map) list3.get(i6);
                            if (map != null) {
                                list = list3;
                                String str3 = (String) map.get(str2);
                                i = i6;
                                if (str3 != null) {
                                    if ("personalizationRuleList".equals(str)) {
                                        hashMap4.put(str3, map);
                                    } else if ("notificationRuleList".equals(str)) {
                                        hashMap5.put(str3, map);
                                    }
                                    hashSet.add(str3);
                                    linkedHashMap.put(str3, a(map));
                                    List list5 = (List) map.get("variations");
                                    if (list5 != null) {
                                        int i7 = 0;
                                        while (i7 < list5.size()) {
                                            Map map2 = (Map) list5.get(i7);
                                            List list6 = list5;
                                            if (map2 != null) {
                                                String str4 = (String) map2.get("id");
                                                List list7 = (List) map2.get("tokens");
                                                if (list7 != null && str4 != null) {
                                                    hashMap3.put(str4, list7);
                                                }
                                            }
                                            i7++;
                                            list5 = list6;
                                        }
                                    }
                                }
                            } else {
                                list = list3;
                                i = i6;
                            }
                            i6 = i + 1;
                            list3 = list;
                        }
                    }
                    i3++;
                    it = it2;
                    list2 = list4;
                }
            }
        }
        ruleExecutor.setRuleMap(linkedHashMap);
        ruleExecutor.setEventCriteriaMap(g());
        hashMap.put("tokens", hashMap3);
        dataHolder.b("config", (Object) hashMap);
        this.f19775c = this.f19773a.get("sdt") != null ? ((Long) this.f19773a.get("sdt")).longValue() : -1L;
        Logger.d("WebEngage", "initRuntime sessionDestroyTime: " + this.f19775c);
        dataHolder.a("inline_campaigns", (Object) hashMap4);
        dataHolder.a("in_app_campaigns", (Object) hashMap5);
        dataHolder.a("inline_properties", this.f19773a.get("properties"));
        dataHolder.a("p_campaign_limit", this.f19773a.get("pCampaignLimit"));
        return hashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0042 A[LOOP:0: B:10:0x0042->B:16:0x0057, LOOP_START, PHI: r0
      0x0042: PHI (r0v2 int) = (r0v1 int), (r0v3 int) binds: [B:9:0x0040, B:16:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Set<java.lang.String> a(java.util.Map<java.lang.String, java.lang.Object> r4, com.webengage.sdk.android.utils.WebEngageConstant.a r5) {
        /*
            r3 = this;
            int[] r0 = com.webengage.sdk.android.actions.rules.a.C0176a.f19776a
            int r5 = r5.ordinal()
            r5 = r0[r5]
            r0 = 0
            r1 = 1
            if (r5 == r1) goto L26
            r2 = 2
            if (r5 == r2) goto L1f
            r1 = 3
            if (r5 == r1) goto L14
            r5 = 0
            goto L2d
        L14:
            java.util.List<com.webengage.sdk.android.utils.WebEngageConstant$b> r5 = com.webengage.sdk.android.utils.WebEngageConstant.f20170b
            java.lang.Object r5 = r5.get(r2)
        L1a:
            com.webengage.sdk.android.utils.WebEngageConstant$b r5 = (com.webengage.sdk.android.utils.WebEngageConstant.b) r5
            java.lang.String r5 = r5.f20180b
            goto L2d
        L1f:
            java.util.List<com.webengage.sdk.android.utils.WebEngageConstant$b> r5 = com.webengage.sdk.android.utils.WebEngageConstant.f20170b
            java.lang.Object r5 = r5.get(r1)
            goto L1a
        L26:
            java.util.List<com.webengage.sdk.android.utils.WebEngageConstant$b> r5 = com.webengage.sdk.android.utils.WebEngageConstant.f20170b
            java.lang.Object r5 = r5.get(r0)
            goto L1a
        L2d:
            java.lang.Object r5 = r4.get(r5)
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r1 = "variations"
            java.lang.Object r4 = r4.get(r1)
            java.util.List r4 = (java.util.List) r4
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            if (r4 == 0) goto L5a
        L42:
            int r2 = r4.size()
            if (r0 >= r2) goto L5a
            java.lang.Object r2 = r4.get(r0)
            java.util.Map r2 = (java.util.Map) r2
            if (r2 == 0) goto L57
            java.util.Set r2 = r3.b(r5, r2)
            r1.addAll(r2)
        L57:
            int r0 = r0 + 1
            goto L42
        L5a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.rules.a.a(java.util.Map, com.webengage.sdk.android.utils.WebEngageConstant$a):java.util.Set");
    }
}
