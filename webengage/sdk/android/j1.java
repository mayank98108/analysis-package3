package com.webengage.sdk.android;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
class j1 implements Iterator<String> {

    /* renamed from: a, reason: collision with root package name */
    private String f19971a;

    /* renamed from: e, reason: collision with root package name */
    private int f19975e;

    /* renamed from: h, reason: collision with root package name */
    private List<Integer> f19977h;
    private boolean i;

    /* renamed from: b, reason: collision with root package name */
    private int f19972b = 0;

    /* renamed from: c, reason: collision with root package name */
    private char f19973c = 0;

    /* renamed from: d, reason: collision with root package name */
    private String f19974d = "";

    /* renamed from: f, reason: collision with root package name */
    private int f19976f = 0;
    private int g = 0;

    public j1(String str, boolean z) {
        this.f19971a = null;
        this.f19975e = 0;
        this.i = false;
        String trim = str.trim();
        this.f19971a = trim;
        this.f19975e = trim.length();
        this.f19977h = new ArrayList();
        this.i = z;
        if (z) {
            c();
        }
    }

    private int a(int i) {
        int i3 = i + 1;
        if (i3 < this.f19971a.length()) {
            return this.f19971a.charAt(i3);
        }
        return -1;
    }

    private void c() {
        int i;
        StringBuilder sb = new StringBuilder();
        this.g = 0;
        boolean z = false;
        int i3 = -1;
        while (this.g < this.f19971a.length()) {
            sb.setLength(0);
            this.f19976f = this.g;
            int i6 = 0;
            int i7 = -1;
            while (true) {
                if (this.f19976f >= this.f19971a.length()) {
                    break;
                }
                char charAt = this.f19971a.charAt(this.f19976f);
                this.f19973c = charAt;
                sb.append(charAt);
                char c6 = this.f19973c;
                if (c6 == '\"' && i3 == -1 && z) {
                    this.g = this.f19976f;
                    z = false;
                    break;
                }
                if (c6 == '\"' && i3 == 1) {
                    i3 = -1;
                } else if (sb.toString().equals("\"") && i3 == -1 && !z) {
                    z = true;
                } else if (this.f19973c == '\\' && z) {
                    i3 *= -1;
                } else if (!z && l0.a().e(sb.toString())) {
                    i6 = sb.length();
                    i7 = this.f19976f;
                }
                this.f19976f++;
            }
            if (i7 != -1) {
                if (this.f19977h.size() == 0) {
                    this.f19977h.add(0);
                    this.f19977h.add(Integer.valueOf((i7 - i6) + 1));
                }
                if (this.f19977h.size() > 0 && ((Integer) androidx.appcompat.view.menu.a.a(1, this.f19977h)).intValue() != (i = (i7 - i6) + 1)) {
                    List<Integer> list = this.f19977h;
                    list.add((Integer) androidx.appcompat.view.menu.a.a(1, list));
                    this.f19977h.add(Integer.valueOf(i));
                }
                this.f19977h.add(Integer.valueOf((i7 - i6) + 1));
                this.f19977h.add(Integer.valueOf(i7 + 1));
                this.g = i7;
            }
            this.g++;
        }
        if (this.f19977h.size() == 0) {
            this.f19977h.add(0);
            this.f19977h.add(Integer.valueOf(this.f19975e));
        }
        if (this.f19977h.size() <= 0 || ((Integer) androidx.appcompat.view.menu.a.a(1, this.f19977h)).intValue() == this.f19975e) {
            return;
        }
        List<Integer> list2 = this.f19977h;
        list2.add((Integer) androidx.appcompat.view.menu.a.a(1, list2));
        this.f19977h.add(Integer.valueOf(this.f19975e));
    }

    public int b(int i) {
        do {
            i++;
            if (i >= this.f19971a.length()) {
                return -1;
            }
        } while (this.f19971a.charAt(i) == ' ');
        return this.f19971a.charAt(i);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.i ? this.f19972b < this.f19977h.size() : this.f19976f < this.f19971a.length();
    }

    @Override // java.util.Iterator
    public void remove() {
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String next() {
        if (!this.i) {
            return b();
        }
        String str = this.f19971a;
        List<Integer> list = this.f19977h;
        int i = this.f19972b;
        this.f19972b = i + 1;
        int intValue = list.get(i).intValue();
        List<Integer> list2 = this.f19977h;
        int i3 = this.f19972b;
        this.f19972b = i3 + 1;
        String substring = str.substring(intValue, list2.get(i3).intValue());
        this.f19974d = substring;
        return substring;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:
    
        if (r3 != false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String b() {
        /*
            Method dump skipped, instructions count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.j1.b():java.lang.String");
    }
}
