package com.webengage.sdk.android;

import android.graphics.Paint;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.mobile.gro247.utility.graphql.GraphQLSchema;
import com.webengage.sdk.android.f3;
import com.webengage.sdk.android.j3;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.StringTokenizer;
import org.htmlcleaner.HtmlCleanerException;
import org.htmlcleaner.OptionalOutput;

/* loaded from: classes4.dex */
public class f1 {

    /* renamed from: k, reason: collision with root package name */
    public static int f19850k = 5;
    public static int l = 3;

    /* renamed from: m, reason: collision with root package name */
    public static int f19851m = 10;
    private static final Map<String, String> n;

    /* renamed from: a, reason: collision with root package name */
    private Map<String, u3> f19852a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f19853b;

    /* renamed from: c, reason: collision with root package name */
    private org.htmlcleaner.n f19854c;

    /* renamed from: d, reason: collision with root package name */
    private x0 f19855d;

    /* renamed from: e, reason: collision with root package name */
    private int f19856e;

    /* renamed from: f, reason: collision with root package name */
    private int f19857f;
    private float g;

    /* renamed from: h, reason: collision with root package name */
    private Boolean f19858h;
    private boolean i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f19859j;

    public interface a {
        boolean a();
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        n = linkedHashMap;
        linkedHashMap.put("\r\n", "\n");
        linkedHashMap.put("\r", "\n");
        linkedHashMap.put("\n", "<br>");
        linkedHashMap.put("&gt;", ">");
        linkedHashMap.put("&lt;", "<");
        linkedHashMap.put("&bull;", "•");
        linkedHashMap.put("&#39;", "'");
        linkedHashMap.put("&euro;", "€");
        linkedHashMap.put("&#36;", "$");
        linkedHashMap.put("&nbsp;", " ");
        linkedHashMap.put("&rsquo;", "'");
        linkedHashMap.put("&lsquo;", "'");
        linkedHashMap.put("&ldquo;", "\"");
        linkedHashMap.put("&rdquo;", "\"");
        linkedHashMap.put("&ndash;", "-");
        linkedHashMap.put("&#95;", "_");
        linkedHashMap.put("&copy;", "&#169;");
        linkedHashMap.put("&divide;", "&#247;");
        linkedHashMap.put("&micro;", "&#181;");
        linkedHashMap.put("&middot;", "&#183;");
        linkedHashMap.put("&para;", "&#182;");
        linkedHashMap.put("&plusmn;", "&#177;");
        linkedHashMap.put("&reg;", "&#174;");
        linkedHashMap.put("&sect;", "&#167;");
        linkedHashMap.put("&trade;", "&#153;");
        linkedHashMap.put("&yen;", "&#165;");
        linkedHashMap.put("&pound;", "£");
        linkedHashMap.put("&raquo;", ">>");
        linkedHashMap.put("&laquo;", "<<");
        linkedHashMap.put("&hellip;", "...");
        linkedHashMap.put("&agrave;", "à");
        linkedHashMap.put("&egrave;", "è");
        linkedHashMap.put("&igrave;", "ì");
        linkedHashMap.put("&ograve;", "ò");
        linkedHashMap.put("&ugrave;", "ù");
        linkedHashMap.put("&aacute;", "á");
        linkedHashMap.put("&eacute;", "é");
        linkedHashMap.put("&iacute;", "í");
        linkedHashMap.put("&oacute;", "ó");
        linkedHashMap.put("&uacute;", "ú");
        linkedHashMap.put("&Agrave;", "À");
        linkedHashMap.put("&Egrave;", "È");
        linkedHashMap.put("&Igrave;", "Ì");
        linkedHashMap.put("&Ograve;", "Ò");
        linkedHashMap.put("&Ugrave;", "Ù");
        linkedHashMap.put("&Aacute;", "Á");
        linkedHashMap.put("&Eacute;", "É");
        linkedHashMap.put("&Iacute;", "Í");
        linkedHashMap.put("&Oacute;", "Ó");
        linkedHashMap.put("&Uacute;", "Ú");
        linkedHashMap.put("<h1>", "<h1 style=\"font-weight:bold\">");
        linkedHashMap.put("<h2>", "<h2 style=\"font-weight:bold\">");
    }

    public f1(int i, float f6) {
        this(a(), new s3(), i, f6);
    }

