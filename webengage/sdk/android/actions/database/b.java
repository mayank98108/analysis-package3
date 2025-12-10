package com.webengage.sdk.android.actions.database;

import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.core.app.NotificationCompat;
import com.mobile.gro247.service.impl.notification.PushMessagingService;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.actions.render.CarouselV1CallToAction;
import com.webengage.sdk.android.actions.render.PushNotificationData;
import com.webengage.sdk.android.c2;
import com.webengage.sdk.android.g4;
import com.webengage.sdk.android.h0;
import com.webengage.sdk.android.l1;
import com.webengage.sdk.android.n0;
import com.webengage.sdk.android.p0;
import com.webengage.sdk.android.s1;
import com.webengage.sdk.android.utils.DataType;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.WebEngageUtils;
import com.webengage.sdk.android.y3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
class b extends com.webengage.sdk.android.a {

    /* renamed from: c, reason: collision with root package name */
    private Context f19643c;

    /* renamed from: d, reason: collision with root package name */
    private Object f19644d;

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19645a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f19646b;

        static {
            int[] iArr = new int[WebEngageConstant.a.values().length];
            f19646b = iArr;
            try {
                iArr[WebEngageConstant.a.PUSH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19646b[WebEngageConstant.a.NOTIFICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[WebEngageConstant.STYLE.values().length];
            f19645a = iArr2;
            try {
                iArr2[WebEngageConstant.STYLE.BIG_PICTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19645a[WebEngageConstant.STYLE.CAROUSEL_V1.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19645a[WebEngageConstant.STYLE.RATING_V1.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public b(Context context) {
        super(context);
        this.f19643c = null;
        this.f19644d = null;
        this.f19643c = context.getApplicationContext();
    }

    private void a(p0 p0Var) {
        Map<String, Object> h4 = DataHolder.get().h();
        Map<String, Object> c6 = p0Var.c();
        HashMap hashMap = new HashMap();
        if (h4 != null) {
            hashMap.putAll(h4);
        }
        if (c6 != null) {
            hashMap.putAll(c6);
        }
        p0Var.a(hashMap);
    }

    private void b(p0 p0Var) {
        Map<String, Object> c6 = p0Var.c();
        Map<String, Object> l = p0Var.l();
        HashMap hashMap = new HashMap();
        if (l != null) {
            l.put("event_time", p0Var.e());
            hashMap.put("we_wk_sys", l);
        }
        if (c6 != null) {
            hashMap.putAll(c6);
        }
        String b6 = p0Var.b();
        String d6 = p0Var.d();
        if ("system".equals(b6) && !d6.startsWith("we_")) {
            d6 = "we_".concat(d6);
        }
        DataHolder.get().c(d6, hashMap);
        Map<String, List<Object>> H5 = DataHolder.get().H();
        if (H5 != null) {
            Iterator<Map.Entry<String, List<Object>>> it = H5.entrySet().iterator();
            while (it.hasNext()) {
                List<Object> value = it.next().getValue();
                if (value != null) {
                    Iterator<Object> it2 = value.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        List<Object> list = (List) it2.next();
                        if (list != null && list.size() != 0 && a(p0Var, list)) {
                            DataHolder.get().d(d6, hashMap);
                            break;
                        }
                    }
                }
            }
        }
    }

    private void l(String str) {
        PushNotificationData pushNotificationData;
        HashSet hashSet;
        try {
            pushNotificationData = new PushNotificationData(new JSONObject(d(str)), this.f19643c);
        } catch (JSONException unused) {
            pushNotificationData = null;
        }
        if (pushNotificationData == null || !pushNotificationData.isBigNotification() || pushNotificationData.getStyle() == null) {
            return;
        }
        int i = a.f19645a[pushNotificationData.getStyle().ordinal()];
        if (i == 2) {
            hashSet = new HashSet();
            List<CarouselV1CallToAction> callToActions = pushNotificationData.getCarouselV1Data().getCallToActions();
            if (callToActions != null) {
                Iterator<CarouselV1CallToAction> it = callToActions.iterator();
                while (it.hasNext()) {
                    hashSet.add(it.next().getImageURL());
                }
            }
            if (hashSet.size() <= 0) {
                return;
            }
        } else {
            if (i != 3) {
                return;
            }
            hashSet = new HashSet();
            if (pushNotificationData.getRatingV1().getImageUrl() != null) {
                hashSet.add(pushNotificationData.getRatingV1().getImageUrl());
            }
            if (pushNotificationData.getRatingV1().getIconUrl() != null) {
                hashSet.add(pushNotificationData.getRatingV1().getIconUrl());
            }
            if (hashSet.size() <= 0) {
                return;
            }
        }
        com.webengage.sdk.android.utils.http.b.b(this.f19643c).a((Set<String>) hashSet);
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Object obj) {
        c cVar;
        String str;
        c cVar2;
        String str2;
        String str3;
        String str4;
        Object obj2;
        WebEngageConstant.a aVar;
        Location a6;
        HashMap hashMap;
        ArrayList arrayList;
        HashSet hashSet;
        Intent a7;
        Map map;
        JSONObject jSONObject;
        Map map2 = (Map) obj;
        String str5 = (String) map2.get("action_type");
        if ("gcm".equals(str5)) {
            Bundle bundle = (Bundle) map2.get("action_data");
            String string = bundle.getString("message_action");
            if ("show_system_tray_notification".equalsIgnoreCase(string)) {
                try {
                    jSONObject = new JSONObject(bundle.getString("message_data"));
                } catch (JSONException e6) {
                    b(e6);
                    jSONObject = null;
                }
                if (jSONObject == null) {
                    return null;
                }
                b(jSONObject.optString("identifier"), jSONObject.toString());
                return null;
            }
            if ("ping".equalsIgnoreCase(string)) {
                String string2 = bundle.getString("message_data");
                if (string2 != null) {
                    try {
                        map = (Map) DataType.convert(string2, DataType.MAP, false);
                    } catch (Exception unused) {
                        return null;
                    }
                } else {
                    map = null;
                }
                a((Object) n0.b("push_ping", map, null, null, this.f19643c));
                return null;
            }
            if ("config".equals(string)) {
                a7 = l1.a(y3.f20435e, null, this.f19643c);
            } else {
                if ("fetch_profile".equals(string)) {
                    hashSet = new HashSet(Arrays.asList("fetch_profile"));
                } else if ("jcx".equals(string)) {
                    hashSet = new HashSet(Arrays.asList("jcx"));
                } else {
                    if (!"static_list".equals(string)) {
                        return null;
                    }
                    hashSet = new HashSet(Arrays.asList("static_list"));
                }
                a7 = l1.a(y3.f20440m, hashSet, this.f19643c);
            }
            WebEngage.startService(a7, this.f19643c);
            return null;
        }
        if (!NotificationCompat.CATEGORY_EVENT.equalsIgnoreCase(str5) && !"internal_event".equalsIgnoreCase(str5)) {
            if (!"change_data".equals(str5) || (hashMap = (HashMap) map2.get("action_data")) == null || (arrayList = (ArrayList) hashMap.get("path")) == null) {
                return null;
            }
            DataHolder.get().a(arrayList, hashMap.get("data"));
            return null;
        }
        p0 p0Var = (p0) map2.get("action_data");
        p0Var.a(d());
        p0Var.g(j());
        p0Var.e(h());
        p0Var.a(new Date());
        String d6 = p0Var.d();
        c cVar3 = new c(this.f19643c);
        if (d6 != null && "system".equals(p0Var.b())) {
            String h4 = d().isEmpty() ? h() : d();
            if ("user_update_geo_info".equals(d6) || "user_update".equals(d6) || "user_delete_attributes".equals(d6)) {
                Map<String, Object> l = p0Var.l();
                DataHolder.get().h(h4, l);
                if ("user_update_geo_info".equals(d6)) {
                    Double d7 = (Double) l.get("latitude");
                    Double d8 = (Double) l.get("longitude");
                    if (d7 != null && d8 != null) {
                        Map<String, Object> a8 = cVar3.a(d7, d8);
                        DataHolder.get().h(h4, a8);
                        if (a8 != null) {
                            l.putAll(a8);
                            p0Var.c(l);
                        }
                    }
                }
                DataHolder.get().f(h4, p0Var.c());
                if ("user_update".equals(d6)) {
                    str = "User attributes successfully saved";
                } else {
                    if (!"user_delete_attributes".equals(d6)) {
                        return null;
                    }
                    str = "User attributes successfully removed";
                }
                Logger.d("WebEngage", str);
                return null;
            }
            if ("user_increment".equals(d6)) {
                DataHolder.get().b(h4, p0Var.l());
                DataHolder.get().a(h4, p0Var.c());
                return null;
            }
            if ("user_logged_in".equals(d6)) {
                String d9 = d();
                e.b(this.f19643c).a(d9, h());
                e.b(this.f19643c).a(d9, h0.STATIC_LIST);
                if (DataHolder.get().K() == null) {
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("first_logged_in", new Date());
                    DataHolder.get().h(h4, hashMap2);
                }
                HashMap hashMap3 = new HashMap();
                hashMap3.put("last_logged_in", new Date());
                DataHolder.get().h(h4, hashMap3);
                DataHolder.get().c(e.b(this.f19643c).a(h4));
                Logger.d("WebEngage", "User successfully Logged in");
                DataHolder.get().a(h4, "cuid", d9, h0.USER, c2.FORCE_UPDATE);
            } else {
                if (!"user_logged_out".equals(d6)) {
                    String str6 = "";
                    try {
                        if ("notification_click".equals(d6)) {
                            cVar2 = cVar3;
                        } else {
                            if (!"app_personalization_click".equals(d6)) {
                                if ("notification_view".equals(d6) || "app_personalization_view".equals(d6)) {
                                    Map<String, Object> l4 = p0Var.l();
                                    String str7 = (String) l4.get("experiment_id");
                                    com.webengage.sdk.android.actions.rules.a aVar2 = new com.webengage.sdk.android.actions.rules.a(this.f19643c);
                                    WebEngageConstant.a aVar3 = "app_personalization_view".equals(d6) ? WebEngageConstant.a.INLINE_PERSONALIZATION : WebEngageConstant.a.NOTIFICATION;
                                    Map<String, Object> a9 = aVar2.a(str7, aVar3);
                                    Map<String, Object> map3 = a9;
                                    if (str7 != null) {
                                        map3 = a9;
                                        if (str7.startsWith("T_")) {
                                            HashMap hashMap4 = new HashMap();
                                            hashMap4.put("journeyId", "");
                                            map3 = hashMap4;
                                        }
                                    }
                                    String e7 = DataHolder.get().e(map3, aVar3);
                                    h0 h0Var = h0.SCOPES;
                                    DataHolder.get().a(h4, e7 + "_view", (Number) 1L, h0Var);
                                    c2 c2Var = c2.INCREMENT;
                                    DataHolder.get().a(str7 + "_view_session", (Number) 1L, c2Var);
                                    if ("app_personalization_view".equals(d6)) {
                                        str2 = "in_line_view_session";
                                        str3 = "in_line_last_view_time_update";
                                    } else {
                                        str2 = "in_app_view_session";
                                        str3 = "in_app_last_view_time_update";
                                    }
                                    if (((Boolean) (map3.get("fc") != null ? map3.get("fc") : Boolean.FALSE)).booleanValue()) {
                                        DataHolder.get().a(str2, (Number) 1L, c2Var);
                                        DataHolder.get().a(h4, str3, (Object) Long.valueOf(System.currentTimeMillis()), h0Var);
                                    }
                                    String str8 = str7 + "_view";
                                    if (!e7.equals(str7)) {
                                        DataHolder.get().a(h4, str8, (Number) 1L, h0Var);
                                    }
                                    a(p0Var);
                                    l4.put("total_view_count", DataHolder.get().c(str7));
                                    l4.put("total_view_count_session", DataHolder.get().d(str7));
                                    int indexOf = e7.indexOf(91);
                                    if (indexOf != -1) {
                                        l4.put("scope", e7.substring(indexOf + 1, e7.indexOf(93, indexOf)));
                                    }
                                    if (map3.get("journeyId") != null) {
                                        l4.put("journey_id", map3.get("journeyId"));
                                    }
                                    p0Var.c(l4);
                                    a(p0Var, cVar3, false);
                                } else if ("app_personalization_failed".equals(d6) || "app_personalization_received".equals(d6)) {
                                    Map<String, Object> l6 = p0Var.l();
                                    String str9 = (String) l6.get("experiment_id");
                                    com.webengage.sdk.android.actions.rules.a aVar4 = new com.webengage.sdk.android.actions.rules.a(this.f19643c);
                                    WebEngageConstant.a aVar5 = WebEngageConstant.a.INLINE_PERSONALIZATION;
                                    Map<String, Object> a10 = aVar4.a(str9, aVar5);
                                    String e8 = DataHolder.get().e(a10, aVar5);
                                    a(p0Var);
                                    int indexOf2 = e8.indexOf(91);
                                    if (indexOf2 != -1) {
                                        l6.put("scope", e8.substring(indexOf2 + 1, e8.indexOf(93, indexOf2)));
                                    }
                                    if (a10.get("journeyId") != null) {
                                        l6.put("journey_id", a10.get("journeyId"));
                                    }
                                    p0Var.c(l6);
                                    a(p0Var, cVar3, false);
                                } else if ("notification_close".equals(d6)) {
                                    Map<String, Object> l7 = p0Var.l();
                                    String str10 = (String) l7.get("experiment_id");
                                    com.webengage.sdk.android.actions.rules.a aVar6 = new com.webengage.sdk.android.actions.rules.a(this.f19643c);
                                    WebEngageConstant.a aVar7 = WebEngageConstant.a.NOTIFICATION;
                                    Map<String, Object> a11 = aVar6.a(str10, aVar7);
                                    Map<String, Object> map4 = a11;
                                    if (str10 != null) {
                                        map4 = a11;
                                        if (str10.startsWith("T_")) {
                                            HashMap hashMap5 = new HashMap();
                                            hashMap5.put("journeyId", "");
                                            map4 = hashMap5;
                                        }
                                    }
                                    String e9 = DataHolder.get().e(map4, aVar7);
                                    DataHolder.get().a(e9 + "_close_session", (Number) 1L, c2.INCREMENT);
                                    DataHolder.get().a(h4, e9 + "_close", (Number) 1L, h0.SCOPES);
                                    a(p0Var);
                                    l7.put("total_view_count", DataHolder.get().c(str10));
                                    l7.put("total_view_count_session", DataHolder.get().d(str10));
                                    int indexOf3 = e9.indexOf(91);
                                    if (indexOf3 != -1) {
                                        l7.put("scope", e9.substring(indexOf3 + 1, e9.indexOf(93, indexOf3)));
                                    }
                                    if (map4.get("journeyId") != null) {
                                        l7.put("journey_id", map4.get("journeyId"));
                                    }
                                    p0Var.c(l7);
                                    a(p0Var, cVar3, false);
                                } else {
                                    cVar = cVar3;
                                    if ("notification_control_group".equals(d6) || "app_personalization_control_group".equals(d6)) {
                                        Map<String, Object> l8 = p0Var.l();
                                        String str11 = (String) l8.get("experiment_id");
                                        com.webengage.sdk.android.actions.rules.a aVar8 = new com.webengage.sdk.android.actions.rules.a(this.f19643c);
                                        WebEngageConstant.a aVar9 = "app_personalization_control_group".equals(d6) ? WebEngageConstant.a.INLINE_PERSONALIZATION : WebEngageConstant.a.NOTIFICATION;
                                        Map<String, Object> a12 = aVar8.a(str11, aVar9);
                                        String e10 = DataHolder.get().e(a12, aVar9);
                                        DataHolder.get().a(e10 + "_hide_session", (Number) 1L, c2.FORCE_UPDATE);
                                        DataHolder.get().a(h4, e10 + "_hide", (Number) 1L, h0.SCOPES);
                                        a(p0Var);
                                        int indexOf4 = e10.indexOf(91);
                                        if (indexOf4 != -1) {
                                            l8.put("scope", e10.substring(indexOf4 + 1, e10.indexOf(93, indexOf4)));
                                        }
                                        if (a12.get("journeyId") != null) {
                                            l8.put("journey_id", (String) a12.get("journeyId"));
                                        }
                                        Map<String, String> map5 = e().get(str11);
                                        if (map5 != null && !TextUtils.isEmpty(map5.get("attribution_type"))) {
                                            l8.put("attribution_type", map5.get("attribution_type"));
                                        }
                                        p0Var.c(l8);
                                        a(p0Var, cVar, false);
                                        Map<String, Object> c6 = p0Var.c();
                                        if (c6 == null) {
                                            c6 = new HashMap<>();
                                        }
                                        if (map5 != null) {
                                            try {
                                                String str12 = map5.get("bucket_value");
                                                if (str12 == null) {
                                                    str12 = "0";
                                                }
                                                c6.put("bucket_value", Double.valueOf(str12));
                                            } catch (Exception unused2) {
                                                c6.put("bucket_value", map5.get("bucket_value"));
                                            }
                                            if (TextUtils.isEmpty(map5.get("cg_id"))) {
                                                str4 = "control_group";
                                                obj2 = a12.get("controlGroup");
                                            } else {
                                                obj2 = map5.get("cg_id");
                                                str4 = "cg_id";
                                            }
                                            c6.put(str4, obj2);
                                        }
                                        p0Var.a(c6);
                                    } else {
                                        if ("inbox_notification_click".equals(d6) || "inbox_notification_unread".equals(d6) || "inbox_notification_read".equals(d6) || "inbox_notification_view".equals(d6) || "inbox_notification_delete".equals(d6) || "inbox_notification_reset_count".equals(d6)) {
                                            aVar = WebEngageConstant.a.NOTIFICATION_INBOX;
                                        } else {
                                            if (!"push_notification_received".equals(d6)) {
                                                if ("push_notification_close".equals(d6)) {
                                                    Map<String, Object> l9 = p0Var.l();
                                                    this.f19644d = l9;
                                                    str6 = (String) l9.get("id");
                                                    Map<String, Object> f6 = p0Var.f();
                                                    if (f6 != null) {
                                                        String str13 = (String) f6.get("collapseKey");
                                                        if (!TextUtils.isEmpty(str13)) {
                                                            f(str13);
                                                        }
                                                    }
                                                    a(p0Var, WebEngageConstant.a.PUSH);
                                                    a(p0Var);
                                                    a(p0Var, cVar, false);
                                                    b(p0Var);
                                                    l(str6);
                                                } else if (!"push_notification_view".equals(d6) && !"push_notification_failed".equals(d6)) {
                                                    boolean z = true;
                                                    if ("push_notification_click".equals(d6) || "push_notification_rating_submitted".equals(d6)) {
                                                        Map<String, Object> l10 = p0Var.l();
                                                        this.f19644d = l10;
                                                        String str14 = (String) l10.get("id");
                                                        Map<String, Object> f7 = p0Var.f();
                                                        if (f7 != null) {
                                                            str6 = (String) f7.get("collapseKey");
                                                            z = ((Boolean) f7.get("dismiss_flag")).booleanValue();
                                                        }
                                                        a(p0Var, WebEngageConstant.a.PUSH);
                                                        a(p0Var);
                                                        a(p0Var, cVar, false);
                                                        b(p0Var);
                                                        if (!z) {
                                                            return null;
                                                        }
                                                        l(str14);
                                                        f(str14);
                                                        if (str6 == null || str6.isEmpty()) {
                                                            return null;
                                                        }
                                                    } else if (!"push_notification_item_view".equals(d6)) {
                                                        if ("we_wk_activity_start".equals(d6)) {
                                                            Map<String, Object> l11 = p0Var.l();
                                                            Map<String, Object> F5 = DataHolder.get().F();
                                                            if (F5 == null) {
                                                                F5 = new HashMap<>();
                                                            }
                                                            if (l11 != null) {
                                                                F5.putAll(l11);
                                                            }
                                                            DataHolder.get().b(F5);
                                                            return null;
                                                        }
                                                        if ("we_wk_screen_navigated".equals(d6)) {
                                                            DataHolder.get().a();
                                                            Map<String, Object> l12 = p0Var.l();
                                                            Map<String, Object> F6 = DataHolder.get().F();
                                                            if (F6 == null) {
                                                                F6 = new HashMap<>();
                                                            }
                                                            if (l12 != null) {
                                                                F6.putAll(l12);
                                                            }
                                                            DataHolder.get().b(F6);
                                                            DataHolder.get().a("page_view_count_session", (Number) 1L, c2.INCREMENT);
                                                            DataHolder.get().a(h4, "total_page_view_count", (Number) 1L, h0.ANDROID);
                                                            DataHolder.get().a(p0Var.c());
                                                            return null;
                                                        }
                                                        if (!"visitor_new_session".equals(d6)) {
                                                            if (!"visitor_session_close".equals(d6)) {
                                                                if ("app_installed".equals(d6)) {
                                                                    DataHolder.get().h(h4, p0Var.l());
                                                                } else if ("app_upgraded".equals(d6) || "app_crashed".equals(d6)) {
                                                                    DataHolder.get().g(h4, cVar.b());
                                                                } else if (!"gcm_registered".equals(d6) && !"push_ping".equals(d6)) {
                                                                    if (!"we_wk_session_delay".equals(d6) && !"we_wk_page_delay".equals(d6) && !"we_wk_leave_intent".equals(d6) && ("geofence_transition".equals(d6) || !"user_device_idchange".equals(d6))) {
                                                                        return null;
                                                                    }
                                                                    b(p0Var);
                                                                    return null;
                                                                }
                                                                a(p0Var);
                                                            } else if (CustomTabsCallback.ONLINE_EXTRAS_KEY.equals(DataHolder.get().q())) {
                                                                HashMap hashMap6 = new HashMap();
                                                                hashMap6.put("last_seen", new Date());
                                                                DataHolder.get().h(h4, hashMap6);
                                                            }
                                                            a(p0Var, cVar, false);
                                                            return null;
                                                        }
                                                        String d10 = d();
                                                        e b6 = e.b(this.f19643c);
                                                        if (d10.isEmpty()) {
                                                            d10 = h();
                                                        }
                                                        Map<String, Object> a13 = b6.a(d10);
                                                        if (a13 != null && a13.size() > 0) {
                                                            DataHolder.get().c(a13);
                                                        }
                                                        DataHolder.get().g(h4, p0Var.l());
                                                        if (CustomTabsCallback.ONLINE_EXTRAS_KEY.equals(DataHolder.get().q())) {
                                                            HashMap hashMap7 = new HashMap();
                                                            hashMap7.put("session_count", 1L);
                                                            DataHolder.get().b(h4, (Map<String, Object>) hashMap7);
                                                            Long j6 = DataHolder.get().j();
                                                            if (j6 != null && j6.longValue() == 1) {
                                                                DataHolder.get().a(h4, "first_session_start_time", new Date(), h0.ANDROID);
                                                                DataHolder dataHolder = DataHolder.get();
                                                                String g4Var = g4.f19901A.toString();
                                                                Date date = new Date();
                                                                h0 h0Var2 = h0.USER;
                                                                dataHolder.a(h4, g4Var, date, h0Var2);
                                                                DataHolder.get().a(h4, g4.f19902B.toString(), "direct", h0Var2);
                                                            }
                                                        } else {
                                                            DataHolder.get().a(h4, "b_session_count", (Number) 1L, h0.ANDROID);
                                                        }
                                                        if (WebEngage.get().getWebEngageConfig().isLocationTrackingEnabled() && (a6 = s1.a(this.f19643c).a()) != null) {
                                                            HashMap hashMap8 = new HashMap();
                                                            hashMap8.put("latitude", Double.valueOf(a6.getLatitude()));
                                                            hashMap8.put("longitude", Double.valueOf(a6.getLongitude()));
                                                            Map<String, Object> a14 = cVar.a(Double.valueOf(a6.getLatitude()), Double.valueOf(a6.getLongitude()));
                                                            if (a14 != null) {
                                                                hashMap8.putAll(a14);
                                                            }
                                                            DataHolder.get().h(h4, hashMap8);
                                                        }
                                                        DataHolder.get().g(h4, cVar.b());
                                                        a(p0Var, cVar, true);
                                                        return null;
                                                    }
                                                }
                                                f(str6);
                                                return null;
                                            }
                                            aVar = WebEngageConstant.a.PUSH;
                                        }
                                        a(p0Var, aVar);
                                        a(p0Var);
                                    }
                                }
                                b(p0Var);
                                return null;
                            }
                            cVar2 = cVar3;
                        }
                        Map<String, Object> l13 = p0Var.l();
                        String str15 = (String) l13.get("experiment_id");
                        c cVar4 = cVar2;
                        com.webengage.sdk.android.actions.rules.a aVar10 = new com.webengage.sdk.android.actions.rules.a(this.f19643c);
                        WebEngageConstant.a aVar11 = "app_personalization_click".equals(d6) ? WebEngageConstant.a.INLINE_PERSONALIZATION : WebEngageConstant.a.NOTIFICATION;
                        Map<String, Object> a15 = aVar10.a(str15, aVar11);
                        Map<String, Object> map6 = a15;
                        if (str15 != null) {
                            map6 = a15;
                            if (str15.startsWith("T_")) {
                                HashMap hashMap9 = new HashMap();
                                hashMap9.put("journeyId", "");
                                map6 = hashMap9;
                            }
                        }
                        String e11 = DataHolder.get().e(map6, aVar11);
                        DataHolder.get().a(h4, e11 + "_click", (Number) 1L, h0.SCOPES);
                        a(p0Var);
                        l13.put("total_view_count", DataHolder.get().c(str15));
                        l13.put("total_view_count_session", DataHolder.get().d(str15));
                        int indexOf5 = e11.indexOf(91);
                        if (indexOf5 != -1) {
                            l13.put("scope", e11.substring(indexOf5 + 1, e11.indexOf(93, indexOf5)));
                        }
                        if (map6.get("journeyId") != null) {
                            l13.put("journey_id", map6.get("journeyId"));
                        }
                        p0Var.c(l13);
                        a(p0Var, cVar4, false);
                        b(p0Var);
                        return null;
                    } catch (Exception e12) {
                        b(e12);
                        return null;
                    }
                }
                Logger.d("WebEngage", "User successfully Logged out");
                e.b(this.f19643c).a(h4, h0.STATIC_LIST);
            }
            a(p0Var);
            b(p0Var);
            return null;
        }
        cVar = cVar3;
        a(p0Var, cVar, false);
        b(p0Var);
        return null;
    }

    @Override // com.webengage.sdk.android.a
    public Object e(Map<String, Object> map) {
        return map;
    }

    private void a(p0 p0Var, c cVar, boolean z) {
        Map<String, Object> l = p0Var.l();
        if (l == null) {
            l = new HashMap<>();
        }
        p0Var.c(cVar.a(l, z));
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
    }

    private void a(p0 p0Var, WebEngageConstant.a aVar) {
        Map<String, Object> l;
        String str;
        if (aVar == null || a.f19646b[aVar.ordinal()] != 1 || (l = p0Var.l()) == null || (str = (String) l.get("id")) == null) {
            return;
        }
        try {
            PushNotificationData pushNotificationData = new PushNotificationData(new JSONObject(d(str)), this.f19643c);
            if (pushNotificationData.getCustomData() != null) {
                HashMap hashMap = new HashMap();
                Map<String, Object> c6 = p0Var.c();
                if (c6 != null) {
                    hashMap.putAll(c6);
                }
                hashMap.putAll(WebEngageUtils.a(pushNotificationData.getCustomData()));
                p0Var.a(hashMap);
            }
        } catch (Exception unused) {
        }
    }

    private boolean a(p0 p0Var, List<Object> list) {
        String str;
        if (p0Var != null && list != null && list.size() > 2 && NotificationCompat.CATEGORY_EVENT.equals(list.get(0).toString()) && p0Var.d().equals(list.get(2)) && (str = (String) list.get(1)) != null) {
            if (PushMessagingService.CUSTOM.equals(str)) {
                return "application".equals(p0Var.b());
            }
            if ("system".equals(str)) {
                return "system".equals(p0Var.b());
            }
        }
        return false;
    }
}
