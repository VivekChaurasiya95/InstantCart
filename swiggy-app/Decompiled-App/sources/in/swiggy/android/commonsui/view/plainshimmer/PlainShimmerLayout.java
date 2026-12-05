package in.swiggy.android.commonsui.view.plainshimmer;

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
import android.widget.FrameLayout;
import androidx.appcompat.widget.a1;
import androidx.recyclerview.widget.w;
import com.google.gson.internal.c;
import in.swiggy.android.commonsui.ui.p;

/* JADX INFO: loaded from: classes4.dex */
public class PlainShimmerLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f32884a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f32885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f32886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ValueAnimator f32887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f32888f;

    public PlainShimmerLayout(Context context) {
        super(context);
        this.f32884a = new w(this, 10);
        this.b = new Paint();
        this.f32885c = new Paint();
        this.f32886d = new RectF();
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        a aVar;
        setWillNotDraw(false);
        this.b.setAntiAlias(true);
        if (attributeSet == null) {
            b(new a(0).q());
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.PlainShimmerLayout, 0, 0);
        try {
            if (typedArrayObtainStyledAttributes.hasValue(p.PlainShimmerLayout_shimmer_colored) && typedArrayObtainStyledAttributes.getBoolean(p.PlainShimmerLayout_shimmer_colored, false)) {
                aVar = new a(1);
                ((b) aVar.b).q = false;
            } else {
                aVar = new a(0);
            }
            b(aVar.u(typedArrayObtainStyledAttributes).q());
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void b(b bVar) {
        boolean zIsStarted;
        if (bVar == null) {
            c.t("Given null shimmer");
            return;
        }
        this.f32888f = bVar;
        if (bVar.o) {
            setLayerType(2, this.f32885c);
        } else {
            setLayerType(0, null);
        }
        this.b.setXfermode(new PorterDuffXfermode(this.f32888f.q ? PorterDuff.Mode.DST_IN : PorterDuff.Mode.SRC_IN));
        c();
        ValueAnimator valueAnimator = this.f32887e;
        if (valueAnimator != null) {
            zIsStarted = valueAnimator.isStarted();
            this.f32887e.cancel();
            this.f32887e.removeAllUpdateListeners();
        } else {
            zIsStarted = false;
        }
        b bVar2 = this.f32888f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (bVar2.u / bVar2.t) + 1.0f);
        this.f32887e = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setRepeatMode(this.f32888f.s);
        this.f32887e.setRepeatCount(this.f32888f.r);
        ValueAnimator valueAnimator2 = this.f32887e;
        b bVar3 = this.f32888f;
        valueAnimator2.setDuration(bVar3.t + bVar3.u);
        this.f32887e.addUpdateListener(this.f32884a);
        if (zIsStarted) {
            this.f32887e.start();
        }
        postInvalidate();
    }

    public final void c() {
        Shader radialGradient;
        int width = getWidth();
        int height = getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        b bVar = this.f32888f;
        int width2 = getWidth();
        int iRound = bVar.f32896h;
        if (iRound <= 0) {
            iRound = Math.round(bVar.f32898j * width2);
        }
        b bVar2 = this.f32888f;
        int height2 = getHeight();
        int iRound2 = bVar2.f32897i;
        if (iRound2 <= 0) {
            iRound2 = Math.round(bVar2.f32899k * height2);
        }
        b bVar3 = this.f32888f;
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
            b bVar4 = this.f32888f;
            radialGradient = new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, iRound, iRound2, bVar4.b, bVar4.f32890a, Shader.TileMode.CLAMP);
        } else {
            float fMax = (float) (((double) Math.max(iRound, iRound2)) / Math.sqrt(2.0d));
            b bVar5 = this.f32888f;
            radialGradient = new RadialGradient(iRound / 2.0f, iRound2 / 2.0f, fMax, bVar5.b, bVar5.f32890a, Shader.TileMode.CLAMP);
        }
        this.b.setShader(radialGradient);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float fA;
        float fA2;
        super.dispatchDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        ValueAnimator valueAnimator = this.f32887e;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float animatedFraction = valueAnimator != null ? valueAnimator.getAnimatedFraction() : 0.0f;
        int i2 = this.f32888f.f32892d;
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
        canvas.rotate(this.f32888f.n, width / 2.0f, height / 2.0f);
        canvas.drawRect(this.f32886d, this.b);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ValueAnimator valueAnimator = this.f32887e;
        if (valueAnimator == null || valueAnimator.isStarted() || !this.f32888f.p) {
            return;
        }
        this.f32887e.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f32887e;
        if (valueAnimator == null || !valueAnimator.isStarted()) {
            return;
        }
        this.f32887e.cancel();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        int width = getWidth();
        int height = getHeight();
        b bVar = this.f32888f;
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
        this.f32886d.set((-width) * 2, (-height) * 2, width * 4, height * 4);
        c();
        ValueAnimator valueAnimator = this.f32887e;
        if (valueAnimator == null || valueAnimator.isStarted() || !this.f32888f.p) {
            return;
        }
        this.f32887e.start();
    }

    public PlainShimmerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32884a = new w(this, 10);
        this.b = new Paint();
        this.f32885c = new Paint();
        this.f32886d = new RectF();
        a(context, attributeSet);
    }

    public PlainShimmerLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f32884a = new w(this, 10);
        this.b = new Paint();
        this.f32885c = new Paint();
        this.f32886d = new RectF();
        a(context, attributeSet);
    }

    public PlainShimmerLayout(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f32884a = new w(this, 10);
        this.b = new Paint();
        this.f32885c = new Paint();
        this.f32886d = new RectF();
        a(context, attributeSet);
    }
}
