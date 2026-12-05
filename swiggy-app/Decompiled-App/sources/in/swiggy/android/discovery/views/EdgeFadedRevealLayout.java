package in.swiggy.android.discovery.views;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.c;
import androidx.camera.view.l;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class EdgeFadedRevealLayout extends RelativeLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f43322g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f43323a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f43324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f43325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f43326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ValueAnimator f43327f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EdgeFadedRevealLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f43325d = 100.0f;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.f43326e = paint;
        setLayerType(2, null);
    }

    public static void a(EdgeFadedRevealLayout edgeFadedRevealLayout, float f2, long j2) {
        ValueAnimator valueAnimator = edgeFadedRevealLayout.f43327f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int childCount = edgeFadedRevealLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            edgeFadedRevealLayout.getChildAt(i2).setVisibility(4);
        }
        if (edgeFadedRevealLayout.b == b.DEFAULT_ASPECT_RATIO && edgeFadedRevealLayout.f43324c == b.DEFAULT_ASPECT_RATIO) {
            edgeFadedRevealLayout.b = edgeFadedRevealLayout.getWidth();
            edgeFadedRevealLayout.f43324c = edgeFadedRevealLayout.getHeight();
        }
        edgeFadedRevealLayout.setRadius(b.DEFAULT_ASPECT_RATIO);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(b.DEFAULT_ASPECT_RATIO, f2);
        valueAnimatorOfFloat.setDuration(j2);
        valueAnimatorOfFloat.addListener(new c(edgeFadedRevealLayout, 11));
        valueAnimatorOfFloat.addUpdateListener(new l(edgeFadedRevealLayout, 8));
        valueAnimatorOfFloat.start();
        edgeFadedRevealLayout.f43327f = valueAnimatorOfFloat;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        float width = getWidth();
        float height = getHeight();
        float radius = b.DEFAULT_ASPECT_RATIO;
        int iSaveLayer = canvas.saveLayer(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, width, height, null);
        super.dispatchDraw(canvas);
        if (getRadius() > b.DEFAULT_ASPECT_RATIO) {
            float radius2 = getRadius() - this.f43325d;
            if (radius2 < b.DEFAULT_ASPECT_RATIO) {
                radius2 = 0.0f;
            }
            float radius3 = getRadius() - (this.f43325d / 2.0f);
            if (radius3 < b.DEFAULT_ASPECT_RATIO) {
                radius3 = 0.0f;
            }
            float radius4 = getRadius() > b.DEFAULT_ASPECT_RATIO ? radius2 / getRadius() : 0.0f;
            if (getRadius() > b.DEFAULT_ASPECT_RATIO) {
                radius = radius3 / getRadius();
            }
            RadialGradient radialGradient = new RadialGradient(this.b, this.f43324c, getRadius(), new int[]{-16777216, Color.argb(128, 0, 0, 0), 0}, new float[]{radius4, radius, 1.0f}, Shader.TileMode.CLAMP);
            Paint paint = this.f43326e;
            paint.setShader(radialGradient);
            canvas.drawCircle(this.b, this.f43324c, getRadius(), paint);
        } else {
            canvas.drawColor(0, PorterDuff.Mode.SRC);
        }
        canvas.restoreToCount(iSaveLayer);
    }

    public final ValueAnimator getAnimator() {
        return this.f43327f;
    }

    public final float getFadeWidthPixels() {
        return this.f43325d;
    }

    public final float getRadius() {
        return this.f43323a;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }

    public final void setFadeWidthPixels(float f2) {
        this.f43325d = f2;
    }

    public final void setRadius(float f2) {
        this.f43323a = f2;
        invalidate();
    }

    public /* synthetic */ EdgeFadedRevealLayout(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
