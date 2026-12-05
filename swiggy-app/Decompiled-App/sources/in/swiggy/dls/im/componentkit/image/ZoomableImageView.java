package in.swiggy.dls.im.componentkit.image;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.widget.instamart.item.component.carousel.b;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class ZoomableImageView extends AppCompatImageView {
    public static final /* synthetic */ int t = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScaleGestureDetector f83708a;
    public final GestureDetector b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f83709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ValueAnimator f83710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Matrix f83711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f83712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f83713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f83714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f83715i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f83716j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f83717k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f83718l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RectF f83719m;
    public final RectF n;
    public long o;
    public final long p;
    public float q;
    public float r;
    public final float s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZoomableImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f83709c = 1.0f;
        this.f83711e = new Matrix();
        this.f83713g = new RectF();
        this.f83714h = new RectF();
        this.f83715i = 1.0f;
        this.f83719m = new RectF();
        this.n = new RectF();
        this.p = 300L;
        this.s = 100.0f;
        setScaleType(ImageView.ScaleType.MATRIX);
        this.f83708a = new ScaleGestureDetector(context, new a(this));
        this.b = new GestureDetector(context, new androidx.camera.view.impl.a(this, 4));
    }

    public final void c() {
        ValueAnimator valueAnimator = this.f83710d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f83709c, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new b(this, 14));
        valueAnimatorOfFloat.start();
        this.f83710d = valueAnimatorOfFloat;
    }

    public final void d() {
        ValueAnimator valueAnimator = this.f83710d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f83709c = 1.0f;
        this.f83711e.reset();
        f();
    }

    public final void e() {
        if (getDrawable() == null) {
            return;
        }
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        RectF rectF = this.f83719m;
        rectF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, intrinsicWidth, intrinsicHeight);
        this.f83711e.mapRect(rectF);
        this.n.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getWidth() - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getHeight() - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public final void f() {
        if (getDrawable() == null) {
            return;
        }
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        RectF rectF = this.f83714h;
        rectF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, intrinsicWidth, intrinsicHeight);
        float width = getWidth() - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float height = getHeight() - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        RectF rectF2 = this.f83713g;
        rectF2.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, height);
        this.f83715i = Math.min(rectF2.width() / rectF.width(), rectF2.height() / rectF.height());
        Matrix matrix = this.f83711e;
        matrix.reset();
        float f2 = this.f83715i;
        float f3 = this.f83709c;
        matrix.setScale(f2 * f3, f2 * f3);
        matrix.postTranslate(((rectF2.width() - ((rectF.width() * this.f83715i) * this.f83709c)) / 2.0f) + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((rectF2.height() - ((rectF.height() * this.f83715i) * this.f83709c)) / 2.0f) + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        setImageMatrix(matrix);
        e();
    }

    public final float getScaleFactor$im_component_kit() {
        return this.f83709c;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.f83710d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f83710d = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        f();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0096  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ac  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Matrix matrix;
        motionEvent.getClass();
        if (!this.b.onTouchEvent(motionEvent)) {
            this.f83708a.onTouchEvent(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.f83709c > 1.0f) {
                    this.f83716j = motionEvent.getX();
                    this.f83717k = motionEvent.getY();
                    this.f83718l = true;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.o < this.p) {
                    float f2 = x - this.q;
                    float f3 = y - this.r;
                    if (((float) Math.sqrt((f3 * f3) + (f2 * f2))) < this.s) {
                        this.o = 0L;
                        if (this.f83709c > 1.0f) {
                            c();
                        }
                    }
                }
                this.o = jCurrentTimeMillis;
                this.q = x;
                this.r = y;
                return true;
            }
            boolean z = false;
            Matrix matrix2 = this.f83711e;
            if (action == 1) {
                this.f83718l = false;
                if (this.f83709c > 1.0f) {
                    matrix = new Matrix(matrix2);
                    f();
                    if (!matrix2.equals(matrix)) {
                        setImageMatrix(matrix2);
                        return true;
                    }
                }
            } else if (action != 2) {
                if (action == 3) {
                    this.f83718l = false;
                    if (this.f83709c > 1.0f) {
                        matrix = new Matrix(matrix2);
                        f();
                        if (!matrix2.equals(matrix)) {
                            setImageMatrix(matrix2);
                            return true;
                        }
                    }
                }
            } else if (this.f83718l && this.f83709c > 1.0f) {
                float x2 = motionEvent.getX() - this.f83716j;
                float y2 = motionEvent.getY() - this.f83717k;
                RectF rectF = this.f83719m;
                float f4 = rectF.left + x2;
                float f5 = rectF.right + x2;
                float f6 = rectF.top + y2;
                float f7 = rectF.bottom + y2;
                RectF rectF2 = this.n;
                boolean z2 = x2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? f5 > rectF2.right : f4 < rectF2.left;
                if (y2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? f7 > rectF2.bottom : f6 < rectF2.top) {
                    z = true;
                }
                if (z2) {
                    matrix2.postTranslate(x2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                if (z) {
                    matrix2.postTranslate(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, y2);
                }
                setImageMatrix(matrix2);
                e();
                this.f83716j = motionEvent.getX();
                this.f83717k = motionEvent.getY();
                return true;
            }
        }
        return true;
    }

    public final void setScaleFactor$im_component_kit(float f2) {
        this.f83709c = f2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ZoomableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ZoomableImageView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ZoomableImageView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
