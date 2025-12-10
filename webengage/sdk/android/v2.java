package com.webengage.sdk.android;

import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.actions.rules.RuleExecutor;
import com.webengage.sdk.android.utils.DataType;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.WebEngageUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
class v2 extends RuleExecutor {

    /* renamed from: e, reason: collision with root package name */
    private static final Object f20334e = new Object();

    /* renamed from: c, reason: collision with root package name */
    private Map<String, t2> f20337c;

    /* renamed from: a, reason: collision with root package name */
    private List<String> f20335a = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private Map<String, List<com.webengage.sdk.android.actions.rules.b>> f20338d = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private List<String> f20336b = new ArrayList();

    public class a extends y0 {
        public a(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.y0
        public Object a(List<Object> list) {
            if (list.size() == 0 || list.size() == 0) {
                return null;
            }
            return WebEngageUtils.a(list.get(0).toString());
        }
    }

    public class b extends y0 {
        public b(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.y0
        public Object a(List<Object> list) {
            if (list == null) {
                return Boolean.FALSE;
            }
            return Boolean.valueOf(list.get(0) != null);
        }
    }

    public class c extends y0 {
        public c(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.y0
        public Object a(List<Object> list) {
            if (list.size() <= 1) {
                return null;
            }
            return list.get(0) == null ? list.get(1) : list.get(0);
        }
    }

