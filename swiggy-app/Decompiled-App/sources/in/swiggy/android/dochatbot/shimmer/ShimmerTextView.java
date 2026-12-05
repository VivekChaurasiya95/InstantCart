package in.swiggy.android.dochatbot.shimmer;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.camera.view.l;
import androidx.compose.foundation.lazy.layout.v0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dochatbot.h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class ShimmerTextView extends DlsTextView {
    public final Paint D;
    public final c E;
    public final boolean F;
    public boolean G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShimmerTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.D = new Paint();
        this.E = new c();
        this.F = true;
        this.G = true;
        D(context, attributeSet);
    }

    public final void D(Context context, AttributeSet attributeSet) {
        a aVar;
        setWillNotDraw(false);
        this.E.setCallback(this);
        if (attributeSet == null) {
            E(new a(0).r());
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context != null ? context.obtainStyledAttributes(attributeSet, h.PlainShimmerLayout, 0, 0) : null;
        try {
            int i2 = h.PlainShimmerLayout_shimmer_colored;
            if (typedArrayObtainStyledAttributes != null && typedArrayObtainStyledAttributes.hasValue(i2) && typedArrayObtainStyledAttributes.getBoolean(h.PlainShimmerLayout_shimmer_colored, false)) {
                aVar = new a(1);
                ((b) aVar.b).q = false;
            } else {
                aVar = new a(0);
            }
            if (typedArrayObtainStyledAttributes != null) {
                v0 v0VarV = aVar.v(typedArrayObtainStyledAttributes);
                E(v0VarV != null ? v0VarV.r() : null);
            }
        } finally {
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    public final void E(b bVar) {
        boolean z;
        ValueAnimator valueAnimator;
        if (bVar != null) {
            c cVar = this.E;
            cVar.getClass();
            cVar.f45558g = bVar;
            cVar.f45554c.setXfermode(new PorterDuffXfermode(bVar.q ? PorterDuff.Mode.DST_IN : PorterDuff.Mode.SRC_IN));
            cVar.d();
            b bVar2 = (b) cVar.f45558g;
            if (bVar2 != null) {
                ValueAnimator valueAnimator2 = (ValueAnimator) cVar.f45557f;
                if (valueAnimator2 != null) {
                    z = valueAnimator2.isStarted();
                    ValueAnimator valueAnimator3 = (ValueAnimator) cVar.f45557f;
                    if (valueAnimator3 != null) {
                        valueAnimator3.cancel();
                    }
                    ValueAnimator valueAnimator4 = (ValueAnimator) cVar.f45557f;
                    if (valueAnimator4 != null) {
                        valueAnimator4.removeAllUpdateListeners();
                    }
                } else {
                    z = false;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (bVar2.u / bVar2.t) + 1.0f);
                cVar.f45557f = valueAnimatorOfFloat;
                if (valueAnimatorOfFloat != null) {
                    valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                }
                ValueAnimator valueAnimator5 = (ValueAnimator) cVar.f45557f;
                if (valueAnimator5 != null) {
                    valueAnimator5.setRepeatMode(bVar2.s);
                }
                ValueAnimator valueAnimator6 = (ValueAnimator) cVar.f45557f;
                if (valueAnimator6 != null) {
                    valueAnimator6.setStartDelay(0L);
                }
                ValueAnimator valueAnimator7 = (ValueAnimator) cVar.f45557f;
                if (valueAnimator7 != null) {
                    valueAnimator7.setRepeatCount(bVar2.r);
                }
                ValueAnimator valueAnimator8 = (ValueAnimator) cVar.f45557f;
                if (valueAnimator8 != null) {
                    valueAnimator8.setDuration(bVar2.t + bVar2.u);
                }
                ValueAnimator valueAnimator9 = (ValueAnimator) cVar.f45557f;
                if (valueAnimator9 != null) {
                    valueAnimator9.addUpdateListener((l) cVar.f45559h);
                }
                if (z && (valueAnimator = (ValueAnimator) cVar.f45557f) != null) {
                    valueAnimator.start();
                }
            }
            cVar.invalidateSelf();
            if (bVar.o) {
                setLayerType(2, this.D);
            } else {
                setLayerType(0, null);
            }
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        super.dispatchDraw(canvas);
        if (this.F) {
            this.E.draw(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E.a();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator;
        super.onDetachedFromWindow();
        this.G = false;
        c cVar = this.E;
        ValueAnimator valueAnimator2 = (ValueAnimator) cVar.f45557f;
        if (valueAnimator2 == null || !valueAnimator2.isStarted() || (valueAnimator = (ValueAnimator) cVar.f45557f) == null) {
            return;
        }
        valueAnimator.cancel();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        this.E.setBounds(0, 0, getWidth(), getHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        ValueAnimator valueAnimator;
        view.getClass();
        super.onVisibilityChanged(view, i2);
        c cVar = this.E;
        if (cVar == null) {
            return;
        }
        if (i2 == 0) {
            if (this.G) {
                cVar.a();
                this.G = false;
                return;
            }
            return;
        }
        ValueAnimator valueAnimator2 = (ValueAnimator) cVar.f45557f;
        if (valueAnimator2 == null || !valueAnimator2.isStarted()) {
            return;
        }
        this.G = false;
        ValueAnimator valueAnimator3 = (ValueAnimator) cVar.f45557f;
        if (valueAnimator3 != null && valueAnimator3.isStarted() && (valueAnimator = (ValueAnimator) cVar.f45557f) != null) {
            valueAnimator.cancel();
        }
        this.G = true;
    }

    public final void setStaticAnimationProgress(float f2) {
        c cVar = this.E;
        if (Float.compare(f2, cVar.b) != 0) {
            if (f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || cVar.b >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                if (f2 > 1.0f) {
                    f2 = 1.0f;
                }
                cVar.b = f2;
                cVar.invalidateSelf();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        drawable.getClass();
        return super.verifyDrawable(drawable) || Intrinsics.e(drawable, this.E);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShimmerTextView(Context context) {
        super(context, null, 2, null);
        context.getClass();
        this.D = new Paint();
        this.E = new c();
        this.F = true;
        this.G = true;
        D(context, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShimmerTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.D = new Paint();
        this.E = new c();
        this.F = true;
        this.G = true;
        D(context, attributeSet);
    }
}