    private void g() {
        u3 k3Var = new k3(new f3().a(f3.c.ITALIC));
        a("i", k3Var);
        a("em", k3Var);
        a("cite", k3Var);
        a("dfn", k3Var);
        u3 k3Var2 = new k3(new f3().a(f3.d.BOLD));
        a("b", k3Var2);
        a("bold", k3Var2);
        a("strong", k3Var2);
        a("u", new b4());
        f3 f3Var = new f3();
        j3.a aVar = j3.a.EM;
        a("blockquote", new k3(f3Var.e(new j3(2.0f, aVar))));
        f3 f3Var2 = new f3();
        f3.b bVar = f3.b.BLOCK;
        u3 pVar = new p(a(new k3(f3Var2.a(bVar))));
        a("ul", pVar);
        a("ol", pVar);
        u3 a6 = a(new x1());
        a("tt", a6);
        a(GraphQLSchema.CODE, a6);
        a("style", new i3());
        u3 a2Var = new a2(1, a(new k3()));
        a("br", a2Var);
        a("br/", a2Var);
        f3.a valueOf = f3.a.valueOf("solid".toUpperCase());
        a("hr", new d1(a(new k3(new f3().a(bVar)))));
        u3 pVar2 = new p(a(new k3(new f3().a(bVar).d(new j3(4)).a(valueOf).b(Integer.valueOf(this.f19856e)))));
        f3 d6 = new f3().a(f3.b.INLINE).d(new j3(1.0f, aVar));
        u3 pVar3 = new p(a(new k3(d6)));
        a("p", pVar2);
        a("div", pVar2);
        a("span", pVar3);
        t3 t3Var = new t3();
        t3Var.a(this.g * 0.83f);
        t3Var.a(this.f19857f);
        Boolean bool = this.f19858h;
        if (bool != null) {
            t3Var.a(bool.booleanValue());
        }
        a("table", t3Var);
        a("h1", a(new c1(2.0f, 0.5f)));
        a("h2", a(new c1(1.5f, 0.6f)));
        a("h3", a(new c1(1.17f, 0.7f)));
        a("h4", a(new c1(1.12f, 0.8f)));
        a("h5", a(new c1(0.83f, 0.9f)));
        a("h6", a(new c1(0.75f, 1.0f)));
        a("pre", new g2());
        a("big", new k3(new f3().b(new j3(1.25f, aVar))));
        a("small", new k3(new f3().b(new j3(0.8f, aVar))));
        a("sub", new l3());
        a("sup", new p3());
        a("center", new k3(new f3().a(f3.e.CENTER)));
        a("li", new p1(a(new k3(d6))));
        a("a", new o1());
        a("font", new w0());
    }

    public Spannable a(org.htmlcleaner.v vVar, a aVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        b3 b3Var = new b3();
        a(spannableStringBuilder, vVar, b3Var, aVar);
        b3Var.a(this, spannableStringBuilder);
        return spannableStringBuilder;
    }

    public u0 b(String str) {
        return this.f19855d.a(str);
    }

    public float c() {
        return this.g;
    }

    public boolean d() {
        return this.i;
    }

    public boolean e() {
        return this.f19853b;
    }

    public boolean f() {
        return this.f19859j;
    }

    public f1(org.htmlcleaner.n nVar, x0 x0Var, int i, float f6) {
        this.f19853b = false;
        this.f19858h = null;
        this.i = true;
        this.f19859j = true;
        a(nVar, x0Var);
        b(i);
        b(f6);
        a(f6);
        g();
    }

    private static k3 a(k3 k3Var) {
        return new g3(new d(k3Var));
    }

    public static String c(String str) {
        if (str == null) {
            return null;
        }
        for (Map.Entry<String, String> entry : n.entrySet()) {
            str = str.replace(entry.getKey(), entry.getValue()).replace(entry.getKey().toUpperCase(), entry.getValue());
        }
        return str;
    }

    public x0 b() {
        return this.f19855d;
    }

    private void a(float f6) {
        Paint paint = new Paint();
        paint.setTextSize(f6);
        f19850k = Math.round(paint.measureText("4."));
        l = Math.round(paint.measureText("•"));
        f19851m = Math.round(paint.measureText(" "));
    }

    public void b(float f6) {
        this.g = f6;
    }

    public void a(int i) {
        this.f19856e = i;
    }

    public void b(int i) {
        this.f19857f = i;
    }

