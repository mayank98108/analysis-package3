package com.webengage.sdk.android.actions.render;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.l1;
import com.webengage.sdk.android.n0;
import com.webengage.sdk.android.u2;
import com.webengage.sdk.android.utils.DataType;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.http.RequestMethod;
import com.webengage.sdk.android.utils.http.RequestObject;
import com.webengage.sdk.android.utils.http.WENetworkUtil;
import com.webengage.sdk.android.y3;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
class e extends com.webengage.sdk.android.a {

    /* renamed from: c, reason: collision with root package name */
    private Context f19680c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f19681d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f19682e;

    /* renamed from: f, reason: collision with root package name */
    private String f19683f;
    private String g;

    /* renamed from: h, reason: collision with root package name */
    private String f19684h;
    private InAppNotificationData i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f19685j;

    /* renamed from: k, reason: collision with root package name */
    private List<Object> f19686k;

    public e(Context context) {
        super(context);
        this.f19680c = null;
        this.f19681d = false;
        this.f19682e = false;
        this.f19683f = null;
        this.g = null;
        this.f19684h = null;
        this.i = null;
        this.f19685j = false;
        this.f19686k = null;
        this.f19680c = context.getApplicationContext();
    }

    private void a(List<Object> list, String str) {
        Object a6;
        Iterator<Object> it = list.iterator();
        while (it.hasNext()) {
            List<Object> list2 = (List) it.next();
            if (list2 != null && list2.size() > 0 && (a6 = u2.b().getFunction("$we_getResolvedData").a(list2)) != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                arrayList.addAll(list2);
                DataHolder.get().a(arrayList, a6);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v6 */
    private String l(String str) {
        String str2;
        String str3;
        ?? r52;
        List<Object> list;
        Map<String, List<Object>> H5 = DataHolder.get().H();
        if (H5 != null && (list = H5.get(str)) != null) {
            a(list, str);
        }
        if (this.f19685j) {
            a(this.f19686k, str);
        }
        Object obj = (Map) DataHolder.get().a(str);
        if (obj == null) {
            obj = new HashMap();
        }
        String str4 = null;
        String str5 = null;
        str4 = null;
        try {
            str2 = (String) DataType.convert(obj, DataType.STRING, true);
        } catch (Exception unused) {
            str2 = null;
        }
        DataHolder.get().a(str, (Object) null);
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/json");
        hashMap.put("Content-Encoding", "gzip");
        new HashMap();
        try {
            Map<String, Object> makeRequest = WENetworkUtil.makeRequest(this.f19680c, new RequestObject.Builder(WebEngageConstant.e.a(WebEngage.get().getWebEngageConfig().getWebEngageKey(), h(), str, d(), "NOTIFICATION-"), RequestMethod.POST, this.f19680c).setCachePolicy(3).setParams(str2).setHeaders(hashMap).build(), true, true);
            if (!makeRequest.containsKey("data") || makeRequest.get("data") == null) {
                Logger.d("WebEngage", "No data found for variation: " + str);
            } else {
                InputStream inputStream = (InputStream) makeRequest.get("data");
                try {
                    str5 = com.webengage.sdk.android.utils.b.a(inputStream);
                    inputStream.close();
                    str4 = str5;
                } catch (Exception e6) {
                    e = e6;
                    String str6 = str5;
                    r52 = inputStream;
                    str3 = str6;
                    if (r52 != 0) {
                        try {
                            r52.close();
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                    }
                    Logger.e("WebEngage", "Error while fetching data for variation " + str + "\n" + e);
                    e.printStackTrace();
                    return str3;
                }
            }
            return str4;
        } catch (Exception e8) {
            e = e8;
            str3 = str4;
            r52 = str4;
        }
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Object obj) {
        if (this.f19681d) {
            try {
                WeakReference<Activity> activity = com.webengage.sdk.android.f.a(this.f19680c).getActivity();
                if (activity != null && activity.get() != null) {
                    String l = l(this.g);
                    if (l == null) {
                        this.f19681d = false;
                        return null;
                    }
                    InAppNotificationData inAppNotificationData = new InAppNotificationData(this.f19683f, this.g, this.f19684h, l, this.f19685j);
                    this.i = inAppNotificationData;
                    JSONObject optJSONObject = inAppNotificationData.getData().optJSONObject("layoutAttributes");
                    boolean optBoolean = optJSONObject.optBoolean("allowLandscape", false);
                    boolean optBoolean2 = optJSONObject.optBoolean("allowPortrait", false);
                    int i = activity.get().getResources().getConfiguration().orientation;
                    if (optJSONObject.isNull("allowPortrait")) {
                        if (!optBoolean && i == 2) {
                            this.f19681d = false;
                            return null;
                        }
                    } else if ((!optBoolean || !optBoolean2) && ((optBoolean2 && i == 2) || (optBoolean && i == 1))) {
                        this.f19681d = false;
                        return null;
                    }
                    if (activity.get() != null && !activity.get().isFinishing()) {
                        InAppNotificationData onInAppNotificationPrepared = a(this.f19680c).onInAppNotificationPrepared(this.f19680c, this.i);
                        if (onInAppNotificationPrepared != null) {
                            this.i = onInAppNotificationPrepared;
                        }
                        InAppNotificationData inAppNotificationData2 = this.i;
                        if (inAppNotificationData2 != null && inAppNotificationData2.shouldRender() && activity.get() != null && !activity.get().isFinishing()) {
                            FragmentManager fragmentManager = activity.get().getFragmentManager();
                            n nVar = new n();
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("fullscreen", (activity.get().getWindow().getAttributes().flags & 1024) != 0);
                            bundle.putParcelable("notificationData", this.i);
                            bundle.putString("baseUrl", DataHolder.get().d());
                            nVar.setArguments(bundle);
                            nVar.setRetainInstance(true);
                            fragmentManager.beginTransaction().add(nVar, "WebEngage").commitAllowingStateLoss();
                        }
                    }
                    this.f19681d = false;
                }
            } catch (Exception e6) {
                b(e6);
                this.f19681d = false;
            }
        }
        return null;
    }

    @Override // com.webengage.sdk.android.a
    public Object e(Map<String, Object> map) {
        boolean z = map.get("action_data") instanceof HashMap;
        Object obj = map.get("action_data");
        if (z) {
            HashMap hashMap = (HashMap) obj;
            this.f19683f = (String) hashMap.get("notificationEncId");
            this.g = (String) hashMap.get("id");
            this.f19684h = (String) hashMap.get("layout");
            if (hashMap.containsKey("tokens")) {
                this.f19686k = (List) hashMap.get("tokens");
            }
            this.f19681d = true;
            if (!TextUtils.isEmpty(this.f19683f) && this.f19683f.startsWith("T_")) {
                this.f19685j = true;
            }
        } else {
            this.f19683f = (String) obj;
            Map<String, String> map2 = o().get(this.f19683f);
            if (map2 != null) {
                String next = map2.keySet().iterator().next();
                this.g = next;
                this.f19684h = map2.get(next);
                this.f19681d = true;
            } else {
                try {
                    Logger.d("WebEngage", "In-app (" + this.f19683f + ") has fallen in control group");
                    this.f19681d = false;
                    this.f19682e = true;
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("experiment_id", this.f19683f);
                    WebEngage.startService(l1.a(y3.f20433c, n0.b("notification_control_group", hashMap2, null, null, this.f19680c), this.f19680c), this.f19680c);
                } catch (Exception unused) {
                }
            }
        }
        return Boolean.valueOf(this.f19681d);
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
        if (this.f19681d || this.f19682e) {
            return;
        }
        DataHolder.get().c(false);
    }
}