    public class d extends y0 {
        public d(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.y0
        public Object a(List<Object> list) {
            if (list == null || list.size() == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(h0.EVENT_CRITERIA.toString());
            arrayList.add(list.get(0));
            arrayList.add("val");
            return u2.b().getFunction("$we_getData").a(arrayList);
        }
    }

    public class e extends y0 {
        public e(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.y0
        public Object a(List<Object> list) {
            if (list == null || list.size() == 0) {
                return null;
            }
            Number number = (Number) list.get(0);
            Map map = (Map) list.get(1);
            if (map == null) {
                HashMap hashMap = new HashMap();
                hashMap.put("val", number);
                return hashMap;
            }
            Number number2 = (Number) map.get("val");
            if (number2 == null) {
                map.put("val", number);
                return map;
            }
            map.put("val", Double.valueOf(number.doubleValue() + number2.doubleValue()));
            return map;
        }
    }

    public class f extends y0 {
        public f(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.y0
        public Object a(List<Object> list) {
            if (list == null || list.size() == 0) {
                return null;
            }
            Number number = (Number) list.get(0);
            Map map = (Map) list.get(1);
            if (map == null) {
                HashMap hashMap = new HashMap();
                hashMap.put("val", number);
                hashMap.put("count", 1L);
                return hashMap;
            }
            Number number2 = (Number) map.get("val");
            Number number3 = (Number) map.get("count");
            if (number2 == null || number3 == null) {
                map.put("val", number);
                map.put("count", 1L);
                return map;
            }
            map.put("val", Double.valueOf((number.doubleValue() + (number2.doubleValue() * number3.longValue())) / (number3.longValue() + 1)));
            map.put("count", Long.valueOf(number3.longValue() + 1));
            return map;
        }
    }

    public class g extends y0 {
        public g(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.y0
        public Object a(List<Object> list) {
            if (list == null || list.size() == 0) {
                return null;
            }
            Map map = (Map) list.get(1);
            if (map == null) {
                HashMap hashMap = new HashMap();
                hashMap.put("val", 1L);
                return hashMap;
            }
            Number number = (Number) map.get("val");
            if (number == null) {
                map.put("val", 1L);
                return map;
            }
            map.put("val", Long.valueOf(number.longValue() + 1));
            return map;
        }
    }

    public class h extends y0 {
        public h(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.y0
        public Object a(List<Object> list) {
            if (list == null || list.size() == 0) {
                return null;
            }
            Object obj = list.get(0);
            Map map = (Map) list.get(1);
            if (map == null) {
                HashMap hashMap = new HashMap();
                hashMap.put("val", obj);
                return hashMap;
            }
            if (obj instanceof Date) {
                Object obj2 = map.get("val");
                if (!(obj2 instanceof Date)) {
                    try {
                        obj2 = DataType.convert(obj2, DataType.DATE, true);
                    } catch (Exception unused) {
                        map.put("val", obj);
                        return map;
                    }
                }
                if (((Date) obj).getTime() < ((Date) obj2).getTime()) {
                    map.put("val", obj);
                    return map;
                }
            } else {
                if (!(obj instanceof Number)) {
                    return null;
                }
                Number number = (Number) map.get("val");
                if (number == null) {
                    map.put("val", obj);
                    return map;
                }
                if (((Number) obj).doubleValue() < number.doubleValue()) {
                    map.put("val", obj);
                }
            }
            return map;
        }
    }

    public class i extends y0 {
        public i(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.y0
        public Object a(List<Object> list) {
            if (list == null || list.size() == 0) {
                return null;
            }
            Object obj = list.get(0);
            Map map = (Map) list.get(1);
            if (map == null) {
                HashMap hashMap = new HashMap();
                hashMap.put("val", obj);
                return hashMap;
            }
            if (obj instanceof Date) {
                Object obj2 = map.get("val");
                if (!(obj2 instanceof Date)) {
                    try {
                        obj2 = DataType.convert(obj2, DataType.DATE, true);
                    } catch (Exception unused) {
                        map.put("val", obj);
                        return map;
                    }
                }
                if (((Date) obj).getTime() > ((Date) obj2).getTime()) {
                    map.put("val", obj);
                    return map;
                }
            } else {
                if (!(obj instanceof Number)) {
                    return null;
                }
                Number number = (Number) map.get("val");
                if (number == null) {
                    map.put("val", obj);
                    return map;
                }
                if (((Number) obj).doubleValue() > number.doubleValue()) {
                    map.put("val", obj);
                }
            }
            return map;
        }
    }

    public class j extends y0 {
        public j(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.y0
        public Object a(List<Object> list) {
            if (list != null && list.size() != 0) {
                try {
                    return Long.valueOf(((Date) DataType.convert(list.get(0), DataType.DATE, false)).getTime());
                } catch (Exception unused) {
                }
            }
            return null;
        }
    }

    public class k extends d2 {
        public k(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            boolean z = obj2 instanceof List;
            if (z && (obj instanceof List)) {
                ((List) obj).addAll((List) obj2);
                return obj;
            }
            if (z) {
                ((List) obj2).add(0, obj);
                return obj2;
            }
            if (obj instanceof List) {
                ((List) obj).add(obj2);
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(obj);
            arrayList.add(obj2);
            return arrayList;
        }
    }

    public class l extends y0 {
        public l(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.y0
        public Object a(List<Object> list) {
            if (list.size() == 0 || list.size() < 2) {
                return null;
            }
            return Long.valueOf(TimeUnit.MILLISECONDS.convert(((Integer) list.get(0)).intValue(), TimeUnit.valueOf(((String) list.get(1)).toUpperCase())));
        }
    }

    public class m extends y0 {
        public m(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.y0
        public Object a(List<Object> list) {
            return Long.valueOf(new Date().getTime());
        }
    }

    public class n extends y0 {
        public n(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.y0
        public Object a(List<Object> list) {
            return list.size() < 2 ? Boolean.FALSE : u2.b().getOperator("==").a(list.get(0), list.get(1));
        }
    }

    public class o extends y0 {
        public o(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.y0
        public Object a(List<Object> list) {
            Date a6;
            if (list == null || list.size() < 2 || list.get(0) == null || list.get(1) == null || (a6 = new r2(((Long) list.get(0)).longValue(), (String) list.get(1)).a()) == null) {
                return null;
            }
            return Long.valueOf(a6.getTime());
        }
    }

    public class p extends y0 {
        public p(String str) {
            super(str);
        }

        /* JADX WARN: Removed duplicated region for block: B:125:0x0297  */
        /* JADX WARN: Removed duplicated region for block: B:135:0x02bb  */
        /* JADX WARN: Removed duplicated region for block: B:138:0x02c4 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:139:0x02c5 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0193  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x019d  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x01b1  */
        @Override // com.webengage.sdk.android.y0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object a(java.util.List<java.lang.Object> r11) {
            /*
                Method dump skipped, instructions count: 711
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.v2.p.a(java.util.List):java.lang.Object");
        }
    }

    public static /* synthetic */ class q {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20355a;

        static {
            int[] iArr = new int[WebEngageConstant.d.values().length];
            f20355a = iArr;
            try {
                iArr[WebEngageConstant.d.SESSION_RULE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20355a[WebEngageConstant.d.PAGE_RULE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20355a[WebEngageConstant.d.EVENT_RULE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20355a[WebEngageConstant.d.CUSTOM_RULE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class r extends d2 {
        public r(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            if (obj != null && (obj2 instanceof List)) {
                List list = (List) obj2;
                if (list.size() < 2) {
                    return Boolean.FALSE;
                }
                double doubleValue = ((Number) obj).doubleValue();
                boolean z = false;
                if (list.get(0) == null || list.get(1) == null) {
                    return Boolean.FALSE;
                }
                double doubleValue2 = ((Number) list.get(0)).doubleValue();
                double doubleValue3 = ((Number) list.get(1)).doubleValue();
                if (doubleValue >= doubleValue2 && doubleValue <= doubleValue3) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            return Boolean.FALSE;
        }
    }

    public class s extends d2 {
        public s(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            if (obj == null && obj2 == null) {
                return Boolean.FALSE;
            }
            if (!(obj2 instanceof List)) {
                return u2.b().getOperator("==").a(obj, obj2);
            }
            Iterator it = ((List) obj2).iterator();
            while (it.hasNext()) {
                if (((Boolean) u2.b().getOperator("$we_in").a(obj, it.next())).booleanValue()) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        }
    }

    public class t extends d2 {
        public t(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            return Boolean.valueOf(!((Boolean) u2.b().getOperator("$we_in").a(obj, obj2)).booleanValue());
        }
    }

    public class u extends d2 {
        public u(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return Boolean.FALSE;
            }
            if (!(obj instanceof List)) {
                return obj2 instanceof List ? Boolean.FALSE : u2.b().getOperator("==").a(obj, obj2);
            }
            if (!(obj2 instanceof List)) {
                return u2.b().getOperator("$we_in").a(obj2, obj);
            }
            Iterator it = ((List) obj2).iterator();
            boolean z = false;
            boolean z6 = false;
            while (true) {
                if (!it.hasNext()) {
                    z = z6;
                    break;
                }
                if (!((Boolean) u2.b().getOperator("$we_contains_all").a(obj, it.next())).booleanValue()) {
                    break;
                }
                z6 = true;
            }
            return Boolean.valueOf(z);
        }
    }

    public class v extends d2 {
        public v(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return Boolean.FALSE;
            }
            boolean z = true;
            if (obj instanceof List) {
                if (!(obj2 instanceof List)) {
                    return u2.b().getOperator("$we_in").a(obj2, obj);
                }
                Iterator it = ((List) obj2).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if (((Boolean) u2.b().getOperator("$we_contains_any").a(obj, it.next())).booleanValue()) {
                        break;
                    }
                }
                return Boolean.valueOf(z);
            }
            if (!(obj2 instanceof List)) {
                return u2.b().getOperator("==").a(obj, obj2);
            }
            Iterator it2 = ((List) obj2).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                if (((Boolean) u2.b().getOperator("$we_contains_any").a(obj, it2.next())).booleanValue()) {
                    break;
                }
            }
            return Boolean.valueOf(z);
        }
    }

    public class w extends d2 {
        public w(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.d2
        public Object a(Object obj, Object obj2) {
            return Boolean.valueOf(!((Boolean) u2.b().getOperator("$we_contains_any").a(obj, obj2)).booleanValue());
        }
    }

    public class x extends y0 {
        public x(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.y0
        public Object a(List<Object> list) {
            if (list.size() <= 1) {
                return Boolean.FALSE;
            }
            if (list.get(0) != null) {
                String obj = list.get(0).toString();
                if (list.get(1) instanceof List) {
                    for (Object obj2 : (List) list.get(1)) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(obj);
                        arrayList.add(obj2);
                        if (((Boolean) u2.b().getFunction("$we_matches").a(arrayList)).booleanValue()) {
                            return Boolean.TRUE;
                        }
                    }
                } else if (list.get(1) != null) {
                    return Boolean.valueOf(Pattern.compile(list.get(1).toString()).matcher(obj).find());
                }
            }
            return Boolean.FALSE;
        }
    }

    public class y extends y0 {
        public y(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.y0
        public Object a(List<Object> list) {
            Object a6 = DataHolder.get().a((List<? extends Object>) list);
            return (a6 == null || !(a6 instanceof Date)) ? a6 : Long.valueOf(((Date) a6).getTime());
        }
    }

    public v2() {
        this.f20337c = null;
        this.f20337c = new LinkedHashMap();
        a();
    }

    private void a() {
        l0.a().a(new k("->", -2147483647));
        l0.a().a(new r("$we_between", 100));
        l0.a().a(new s("$we_in", 100));
        l0.a().a(new t("$we_nin", 100));
        l0.a().a(new u("$we_contains_all", 100));
        l0.a().a(new v("$we_contains_any", 100));
        l0.a().a(new w("$we_exclude_all", 100));
        l0.a().a(new x("$we_matches"));
        l0.a().a(new y("$we_getData"));
        l0.a().a(new a("$we_escapeRegex"));
        l0.a().a(new b("$we_exists"));
        l0.a().a(new c("$we_default"));
        l0.a().a(new d("$we_event_criteria"));
        l0.a().a(new e("SUM"));
        l0.a().a(new f("AVG"));
        l0.a().a(new g("COUNT"));
        l0.a().a(new h("MIN"));
        l0.a().a(new i("MAX"));
        l0.a().a(new j("$we_date"));
        l0.a().a(new l("$we_ms"));
        l0.a().a(new m("$we_now"));
        l0.a().a(new n("$we_boolean"));
        l0.a().a(new o("$we_ref_date"));
        l0.a().a(new p("$we_getResolvedData"));
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public Object evaluateInfixRule(String str) {
        try {
            return new s0(str).a();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public Object evaluatePostfixRule(List<String> list) {
        try {
            return new s0(list).a();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public boolean evaluateRule(t2 t2Var, WebEngageConstant.d dVar) {
        Boolean bool = Boolean.FALSE;
        try {
            if (q.f20355a[dVar.ordinal()] == 4) {
                bool = (Boolean) t2Var.a().a();
            }
        } catch (Exception e6) {
            Logger.e("WebEngage", "Exception while evaluating rule for custom rule category", e6);
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public List<String> evaluateRulesByCategory(WebEngageConstant.d dVar) {
        ArrayList arrayList = new ArrayList();
        synchronized (f20334e) {
            try {
                for (String str : this.f20335a) {
                    if (evaluateRule(str, dVar)) {
                        arrayList.add(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public List<String> filterRenderingIds(List<String> list, WebEngageConstant.d dVar) {
        ArrayList arrayList = new ArrayList();
        if (list == null || list.size() <= 0) {
            return arrayList;
        }
        synchronized (f20334e) {
            try {
                for (String str : list) {
                    if (this.f20337c.get(str).c().compareTo(dVar) <= 0) {
                        arrayList.add(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public List<String> getEvaluationIds() {
        return this.f20336b;
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public List<com.webengage.sdk.android.actions.rules.b> getEventCriteriasForEvent(String str) {
        List<com.webengage.sdk.android.actions.rules.b> list;
        synchronized (f20334e) {
            list = this.f20338d.get(str);
        }
        return list;
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public y0 getFunction(String str) {
        return l0.a().a(str);
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public d2 getOperator(String str) {
        return l0.a().b(str);
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public void reset() {
        synchronized (f20334e) {
            try {
                this.f20335a.clear();
                if (this.f20337c != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(this.f20337c.keySet());
                    this.f20335a.addAll(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public void setCompetingIds(List<String> list) {
        synchronized (f20334e) {
            try {
                this.f20335a.clear();
                if (list != null) {
                    this.f20335a.addAll(list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public void setEvaluationIds(List<String> list) {
        synchronized (f20334e) {
            this.f20336b.clear();
            this.f20336b.addAll(list);
        }
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public void setEventCriteriaMap(Map<String, List<com.webengage.sdk.android.actions.rules.b>> map) {
        synchronized (f20334e) {
            try {
                this.f20338d.clear();
                if (map != null) {
                    this.f20338d.putAll(map);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public void setRuleMap(Map<String, t2> map) {
        synchronized (f20334e) {
            try {
                this.f20337c.clear();
                this.f20335a.clear();
                this.f20336b.clear();
                if (map != null) {
                    this.f20337c.putAll(map);
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(map.keySet());
                    this.f20335a.addAll(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005a A[RETURN] */
    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean evaluateRule(java.lang.String r3, com.webengage.sdk.android.utils.WebEngageConstant.d r4) {
        /*
            r2 = this;
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            int[] r1 = com.webengage.sdk.android.v2.q.f20355a     // Catch: java.lang.Exception -> L28
            int r4 = r4.ordinal()     // Catch: java.lang.Exception -> L28
            r4 = r1[r4]     // Catch: java.lang.Exception -> L28
            r1 = 1
            if (r4 == r1) goto L3b
            r1 = 2
            if (r4 == r1) goto L2a
            r1 = 3
            if (r4 == r1) goto L14
            goto L53
        L14:
            java.util.Map<java.lang.String, com.webengage.sdk.android.t2> r4 = r2.f20337c     // Catch: java.lang.Exception -> L28
            java.lang.Object r3 = r4.get(r3)     // Catch: java.lang.Exception -> L28
            com.webengage.sdk.android.t2 r3 = (com.webengage.sdk.android.t2) r3     // Catch: java.lang.Exception -> L28
            com.webengage.sdk.android.s0 r3 = r3.b()     // Catch: java.lang.Exception -> L28
            java.lang.Object r3 = r3.a()     // Catch: java.lang.Exception -> L28
        L24:
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.lang.Exception -> L28
            r0 = r3
            goto L53
        L28:
            r3 = move-exception
            goto L4c
        L2a:
            java.util.Map<java.lang.String, com.webengage.sdk.android.t2> r4 = r2.f20337c     // Catch: java.lang.Exception -> L28
            java.lang.Object r3 = r4.get(r3)     // Catch: java.lang.Exception -> L28
            com.webengage.sdk.android.t2 r3 = (com.webengage.sdk.android.t2) r3     // Catch: java.lang.Exception -> L28
            com.webengage.sdk.android.s0 r3 = r3.d()     // Catch: java.lang.Exception -> L28
            java.lang.Object r3 = r3.a()     // Catch: java.lang.Exception -> L28
            goto L24
        L3b:
            java.util.Map<java.lang.String, com.webengage.sdk.android.t2> r4 = r2.f20337c     // Catch: java.lang.Exception -> L28
            java.lang.Object r3 = r4.get(r3)     // Catch: java.lang.Exception -> L28
            com.webengage.sdk.android.t2 r3 = (com.webengage.sdk.android.t2) r3     // Catch: java.lang.Exception -> L28
            com.webengage.sdk.android.s0 r3 = r3.e()     // Catch: java.lang.Exception -> L28
            java.lang.Object r3 = r3.a()     // Catch: java.lang.Exception -> L28
            goto L24
        L4c:
            java.lang.String r4 = "WebEngage"
            java.lang.String r1 = "Exception while evaluating rule for experiment by category"
            com.webengage.sdk.android.Logger.e(r4, r1, r3)
        L53:
            if (r0 == 0) goto L5a
            boolean r3 = r0.booleanValue()
            return r3
        L5a:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.v2.evaluateRule(java.lang.String, com.webengage.sdk.android.utils.WebEngageConstant$d):boolean");
    }
}
