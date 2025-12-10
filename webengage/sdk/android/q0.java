package com.webengage.sdk.android;

import android.content.Context;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mobile.gro247.utility.restservice.RESTServiceFilePath;
import com.mobile.gro247.utility.unbox.UnBoxRESTServiceFilePath;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.WebEngageUtils;
import com.webengage.sdk.android.utils.http.RequestMethod;
import com.webengage.sdk.android.utils.http.RequestObject;
import com.webengage.sdk.android.utils.http.WENetworkUtil;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class q0 extends a {

    /* renamed from: c, reason: collision with root package name */
    private Context f20076c;

    public q0(Context context) {
        super(context);
        this.f20076c = null;
        this.f20076c = context.getApplicationContext();
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Object obj) {
        try {
            Exception exc = (Exception) ((Map) obj).get("action_data");
            HashMap hashMap = new HashMap();
            hashMap.put("sdk_id", Integer.toString(2));
            hashMap.put("luid", h());
            if (!d().isEmpty()) {
                hashMap.put("cuid", d());
            }
            hashMap.put(RESTServiceFilePath.SOURCE, "webengage");
            hashMap.put(NotificationCompat.CATEGORY_EVENT, URLEncoder.encode(exc.getClass().getSimpleName(), "UTF-8"));
            hashMap.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "exception");
            hashMap.put("category", WebEngage.get().getWebEngageConfig().getWebEngageKey());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(UnBoxRESTServiceFilePath.VERSION, WebEngage.get().getWebEngageConfig().getWebEngageVersion());
            jSONObject.put("text", Log.getStackTraceString(exc));
            hashMap.put("data", URLEncoder.encode(jSONObject.toString(), "UTF-8"));
            WENetworkUtil.makeRequest(this.f20076c, new RequestObject.Builder(WebEngageConstant.e.EXCEPTION_END_POINT.toString() + "/?" + WebEngageUtils.b(hashMap), RequestMethod.GET, this.f20076c).setHeaders(new HashMap()).build(), false, true);
            StringBuilder sb = new StringBuilder("Exception Logged: ");
            sb.append(Log.getStackTraceString(exc));
            Logger.e("WebEngage", sb.toString());
            return null;
        } catch (Exception e6) {
            e6.printStackTrace();
            return null;
        }
    }

    @Override // com.webengage.sdk.android.a
    public Object e(Map<String, Object> map) {
        return map;
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
    }
}
