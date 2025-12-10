package io.supercharge.shimmerlayout;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* loaded from: classes4.dex */
public class ShimmerLayout extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public int f20824a;

    /* renamed from: b, reason: collision with root package name */
    public Rect f20825b;

    /* renamed from: c, reason: collision with root package name */
    public Paint f20826c;

    /* renamed from: d, reason: collision with root package name */
    public ValueAnimator f20827d;

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f20828e;

    /* renamed from: f, reason: collision with root package name */
    public Bitmap f20829f;
    public Canvas g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f20830h;
    public boolean i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f20831j;

    /* renamed from: k, reason: collision with root package name */
    public int f20832k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f20833m;
    public float n;

    /* renamed from: o, reason: collision with root package name */
    public float f20834o;

    /* renamed from: p, reason: collision with root package name */
    public a f20835p;

    public class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ShimmerLayout shimmerLayout = ShimmerLayout.this;
            shimmerLayout.getViewTreeObserver().removeOnPreDrawListener(this);
            shimmerLayout.c();
            return true;
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f20837a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f20838b;

        public b(int i, int i3) {
            this.f20837a = i;
            this.f20838b = i3;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue() + this.f20837a;
            ShimmerLayout shimmerLayout = ShimmerLayout.this;
            shimmerLayout.f20824a = intValue;
            if (shimmerLayout.f20824a + this.f20838b >= 0) {
                shimmerLayout.invalidate();
            }
        }
    }

    public ShimmerLayout(Context context) {
        this(context, null);
    }

    private float[] getGradientColorDistribution() {
        float[] fArr = {0.0f, 0.5f - (r1 / 2.0f), (r1 / 2.0f) + 0.5f, 1.0f};
        float f6 = this.f20834o;
        return fArr;
    }

    private Bitmap getMaskBitmap() {
        Bitmap bitmap;
        if (this.f20829f == null) {
            try {
                bitmap = Bitmap.createBitmap(this.f20825b.width(), getHeight(), Bitmap.Config.ALPHA_8);
            } catch (OutOfMemoryError unused) {
                System.gc();
                bitmap = null;
            }
            this.f20829f = bitmap;
        }
        return this.f20829f;
    }

    private Animator getShimmerAnimation() {
        ValueAnimator valueAnimator = this.f20827d;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        if (this.f20825b == null) {
            this.f20825b = new Rect(0, 0, (int) ((Math.tan(Math.toRadians(Math.abs(this.f20833m))) * getHeight()) + (((getWidth() / 2) * this.n) / Math.cos(Math.toRadians(Math.abs(this.f20833m))))), getHeight());
        }
        int width = getWidth();
        int i = getWidth() > this.f20825b.width() ? -width : -this.f20825b.width();
        int width2 = this.f20825b.width();
        int i3 = width - i;
        ValueAnimator ofInt = this.f20830h ? ValueAnimator.ofInt(i3, 0) : ValueAnimator.ofInt(0, i3);
        this.f20827d = ofInt;
        ofInt.setDuration(this.f20832k);
        this.f20827d.setRepeatCount(-1);
        this.f20827d.addUpdateListener(new b(i, width2));
        return this.f20827d;
    }

    public final void a() {
        if (this.i) {
            b();
            c();
        }
    }

    public final void b() {
        ValueAnimator valueAnimator = this.f20827d;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f20827d.removeAllUpdateListeners();
        }
        this.f20827d = null;
        this.f20826c = null;
        this.i = false;
        this.g = null;
        Bitmap bitmap = this.f20829f;
        if (bitmap != null) {
            bitmap.recycle();
            this.f20829f = null;
        }
    }

    public final void c() {
        if (this.i) {
            return;
        }
        if (getWidth() == 0) {
            this.f20835p = new a();
            getViewTreeObserver().addOnPreDrawListener(this.f20835p);
        } else {
            getShimmerAnimation().start();
            this.i = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!this.i || getWidth() <= 0 || getHeight() <= 0) {
            super.dispatchDraw(canvas);
            return;
        }
        super.dispatchDraw(canvas);
        Bitmap maskBitmap = getMaskBitmap();
        this.f20828e = maskBitmap;
        if (maskBitmap == null) {
            return;
        }
        if (this.g == null) {
            this.g = new Canvas(this.f20828e);
        }
        this.g.drawColor(0, PorterDuff.Mode.CLEAR);
        this.g.save();
        this.g.translate(-this.f20824a, 0.0f);
        super.dispatchDraw(this.g);
        this.g.restore();
        if (this.f20826c == null) {
            int i = this.l;
            int argb = Color.argb(0, Color.red(i), Color.green(i), Color.blue(i));
            float width = (getWidth() / 2) * this.n;
            float height = this.f20833m >= 0 ? getHeight() : 0.0f;
            float cos = ((float) Math.cos(Math.toRadians(this.f20833m))) * width;
            float sin = (((float) Math.sin(Math.toRadians(this.f20833m))) * width) + height;
            int i3 = this.l;
            float[] gradientColorDistribution = getGradientColorDistribution();
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            ComposeShader composeShader = new ComposeShader(new LinearGradient(0.0f, height, cos, sin, new int[]{argb, i3, i3, argb}, gradientColorDistribution, tileMode), new BitmapShader(this.f20828e, tileMode, tileMode), PorterDuff.Mode.DST_IN);
            Paint paint = new Paint();
            this.f20826c = paint;
            paint.setAntiAlias(true);
            this.f20826c.setDither(true);
            this.f20826c.setFilterBitmap(true);
            this.f20826c.setShader(composeShader);
        }
        canvas.save();
        canvas.translate(this.f20824a, 0.0f);
        Rect rect = this.f20825b;
        canvas.drawRect(rect.left, 0.0f, rect.width(), this.f20825b.height(), this.f20826c);
        canvas.restore();
        this.f20828e = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        b();
        super.onDetachedFromWindow();
    }

    public void setAnimationReversed(boolean z) {
        this.f20830h = z;
        a();
    }

    public void setGradientCenterColorWidth(float f6) {
        if (f6 <= 0.0f || 1.0f <= f6) {
            throw new IllegalArgumentException(String.format("gradientCenterColorWidth value must be higher than %d and less than %d", (byte) 0, (byte) 1));
        }
        this.f20834o = f6;
        a();
    }

    public void setMaskWidth(float f6) {
        if (f6 <= 0.0f || 1.0f < f6) {
            throw new IllegalArgumentException(String.format("maskWidth value must be higher than %d and less or equal to %d", (byte) 0, (byte) 1));
        }
        this.n = f6;
        a();
    }

    public void setShimmerAngle(int i) {
        if (i < -45 || 45 < i) {
            throw new IllegalArgumentException(String.format("shimmerAngle value must be between %d and %d", (byte) -45, (byte) 45));
        }
        this.f20833m = i;
        a();
    }

    public void setShimmerAnimationDuration(int i) {
        this.f20832k = i;
        a();
    }

    public void setShimmerColor(int i) {
        this.l = i;
        a();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            if (this.f20831j) {
                c();
            }
        } else {
            if (this.f20835p != null) {
                getViewTreeObserver().removeOnPreDrawListener(this.f20835p);
            }
            b();
        }
    }

    public ShimmerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShimmerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setWillNotDraw(false);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, T4.b.ShimmerLayout, 0, 0);
        try {
            this.f20833m = obtainStyledAttributes.getInteger(T4.b.ShimmerLayout_shimmer_angle, 20);
            this.f20832k = obtainStyledAttributes.getInteger(T4.b.ShimmerLayout_shimmer_animation_duration, 1500);
            this.l = obtainStyledAttributes.getColor(T4.b.ShimmerLayout_shimmer_color, getContext().getColor(T4.a.shimmer_color));
            boolean z = obtainStyledAttributes.getBoolean(T4.b.ShimmerLayout_shimmer_auto_start, false);
            this.f20831j = z;
            this.n = obtainStyledAttributes.getFloat(T4.b.ShimmerLayout_shimmer_mask_width, 0.5f);
            this.f20834o = obtainStyledAttributes.getFloat(T4.b.ShimmerLayout_shimmer_gradient_center_color_width, 0.1f);
            this.f20830h = obtainStyledAttributes.getBoolean(T4.b.ShimmerLayout_shimmer_reverse_animation, false);
            obtainStyledAttributes.recycle();
            setMaskWidth(this.n);
            setGradientCenterColorWidth(this.f20834o);
            setShimmerAngle(this.f20833m);
            if (z && getVisibility() == 0) {
                c();
            }
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }
}
