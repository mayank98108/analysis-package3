package com.webengage.sdk.android;

import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.webengage.sdk.android.utils.WebEngageUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class k4 {
    public static k4 g;

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, Object> f19995a = new HashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private HashMap<String, Object> f19996b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    double f19997c = AudioStats.AUDIO_AMPLITUDE_NONE;

    /* renamed from: d, reason: collision with root package name */
    double f19998d = AudioStats.AUDIO_AMPLITUDE_NONE;

    /* renamed from: e, reason: collision with root package name */
    private boolean f19999e = false;

    /* renamed from: f, reason: collision with root package name */
    HashMap<String, String> f20000f = new HashMap<>();

    private k4() {
    }

    public static synchronized k4 b() {
        synchronized (k4.class) {
            synchronized (k4.class) {
                try {
                    if (g == null) {
                        g = new k4();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return g;
        }
        return g;
    }

    public HashMap<String, String> a(String str, String str2, Map<String, Object> map, boolean z) {
        this.f19999e = false;
        this.f19997c = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.f20000f = new HashMap<>();
        this.f19998d = Double.parseDouble(String.valueOf(Math.abs(str2.hashCode()) % 100));
        if ((!map.containsKey("excludeUCG") && z) || (map.containsKey("excludeUCG") && (map.get("excludeUCG") instanceof Boolean) && !((Boolean) map.get("excludeUCG")).booleanValue())) {
            a();
        }
        if (!this.f19999e) {
            if (!map.containsKey("cgId") || this.f19996b.get((String) map.get("cgId")) == null) {
                a(str, str2, map);
            } else {
                a((String) map.get("cgId"));
            }
        }
        if (!this.f19999e) {
            b(str, str2, map);
        }
        return this.f20000f;
    }

    private void a() {
        String str = "";
        String str2 = str;
        String str3 = str2;
        for (String str4 : this.f19995a.keySet()) {
            if (this.f19995a.get(str4) != null) {
                HashMap hashMap = (HashMap) this.f19995a.get(str4);
                List<List<Integer>> b6 = b((String) hashMap.get("range"));
                str2 = (String) hashMap.get("name");
                if (TextUtils.isEmpty(str2)) {
                    str2 = "UNIVERSAL";
                }
                for (List<Integer> list : b6) {
                    this.f19997c += (list.get(1).intValue() - list.get(0).intValue()) + 1;
                    if (this.f19998d >= list.get(0).intValue() && this.f19998d < list.get(1).intValue()) {
                        str3 = list.toString();
                        str = str4;
                    }
                }
            }
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f20000f.put("attribution_type", str2);
        this.f20000f.put("cg_id", str);
        this.f20000f.put("cg_range", str3);
        this.f20000f.put("bucket_value", this.f19998d + "");
        this.f20000f.put("size", this.f19997c + "");
        this.f19999e = true;
    }

    private List<List<Integer>> b(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null && !str.isEmpty()) {
            for (String str2 : str.replace(",[", ";").replace("[", "").replace("]", "").split(";")) {
                String[] split = str2.split(",");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(Integer.parseInt(split[0])));
                arrayList2.add(Integer.valueOf(Integer.parseInt(split[1])));
                arrayList.add(arrayList2);
            }
        }
        return arrayList;
    }

    private void a(String str) {
        if (this.f19996b.get(str) != null) {
            HashMap hashMap = (HashMap) this.f19996b.get(str);
            List<List<Integer>> b6 = b((String) hashMap.get("range"));
            String str2 = (String) hashMap.get("name");
            boolean z = false;
            String str3 = "";
            for (List<Integer> list : b6) {
                this.f19997c += (list.get(1).intValue() - list.get(0).intValue()) + 1;
                if (this.f19998d >= list.get(0).intValue() && this.f19998d < list.get(1).intValue()) {
                    str3 = list.toString();
                    z = true;
                }
            }
            if (z) {
                this.f20000f.put("attribution_type", str2);
                this.f20000f.put("cg_id", str);
                this.f20000f.put("bucket_value", this.f19998d + "");
                this.f20000f.put("cg_range", str3);
                this.f20000f.put("size", this.f19997c + "");
                this.f19999e = true;
            }
        }
    }

    private void b(String str, String str2, Map<String, Object> map) {
        if (map != null) {
            if (map.get("journeyId") != null) {
                str = (String) map.get("journeyId");
            }
            double a6 = WebEngageUtils.a(str, str2);
            List list = (List) map.get("variations");
            if (list != null) {
                double d6 = AudioStats.AUDIO_AMPLITUDE_NONE;
                for (int i = 0; i < list.size(); i++) {
                    Map map2 = (Map) list.get(i);
                    if (map2 != null) {
                        double doubleValue = map2.get("sampling") == null ? 100.0d : ((Double) map2.get("sampling")).doubleValue();
                        if (a6 >= d6 && a6 < d6 + doubleValue) {
                            this.f20000f.put("variationId", (String) map2.get("id"));
                            return;
                        }
                        d6 += doubleValue;
                    }
                }
            }
        }
    }

    private void a(String str, String str2, Map<String, Object> map) {
        if (map != null) {
            if (map.get("journeyId") != null) {
                str = (String) map.get("journeyId");
            }
            double a6 = WebEngageUtils.a(str, str2);
            if (map.containsKey("controlGroup")) {
                long longValue = ((Long) map.get("controlGroup")).longValue();
                if (longValue <= 0 || a6 <= 100 - longValue) {
                    return;
                }
                this.f20000f.put("bucket_value", a6 + "");
                this.f20000f.put("size", longValue + "");
                this.f19999e = true;
            }
        }
    }

    public void b(HashMap<String, Object> hashMap) {
        this.f19995a = hashMap;
    }

    public void a(HashMap<String, Object> hashMap) {
        this.f19996b = hashMap;
    }
}
