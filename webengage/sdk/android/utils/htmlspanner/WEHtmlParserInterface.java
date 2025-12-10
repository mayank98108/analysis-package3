package com.webengage.sdk.android.utils.htmlspanner;

import android.graphics.Color;
import android.text.Spannable;
import com.webengage.sdk.android.f1;

/* loaded from: classes4.dex */
public class WEHtmlParserInterface {
    private String a(String str) {
        StringBuilder sb = new StringBuilder("");
        for (String str2 : str.split(">")) {
            if (str2.contains("<") && str2.contains(" ") && !str2.contains("</")) {
                str2 = b(str2);
            } else if ((!str2.contains("<") || str2.contains("</")) && !str2.contains("</")) {
                sb.append(str2);
            }
            sb.append(str2);
            sb.append(">");
        }
        return sb.toString();
    }

    private String b(String str) {
        int i;
        StringBuilder sb = new StringBuilder("");
        int length = str.length();
        boolean z = false;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt == ' ') {
                i = z ? i + 1 : 0;
            } else if (str.charAt(i) == '=') {
                z = true;
            } else {
                str.charAt(i);
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    public Spannable fromHtml(String str) {
        return fromHtml(str, Color.parseColor("#000000"), Color.parseColor("#00000000"), 12.0f);
    }

    public Spannable fromHtml(String str, float f6) {
        return fromHtml(str, Color.parseColor("#000000"), Color.parseColor("#00000000"), f6);
    }

    public Spannable fromHtml(String str, int i, int i3, float f6) {
        f1 f1Var = new f1(i, f6);
        f1Var.a(i3);
        return f1Var.a(a(str));
    }
}
