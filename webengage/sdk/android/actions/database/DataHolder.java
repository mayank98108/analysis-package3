package com.webengage.sdk.android.actions.database;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mobile.gro247.service.impl.notification.PushMessagingService;
import com.mobile.gro247.utility.graphql.GraphQLSchema;
import com.webengage.sdk.android.b2;
import com.webengage.sdk.android.c2;
import com.webengage.sdk.android.c4;
import com.webengage.sdk.android.g4;
import com.webengage.sdk.android.h0;
import com.webengage.sdk.android.utils.DataType;
import com.webengage.sdk.android.utils.WebEngageConstant;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class DataHolder {

    /* renamed from: c, reason: collision with root package name */
    private static DataHolder f19634c;

    /* renamed from: d, reason: collision with root package name */
    private static final Object f19635d = new Object();

    /* renamed from: a, reason: collision with root package name */
    private List<b2> f19636a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private List<Object> f19637b;
    public Map<String, Object> container;

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19638a;

        static {
            int[] iArr = new int[WebEngageConstant.a.values().length];
            f19638a = iArr;
            try {
                iArr[WebEngageConstant.a.NOTIFICATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19638a[WebEngageConstant.a.PUSH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19638a[WebEngageConstant.a.INLINE_PERSONALIZATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19638a[WebEngageConstant.a.SURVEY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private DataHolder() {
        this.container = null;
        this.f19637b = null;
        this.container = new HashMap();
        this.f19637b = new ArrayList();
    }

    public static DataHolder get() {
        if (f19634c == null) {
            synchronized (f19635d) {
                try {
                    if (f19634c == null) {
                        f19634c = new DataHolder();
                    }
                } finally {
                }
            }
        }
        return f19634c;
    }

    public String A() {
        String str;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.PAGE.toString());
            this.f19637b.add("system");
            this.f19637b.add("screen_path");
            str = (String) a(this.f19637b);
        }
        return str;
    }

    public String B() {
        String str;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.PAGE.toString());
            this.f19637b.add("system");
            this.f19637b.add("screen_title");
            str = (String) a(this.f19637b);
        }
        return str;
    }

    public List<Object> C() {
        List<Object> list;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add("config");
            this.f19637b.add("events");
            this.f19637b.add("we_wk_session_delay");
            list = (List) a(this.f19637b);
        }
        return list;
    }

    public Long D() {
        Long g;
        synchronized (f19635d) {
            g = g("page_view_count_session");
        }
        return g;
    }

    public Map<String, Object> E() {
        Map<String, Object> map;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.STATIC_LIST.toString());
            map = (Map) a(this.f19637b);
            map.remove("ts");
        }
        return map;
    }

    public Map<String, Object> F() {
        Map<String, Object> map;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.PAGE.toString());
            this.f19637b.add("system");
            map = (Map) a(this.f19637b);
        }
        return map;
    }

    public Long G() {
        Long l;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add("config");
            this.f19637b.add("tzo");
            l = (Long) a(this.f19637b);
        }
        return l;
    }

    public Map<String, List<Object>> H() {
        Map<String, List<Object>> map;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add("config");
            this.f19637b.add("tokens");
            map = (Map) a(this.f19637b);
        }
        return map;
    }

    public Long I() {
        Long l;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.ANDROID.toString());
            this.f19637b.add("total_page_view_count");
            l = (Long) a(this.f19637b);
        }
        return l;
    }

    public Map<String, Object> J() {
        Map<String, Object> map;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add("config");
            this.f19637b.add("upfc");
            map = (Map) a(this.f19637b);
        }
        return map;
    }

    public Date K() {
        Date date;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.ANDROID.toString());
            this.f19637b.add("last_logged_in");
            date = (Date) a(this.f19637b);
        }
        return date;
    }

    public boolean L() {
        boolean z;
        synchronized (f19635d) {
            try {
                z = this.container.get("app_foreground") != null && ((Boolean) this.container.get("app_foreground")).booleanValue();
            } finally {
            }
        }
        return z;
    }

    public boolean M() {
        boolean z;
        synchronized (f19635d) {
            try {
                z = this.container.get("boot_up") != null && ((Boolean) this.container.get("boot_up")).booleanValue();
            } finally {
            }
        }
        return z;
    }

    public boolean N() {
        boolean z;
        synchronized (f19635d) {
            try {
                z = this.container.get("refreshSessionPageRule") != null && ((Boolean) this.container.get("refreshSessionPageRule")).booleanValue();
            } finally {
            }
        }
        return z;
    }

    public boolean O() {
        boolean z;
        synchronized (f19635d) {
            try {
                z = this.container.get("interface_id_checked") != null && ((Boolean) this.container.get("interface_id_checked")).booleanValue();
            } finally {
            }
        }
        return z;
    }

    public boolean P() {
        boolean z;
        synchronized (f19635d) {
            try {
                z = this.container.get("we_instance_id_checked") != null && ((Boolean) this.container.get("we_instance_id_checked")).booleanValue();
            } finally {
            }
        }
        return z;
    }

    public boolean Q() {
        boolean z;
        synchronized (f19635d) {
            try {
                z = this.container.get("useLegacyRuleCompiler") != null && ((Boolean) this.container.get("useLegacyRuleCompiler")).booleanValue();
            } finally {
            }
        }
        return z;
    }

    public Long a(Map<String, Object> map, WebEngageConstant.a aVar) {
        this.f19637b.clear();
        this.f19637b.add(h0.SCOPES.toString());
        this.f19637b.add(e(map, aVar) + "_click");
        Long l = (Long) a(this.f19637b);
        return Long.valueOf(l == null ? 0L : l.longValue());
    }

    public Long b(Map<String, Object> map, WebEngageConstant.a aVar) {
        Long g;
        synchronized (f19635d) {
            g = g(e(map, aVar) + "_close_session");
        }
        return g;
    }

    public Long c() {
        Long l;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.ANDROID.toString());
            this.f19637b.add("b_session_count");
            l = (Long) a(this.f19637b);
        }
        return l;
    }

    public Long d(String str) {
        Long g;
        synchronized (f19635d) {
            g = g(str + "_view_session");
        }
        return g;
    }

    public String e() {
        String str;
        synchronized (f19635d) {
            try {
                str = this.container.get("c_sdk_versions") != null ? (String) this.container.get("c_sdk_versions") : "";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public Long f(String str) {
        Long valueOf;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.SCOPES.toString());
            this.f19637b.add(str);
            Long l = (Long) a(this.f19637b);
            valueOf = Long.valueOf(l == null ? 0L : l.longValue());
        }
        return valueOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0032 A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:4:0x0003, B:6:0x0011, B:8:0x0023, B:11:0x0036, B:12:0x003a, B:16:0x0032), top: B:3:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Long g(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.Object r0 = com.webengage.sdk.android.actions.database.DataHolder.f19635d
            monitor-enter(r0)
            java.util.Map<java.lang.String, java.lang.Object> r1 = r4.container     // Catch: java.lang.Throwable -> L2a
            com.webengage.sdk.android.h0 r2 = com.webengage.sdk.android.h0.ANDROID     // Catch: java.lang.Throwable -> L2a
            java.lang.String r3 = r2.toString()     // Catch: java.lang.Throwable -> L2a
            boolean r1 = r1.containsKey(r3)     // Catch: java.lang.Throwable -> L2a
            if (r1 == 0) goto L2c
            java.util.Map<java.lang.String, java.lang.Object> r1 = r4.container     // Catch: java.lang.Throwable -> L2a
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L2a
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: java.lang.Throwable -> L2a
            boolean r2 = r1.containsKey(r5)     // Catch: java.lang.Throwable -> L2a
            if (r2 == 0) goto L2c
            java.lang.Object r5 = r1.get(r5)     // Catch: java.lang.Throwable -> L2a
            java.lang.Long r5 = (java.lang.Long) r5     // Catch: java.lang.Throwable -> L2a
            goto L2d
        L2a:
            r5 = move-exception
            goto L3c
        L2c:
            r5 = 0
        L2d:
            if (r5 != 0) goto L32
            r1 = 0
            goto L36
        L32:
            long r1 = r5.longValue()     // Catch: java.lang.Throwable -> L2a
        L36:
            java.lang.Long r5 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
            return r5
        L3c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.database.DataHolder.g(java.lang.String):java.lang.Long");
    }

    public Object h(String str) {
        Object a6;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.STATIC_LIST.toString());
            this.f19637b.add(str);
            a6 = a(this.f19637b);
        }
        return a6;
    }

    public long i() {
        long longValue;
        synchronized (f19635d) {
            try {
                longValue = this.container.containsKey("f_activity_start_ep") ? ((Long) this.container.get("f_activity_start_ep")).longValue() : -1L;
            } catch (Throwable th) {
                throw th;
            }
        }
        return longValue;
    }

    public Long j() {
        Long l;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.ANDROID.toString());
            this.f19637b.add("session_count");
            l = (Long) a(this.f19637b);
        }
        return l;
    }

    public Map<String, Object> k() {
        Map<String, Object> map;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add("config");
            this.f19637b.add("geoFences");
            map = (Map) a(this.f19637b);
        }
        return map;
    }

    public int l() {
        int parseInt;
        synchronized (f19635d) {
            parseInt = this.container.get("p_campaign_limit") == null ? 5 : Integer.parseInt(String.valueOf((Long) this.container.get("p_campaign_limit")));
        }
        return parseInt;
    }

    public Map<String, Object> m() {
        Map<String, Object> map;
        synchronized (f19635d) {
            map = this.container.get("in_app_campaigns") == null ? null : (Map) this.container.get("in_app_campaigns");
        }
        return map;
    }

    public Map<String, Object> n() {
        Map<String, Object> map;
        synchronized (f19635d) {
            map = this.container.get("inline_campaigns") == null ? null : (Map) this.container.get("inline_campaigns");
        }
        return map;
    }

    public List<HashMap<String, Object>> o() {
        List<HashMap<String, Object>> list;
        synchronized (f19635d) {
            list = this.container.get("inline_properties") == null ? null : (List) this.container.get("inline_properties");
        }
        return list;
    }

    public Map<String, Object> p() {
        Map<String, Object> map;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add("config");
            this.f19637b.add("upfc");
            this.f19637b.add("jids");
            map = (Map) a(this.f19637b);
        }
        return map;
    }

    public String q() {
        String str;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.ANDROID.toString());
            this.f19637b.add("session_type");
            str = (String) a(this.f19637b);
        }
        return str;
    }

    public Double r() {
        Double d6;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.ANDROID.toString());
            this.f19637b.add("latitude");
            d6 = (Double) a(this.f19637b);
        }
        return d6;
    }

    public String s() {
        String str;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.ANDROID.toString());
            this.f19637b.add(PlaceTypes.LOCALITY);
            str = (String) a(this.f19637b);
        }
        return str;
    }

    public Double t() {
        Double d6;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.ANDROID.toString());
            this.f19637b.add("longitude");
            d6 = (Double) a(this.f19637b);
        }
        return d6;
    }

    public List<String> u() {
        List<String> arrayList;
        synchronized (f19635d) {
            try {
                arrayList = this.container.get("old_inline_qualified_campaigns") != null ? (List) this.container.get("old_inline_qualified_campaigns") : new ArrayList<>();
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public List<Object> v() {
        List<Object> list;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add("config");
            this.f19637b.add("events");
            this.f19637b.add("we_wk_page_delay");
            list = (List) a(this.f19637b);
        }
        return list;
    }

    public String w() {
        String str;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.ANDROID.toString());
            this.f19637b.add(PlaceTypes.POSTAL_CODE);
            str = (String) a(this.f19637b);
        }
        return str;
    }

    public String x() {
        String str;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.ANDROID.toString());
            this.f19637b.add(GraphQLSchema.REGION);
            str = (String) a(this.f19637b);
        }
        return str;
    }

    public Map<String, Object> y() {
        Map<String, Object> map;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add("config");
            this.f19637b.add("upfc");
            this.f19637b.add("sids");
            map = (Map) a(this.f19637b);
        }
        return map;
    }

    public String z() {
        String str;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.PAGE.toString());
            this.f19637b.add("system");
            this.f19637b.add("screen_name");
            str = (String) a(this.f19637b);
        }
        return str;
    }

    public Object a(String str) {
        Object obj;
        synchronized (f19635d) {
            obj = this.container.get(str);
        }
        try {
            return DataType.cloneInternal(obj);
        } catch (Exception unused) {
            return null;
        }
    }

    public Object b(String str) {
        Object a6;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.ANDROID.toString());
            this.f19637b.add(str);
            a6 = a(this.f19637b);
        }
        return a6;
    }

    public Long c(String str) {
        Long valueOf;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.SCOPES.toString());
            this.f19637b.add(str + "_view");
            Long l = (Long) a(this.f19637b);
            valueOf = Long.valueOf(l == null ? 0L : l.longValue());
        }
        return valueOf;
    }

    public Long d(Map<String, Object> map, WebEngageConstant.a aVar) {
        Long valueOf;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.SCOPES.toString());
            this.f19637b.add(e(map, aVar) + "_view");
            Long l = (Long) a(this.f19637b);
            valueOf = Long.valueOf(l == null ? 0L : l.longValue());
        }
        return valueOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:4:0x0003, B:11:0x003e, B:13:0x004e, B:15:0x0068, B:16:0x0075, B:17:0x0079, B:21:0x0028, B:22:0x002d, B:23:0x003c, B:24:0x0032, B:25:0x0037), top: B:3:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String e(java.util.Map<java.lang.String, java.lang.Object> r7, com.webengage.sdk.android.utils.WebEngageConstant.a r8) {
        /*
            r6 = this;
            java.lang.Object r0 = com.webengage.sdk.android.actions.database.DataHolder.f19635d
            monitor-enter(r0)
            java.lang.String r1 = "journeyId"
            java.lang.Object r1 = r7.get(r1)     // Catch: java.lang.Throwable -> L30
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L30
            java.util.List<com.webengage.sdk.android.utils.WebEngageConstant$b> r2 = com.webengage.sdk.android.utils.WebEngageConstant.f20170b     // Catch: java.lang.Throwable -> L30
            r3 = 0
            java.lang.Object r4 = r2.get(r3)     // Catch: java.lang.Throwable -> L30
            com.webengage.sdk.android.utils.WebEngageConstant$b r4 = (com.webengage.sdk.android.utils.WebEngageConstant.b) r4     // Catch: java.lang.Throwable -> L30
            java.lang.String r4 = r4.f20180b     // Catch: java.lang.Throwable -> L30
            int[] r5 = com.webengage.sdk.android.actions.database.DataHolder.a.f19638a     // Catch: java.lang.Throwable -> L30
            int r8 = r8.ordinal()     // Catch: java.lang.Throwable -> L30
            r8 = r5[r8]     // Catch: java.lang.Throwable -> L30
            r5 = 1
            if (r8 == r5) goto L37
            r5 = 3
            if (r8 == r5) goto L32
            r3 = 4
            if (r8 == r3) goto L28
            goto L3e
        L28:
            r8 = 2
            java.lang.Object r8 = r2.get(r8)     // Catch: java.lang.Throwable -> L30
        L2d:
            com.webengage.sdk.android.utils.WebEngageConstant$b r8 = (com.webengage.sdk.android.utils.WebEngageConstant.b) r8     // Catch: java.lang.Throwable -> L30
            goto L3c
        L30:
            r7 = move-exception
            goto L7b
        L32:
            java.lang.Object r8 = r2.get(r3)     // Catch: java.lang.Throwable -> L30
            goto L2d
        L37:
            java.lang.Object r8 = r2.get(r5)     // Catch: java.lang.Throwable -> L30
            goto L2d
        L3c:
            java.lang.String r4 = r8.f20180b     // Catch: java.lang.Throwable -> L30
        L3e:
            java.lang.Object r7 = r7.get(r4)     // Catch: java.lang.Throwable -> L30
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L30
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L30
            r8.<init>()     // Catch: java.lang.Throwable -> L30
            r8.append(r7)     // Catch: java.lang.Throwable -> L30
            if (r1 == 0) goto L75
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L30
            r7.<init>()     // Catch: java.lang.Throwable -> L30
            java.lang.String r2 = "journey"
            r7.add(r2)     // Catch: java.lang.Throwable -> L30
            r7.add(r1)     // Catch: java.lang.Throwable -> L30
            java.lang.String r1 = "id"
            r7.add(r1)     // Catch: java.lang.Throwable -> L30
            java.lang.Object r7 = r6.a(r7)     // Catch: java.lang.Throwable -> L30
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L30
            if (r7 == 0) goto L75
            java.lang.String r1 = "["
            r8.append(r1)     // Catch: java.lang.Throwable -> L30
            r8.append(r7)     // Catch: java.lang.Throwable -> L30
            java.lang.String r7 = "]"
            r8.append(r7)     // Catch: java.lang.Throwable -> L30
        L75:
            java.lang.String r7 = r8.toString()     // Catch: java.lang.Throwable -> L30
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            return r7
        L7b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.database.DataHolder.e(java.util.Map, com.webengage.sdk.android.utils.WebEngageConstant$a):java.lang.String");
    }

    public String f() {
        String str;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.ANDROID.toString());
            this.f19637b.add(GraphQLSchema.CITY);
            str = (String) a(this.f19637b);
        }
        return str;
    }

    public String g() {
        String str;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.ANDROID.toString());
            this.f19637b.add(PlaceTypes.COUNTRY);
            str = (String) a(this.f19637b);
        }
        return str;
    }

    public Map<String, Object> h() {
        Map<String, Object> map;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.PAGE.toString());
            this.f19637b.add(PushMessagingService.CUSTOM);
            map = (Map) a(this.f19637b);
        }
        return map;
    }

    public Object i(String str) {
        Object a6;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.USER.toString());
            this.f19637b.add(str);
            a6 = a(this.f19637b);
        }
        return a6;
    }

    public void j(String str) {
        synchronized (f19635d) {
            this.container.put("c_sdk_versions", str);
        }
    }

    public Object a(List<? extends Object> list) {
        Object obj;
        if (list == null) {
            return null;
        }
        synchronized (f19635d) {
            try {
                obj = this.container.containsKey(list.get(0).toString()) ? this.container.get(list.get(0).toString()) : null;
                for (int i = 1; i < list.size(); i++) {
                    if (obj != null) {
                        if (obj instanceof Map) {
                            for (Map.Entry entry : ((Map) obj).entrySet()) {
                                if (((String) entry.getKey()).equalsIgnoreCase(list.get(i).toString())) {
                                    obj = entry.getValue();
                                    break;
                                }
                            }
                            obj = null;
                        } else {
                            if (obj instanceof List) {
                                List list2 = (List) obj;
                                if (list.get(i) != null && list2.size() > Integer.parseInt(list.get(i).toString())) {
                                    obj = list2.get(Integer.parseInt(list.get(i).toString()));
                                }
                            }
                            obj = null;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            return DataType.cloneInternal(obj);
        } catch (Exception unused) {
            return null;
        }
    }

    public void b() {
        synchronized (f19635d) {
            try {
                Map<String, Object> map = this.container;
                h0 h0Var = h0.ANDROID;
                if (map.containsKey(h0Var.toString())) {
                    HashMap hashMap = (HashMap) this.container.get(h0Var.toString());
                    for (String str : hashMap.keySet()) {
                        if (str.endsWith("session")) {
                            hashMap.put(str, 0);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Long c(Map<String, Object> map, WebEngageConstant.a aVar) {
        Long g;
        synchronized (f19635d) {
            g = g(e(map, aVar) + "_hide_session");
        }
        return g;
    }

    public String d() {
        String str;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add("config");
            this.f19637b.add("gbp");
            str = (String) a(this.f19637b);
        }
        return str;
    }

    public Map<String, Object> e(String str) {
        Map<String, Object> map;
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.EVENT_CRITERIA.toString());
            this.f19637b.add(str);
            map = (Map) a(this.f19637b);
        }
        return map;
    }

    public void f(String str, Map<String, Object> map) {
        synchronized (f19635d) {
            if (map != null) {
                try {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        a(str, entry.getKey(), entry.getValue(), h0.ATTR);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void g(String str, Map<String, Object> map) {
        synchronized (f19635d) {
            if (map != null) {
                try {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        a(str, entry.getKey(), entry.getValue(), h0.ANDROID);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void h(String str, Map<String, Object> map) {
        synchronized (f19635d) {
            if (map != null) {
                try {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        String key = entry.getKey();
                        if (g4.a(key) != null) {
                            a(str, key, entry.getValue(), h0.USER);
                        }
                        if (c4.a(key)) {
                            a(str, key, entry.getValue(), h0.ANDROID);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void a() {
        HashMap hashMap;
        synchronized (f19635d) {
            try {
                Map map = (Map) a(h0.EVENT.toString());
                if (map != null) {
                    hashMap = new HashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        if (((String) entry.getKey()).equals("we_wk_session_delay")) {
                            hashMap.put("we_wk_session_delay", entry.getValue());
                        }
                    }
                } else {
                    hashMap = null;
                }
                this.f19637b.clear();
                this.f19637b.add(h0.EVENT.toString());
                a(this.f19637b, hashMap);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(String str, Object obj) {
        synchronized (f19635d) {
            this.container.put(str, obj);
        }
    }

    public void c(String str, Map<String, Object> map) {
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.EVENT.toString());
            this.f19637b.add(str);
            a(this.f19637b, map);
        }
    }

    public void d(String str, Map<String, Object> map) {
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.LATEST_EVENT.toString());
            this.f19637b.add(str);
            a(this.f19637b, map);
        }
    }

    public void e(String str, Map<String, Object> map) {
        synchronized (f19635d) {
            if (map != null) {
                try {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        a(str, entry.getKey(), entry.getValue());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void f(boolean z) {
        synchronized (f19635d) {
            this.container.put("we_instance_id_checked", Boolean.valueOf(z));
        }
    }

    public void a(long j6) {
        synchronized (f19635d) {
            this.container.put("f_activity_start_ep", Long.valueOf(j6));
        }
    }

    public void b(String str, Map<String, Object> map) {
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                if (g4.a(key) != null) {
                    a(str, key, (Number) entry.getValue(), h0.USER);
                }
                if (c4.a(key)) {
                    a(str, key, (Number) entry.getValue(), h0.ANDROID);
                }
            }
        }
    }

    public void c(Map<String, Object> map) {
        synchronized (f19635d) {
            this.container.putAll(map);
        }
    }

    public void d(boolean z) {
        synchronized (f19635d) {
            this.container.put("interface_id_checked", Boolean.valueOf(z));
        }
    }

    public void e(boolean z) {
        synchronized (f19635d) {
            this.container.put("useLegacyRuleCompiler", Boolean.valueOf(z));
        }
    }

    public void a(b2 b2Var) {
        if (this.f19636a == null) {
            this.f19636a = new ArrayList();
        }
        this.f19636a.add(b2Var);
    }

    public void b(List<String> list) {
        synchronized (f19635d) {
            this.container.put("old_inline_qualified_campaigns", list);
        }
    }

    public void c(boolean z) {
        AtomicBoolean atomicBoolean = (AtomicBoolean) a("entity_is_running");
        if (atomicBoolean == null) {
            atomicBoolean = new AtomicBoolean(false);
        }
        atomicBoolean.set(z);
        b("entity_is_running", atomicBoolean);
    }

    private void b(List<Object> list, Object obj, String str, c2 c2Var) {
        int parseInt;
        synchronized (f19635d) {
            try {
                Object obj2 = this.container;
                boolean z = false;
                for (int i = 0; i < list.size(); i++) {
                    Object obj3 = obj2 instanceof Map ? ((Map) obj2).get(list.get(i).toString()) : (!(obj2 instanceof List) || (parseInt = Integer.parseInt(list.get(i).toString())) >= ((List) obj2).size()) ? null : ((List) obj2).get(parseInt);
                    if (i != list.size() - 1) {
                        if (obj3 == null) {
                            int i3 = i + 1;
                            Cloneable hashMap = (i3 >= list.size() || !(list.get(i3) instanceof Number)) ? new HashMap() : new ArrayList();
                            if (obj2 instanceof Map) {
                                ((Map) obj2).put(list.get(i).toString(), hashMap);
                            } else if (obj2 instanceof List) {
                                List list2 = (List) obj2;
                                int parseInt2 = Integer.parseInt(list.get(i).toString());
                                if (list2.size() <= parseInt2) {
                                    for (int size = list2.size() + 1; size <= parseInt2 + 1; size++) {
                                        list2.add(null);
                                    }
                                }
                                list2.set(parseInt2, hashMap);
                            }
                        }
                        if (obj2 instanceof Map) {
                            obj2 = ((Map) obj2).get(list.get(i).toString());
                        } else if (obj2 instanceof List) {
                            obj2 = ((List) obj2).get(Integer.parseInt(list.get(i).toString()));
                        }
                    } else if (!c2.OPT_UPDATE.equals(c2Var) || obj3 == null) {
                        if (obj2 instanceof Map) {
                            ((Map) obj2).put(list.get(i).toString(), obj);
                        } else if (obj2 instanceof List) {
                            List list3 = (List) obj2;
                            int parseInt3 = Integer.parseInt(list.get(i).toString());
                            if (list3.size() <= parseInt3) {
                                for (int size2 = list3.size() + 1; size2 <= parseInt3 + 1; size2++) {
                                    list3.add(null);
                                }
                            }
                            list3.set(parseInt3, obj);
                        }
                        z = true;
                    }
                }
                if (z) {
                    a(list, obj, str, c2Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(String str, Number number, c2 c2Var) {
        long longValue;
        Long valueOf;
        synchronized (f19635d) {
            try {
                HashMap hashMap = (HashMap) this.container.get(h0.ANDROID.toString());
                if (c2Var != c2.INCREMENT) {
                    longValue = number.longValue();
                } else if (hashMap.containsKey(str)) {
                    valueOf = Long.valueOf(((Long) hashMap.get(str)).longValue() + number.longValue());
                    hashMap.put(str, valueOf);
                } else {
                    longValue = number.longValue();
                }
                valueOf = Long.valueOf(longValue);
                hashMap.put(str, valueOf);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(String str, Object obj) {
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(str);
            a(this.f19637b, obj);
        }
    }

    public void b(Map<String, Object> map) {
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.PAGE.toString());
            this.f19637b.add("system");
            a(this.f19637b, map);
        }
    }

    public void a(String str, String str2, Number number, h0 h0Var) {
        Number number2;
        synchronized (f19635d) {
            try {
                this.f19637b.clear();
                this.f19637b.add(h0Var.toString());
                this.f19637b.add(str2);
                Number number3 = (Number) a(this.f19637b);
                if (number3 == null) {
                    number3 = 0;
                }
                Number valueOf = Double.valueOf(number3.doubleValue() + number.doubleValue());
                try {
                    number2 = (Number) DataType.convert(valueOf, DataType.detect(number), false);
                } catch (Exception unused) {
                }
                try {
                    b(this.f19637b, number2, str, c2.INCREMENT);
                } catch (Exception unused2) {
                    valueOf = number2;
                    b(this.f19637b, valueOf, str, c2.INCREMENT);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(boolean z) {
        synchronized (f19635d) {
            this.container.put("boot_up", Boolean.valueOf(z));
        }
    }

    public void a(String str, String str2, Object obj) {
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.STATIC_LIST.toString());
            this.f19637b.add(str2);
            b(this.f19637b, obj, str, c2.FORCE_UPDATE);
        }
    }

    public void a(String str, String str2, Object obj, h0 h0Var) {
        synchronized (f19635d) {
            a(str, str2, obj, h0Var, c2.FORCE_UPDATE);
        }
    }

    public void a(String str, String str2, Object obj, h0 h0Var, c2 c2Var) {
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0Var.toString());
            this.f19637b.add(str2);
            b(this.f19637b, obj, str, c2Var);
        }
    }

    public void a(String str, String str2, Map<String, Object> map) {
        synchronized (f19635d) {
            a(str, str2, map, h0.EVENT_CRITERIA);
        }
    }

    public void a(String str, Map<String, Object> map) {
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                a(str, entry.getKey(), (Number) entry.getValue(), h0.ATTR);
            }
        }
    }

    public void a(List<Object> list, Object obj) {
        b(list, obj, null, c2.FORCE_UPDATE);
    }

    private void a(List<Object> list, Object obj, String str, c2 c2Var) {
        List<b2> list2 = this.f19636a;
        if (list2 != null) {
            Iterator<b2> it = list2.iterator();
            while (it.hasNext()) {
                it.next().a(list, obj, str, c2Var);
            }
        }
    }

    public void a(Map<String, Object> map) {
        synchronized (f19635d) {
            this.f19637b.clear();
            this.f19637b.add(h0.PAGE.toString());
            this.f19637b.add(PushMessagingService.CUSTOM);
            a(this.f19637b, map);
        }
    }

    public void a(boolean z) {
        synchronized (f19635d) {
            this.container.put("app_foreground", Boolean.valueOf(z));
        }
    }

    public boolean a(boolean z, boolean z6) {
        AtomicBoolean atomicBoolean = (AtomicBoolean) a("entity_is_running");
        if (atomicBoolean == null) {
            atomicBoolean = new AtomicBoolean(false);
        }
        boolean compareAndSet = atomicBoolean.compareAndSet(z, z6);
        b("entity_is_running", atomicBoolean);
        return compareAndSet;
    }
}
