package com.webengage.sdk.android;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.AlignmentSpan;
import android.text.style.ImageSpan;
import androidx.core.view.ViewCompat;
import com.google.logging.type.LogSeverity;
import com.webengage.sdk.android.f1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class t3 extends u3 {

    /* renamed from: f, reason: collision with root package name */
    private boolean f20137f;

    /* renamed from: b, reason: collision with root package name */
    private int f20133b = LogSeverity.ERROR_VALUE;

    /* renamed from: c, reason: collision with root package name */
    private Typeface f20134c = Typeface.DEFAULT;

    /* renamed from: d, reason: collision with root package name */
    private float f20135d = 26.0f;

    /* renamed from: e, reason: collision with root package name */
    private int f20136e = ViewCompat.MEASURED_STATE_MASK;
    private boolean g = true;

    public class a implements AlignmentSpan {
        public a() {
        }

        @Override // android.text.style.AlignmentSpan
        public Layout.Alignment getAlignment() {
            return Layout.Alignment.ALIGN_CENTER;
        }
    }

    public class b {

        /* renamed from: a, reason: collision with root package name */
        private final boolean f20139a;

        /* renamed from: b, reason: collision with root package name */
        private final List<List<Spanned>> f20140b;

        private b(boolean z) {
            this.f20140b = new ArrayList();
            this.f20139a = z;
        }

        public void a() {
            this.f20140b.add(new ArrayList());
        }

        public List<Spanned> b() {
            return (List) androidx.appcompat.view.menu.a.a(1, this.f20140b);
        }

        public List<List<Spanned>> c() {
            return this.f20140b;
        }

        public boolean d() {
            return this.f20139a;
        }

        public /* synthetic */ b(t3 t3Var, boolean z, a aVar) {
            this(z);
        }

        public void a(Spanned spanned) {
            if (this.f20140b.isEmpty()) {
                throw new IllegalStateException("No rows added yet");
            }
            b().add(spanned);
        }
    }

    public class c extends Drawable {

        /* renamed from: a, reason: collision with root package name */
        private final Layout.Alignment f20142a;

        /* renamed from: b, reason: collision with root package name */
        private final List<Spanned> f20143b;

        /* renamed from: c, reason: collision with root package name */
        private final int f20144c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f20145d;

        public c(List<Spanned> list, boolean z, Layout.Alignment alignment) {
            this.f20143b = list;
            this.f20144c = t3.this.a(list);
            this.f20145d = z;
            this.f20142a = alignment;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Canvas canvas2;
            Paint paint = new Paint();
            paint.setColor(t3.this.f20136e);
            paint.setStyle(Paint.Style.STROKE);
            int size = this.f20143b.size();
            if (size == 0) {
                return;
            }
            int i = t3.this.f20133b / size;
            for (int i3 = 0; i3 < size; i3++) {
                int i6 = i3 * i;
                if (this.f20145d) {
                    canvas2 = canvas;
                    canvas2.drawRect(i6, 0.0f, i6 + i, this.f20144c, paint);
                } else {
                    canvas2 = canvas;
                }
                StaticLayout staticLayout = new StaticLayout(this.f20143b.get(i3), t3.this.c(), i - 10, this.f20142a, 1.0f, 0.0f, true);
                canvas2.translate(i6 + 5, 0.0f);
                staticLayout.draw(canvas2);
                canvas2.translate(r10 * (-1), 0.0f);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return this.f20144c;
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return t3.this.f20133b;
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TextPaint c() {
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(this.f20136e);
        textPaint.linkColor = this.f20136e;
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(this.f20135d);
        textPaint.setTypeface(this.f20134c);
        return textPaint;
    }

    @Override // com.webengage.sdk.android.u3
    public boolean b() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(List<Spanned> list) {
        int i = 0;
        if (list.size() == 0) {
            return 0;
        }
        TextPaint c6 = c();
        int size = this.f20133b / list.size();
        Iterator<Spanned> it = list.iterator();
        while (it.hasNext()) {
            StaticLayout staticLayout = new StaticLayout(it.next(), c6, size - 10, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            if (staticLayout.getHeight() > i) {
                i = staticLayout.getHeight();
            }
        }
        return i;
    }

    private b a(org.htmlcleaner.v vVar) {
        String f6 = vVar.f("border");
        b bVar = new b(this, ("0".equals(f6) || f6 == null) ? false : true, null);
        a(vVar, bVar);
        return bVar;
    }

    public void a(float f6) {
        this.f20135d = f6;
    }

    public void a(int i) {
        this.f20136e = i;
    }

    @Override // com.webengage.sdk.android.u3
    public void a(org.htmlcleaner.v vVar, SpannableStringBuilder spannableStringBuilder, int i, int i3, b3 b3Var) {
        b a6 = a(vVar);
        int i6 = 0;
        while (i6 < a6.c().size()) {
            List<Spanned> list = a6.c().get(i6);
            spannableStringBuilder.append("￼");
            c cVar = new c(list, a6.d(), (i6 == 0 && this.f20137f) ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL);
            cVar.setBounds(0, 0, cVar.getIntrinsicWidth(), cVar.getIntrinsicHeight());
            int length = i6 == 0 ? i : spannableStringBuilder.length() - 1;
            spannableStringBuilder.append("\n");
            spannableStringBuilder.setSpan(new ImageSpan(cVar), length, spannableStringBuilder.length(), 33);
            i6++;
        }
        spannableStringBuilder.append("￼");
        c cVar2 = new c(new ArrayList(), a6.d(), Layout.Alignment.ALIGN_NORMAL);
        cVar2.setBounds(0, 0, this.f20133b, 1);
        spannableStringBuilder.setSpan(new ImageSpan(cVar2), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new a(), i, spannableStringBuilder.length(), 33);
    }

    public void a(boolean z) {
        this.g = z;
    }

    private void a(Object obj, b bVar) {
        if (obj instanceof org.htmlcleaner.v) {
            org.htmlcleaner.v vVar = (org.htmlcleaner.v) obj;
            if (!vVar.c().equals("td")) {
                if (!vVar.c().equals("th")) {
                    if (vVar.c().equals("tr")) {
                        bVar.a();
                    }
                    Iterator it = vVar.f22296d.iterator();
                    while (it.hasNext()) {
                        a(it.next(), bVar);
                    }
                    return;
                }
                this.f20137f = this.g;
            }
            bVar.a(a().a(vVar, (f1.a) null));
        }
    }
}
