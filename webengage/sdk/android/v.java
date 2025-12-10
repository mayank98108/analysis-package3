package com.webengage.sdk.android;

import android.content.res.Resources;
import android.graphics.Color;
import android.util.TypedValue;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.webengage.sdk.android.f3;
import com.webengage.sdk.android.j3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    private static final float f20299a = Resources.getSystem().getDisplayMetrics().densityDpi / 160;

    public class a implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Float f20300a;

        public a(Float f6) {
            this.f20300a = f6;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            return f3Var.b(new j3(this.f20300a.floatValue(), j3.a.EM));
        }
    }

    public interface a0 {
        boolean a(org.htmlcleaner.v vVar);
    }

    public class b implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ j3 f20301a;

        public b(j3 j3Var) {
            this.f20301a = j3Var;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            return f3Var.d(this.f20301a);
        }
    }

    public class c implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ j3 f20302a;

        public c(j3 j3Var) {
            this.f20302a = j3Var;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            return f3Var.c(this.f20302a);
        }
    }

    public class d implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ j3 f20303a;

        public d(j3 j3Var) {
            this.f20303a = j3Var;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            return f3Var.g(this.f20303a);
        }
    }

    public class e implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ j3 f20304a;

        public e(j3 j3Var) {
            this.f20304a = j3Var;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            return f3Var.e(this.f20304a);
        }
    }

    public class f implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ j3 f20305a;

        public f(j3 j3Var) {
            this.f20305a = j3Var;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            return f3Var.f(this.f20305a);
        }
    }

    public class g implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ j3 f20306a;

        public g(j3 j3Var) {
            this.f20306a = j3Var;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            return f3Var.h(this.f20306a);
        }
    }

    public class h implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ f3.b f20307a;

        public h(f3.b bVar) {
            this.f20307a = bVar;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            return f3Var.a(this.f20307a);
        }
    }

    public class i implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ f3.a f20308a;

        public i(f3.a aVar) {
            this.f20308a = aVar;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            return f3Var.a(this.f20308a);
        }
    }

    public class j implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Integer f20309a;

        public j(Integer num) {
            this.f20309a = num;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            return f3Var.b(this.f20309a);
        }
    }

    public class k implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Integer f20310a;

        public k(Integer num) {
            this.f20310a = num;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            return f3Var.c(this.f20310a);
        }
    }

    public class l implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ j3 f20311a;

        public l(j3 j3Var) {
            this.f20311a = j3Var;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            return f3Var.a(this.f20311a);
        }
    }

    public class m implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Integer f20312a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ j3 f20313b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ f3.a f20314c;

        public m(Integer num, j3 j3Var, f3.a aVar) {
            this.f20312a = num;
            this.f20313b = j3Var;
            this.f20314c = aVar;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            Integer num = this.f20312a;
            if (num != null) {
                f3Var = f3Var.b(num);
            }
            j3 j3Var = this.f20313b;
            if (j3Var != null) {
                f3Var = f3Var.a(j3Var);
            }
            f3.a aVar = this.f20314c;
            return aVar != null ? f3Var.a(aVar) : f3Var;
        }
    }

    public class n implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ j3 f20315a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ j3 f20316b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ j3 f20317c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ j3 f20318d;

        public n(j3 j3Var, j3 j3Var2, j3 j3Var3, j3 j3Var4) {
            this.f20315a = j3Var;
            this.f20316b = j3Var2;
            this.f20317c = j3Var3;
            this.f20318d = j3Var4;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            j3 j3Var = this.f20315a;
            if (j3Var != null) {
                f3Var = f3Var.d(j3Var);
            }
            j3 j3Var2 = this.f20316b;
            if (j3Var2 != null) {
                f3Var = f3Var.g(j3Var2);
            }
            j3 j3Var3 = this.f20317c;
            if (j3Var3 != null) {
                f3Var = f3Var.e(j3Var3);
            }
            j3 j3Var4 = this.f20318d;
            return j3Var4 != null ? f3Var.f(j3Var4) : f3Var;
        }
    }

    public class o implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Integer f20319a;

        public o(Integer num) {
            this.f20319a = num;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            return f3Var.c(this.f20319a);
        }
    }

    public class p implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Integer f20320a;

        public p(Integer num) {
            this.f20320a = num;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            return f3Var.a(this.f20320a);
        }
    }

    public class q implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ f3.e f20321a;

        public q(f3.e eVar) {
            this.f20321a = eVar;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            return f3Var.a(this.f20321a);
        }
    }

    public class r implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ f3.f f20322a;

        public r(f3.f fVar) {
            this.f20322a = fVar;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            return f3Var.a(this.f20322a);
        }
    }

    public class s implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ f3.d f20323a;

        public s(f3.d dVar) {
            this.f20323a = dVar;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            return f3Var.a(this.f20323a);
        }
    }

    public class t implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ f3.c f20324a;

        public t(f3.c cVar) {
            this.f20324a = cVar;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            return f3Var.a(this.f20324a);
        }
    }

    public class u implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20325a;

        public u(String str) {
            this.f20325a = str;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            return f3Var.a(f1Var.b(this.f20325a));
        }
    }

    /* renamed from: com.webengage.sdk.android.v$v, reason: collision with other inner class name */
    public class C0181v implements y {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ j3 f20326a;

        public C0181v(j3 j3Var) {
            this.f20326a = j3Var;
        }

        @Override // com.webengage.sdk.android.v.y
        public f3 a(f3 f3Var, f1 f1Var) {
            return f3Var.b(this.f20326a);
        }
    }

    public static class w implements a0 {

        /* renamed from: a, reason: collision with root package name */
        private String f20327a;

        /* renamed from: b, reason: collision with root package name */
        private String f20328b;

        private w(String str) {
            String[] split = str.split("\\.");
            if (split.length == 2) {
                this.f20327a = split[0];
                this.f20328b = split[1];
            }
        }

        @Override // com.webengage.sdk.android.v.a0
        public boolean a(org.htmlcleaner.v vVar) {
            String f6;
            if (vVar == null) {
                return false;
            }
            String str = this.f20327a;
            return (str == null || str.length() <= 0 || this.f20327a.equals(vVar.c())) && (f6 = vVar.f("class")) != null && f6.equals(this.f20328b);
        }

        public /* synthetic */ w(String str, k kVar) {
            this(str);
        }
    }

    public static class x implements a0 {

        /* renamed from: a, reason: collision with root package name */
        private final String f20329a;

        private x(String str) {
            this.f20329a = str.substring(1);
        }

        @Override // com.webengage.sdk.android.v.a0
        public boolean a(org.htmlcleaner.v vVar) {
            String f6;
            return (vVar == null || (f6 = vVar.f("id")) == null || !f6.equals(this.f20329a)) ? false : true;
        }

        public /* synthetic */ x(String str, k kVar) {
            this(str);
        }
    }

    public interface y {
        f3 a(f3 f3Var, f1 f1Var);
    }

    public static class z implements a0 {

        /* renamed from: a, reason: collision with root package name */
        private final String f20330a;

        private z(String str) {
            this.f20330a = str.trim();
        }

        @Override // com.webengage.sdk.android.v.a0
        public boolean a(org.htmlcleaner.v vVar) {
            return vVar != null && this.f20330a.equalsIgnoreCase(vVar.c());
        }

        public /* synthetic */ z(String str, k kVar) {
            this(str);
        }
    }

    private static float a(int i3) {
        if (i3 == 1) {
            return 0.6f;
        }
        if (i3 == 2) {
            return 0.8f;
        }
        if (i3 == 4) {
            return 1.2f;
        }
        if (i3 == 5) {
            return 1.4f;
        }
        if (i3 != 6) {
            return i3 != 7 ? 1.0f : 1.8f;
        }
        return 1.6f;
    }

    private static y b(String str) {
        Integer num = null;
        f3.a aVar = null;
        j3 j3Var = null;
        for (String str2 : str.split("\\s")) {
            if (j3Var != null || (j3Var = j3.a(str2)) == null) {
                if (num == null) {
                    try {
                        num = c(str2);
                    } catch (IllegalArgumentException unused) {
                    }
                }
                if (aVar == null) {
                    try {
                        aVar = f3.a.valueOf(str2.toUpperCase());
                    } catch (IllegalArgumentException unused2) {
                    }
                }
            }
        }
        return new m(num, j3Var, aVar);
    }

    public static Integer c(String str) {
        if (str.length() == 4 && str.startsWith("#")) {
            StringBuilder sb = new StringBuilder("#");
            for (int i3 = 1; i3 < str.length(); i3++) {
                sb.append(str.charAt(i3));
                sb.append(str.charAt(i3));
            }
            str = sb.toString();
        }
        return Integer.valueOf(Color.parseColor(str));
    }

    private static y d(String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String[] split = str.split("\\s");
        if (split.length != 1) {
            if (split.length == 2) {
                str3 = split[0];
                str2 = split[1];
                str5 = str2;
                str4 = str3;
            } else if (split.length == 3) {
                str3 = split[0];
                str5 = split[1];
                str4 = split[2];
                str2 = str5;
            } else if (split.length == 4) {
                str3 = split[0];
                String str6 = split[1];
                str4 = split[2];
                str5 = split[3];
                str2 = str6;
            } else {
                str2 = "";
            }
            return new n(j3.a(str4), j3.a(str3), j3.a(str5), j3.a(str2));
        }
        str2 = split[0];
        str3 = str2;
        str5 = str3;
        str4 = str5;
        return new n(j3.a(str4), j3.a(str3), j3.a(str5), j3.a(str2));
    }

    private static int a(Float f6) {
        return (int) TypedValue.applyDimension(2, f6.floatValue(), Resources.getSystem().getDisplayMetrics());
    }

    private static int a(int[] iArr) {
        return Color.rgb(iArr[0], iArr[1], iArr[2]);
    }

    public static b0 a(s2 s2Var, f1 f1Var) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<y2> it = s2Var.b().iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        f3 f3Var = new f3();
        for (h2 h2Var : s2Var.a()) {
            y a6 = a(h2Var.a(), h2Var.b());
            if (a6 != null) {
                arrayList2.add(a6);
                f3Var = a6.a(f3Var, f1Var);
            }
        }
        return new b0(f1Var, arrayList, arrayList2, s2Var.toString());
    }

    private static a0 a(String str) {
        k kVar = null;
        return str.indexOf(46) != -1 ? new w(str, kVar) : str.startsWith("#") ? new x(str, kVar) : new z(str, kVar);
    }

    public static y a(String str, String str2) {
        StringBuilder sb;
        j3 a6;
        j3 a7;
        j3 a8;
        j3 a9;
        j3 a10;
        j3 a11;
        if (TypedValues.Custom.S_COLOR.equals(str)) {
            try {
                if (!str2.contains("rgb")) {
                    return new o(c(str2));
                }
                String[] split = str2.replaceAll(" ", "").replace("rgb(", "").replace(")", "").split(",");
                int[] iArr = new int[3];
                for (int i3 = 0; i3 < split.length; i3++) {
                    iArr[i3] = Integer.parseInt(split[i3]);
                }
                return new k(Integer.valueOf(a(iArr)));
            } catch (IllegalArgumentException unused) {
                sb = new StringBuilder("Can't parse colour definition: ");
            }
        } else if ("background-color".equals(str)) {
            try {
                return new p(c(str2));
            } catch (IllegalArgumentException unused2) {
                sb = new StringBuilder("Can't parse colour definition: ");
            }
        } else if ("align".equals(str) || "text-align".equals(str)) {
            try {
                return new q(f3.e.valueOf(str2.toUpperCase()));
            } catch (IllegalArgumentException unused3) {
                sb = new StringBuilder("Can't parse alignment: ");
            }
        } else if ("text-decoration".equals(str)) {
            try {
                return new r(f3.f.valueOf((str2.equals("line-through") ? "linethrough" : str2).toUpperCase()));
            } catch (IllegalArgumentException unused4) {
                sb = new StringBuilder("Can't parse alignment: ");
            }
        } else if ("font-weight".equals(str)) {
            try {
                return new s(f3.d.valueOf(str2.toUpperCase()));
            } catch (IllegalArgumentException unused5) {
                sb = new StringBuilder("Can't parse font-weight: ");
            }
        } else if ("font-style".equals(str)) {
            try {
                return new t(f3.c.valueOf(str2.toUpperCase()));
            } catch (IllegalArgumentException unused6) {
                sb = new StringBuilder("Can't parse font-style: ");
            }
        } else {
            if ("font-family".equals(str)) {
                return new u(str2);
            }
            if ("font-size".equals(str)) {
                j3 a12 = j3.a(str2);
                if (a12 != null) {
                    if (a12.c().equals(j3.a.PX)) {
                        a12.a(Integer.valueOf((int) (a12.b() * f20299a)));
                    }
                    if (a12.c().equals(j3.a.PT)) {
                        a12.a(Integer.valueOf(a(Float.valueOf(a12.b()))));
                    }
                    return new C0181v(a12);
                }
                try {
                    return new a(Float.valueOf(a(Integer.parseInt(str2))));
                } catch (NumberFormatException unused7) {
                    sb = new StringBuilder("Can't parse font-size: ");
                }
            } else {
                if ("margin-bottom".equals(str) && (a11 = j3.a(str2)) != null) {
                    return new b(a11);
                }
                if ("line-height".equals(str) && (a10 = j3.a(str2)) != null) {
                    return new c(a10);
                }
                if ("margin-top".equals(str) && (a9 = j3.a(str2)) != null) {
                    return new d(a9);
                }
                if ("margin-left".equals(str) && (a8 = j3.a(str2)) != null) {
                    return new e(a8);
                }
                if ("margin-right".equals(str) && (a7 = j3.a(str2)) != null) {
                    return new f(a7);
                }
                if ("margin".equals(str)) {
                    return d(str2);
                }
                if ("text-indent".equals(str) && (a6 = j3.a(str2)) != null) {
                    return new g(a6);
                }
                if ("display".equals(str)) {
                    try {
                        return new h(f3.b.valueOf(str2.toUpperCase()));
                    } catch (IllegalArgumentException unused8) {
                        sb = new StringBuilder("Can't parse display-value: ");
                    }
                } else if ("border-style".equals(str)) {
                    try {
                        return new i(f3.a.valueOf(str2.toUpperCase()));
                    } catch (IllegalArgumentException unused9) {
                        sb = new StringBuilder("Could not parse border-style ");
                    }
                } else if ("border-color".equals(str)) {
                    try {
                        return new j(c(str2));
                    } catch (IllegalArgumentException unused10) {
                        sb = new StringBuilder("Could not parse border-color ");
                    }
                } else {
                    if (!"border-width".equals(str)) {
                        if ("border".equals(str)) {
                            return b(str2);
                        }
                        return null;
                    }
                    j3 a13 = j3.a(str2);
                    if (a13 != null) {
                        return new l(a13);
                    }
                    sb = new StringBuilder("Could not parse border-color ");
                }
            }
        }
        sb.append(str2);
        Logger.e("WebEngage", sb.toString());
        return null;
    }

    public static List<a0> a(y2 y2Var) {
        ArrayList arrayList = new ArrayList();
        String[] split = y2Var.toString().split("\\s");
        for (int length = split.length - 1; length >= 0; length--) {
            arrayList.add(a(split[length]));
        }
        return arrayList;
    }
}
