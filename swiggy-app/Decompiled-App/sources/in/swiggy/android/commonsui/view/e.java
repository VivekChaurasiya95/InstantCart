package in.swiggy.android.commonsui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f32791a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f32792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DisplayMetrics f32793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f32794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f32795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f32796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f32797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f32798i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public FadedTrapeziumView$GradientCenter f32799j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f32800k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context) {
        super(context, null, 0, 0);
        context.getClass();
        this.f32791a = new Path();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.b = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f32792c = paint2;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.f32793d = displayMetrics;
        this.f32794e = TypedValue.applyDimension(1, 8.0f, displayMetrics);
        this.f32795f = TypedValue.applyDimension(1, 16.0f, displayMetrics);
        float fApplyDimension = TypedValue.applyDimension(1, 0.5f, displayMetrics);
        this.f32796g = fApplyDimension;
        this.f32797h = new int[]{0, 0};
        this.f32798i = new int[]{0, 0};
        this.f32799j = FadedTrapeziumView$GradientCenter.TOP_LEADING;
        this.f32800k = true;
        paint2.setStrokeWidth(fApplyDimension);
    }

    @NotNull
    public final int[] getFillGradientColors() {
        return this.f32797h;
    }

    @NotNull
    public final FadedTrapeziumView$GradientCenter getGradientCenter() {
        return this.f32799j;
    }

    @NotNull
    public final int[] getStrokeGradientColors() {
        return this.f32798i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float[] fArr;
        canvas.getClass();
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        if (width <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || height <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        boolean z = this.f32800k;
        Paint paint = this.b;
        Paint paint2 = this.f32792c;
        if (z) {
            int i2 = d.f32782a[this.f32799j.ordinal()];
            if (i2 == 1) {
                fArr = new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, height};
            } else {
                if (i2 != 2) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                fArr = new float[]{width, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, height};
            }
            float f2 = fArr[0];
            float f3 = fArr[1];
            float f4 = fArr[2];
            float f5 = fArr[3];
            if (this.f32797h.length == 0) {
                paint.setShader(null);
            } else {
                try {
                    paint.setShader(new LinearGradient(f2, f3, f4, f5, this.f32797h, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
                } catch (Exception unused) {
                }
            }
            if (this.f32798i.length == 0) {
                paint2.setShader(null);
            } else {
                try {
                    paint2.setShader(new LinearGradient(f2, f3, f4, f5, this.f32798i, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.45f, 1.0f}, Shader.TileMode.CLAMP));
                } catch (Exception unused2) {
                }
            }
            this.f32800k = false;
        }
        int length = this.f32797h.length;
        Path path = this.f32791a;
        if (length != 0) {
            canvas.drawPath(path, paint);
        }
        if (this.f32798i.length == 0) {
            return;
        }
        float f6 = this.f32796g;
        if (f6 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            paint2.setStrokeWidth(f6);
            canvas.drawPath(path, paint2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        float f2 = i2;
        float f3 = i3;
        Path path = this.f32791a;
        path.reset();
        float fApplyDimension = f2 - TypedValue.applyDimension(1, 16.0f, this.f32793d);
        float f4 = this.f32794e;
        float f5 = ((f2 - ((2.0f * f4) + fApplyDimension)) / 2.0f) + f4;
        float f6 = this.f32795f;
        float f7 = f5 + f6;
        float f8 = (fApplyDimension + f5) - f6;
        path.moveTo(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3);
        path.lineTo(f5, f6 - 1.0f);
        float f9 = f6 - f6;
        float f10 = f6 + f6;
        path.arcTo(new RectF(f7 - f6, f9, f7 + f6, f10), 180.0f, 90.0f);
        path.lineTo(f8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        path.arcTo(new RectF(f8 - f6, f9, f8 + f6, f10), 270.0f, 90.0f);
        path.lineTo(f2, f3);
        path.lineTo(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3);
        path.close();
        this.f32800k = true;
    }

    public final void setFillGradientColors(@NotNull List<Integer> list) {
        list.getClass();
        setFillGradientColors(CollectionsKt.D0(list));
    }

    public final void setGradientCenter(@NotNull FadedTrapeziumView$GradientCenter fadedTrapeziumView$GradientCenter) {
        fadedTrapeziumView$GradientCenter.getClass();
        if (this.f32799j != fadedTrapeziumView$GradientCenter) {
            this.f32799j = fadedTrapeziumView$GradientCenter;
            this.f32800k = true;
        }
    }

    public final void setStrokeGradientColors(@NotNull List<Integer> list) {
        list.getClass();
        setStrokeGradientColors(CollectionsKt.D0(list));
    }

    public final void setFillGradientColors(@NotNull int[] iArr) {
        iArr.getClass();
        this.f32797h = iArr;
        this.f32800k = true;
    }

    public final void setStrokeGradientColors(@NotNull int[] iArr) {
        iArr.getClass();
        this.f32798i = iArr;
        this.f32800k = true;
    }
}
