package com.webengage.sdk.android;

import android.content.Context;
import com.webengage.sdk.android.utils.DataType;
import com.webengage.sdk.android.utils.http.RequestMethod;
import com.webengage.sdk.android.utils.http.RequestObject;
import com.webengage.sdk.android.utils.http.WENetworkUtil;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
class q3 extends a {

    /* renamed from: c, reason: collision with root package name */
    private Context f20085c;

    /* renamed from: d, reason: collision with root package name */
    private String f20086d;

    /* renamed from: e, reason: collision with root package name */
    private Object f20087e;

    /* renamed from: f, reason: collision with root package name */
    ArrayList<String> f20088f;

    public q3(Context context) {
        super(context);
        this.f20085c = null;
        this.f20086d = null;
        this.f20087e = null;
        this.f20088f = new ArrayList<>();
        this.f20085c = context.getApplicationContext();
    }

    private String a(ArrayList<p0> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return null;
        }
        try {
            return DataType.convert(arrayList, DataType.STRING, true).toString();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Object obj) {
        if (obj != null) {
            String a6 = ((p0) ((ArrayList) this.f20087e).get(0)).a();
            if (q2.d()) {
                RequestObject build = new RequestObject.Builder(this.f20086d, RequestMethod.POST, this.f20085c).setParams(obj).setHeaders(androidx.appcompat.view.a.d("Content-Type", "application/transit+json")).build();
                new HashMap();
                try {
                    return WENetworkUtil.makeRequest(this.f20085c, build, true, false, a6);
                } catch (Exception e6) {
                    Logger.d("WebEngage", "Exception occured at Network utils while Event syncing");
                    e6.printStackTrace();
                }
            }
        }
        return null;
    }

    @Override // com.webengage.sdk.android.a
    public Object e(Map<String, Object> map) {
        this.f20087e = map.get("action_data");
        this.f20086d = (String) map.get("server_url");
        return a((ArrayList<p0>) this.f20087e);
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
        ArrayList arrayList = (ArrayList) this.f20087e;
        ArrayList arrayList2 = new ArrayList();
        if (obj == null) {
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Integer.toString(((p0) it.next()).g().intValue()));
                }
                m0.b(this.f20085c).b(arrayList2);
                return;
            }
            return;
        }
        HashMap hashMap = (HashMap) obj;
        int intValue = ((Integer) hashMap.get("status")).intValue();
        String a6 = ((p0) arrayList.get(0)).a();
        String i = ((p0) arrayList.get(0)).i();
        String h4 = h();
        if (intValue < 200 || intValue >= 400) {
            if (intValue == 401) {
                new ArrayList();
                if (m0.b(this.f20085c).d().booleanValue()) {
                    m0.b(this.f20085c).b(h4);
                    e(a6);
                } else {
                    x.a(this.f20085c).onSecurityException(hashMap);
                }
            }
            if (q2.d()) {
                q2.c(false);
                p2.f20066b.e().a(false);
                p2.f20066b.e().e();
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Integer.toString(((p0) it2.next()).g().intValue()));
            }
            m0.b(this.f20085c).b(arrayList2);
            Logger.d("WebEngage", "Event Logging failed, scheduling next sync");
            if (hashMap.get("exception") != null) {
                Logger.e("WebEngage", "Event sync failed due to Exception: ".concat(String.valueOf(hashMap.get("exception"))), (Throwable) hashMap.get("exception"));
                return;
            }
            return;
        }
        p2.f20066b.e().a(true);
        p2.f20066b.e().f();
        Logger.d("WebEngage", "Events successfully Logged to server, scheduling next sync");
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Integer.toString(((p0) it3.next()).g().intValue()));
        }
        if (hashMap.containsKey("data")) {
            InputStream inputStream = (InputStream) hashMap.get("data");
            try {
                if (inputStream != null) {
                    inputStream.close();
                } else {
                    Logger.d("WebEngage", "Input Stream with invalid data. result -> " + hashMap);
                }
            } catch (IOException e6) {
                e6.printStackTrace();
            }
        } else {
            Logger.d("WebEngage", "result.data is not Available  " + hashMap);
        }
        m0.b(this.f20085c).a((List<String>) arrayList3);
        if (i.equals(h4) || !m0.b(this.f20085c).a(i).booleanValue()) {
            return;
        }
        e(a6);
    }
}
