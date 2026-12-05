package in.swiggy.android.commonsui.view.shimmer;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.a1;
import androidx.recyclerview.widget.w;
import in.swiggy.android.commonsui.ui.p;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f32927a;
    public final com.mixpanel.android.util.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public io.reactivex.disposables.a f32928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f32930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f32931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f32932g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f32933h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ValueAnimator f32934i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commonsui.view.plainshimmer.b f32935j;

    static {
        new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    }

    public b(Context context, AttributeSet attributeSet, int i2) {
        c cVar;
        super(context, attributeSet, i2);
        this.f32927a = false;
        this.f32930e = new w(new WeakReference(this), 11);
        Paint paint = new Paint();
        this.f32931f = paint;
        this.f32932g = new Paint();
        this.f32933h = new RectF();
        setWillNotDraw(false);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.CommonShimmerLayout, 0, 0);
            try {
                if (typedArrayObtainStyledAttributes.hasValue(p.CommonShimmerLayout_traverseOnContentNotLoading)) {
                    this.f32927a = typedArrayObtainStyledAttributes.getBoolean(p.CommonShimmerLayout_traverseOnContentNotLoading, false);
                }
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        setWillNotDraw(false);
        paint.setAntiAlias(true);
        com.mixpanel.android.util.b bVar = new com.mixpanel.android.util.b((ShimmerFrameLayout) this);
        this.b = bVar;
        bVar.f23836a = this.f32927a;
        if (attributeSet == null) {
            c(new c(0).f());
            return;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, p.CommonShimmerLayout, 0, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(p.PlainShimmerLayout_shimmer_colored) && typedArrayObtainStyledAttributes2.getBoolean(p.PlainShimmerLayout_shimmer_colored, false)) {
                cVar = new c(1);
                ((in.swiggy.android.commonsui.view.plainshimmer.b) cVar.b).q = false;
            } else {
                cVar = new c(0);
            }
            c(cVar.g(typedArrayObtainStyledAttributes2).f());
        } finally {
            typedArrayObtainStyledAttributes2.recycle();
        }
    }

    public final void a() {
        ValueAnimator valueAnimator = this.f32934i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f32934i.removeAllUpdateListeners();
            this.f32934i.removeAllListeners();
            this.f32934i = null;
        }
    }

    public final void b() {
        if (this.f32934i == null && this.f32935j != null) {
            e();
        }
        ValueAnimator valueAnimator = this.f32934i;
        if (valueAnimator == null || valueAnimator.isStarted() || !this.f32929d) {
            return;
        }
        this.f32934i.start();
    }

    public final void c(in.swiggy.android.commonsui.view.plainshimmer.b bVar) {
        if (bVar == null) {
            com.google.gson.internal.c.t("Given null shimmer");
            return;
        }
        this.f32935j = bVar;
        if (bVar.o) {
            setLayerType(2, this.f32932g);
        } else {
            setLayerType(0, null);
        }
        this.f32931f.setXfermode(new PorterDuffXfermode(this.f32935j.q ? PorterDuff.Mode.DST_IN : PorterDuff.Mode.SRC_IN));
        d();
        e();
        postInvalidate();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public final void d() {
        Shader radialGradient;
        int width = getWidth();
        int height = getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        in.swiggy.android.commonsui.view.plainshimmer.b bVar = this.f32935j;
        int width2 = getWidth();
        int iRound = bVar.f32896h;
        if (iRound <= 0) {
            iRound = Math.round(bVar.f32898j * width2);
        }
        in.swiggy.android.commonsui.view.plainshimmer.b bVar2 = this.f32935j;
        int height2 = getHeight();
        int iRound2 = bVar2.f32897i;
        if (iRound2 <= 0) {
            iRound2 = Math.round(bVar2.f32899k * height2);
        }
        in.swiggy.android.commonsui.view.plainshimmer.b bVar3 = this.f32935j;
        boolean z = true;
        if (bVar3.f32895g != 1) {
            int i2 = bVar3.f32892d;
            if (i2 != 1 && i2 != 3) {
                z = false;
            }
            if (z) {
                iRound = 0;
            }
            if (!z) {
                iRound2 = 0;
            }
            in.swiggy.android.commonsui.view.plainshimmer.b bVar4 = this.f32935j;
            radialGradient = new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, iRound, iRound2, bVar4.b, bVar4.f32890a, Shader.TileMode.CLAMP);
        } else {
            float fMax = (float) (((double) Math.max(iRound, iRound2)) / Math.sqrt(2.0d));
            in.swiggy.android.commonsui.view.plainshimmer.b bVar5 = this.f32935j;
            radialGradient = new RadialGradient(iRound / 2.0f, iRound2 / 2.0f, fMax, bVar5.b, bVar5.f32890a, Shader.TileMode.CLAMP);
        }
        this.f32931f.setShader(radialGradient);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float fA;
        float fA2;
        super.dispatchDraw(canvas);
        if (this.f32929d) {
            float width = getWidth();
            float height = getHeight();
            ValueAnimator valueAnimator = this.f32934i;
            float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float animatedFraction = valueAnimator != null ? valueAnimator.getAnimatedFraction() : 0.0f;
            int i2 = this.f32935j.f32892d;
            if (i2 != 1) {
                if (i2 == 2) {
                    fA2 = a1.a(-width, width, animatedFraction, width);
                } else if (i2 != 3) {
                    float f3 = -width;
                    fA2 = a1.a(width, f3, animatedFraction, f3);
                } else {
                    fA = a1.a(-height, height, animatedFraction, height);
                }
                f2 = fA2;
                fA = 0.0f;
            } else {
                float f4 = -height;
                fA = a1.a(height, f4, animatedFraction, f4);
            }
            int iSave = canvas.save();
            canvas.translate(f2, fA);
            canvas.rotate(this.f32935j.n, width / 2.0f, height / 2.0f);
            canvas.drawRect(this.f32933h, this.f32931f);
            canvas.restoreToCount(iSave);
        }
    }

    public final void e() {
        boolean zIsStarted;
        ValueAnimator valueAnimator = this.f32934i;
        if (valueAnimator != null) {
            zIsStarted = valueAnimator.isStarted();
            this.f32934i.cancel();
            this.f32934i.removeAllUpdateListeners();
        } else {
            zIsStarted = false;
        }
        in.swiggy.android.commonsui.view.plainshimmer.b bVar = this.f32935j;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (bVar.u / bVar.t) + 1.0f);
        this.f32934i = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setRepeatMode(this.f32935j.s);
        this.f32934i.setRepeatCount(this.f32935j.r);
        ValueAnimator valueAnimator2 = this.f32934i;
        in.swiggy.android.commonsui.view.plainshimmer.b bVar2 = this.f32935j;
        valueAnimator2.setDuration(bVar2.t + bVar2.u);
        this.f32934i.addUpdateListener(this.f32930e);
        if (zIsStarted) {
            this.f32934i.start();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        a aVar = new a(-1, -1);
        aVar.f32926a = 0;
        return aVar;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        a aVar = new a(context, attributeSet);
        aVar.f32926a = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.CommonShimmerLayout_Layout);
            if (typedArrayObtainStyledAttributes.hasValue(p.CommonShimmerLayout_Layout_layout_visibilityWhenLoading)) {
                aVar.f32926a = typedArrayObtainStyledAttributes.getInteger(p.CommonShimmerLayout_Layout_layout_visibilityWhenLoading, 0);
            }
        }
        return aVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        if (this.f32934i == null) {
            e();
        }
        super.onAttachedToWindow();
        this.f32928c = new io.reactivex.disposables.a();
        this.b.getClass();
        setContentLoading(this.f32929d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        io.reactivex.disposables.a aVar = this.f32928c;
        if (aVar != null) {
            aVar.dispose();
            this.f32928c = null;
        }
        ((io.reactivex.disposables.a) this.b.f23839e).e();
        a();
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f32929d) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        int width = getWidth();
        int height = getHeight();
        in.swiggy.android.commonsui.view.plainshimmer.b bVar = this.f32935j;
        bVar.getClass();
        double dMax = Math.max(width, height);
        int iRound = Math.round(((float) ((dMax / Math.sin(1.5707963267948966d - Math.toRadians(bVar.n % 90.0f))) - dMax)) / 2.0f) * 3;
        RectF rectF = bVar.f32891c;
        float f2 = -iRound;
        int iRound2 = bVar.f32896h;
        if (iRound2 <= 0) {
            iRound2 = Math.round(bVar.f32898j * width);
        }
        float f3 = iRound2 + iRound;
        int iRound3 = bVar.f32897i;
        if (iRound3 <= 0) {
            iRound3 = Math.round(bVar.f32899k * height);
        }
        rectF.set(f2, f2, f3, iRound3 + iRound);
        boolean z2 = this.f32929d;
        RectF rectF2 = this.f32933h;
        if (z2) {
            rectF2.set((-width) * 2, (-height) * 2, width * 4, height * 4);
        } else {
            rectF2.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        d();
        b();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f32929d) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setClearAnimationListeners(boolean z) {
        if (z) {
            a();
        }
    }

    public void setContentLoading(boolean z) {
        this.f32929d = z;
        com.mixpanel.android.util.b bVar = this.b;
        boolean z2 = bVar.b != z;
        bVar.b = z;
        if (z || (z2 && bVar.f23836a)) {
            bVar.h((ShimmerFrameLayout) bVar.f23837c, z);
        }
        ((io.reactivex.processors.c) bVar.f23838d).onNext(Boolean.valueOf(bVar.b));
        if (this.f32929d) {
            b();
            return;
        }
        ValueAnimator valueAnimator = this.f32934i;
        if (valueAnimator == null || !valueAnimator.isStarted()) {
            return;
        }
        this.f32934i.cancel();
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        setContentLoading(this.f32929d);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        a aVar = new a(layoutParams);
        aVar.f32926a = 0;
        return aVar;
    }
}
