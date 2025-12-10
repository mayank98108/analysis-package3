package com.webengage.sdk.android;

import android.content.Context;
import com.mobile.gro247.utility.restservice.RESTServiceFilePath;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.WebEngageUtils;
import com.webengage.sdk.android.utils.http.RequestMethod;
import com.webengage.sdk.android.utils.http.RequestObject;
import com.webengage.sdk.android.utils.http.WENetworkUtil;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import okhttp3.internal.ws.RealWebSocket;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class i2 extends a {

    /* renamed from: c, reason: collision with root package name */
    private Context f19962c;

    public i2(Context context) {
        super(context);
        this.f19962c = context;
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Object obj) {
        Map<String, Object> map;
        JSONObject optJSONObject;
        try {
            map = WENetworkUtil.makeRequest(this.f19962c, (RequestObject) obj, true, true);
        } catch (Exception e6) {
            e6.printStackTrace();
            map = null;
        }
        InputStream inputStream = (InputStream) map.get("data");
        try {
            if (((Integer) map.get("status")).intValue() == 200) {
                JSONObject jSONObject = new JSONObject(com.webengage.sdk.android.utils.b.a(inputStream));
                if ("success".equals(jSONObject.optString("status", "")) && (optJSONObject = jSONObject.optJSONObject("data")) != null && optJSONObject != JSONObject.NULL) {
                    a(optJSONObject.optLong("next", 180L) * RealWebSocket.CANCEL_AFTER_CLOSE_MILLIS);
                    JSONArray optJSONArray = optJSONObject.optJSONArray("pushPayloads");
                    if (optJSONArray != null && optJSONArray.length() > 0) {
                        for (int i = 0; i < optJSONArray.length(); i++) {
                            JSONObject jSONObject2 = optJSONArray.getJSONObject(i);
                            JSONObject jSONObject3 = jSONObject2.getJSONObject("message_data");
                            if (!jSONObject3.has("amplified")) {
                                jSONObject3.put("amplified", true);
                            }
                            HashMap hashMap = new HashMap();
                            hashMap.put(RESTServiceFilePath.SOURCE, jSONObject2.getString(RESTServiceFilePath.SOURCE));
                            hashMap.put("message_action", jSONObject2.getString("message_action"));
                            hashMap.put("message_data", String.valueOf(jSONObject3));
                            o3.a(this.f19962c).a(y3.f20434d, WebEngageUtils.c(hashMap));
                        }
                    }
                }
                inputStream.close();
            }
        } catch (Exception e7) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e8) {
                    e8.printStackTrace();
                }
            }
            Logger.e("WebEngage", "Exception while parsing push amplification data", e7);
            b(e7);
        }
        return null;
    }

    @Override // com.webengage.sdk.android.a
    public Object e(Map<String, Object> map) {
        String a6 = WebEngageConstant.e.a(WebEngage.get().getWebEngageConfig().getWebEngageKey(), h(), d());
        return new RequestObject.Builder(a6, RequestMethod.GET, this.f19962c).setCachePolicy(3).setHeaders(new HashMap()).build();
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
    }
}
