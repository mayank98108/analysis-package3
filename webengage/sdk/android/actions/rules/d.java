package com.webengage.sdk.android.actions.rules;

import android.content.Context;
import com.webengage.sdk.android.m3;
import com.webengage.sdk.android.p0;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.y3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class d implements m3 {

    /* renamed from: b, reason: collision with root package name */
    private static d f19790b;

    /* renamed from: c, reason: collision with root package name */
    public static final m3.a f19791c = new a();

    /* renamed from: a, reason: collision with root package name */
    private Context f19792a;

    public class a implements m3.a {
        @Override // com.webengage.sdk.android.m3.a
        public m3 a(Context context) {
            if (d.f19790b == null) {
                d unused = d.f19790b = new d(context, null);
            }
            return d.f19790b;
        }
    }

    private d(Context context) {
        this.f19792a = null;
        this.f19792a = context.getApplicationContext();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0155. Please report as an issue. */
    public Map<String, Object> b(y3 y3Var, Object obj) {
        WebEngageConstant.d dVar;
        char c6;
        HashMap hashMap = new HashMap();
        if (!(obj instanceof p0)) {
            hashMap.put("execution_chain", obj);
            return hashMap;
        }
        ArrayList arrayList = new ArrayList();
        p0 p0Var = (p0) obj;
        String d6 = p0Var.d();
        if (d6 != null && "system".equals(p0Var.b())) {
            switch (d6.hashCode()) {
                case -2135424194:
                    if (d6.equals("app_personalization_view")) {
                        c6 = 22;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1972881700:
                    if (d6.equals("app_installed")) {
                        c6 = 16;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1791094769:
                    if (d6.equals("app_personalization_click")) {
                        c6 = 24;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1676488036:
                    if (d6.equals("we_wk_progress_bar_push_notification_rerender")) {
                        c6 = 25;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1571863175:
                    if (d6.equals("notification_view")) {
                        c6 = '\b';
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1500572364:
                    if (d6.equals("notification_click")) {
                        c6 = 7;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1500566108:
                    if (d6.equals("notification_close")) {
                        c6 = 6;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1408232839:
                    if (d6.equals("push_notification_click")) {
                        c6 = '\n';
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1408226583:
                    if (d6.equals("push_notification_close")) {
                        c6 = 11;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1398970167:
                    if (d6.equals("notification_control_group")) {
                        c6 = '\t';
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1310224610:
                    if (d6.equals("user_update_geo_info")) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1203939164:
                    if (d6.equals("app_personalization_control_group")) {
                        c6 = 23;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1139037360:
                    if (d6.equals("push_notification_received")) {
                        c6 = '\r';
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1038562278:
                    if (d6.equals("we_wk_screen_navigated")) {
                        c6 = 4;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -995801710:
                    if (d6.equals("we_wk_push_notification_rerender")) {
                        c6 = 14;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -876147820:
                    if (d6.equals("push_notification_view")) {
                        c6 = '\f';
                        break;
                    }
                    c6 = 65535;
                    break;
                case -687967635:
                    if (d6.equals("we_wk_page_delay")) {
                        c6 = 19;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -228093336:
                    if (d6.equals("app_crashed")) {
                        c6 = 21;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -217294450:
                    if (d6.equals("user_logged_in")) {
                        c6 = 5;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -96895043:
                    if (d6.equals("user_update")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 170551543:
                    if (d6.equals("user_delete_attributes")) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 503961794:
                    if (d6.equals("push_notification_item_view")) {
                        c6 = 15;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 793481382:
                    if (d6.equals("visitor_new_session")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1220490790:
                    if (d6.equals("app_upgraded")) {
                        c6 = 17;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1555512768:
                    if (d6.equals("we_wk_session_delay")) {
                        c6 = 20;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1853812741:
                    if (d6.equals("user_logged_out")) {
                        c6 = 18;
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            switch (c6) {
                case 0:
                case 1:
                case 2:
                case 3:
                    arrayList.add(WebEngageConstant.d.SESSION_RULE);
                case 4:
                    dVar = WebEngageConstant.d.PAGE_RULE;
                    arrayList.add(dVar);
                    hashMap.put("execution_chain", arrayList);
                    break;
                case 5:
                    arrayList.add(WebEngageConstant.d.SESSION_RULE);
                case 6:
                case 7:
                case '\b':
                case '\t':
                    arrayList.add(WebEngageConstant.d.PAGE_RULE);
                case '\n':
                case 11:
                case '\f':
                case '\r':
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    dVar = WebEngageConstant.d.EVENT_RULE;
                    arrayList.add(dVar);
                    hashMap.put("execution_chain", arrayList);
                    break;
            }
            hashMap.put("event_state_data", p0Var);
            return hashMap;
        }
        dVar = WebEngageConstant.d.EVENT_RULE;
        arrayList.add(dVar);
        hashMap.put("execution_chain", arrayList);
        hashMap.put("event_state_data", p0Var);
        return hashMap;
    }

    public /* synthetic */ d(Context context, a aVar) {
        this(context);
    }

    @Override // com.webengage.sdk.android.m3
    public void a(y3 y3Var, Object obj) {
        Map<String, Object> b6 = b(y3Var, obj);
        if (b6.get("execution_chain") != null) {
            new c(this.f19792a).d(b6);
        }
    }
}
