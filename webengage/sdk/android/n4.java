package com.webengage.sdk.android;

import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.WebEngageUtils;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class n4 {

    /* renamed from: f, reason: collision with root package name */
    public static volatile n4 f20041f;

    /* renamed from: a, reason: collision with root package name */
    private final String f20042a = n4.class.getCanonicalName();

    /* renamed from: b, reason: collision with root package name */
    private Long f20043b;

    /* renamed from: c, reason: collision with root package name */
    private long f20044c;

    /* renamed from: d, reason: collision with root package name */
    private Long f20045d;

    /* renamed from: e, reason: collision with root package name */
    private long f20046e;

    public static synchronized n4 b() {
        n4 n4Var;
        synchronized (n4.class) {
            try {
                if (f20041f == null) {
                    synchronized (n4.class) {
                        try {
                            if (f20041f == null) {
                                f20041f = new n4();
                            }
                        } finally {
                        }
                    }
                }
                n4Var = f20041f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return n4Var;
    }

    public void a() {
        Map<String, Object> n = DataHolder.get().n();
        Map<String, Object> m6 = DataHolder.get().m();
        if (m6 != null) {
            Iterator<Map.Entry<String, Object>> it = m6.entrySet().iterator();
            while (it.hasNext()) {
                Map<String, Object> map = (Map) it.next().getValue();
                if (map.get("lc") != null) {
                    a(map, WebEngageConstant.a.NOTIFICATION);
                }
            }
        }
        if (n != null) {
            Iterator<Map.Entry<String, Object>> it2 = n.entrySet().iterator();
            while (it2.hasNext()) {
                Map<String, Object> map2 = (Map) it2.next().getValue();
                if (map2.get("lc") != null) {
                    a(map2, WebEngageConstant.a.INLINE_PERSONALIZATION);
                }
            }
        }
    }

    private void a(String str, String str2) {
        String c6 = B0.b.c(str2, "_last_recur_reset");
        if (DataHolder.get().f(c6).longValue() == 0) {
            DataHolder.get().a(str, c6, (Object) Long.valueOf(System.currentTimeMillis()), h0.SCOPES);
        }
    }

    public void a(HashMap<String, Object> hashMap) {
        HashMap hashMap2;
        HashMap hashMap3;
        if (hashMap != null) {
            if (hashMap.get("ina") != null && (hashMap3 = (HashMap) hashMap.get("ina")) != null) {
                if (hashMap3.get("vps") != null) {
                    this.f20043b = (Long) hashMap3.get("vps");
                }
                if (hashMap3.get("tg") != null) {
                    this.f20044c = ((Long) hashMap3.get("tg")).longValue();
                }
            }
            if (hashMap.get("inl") == null || (hashMap2 = (HashMap) hashMap.get("inl")) == null) {
                return;
            }
            if (hashMap2.get("vps") != null) {
                this.f20045d = (Long) hashMap2.get("vps");
            }
            if (hashMap2.get("tg") != null) {
                this.f20046e = ((Long) hashMap2.get("tg")).longValue();
            }
        }
    }

    private void a(Map<String, Object> map, WebEngageConstant.a aVar) {
        Calendar calendar;
        Calendar calendar2;
        String str = (String) map.get("notificationEncId");
        Long d6 = DataHolder.get().d(map, aVar);
        String c6 = B0.b.c(str, "_recur_count");
        String c7 = B0.b.c(str, "_last_recur_reset");
        i a6 = WebEngage.get().analytics().a();
        String h4 = a6.d().isEmpty() ? a6.h() : a6.d();
        long longValue = map.get("startTimestamp") == null ? Long.MIN_VALUE : ((Long) map.get("startTimestamp")).longValue();
        if (d6.longValue() <= 0) {
            DataHolder.get().a(h4, c7, (Object) Long.valueOf(System.currentTimeMillis()), h0.SCOPES);
            return;
        }
        Long f6 = DataHolder.get().f(c7);
        calendar = Calendar.getInstance();
        if (f6.longValue() != 0) {
            calendar.setTimeInMillis(f6.longValue());
        } else {
            calendar.setTimeInMillis(longValue);
        }
        String str2 = (String) WebEngageUtils.b((String) map.get("lc")).first;
        calendar2 = Calendar.getInstance();
        calendar2.setFirstDayOfWeek(2);
        calendar.setFirstDayOfWeek(2);
        String upperCase = str2.toUpperCase();
        upperCase.getClass();
        switch (upperCase) {
            case "D":
                if (calendar2.get(1) - calendar.get(1) <= 0 && Math.abs(calendar2.get(2) - calendar.get(2)) <= 0 && Math.abs(calendar2.get(5) - calendar.get(5)) <= 0) {
                    return;
                }
                break;
            case "H":
                if (calendar2.get(1) - calendar.get(1) <= 0 && Math.abs(calendar2.get(2) - calendar.get(2)) <= 0 && Math.abs(calendar2.get(5) - calendar.get(5)) <= 0 && calendar2.get(10) - calendar.get(10) <= 0) {
                    return;
                }
                break;
            case "M":
                if (calendar2.get(1) - calendar.get(1) <= 0 && Math.abs(calendar2.get(2) - calendar.get(2)) <= 0) {
                    return;
                }
                break;
            case "W":
                if (calendar2.get(1) - calendar.get(1) <= 0 && Math.abs(calendar2.get(2) - calendar.get(2)) <= 0 && Math.abs(calendar2.get(4) - calendar.get(4)) <= 0) {
                    return;
                }
                break;
            case "Y":
                if (calendar2.get(1) - calendar.get(1) <= 0) {
                    return;
                }
                break;
            case "MIN":
                if (calendar2.get(1) - calendar.get(1) <= 0 && Math.abs(calendar2.get(2) - calendar.get(2)) <= 0 && Math.abs(calendar2.get(5) - calendar.get(5)) <= 0 && calendar2.get(10) - calendar.get(10) <= 0 && calendar2.get(12) - calendar.get(12) <= 0) {
                    return;
                }
                break;
            default:
                return;
        }
        String e6 = DataHolder.get().e(map, aVar);
        DataHolder dataHolder = DataHolder.get();
        String c8 = B0.b.c(e6, "_click");
        h0 h0Var = h0.SCOPES;
        dataHolder.a(h4, c8, (Object) 0L, h0Var);
        DataHolder.get().a(h4, B0.b.c(e6, "_view"), (Object) 0L, h0Var);
        DataHolder.get().a(h4, c7, (Object) Long.valueOf(System.currentTimeMillis()), h0Var);
        DataHolder.get().a(h4, c6, (Number) 1L, h0Var);
    }

    public boolean a(WebEngageConstant.a aVar, Map<String, Object> map, Map<String, Object> map2) {
        String str;
        String str2;
        boolean z;
        boolean z6;
        String str3 = (String) map.get("notificationEncId");
        Long l = (Long) map.get("maxTimesPerUser");
        Long d6 = DataHolder.get().d(map, aVar);
        Long a6 = DataHolder.get().a(map, aVar);
        Long b6 = DataHolder.get().b(map, aVar);
        Long c6 = DataHolder.get().c(map, aVar);
        if (WebEngageConstant.a.INLINE_PERSONALIZATION.equals(aVar)) {
            str = "in_line_view_session";
            str2 = "in_line_last_view_time_update";
            z = true;
        } else {
            if (WebEngageConstant.a.NOTIFICATION.equals(aVar)) {
                str = "in_app_view_session";
                str2 = "in_app_last_view_time_update";
            } else {
                str = "_view_session";
                str2 = "_last_view_time_update";
            }
            z = false;
        }
        Long g = DataHolder.get().g(str);
        Long f6 = DataHolder.get().f(str2);
        if (((Boolean) (map.get("fc") != null ? map.get("fc") : Boolean.FALSE)).booleanValue()) {
            z6 = a(z, g, f6, str3);
            if (!z6) {
                return false;
            }
        } else {
            z6 = true;
        }
        if (l != null) {
            z6 = z6 && d6.longValue() < l.longValue();
            if (!z6) {
                Logger.d("WebEngage", this.f20042a + " MaxTimesPerUser condition reached " + str3);
                return false;
            }
        }
        if (!z) {
            z6 = z6 && a6.longValue() < 1 && b6.longValue() < 1 && c6.longValue() < 1;
        }
        if (!z6) {
            Logger.d("WebEngage", this.f20042a + " Total click or hide or close already happen, hence returning false " + str3);
            return false;
        }
        if (map.get("lc") != null) {
            i a7 = WebEngage.get().analytics().a();
            a(a7.d().isEmpty() ? a7.h() : a7.d(), str3);
            Long f7 = DataHolder.get().f(B0.b.c(str3, "_recur_count"));
            long longValue = ((Long) WebEngageUtils.b((String) map.get("lc")).second).longValue();
            boolean z7 = f7.longValue() < longValue;
            if (!z7) {
                StringBuilder sb = new StringBuilder();
                androidx.compose.runtime.snapshots.a.b(sb, this.f20042a, " Recur condition failed for ", str3, "Already recurred:");
                sb.append(f7);
                sb.append(" freq: ");
                sb.append(longValue);
                Logger.d("WebEngage", sb.toString());
                return false;
            }
            z6 = z7;
        }
        if (map2 != null) {
            List list = (List) map2.get("targetActivities");
            boolean booleanValue = map.containsKey("skipTargetPage") ? Boolean.valueOf(map.get("skipTargetPage").toString()).booleanValue() : false;
            if (list != null && !list.isEmpty() && booleanValue) {
                z6 = z6 && !list.contains(DataHolder.get().A());
            }
        }
        long longValue2 = map.get("startTimestamp") == null ? Long.MIN_VALUE : ((Long) map.get("startTimestamp")).longValue();
        long longValue3 = map.get("endTimestamp") == null ? Long.MAX_VALUE : ((Long) map.get("endTimestamp")).longValue();
        long currentTimeMillis = System.currentTimeMillis();
        return z6 && currentTimeMillis >= longValue2 && currentTimeMillis <= longValue3;
    }

    private boolean a(boolean z, Long l, Long l4, String str) {
        long currentTimeMillis = System.currentTimeMillis() - l4.longValue();
        long longValue = l4.longValue();
        if (z) {
            boolean z6 = longValue <= 0 || currentTimeMillis >= this.f20046e;
            return this.f20045d != null ? z6 && l.longValue() < this.f20045d.longValue() : z6;
        }
        boolean z7 = longValue <= 0 || currentTimeMillis >= this.f20044c;
        return this.f20043b != null ? z7 && l.longValue() < this.f20043b.longValue() : z7;
    }
}
