package in.swiggy.android.splashrevamped.view;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;
import kotlinx.coroutines.s;
import kotlinx.coroutines.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class CorneredIconView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f64649a;
    public final RectF b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f64650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f64651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f64652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f64653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f64654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f64655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f64656i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t f64657j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f64658k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f64659l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f64660m;
    public Bitmap n;
    public Integer o;
    public PathMeasure p;
    public PathMeasure q;
    public final float[] r;
    public float s;
    public Integer t;
    public Integer u;
    public Integer v;
    public Integer w;
    public final ArgbEvaluator x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CorneredIconView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f64649a = new Paint(1);
        this.b = new RectF();
        this.f64650c = new RectF();
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        this.f64652e = paint;
        this.f64655h = 1.5f;
        this.f64657j = new t();
        this.r = new float[2];
        this.x = new ArgbEvaluator();
        this.y = -1.0f;
    }

    public final void a() {
        Integer num = this.o;
        this.f64652e.setColorFilter(num != null ? new PorterDuffColorFilter(num.intValue(), PorterDuff.Mode.SRC_IN) : null);
    }

    public final float getActualCornerRadius() {
        return this.s;
    }

    public final int getBackgroundColorCustom() {
        return this.f64658k;
    }

    @NotNull
    public final ArgbEvaluator getColorEvaluator() {
        return this.x;
    }

    public final float getCornerRadius() {
        return this.f64651d;
    }

    public final Integer getCurrentBackgroundColor() {
        return this.t;
    }

    public final Integer getCurrentTintColor() {
        return this.u;
    }

    public final Integer getFinalBackgroundColor() {
        return this.v;
    }

    public final float getFinalRadius() {
        return this.f64656i;
    }

    public final Integer getFinalTintColor() {
        return this.w;
    }

    @NotNull
    public final s getIconPositionStabilissedDeferred() {
        return this.f64657j;
    }

    public final float getIconProgress() {
        return this.y;
    }

    public final PathMeasure getPath() {
        return this.p;
    }

    @NotNull
    public final float[] getPos() {
        return this.r;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.b;
        rectF.set(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, width, height);
        Drawable drawable = this.f64659l;
        if (drawable != null) {
            if (drawable != null) {
                drawable.setBounds(0, 0, getWidth(), getHeight());
            }
            Drawable drawable2 = this.f64659l;
            if (drawable2 != null) {
                drawable2.draw(canvas);
            }
        } else {
            int i2 = this.f64658k;
            Paint paint = this.f64649a;
            paint.setColor(i2);
            float f2 = this.f64651d;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
        Bitmap bitmap = this.n;
        if (bitmap != null) {
            float width2 = bitmap.getWidth() * this.f64655h;
            float height2 = bitmap.getHeight() * this.f64655h;
            float fA = l.a(getWidth(), width2, 2.0f, b.DEFAULT_ASPECT_RATIO);
            float fA2 = l.a(getHeight(), height2, 2.0f, b.DEFAULT_ASPECT_RATIO);
            RectF rectF2 = this.f64650c;
            rectF2.set(fA, fA2, width2 + fA, height2 + fA2);
            int i3 = (int) (this.f64654g * 255.0f);
            Paint paint2 = this.f64652e;
            paint2.setAlpha(i3);
            canvas.drawBitmap(bitmap, (Rect) null, rectF2, paint2);
        }
    }

    public final void setActualCornerRadius(float f2) {
        this.s = f2;
    }

    public final void setBackgroundColorCustom(int i2) {
        if (this.f64653f) {
            this.f64658k = 0;
            this.f64659l = null;
            invalidate();
        } else if ((this.w == null || this.u == null) && this.f64658k != i2) {
            this.f64658k = i2;
            this.f64659l = null;
            invalidate();
        }
    }

    public final void setBackgroundDrawableCustom(Drawable drawable) {
        if (Intrinsics.e(this.f64659l, drawable)) {
            return;
        }
        this.f64659l = drawable;
        invalidate();
    }

    public final void setBouncePath(@NotNull Path path) {
        path.getClass();
        this.q = new PathMeasure(path, false);
    }

    public final void setCornerRadius(float f2) {
        if (this.f64651d != f2) {
            this.f64651d = f2;
            invalidate();
        }
        this.s = f2;
    }

    public final void setCornerRadiusProgress(float f2) {
        if (f2 > 1.0f) {
            f2 -= 1.0f;
        }
        float f3 = this.s;
        float fA = a1.a(this.f64656i, f3, f2, f3);
        if (this.f64651d == fA) {
            return;
        }
        this.f64651d = fA;
        invalidate();
    }

    public final void setCurrentBackgroundColor(Integer num) {
        this.t = num;
    }

    public final void setCurrentTintColor(Integer num) {
        this.u = num;
    }

    public final void setCustomBackgroundProgress(float f2) {
        Integer num;
        Integer num2 = this.t;
        if (num2 == null || (num = this.v) == null || num.intValue() == 0) {
            return;
        }
        Object objEvaluate = this.x.evaluate(f2, num2, num);
        Integer num3 = objEvaluate instanceof Integer ? (Integer) objEvaluate : null;
        if (num3 != null) {
            this.f64658k = num3.intValue();
            this.f64659l = null;
            invalidate();
        }
    }

    public final void setCustomIconTintProgress(float f2) {
        Integer num;
        Integer num2 = this.u;
        if (num2 == null || (num = this.w) == null) {
            return;
        }
        Object objEvaluate = this.x.evaluate(f2, num2, num);
        Integer num3 = objEvaluate instanceof Integer ? (Integer) objEvaluate : null;
        if (num3 != null) {
            this.o = num3;
            a();
            invalidate();
        }
    }

    public final void setFinalBackgroundColor(Integer num) {
        this.v = num;
    }

    public final void setFinalRadius(float f2) {
        this.f64656i = f2;
    }

    public final void setFinalTintColor(Integer num) {
        this.w = num;
    }

    public final void setIMSplashChangesEnabled(boolean z) {
        this.f64653f = z;
    }

    public final void setIcon(Drawable drawable) {
        if (Intrinsics.e(this.f64660m, drawable)) {
            return;
        }
        this.f64660m = drawable;
        Bitmap bitmapS = drawable != null ? com.facebook.appevents.iap.t.S(drawable, 0, 0, 7) : null;
        if (bitmapS != null) {
            this.n = bitmapS;
        }
        a();
        invalidate();
    }

    public final void setIconAlpha(float f2) {
        float fC = r.c(f2, b.DEFAULT_ASPECT_RATIO, 1.0f);
        if (this.f64654g == fC) {
            return;
        }
        this.f64654g = fC;
        invalidate();
    }

    public final void setIconProgress(float f2) {
        this.y = f2;
    }

    public final void setIconScale(float f2) {
        if (this.f64655h == f2) {
            return;
        }
        this.f64655h = f2;
        invalidate();
    }

    public final void setIconTint(int i2) {
        if (this.w == null || this.u == null) {
            this.o = Integer.valueOf(i2);
            a();
            invalidate();
        }
    }

    public final void setPath(PathMeasure pathMeasure) {
        this.p = pathMeasure;
    }

    public final void setProgress(float f2) {
        if (this.y == f2) {
            return;
        }
        this.y = f2;
        float[] fArr = this.r;
        if (f2 <= 1.0f) {
            PathMeasure pathMeasure = this.p;
            if (pathMeasure == null) {
                return;
            }
            pathMeasure.getPosTan(pathMeasure.getLength() * f2, fArr, null);
            setX(fArr[0]);
            setY(fArr[1]);
            return;
        }
        PathMeasure pathMeasure2 = this.q;
        if (pathMeasure2 == null) {
            return;
        }
        float f3 = f2 - 1.0f;
        if (f3 <= 1.0f) {
            pathMeasure2.getPosTan(pathMeasure2.getLength() * f3, fArr, null);
            setX(fArr[0]);
            setY(fArr[1]);
        }
        if (f2 == 2.0f) {
            this.f64657j.W(Unit.f87273a);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CorneredIconView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CorneredIconView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ CorneredIconView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
