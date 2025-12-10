package com.webengage.sdk.android.utils;

import androidx.camera.camera2.internal.K0;
import androidx.camera.camera2.internal.S;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.g1;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public enum DataType {
    STRING,
    INTEGER,
    LONG,
    DOUBLE,
    BOOLEAN,
    LIST,
    MAP,
    DATE,
    NUMBER,
    UNKNOWN;

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20164a;

        static {
            int[] iArr = new int[DataType.values().length];
            f20164a = iArr;
            try {
                iArr[DataType.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20164a[DataType.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20164a[DataType.LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20164a[DataType.DATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20164a[DataType.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20164a[DataType.INTEGER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20164a[DataType.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20164a[DataType.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20164a[DataType.NUMBER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f20164a[DataType.BOOLEAN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private String f20165a;

        /* renamed from: b, reason: collision with root package name */
        private Object f20166b;

        /* renamed from: c, reason: collision with root package name */
        private List<String> f20167c;

        /* renamed from: d, reason: collision with root package name */
        private String f20168d;

        public b(String str, Object obj) {
            this.f20167c = null;
            this.f20168d = null;
            this.f20165a = str;
            this.f20166b = obj;
            this.f20167c = new ArrayList(2);
            this.f20168d = null;
        }

        public b a(Object obj, String str) {
            this.f20166b = obj;
            this.f20168d = str;
            return this;
        }

        public String b() {
            return this.f20168d;
        }

        public String c() {
            return this.f20165a;
        }

        public String d() {
            if (this.f20167c.size() == 0) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            for (String str : this.f20167c) {
                if (sb.length() != 0) {
                    sb.append(" in key ");
                }
                K0.d(sb, "'", str, "'");
            }
            return sb.toString();
        }

        public b a(Object obj, String str, String str2) {
            this.f20166b = obj;
            this.f20167c.add(0, str);
            this.f20168d = str2;
            return this;
        }

        public void b(String str) {
            this.f20168d = str;
        }

        public Object a() {
            return this.f20166b;
        }

        public void a(String str) {
            this.f20167c.remove(str);
        }
    }

    public static b a(b bVar, int i, boolean z, int i3) {
        int i6;
        String str;
        b bVar2 = bVar;
        switch (a.f20164a[detect(bVar2.a()).ordinal()]) {
            case 1:
                if (z) {
                    return bVar2.a(WebEngageUtils.a(bVar2.a().toString(), i3), null);
                }
                break;
            case 2:
                Map map = (Map) bVar2.a();
                HashMap hashMap = new HashMap();
                for (Map.Entry entry : map.entrySet()) {
                    b a6 = a(bVar2.a(entry.getKey(), null), i, z, 50);
                    String valueOf = String.valueOf(a6.a());
                    bVar2 = a(a6.a(entry.getValue(), valueOf, null), i, z, 1000);
                    String b6 = bVar2.b();
                    if (b6 != null) {
                        Logger.d("WebEngage", bVar2.c() != null ? "Invalid value for key " + bVar2.d() + " in event '" + bVar2.c() + "'\n" + b6 : "Invalid value for key " + bVar2.d() + "\n" + b6);
                        if (i == 3) {
                            bVar2.a(valueOf);
                        }
                    }
                    hashMap.put(valueOf, bVar2.a());
                    bVar2.a(valueOf);
                }
                return bVar2.a(hashMap, null);
            case 3:
                List list = (List) bVar2.a();
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    bVar2 = a(bVar2.a(it.next(), null), i, z, i6);
                    String b7 = bVar2.b();
                    if (b7 != null) {
                        String d6 = bVar2.d();
                        String c6 = bVar2.c();
                        if (c6 == null) {
                            if (d6 != null) {
                                str = "Invalid value for key " + d6 + "\n" + b7;
                                Logger.d("WebEngage", str);
                            }
                            Logger.d("WebEngage", b7);
                        } else if (d6 != null) {
                            StringBuilder b8 = S.b("Invalid value for key ", d6, " in event '", c6, "'\n");
                            b8.append(b7);
                            b7 = b8.toString();
                            Logger.d("WebEngage", b7);
                        } else {
                            str = "Invalid attribute in event '" + c6 + "'\n" + b7;
                            Logger.d("WebEngage", str);
                        }
                        i6 = i == 3 ? 1000 : 1000;
                    }
                    arrayList.add(bVar2.a());
                }
                return bVar2.a(arrayList, null);
            case 4:
                return bVar2.a(new Date(((Date) bVar2.a()).getTime()), null);
            case 5:
            default:
                Object a7 = bVar2.a();
                if (i == 0) {
                    return bVar2.a(a7, null);
                }
                if (i == 1) {
                    return bVar2.a(null, a7 != null ? "Invalid data type '" + a7.getClass().getSimpleName() + "'. Must be one of [String, Number, Boolean, List, Map, Date].\nConverted value to null." : null);
                }
                if (i != 2) {
                    return bVar2.a(String.valueOf(a7), a7 != null ? "Invalid data type '" + a7.getClass().getSimpleName() + "'. Must be one of [String, Number, Boolean, List, Map, Date].\nDiscarded value." : "Value is null.\nDiscarded value");
                }
                if (a7 == null) {
                    bVar2.a(null, "Value is null.");
                    return bVar2;
                }
                bVar2.a(String.valueOf(a7), "Invalid data type '" + a7.getClass().getSimpleName() + "'. Must be one of [String, Number, Boolean, List, Map, Date].\nConverted value to String.");
                return bVar2;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                break;
        }
        bVar2.b(null);
        return bVar2;
    }

    public static Object cloneExternal(Object obj) {
        return cloneExternal(null, obj);
    }

    public static Object cloneInternal(Object obj) {
        return a(obj, false, false, Integer.MAX_VALUE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00fb, code lost:
    
        if (r5 != 4) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object convert(java.lang.Object r4, com.webengage.sdk.android.utils.DataType r5, boolean r6) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.utils.DataType.convert(java.lang.Object, com.webengage.sdk.android.utils.DataType, boolean):java.lang.Object");
    }

    public static DataType detect(Object obj) {
        return obj instanceof Long ? LONG : obj instanceof Integer ? INTEGER : obj instanceof Boolean ? BOOLEAN : obj instanceof String ? STRING : obj instanceof Double ? DOUBLE : obj instanceof List ? LIST : obj instanceof Map ? MAP : obj instanceof Date ? DATE : obj instanceof Number ? NUMBER : UNKNOWN;
    }

    public static boolean isNumber(DataType dataType) {
        return dataType.equals(INTEGER) || dataType.equals(LONG) || dataType.equals(DOUBLE) || dataType.equals(NUMBER);
    }

    public static DataType valueByString(String str) {
        try {
            return valueOf(str.toUpperCase());
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        return name().toLowerCase();
    }

    public static Object cloneExternal(String str, Object obj) {
        b a6 = a(new b(str, obj), 2, true, Integer.MAX_VALUE);
        String b6 = a6.b();
        if (b6 != null) {
            Logger.e("WebEngage", b6);
        }
        return a6.a();
    }

    private static Object a(Object obj, boolean z) {
        DataType detect = detect(obj);
        if (detect != null) {
            switch (a.f20164a[detect.ordinal()]) {
                case 1:
                    String str = (String) obj;
                    return (!z || str.startsWith("~t")) ? str : (str.startsWith("~") || str.startsWith("^") || str.startsWith("`")) ? "~".concat(str) : str;
                case 2:
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : ((Map) obj).entrySet()) {
                        jSONObject.put((String) a(entry.getKey(), z), a(entry.getValue(), z));
                    }
                    return jSONObject;
                case 3:
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = ((List) obj).iterator();
                    while (it.hasNext()) {
                        jSONArray.put(a(it.next(), z));
                    }
                    return jSONArray;
                case 4:
                    SimpleDateFormat simpleDateFormat = z ? new SimpleDateFormat("'~t'yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US) : new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                    return simpleDateFormat.format(obj);
                case 5:
                    return obj instanceof g1 ? a(((g1) obj).toMap(), z) : JSONObject.NULL;
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    return obj;
            }
        }
        if (obj == null) {
            return JSONObject.NULL;
        }
        throw new IllegalArgumentException("Unknown Data Type : " + detect);
    }

    public static Object a(Object obj, boolean z, boolean z6, int i) {
        switch (a.f20164a[detect(obj).ordinal()]) {
            case 1:
                return z6 ? WebEngageUtils.a(obj.toString(), i) : obj;
            case 2:
                HashMap hashMap = new HashMap();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    hashMap.put(a(entry.getKey(), z, z6, 50).toString(), a(entry.getValue(), z, z6, 1000));
                }
                return hashMap;
            case 3:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    arrayList.add(a(it.next(), z, z6, 1000));
                }
                return arrayList;
            case 4:
                return new Date(((Date) obj).getTime());
            case 5:
            default:
                if (z) {
                    return null;
                }
                return obj;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return obj;
        }
    }
}
