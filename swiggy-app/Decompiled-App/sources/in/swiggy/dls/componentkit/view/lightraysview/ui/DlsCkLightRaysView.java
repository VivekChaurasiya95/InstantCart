package in.swiggy.dls.componentkit.view.lightraysview.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.dls.componentkit.n;

/* JADX INFO: loaded from: classes8.dex */
public final class DlsCkLightRaysView extends View {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f82284l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f82285a;
    public final Path b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f82286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f82287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ValueAnimator f82288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f82289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f82290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f82291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f82292i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f82293j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f82294k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DlsCkLightRaysView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.f82285a = paint;
        this.b = new Path();
        this.f82289f = 20;
        this.f82290g = 15.0f;
        this.f82291h = 30000;
        this.f82294k = 1.0f;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, n.DlsCkLightRaysView, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        this.f82289f = typedArrayObtainStyledAttributes.getInteger(n.DlsCkLightRaysView_dlsCkNumberOfRays, this.f82289f);
        this.f82291h = typedArrayObtainStyledAttributes.getInteger(n.DlsCkLightRaysView_dlsCkAnimationDuration, this.f82291h);
        this.f82290g = typedArrayObtainStyledAttributes.getFloat(n.DlsCkLightRaysView_dlsCkRayWidthAngle, this.f82290g);
        float f2 = typedArrayObtainStyledAttributes.getFloat(n.DlsCkLightRaysView_dlsCkRayOpacity, this.f82294k);
        this.f82294k = f2;
        paint.setAlpha((int) (f2 * 255.0f));
        invalidate();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(b.DEFAULT_ASPECT_RATIO, 360.0f);
        valueAnimatorOfFloat.setDuration(this.f82291h);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.addUpdateListener(new in.swiggy.android.widget.instamart.item.component.carousel.b(this, 10));
        valueAnimatorOfFloat.start();
        this.f82288e = valueAnimatorOfFloat;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f82288e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f82288e = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Path path = this.b;
        canvas.getClass();
        super.onDraw(canvas);
        this.f82287d = this.f82286c;
        float width = getWidth();
        float height = getHeight();
        if (this.f82292i == b.DEFAULT_ASPECT_RATIO) {
            this.f82292i = width / 2.0f;
        }
        if (this.f82293j == b.DEFAULT_ASPECT_RATIO) {
            this.f82293j = height / 2.0f;
        }
        double dHypot = Math.hypot(this.f82292i, this.f82293j);
        int i2 = 0;
        double[] dArr = {Math.hypot(width - this.f82292i, this.f82293j), Math.hypot(this.f82292i, height - this.f82293j), Math.hypot(width - this.f82292i, height - this.f82293j)};
        for (int i3 = 0; i3 < 3; i3++) {
            dHypot = Math.max(dHypot, dArr[i3]);
        }
        float f2 = (float) dHypot;
        while (true) {
            int i4 = this.f82289f;
            if (i2 >= i4) {
                return;
            }
            try {
                path.reset();
                double d2 = ((360 / i4) * i2) + this.f82286c;
                double d3 = f2;
                float fCos = (float) ((Math.cos(Math.toRadians(d2)) * d3) + ((double) this.f82292i));
                float fSin = (float) ((Math.sin(Math.toRadians(d2)) * d3) + ((double) this.f82293j));
                path.moveTo(this.f82292i, this.f82293j);
                path.lineTo(fCos, fSin);
                double d4 = d2 + ((double) this.f82290g);
                path.lineTo((float) ((Math.cos(Math.toRadians(d4)) * d3) + ((double) this.f82292i)), (float) ((d3 * Math.sin(Math.toRadians(d4))) + ((double) this.f82293j)));
                path.close();
                canvas.drawPath(path, this.f82285a);
            } catch (Exception unused) {
            }
            i2++;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i3 > 0) {
            try {
                float f2 = i3 / 2.0f;
                this.f82285a.setShader(new RadialGradient(i2 / 2.0f, f2, f2, -1, 0, Shader.TileMode.CLAMP));
            } catch (IllegalArgumentException unused) {
            }
        }
    }
}