    private void a(SpannableStringBuilder spannableStringBuilder, Object obj, b3 b3Var, a aVar) {
        a(aVar);
        String a6 = w3.a(((org.htmlcleaner.j) obj).b(), true);
        if (e()) {
            a6 = a6.replace((char) 160, ' ');
        }
        if (a6.length() > 0) {
            spannableStringBuilder.append((CharSequence) a6);
        }
    }

    private void a(a aVar) {
        if (aVar != null && aVar.a()) {
            throw new f2();
        }
    }

    public void a(String str, u3 u3Var) {
        this.f19852a.put(str, u3Var);
        u3Var.a(this);
    }

    private void a(org.htmlcleaner.n nVar, x0 x0Var) {
        this.f19852a = new HashMap();
        this.f19854c = nVar;
        this.f19855d = x0Var;
    }

    private static org.htmlcleaner.n a() {
        org.htmlcleaner.n nVar = new org.htmlcleaner.n();
        org.htmlcleaner.g gVar = new org.htmlcleaner.g();
        org.htmlcleaner.h hVar = new org.htmlcleaner.h();
        HashMap hashMap = new HashMap();
        hVar.f22244a = hashMap;
        hVar.f22245b = new org.htmlcleaner.y();
        gVar.f22242k = hVar;
        gVar.f22243m = new HashSet();
        HashSet hashSet = new HashSet();
        gVar.n = hashSet;
        gVar.f22235b = Arrays.asList("script,style".toLowerCase().split(","));
        gVar.f22236c = OptionalOutput.alwaysOutput;
        gVar.f22237d = true;
        gVar.f22239f = true;
        gVar.g = true;
        gVar.i = true;
        gVar.f22241j = "=";
        HashSet hashSet2 = gVar.f22243m;
        hashSet2.clear();
        p5.b bVar = p5.b.f22817a;
        hashSet2.add(bVar);
        hashSet.clear();
        gVar.f22238e = "self";
        hashMap.clear();
        HashSet hashSet3 = gVar.f22243m;
        hashSet3.clear();
        hashSet3.add(bVar);
        org.htmlcleaner.m mVar = org.htmlcleaner.m.f22254b;
        gVar.f22234a = mVar;
        gVar.l = new ArrayList();
        gVar.f22240h = true;
        nVar.f22256a = gVar;
        if (gVar.f22234a == null) {
            gVar.f22234a = mVar;
        }
        gVar.f22240h = true;
        gVar.f22239f = true;
        HashSet hashSet4 = gVar.f22243m;
        hashSet4.clear();
        hashSet4.add(bVar);
        HashSet hashSet5 = gVar.f22243m;
        StringTokenizer stringTokenizer = new StringTokenizer("script,title", ",");
        while (stringTokenizer.hasMoreTokens()) {
            String lowerCase = stringTokenizer.nextToken().trim().toLowerCase();
            p5.c cVar = new p5.c();
            cVar.f22818a = lowerCase;
            hashSet5.add(cVar);
        }
        return nVar;
    }

    public Spannable a(String str) {
        if (str != null && !TextUtils.isEmpty(str)) {
            str = c(str);
        }
        org.htmlcleaner.n nVar = this.f19854c;
        nVar.getClass();
        try {
            return a(nVar.c(new StringReader(str), new org.htmlcleaner.f()), (a) null);
        } catch (IOException e6) {
            throw new HtmlCleanerException(e6);
        }
    }

    private void a(SpannableStringBuilder spannableStringBuilder, org.htmlcleaner.v vVar, b3 b3Var, a aVar) {
        a(aVar);
        u3 u3Var = this.f19852a.get(vVar.c());
        if (u3Var == null) {
            u3Var = new k3();
            u3Var.a(this);
        }
        u3 u3Var2 = u3Var;
        int length = spannableStringBuilder.length();
        u3Var2.a(vVar, spannableStringBuilder, b3Var);
        if (!u3Var2.b()) {
            Iterator it = vVar.f22296d.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof org.htmlcleaner.j) {
                    a(spannableStringBuilder, next, b3Var, aVar);
                } else if (next instanceof org.htmlcleaner.v) {
                    a(spannableStringBuilder, (org.htmlcleaner.v) next, b3Var, aVar);
                }
            }
        }
        u3Var2.a(vVar, spannableStringBuilder, length, spannableStringBuilder.length(), b3Var);
    }
}
