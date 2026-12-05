package in.swiggy.dls.im.componentkit.items.tooltip;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.a1;
import in.swiggy.dls.common_component_kit.model.tooltip.TooltipChromeConfig;
import in.swiggy.dls.common_component_kit.model.tooltip.TooltipPointerConfig;
import in.swiggy.dls.common_component_kit.model.tooltip.TooltipPointerShape;
import java.util.List;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f84142a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f84143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f84144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f84145e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f84146f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f84147g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f84148h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Path f84149i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f84150j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Paint f84151k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Paint f84152l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f84153m;
    public int n;
    public boolean o;
    public boolean p;
    public final Paint q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context) {
        super(context, null, 0);
        context.getClass();
        this.f84142a = getResources().getDisplayMetrics().density * 30.0f;
        this.b = getResources().getDisplayMetrics().density * 12.0f;
        this.f84145e = getResources().getDisplayMetrics().density * 16.0f;
        this.f84148h = true;
        this.f84149i = new Path();
        this.f84150j = new Path();
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f84151k = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(getResources().getDisplayMetrics().density);
        paint2.setColor(-1);
        this.f84152l = paint2;
        this.f84153m = getResources().getDisplayMetrics().density * 16.0f;
        this.n = -1;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        paint3.setColor(this.n);
        paint3.setMaskFilter(new BlurMaskFilter(this.f84153m, BlurMaskFilter.Blur.NORMAL));
        this.q = paint3;
        setLayerType(1, null);
        setWillNotDraw(false);
    }

    public static void a(Path path, PointF pointF, PointF pointF2) {
        float f2 = pointF.x;
        PointF pointF3 = new PointF(a1.a(pointF2.x, f2, 0.4f, f2), pointF.y);
        float f3 = pointF2.x;
        PointF pointF4 = new PointF(f3 - ((f3 - pointF.x) * 0.4f), pointF2.y);
        path.cubicTo(pointF3.x, pointF3.y, pointF4.x, pointF4.y, pointF2.x, pointF2.y);
    }

    public final boolean b() {
        return this.f84144d;
    }

    public final void c() {
        if (this.f84146f) {
            int i2 = this.f84144d ? (int) this.b : 0;
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) this.f84147g);
                layoutParams.topMargin = i2;
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public final void d() {
        float strokeWidth;
        float strokeWidth2;
        float f2;
        float f3;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        Path path = this.f84149i;
        path.reset();
        boolean z = this.o;
        Paint paint = this.q;
        Paint paint2 = this.f84152l;
        if (z) {
            strokeWidth = paint.getStrokeWidth() + paint2.getStrokeWidth() + this.f84153m;
        } else {
            strokeWidth = paint2.getStrokeWidth();
        }
        if (this.o) {
            strokeWidth2 = paint.getStrokeWidth() + paint2.getStrokeWidth() + this.f84153m;
        } else {
            strokeWidth2 = paint2.getStrokeWidth();
        }
        int i2 = (int) strokeWidth;
        boolean z2 = this.f84144d;
        int i3 = 0;
        setPadding(i2, z2 ? (int) strokeWidth2 : 0, i2, z2 ? 0 : (int) strokeWidth2);
        RectF rectF = this.f84144d ? new RectF(strokeWidth, this.b + strokeWidth2, getWidth() - strokeWidth, getHeight() - strokeWidth2) : new RectF(strokeWidth, strokeWidth2, getWidth() - strokeWidth, (getHeight() - this.b) - strokeWidth2);
        float f4 = this.f84145e;
        path.addRoundRect(rectF, f4, f4, Path.Direction.CW);
        List listJ = a0.j(fValueOf, Float.valueOf(this.b), fValueOf);
        float size = this.f84142a / (listJ.size() - 1.0f);
        PointF pointF = null;
        if (this.f84144d) {
            int size2 = listJ.size();
            while (true) {
                f3 = this.f84143c;
                if (i3 >= size2) {
                    break;
                }
                float f5 = (i3 * size) + f3;
                float f6 = this.b;
                float fFloatValue = (strokeWidth2 + f6) - ((((Number) listJ.get(i3)).floatValue() / this.b) * f6);
                PointF pointF2 = new PointF(f5, fFloatValue);
                if (pointF != null) {
                    a(path, pointF, pointF2);
                } else {
                    path.moveTo(f5, fFloatValue);
                }
                i3++;
                pointF = pointF2;
            }
            path.lineTo(f3 + this.f84142a, this.b + strokeWidth2);
            path.lineTo(this.f84143c, this.b + strokeWidth2);
        } else {
            int size3 = listJ.size();
            while (true) {
                f2 = this.f84143c;
                if (i3 >= size3) {
                    break;
                }
                float f7 = (i3 * size) + f2;
                float height = getHeight() - strokeWidth2;
                float f8 = this.b;
                float fFloatValue2 = height - (f8 - ((((Number) listJ.get(i3)).floatValue() / this.b) * f8));
                PointF pointF3 = new PointF(f7, fFloatValue2);
                if (pointF != null) {
                    a(path, pointF, pointF3);
                } else {
                    path.moveTo(f7, fFloatValue2);
                }
                i3++;
                pointF = pointF3;
            }
            path.lineTo(f2 + this.f84142a, (getHeight() - this.b) - strokeWidth2);
            path.lineTo(this.f84143c, (getHeight() - this.b) - strokeWidth2);
        }
        path.close();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        canvas.clipPath(this.f84149i);
        super.dispatchDraw(canvas);
    }

    public final void e() {
        float f2;
        float f3;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        boolean z = this.f84146f;
        Path path = this.f84150j;
        Path path2 = this.f84149i;
        if (z) {
            if (this.f84148h) {
                path2.reset();
                path.reset();
                float f4 = this.f84144d ? this.b : 0.0f;
                float f5 = this.f84147g + f4;
                RectF rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, getWidth(), f5);
                float f6 = this.f84145e;
                path2.addRoundRect(rectF, f6, f6, Path.Direction.CW);
                boolean z2 = this.f84144d;
                if (z2) {
                    f5 = this.b;
                }
                float f7 = this.f84143c;
                float f8 = this.f84142a;
                float f9 = this.b;
                Path path3 = new Path();
                path3.moveTo(in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, 14.9133f), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 7.13609f, z2));
                path3.cubicTo(in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, 17.7407f), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 3.82125f, z2), in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, 19.1544f), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 2.16384f, z2), in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, 21.0f), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 2.16384f, z2));
                path3.cubicTo(in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, 22.8456f), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 2.16384f, z2), in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, 24.2593f), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 3.82126f, z2), in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, 27.0867f), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 7.1361f, z2));
                path3.lineTo(in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, 35.5f), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 17.0f, z2));
                path3.lineTo(in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, 6.5f), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 17.0f, z2));
                path3.close();
                Path path4 = new Path();
                path4.moveTo(in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, 29.0f), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 17.0f, z2));
                path4.lineTo(in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, 42.0f), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 17.0f, z2));
                path4.cubicTo(in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, 37.1882f), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 17.0f, z2), in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, 32.7478f), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 14.5868f, z2), in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, 30.5f), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 11.0f, z2));
                path4.lineTo(in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, 29.0f), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 11.0f, z2));
                path4.close();
                Path path5 = new Path();
                path5.moveTo(in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, 13.0f), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 17.0f, z2));
                path5.lineTo(in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 17.0f, z2));
                path5.cubicTo(in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, 4.81184f), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 17.0f, z2), in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, 9.25224f), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 14.5868f, z2), in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, 11.5f), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 11.0f, z2));
                path5.lineTo(in.swiggy.android.widget.list.expandable.cta.di.a.k(f7, f8, 13.0f), in.swiggy.android.widget.list.expandable.cta.di.a.l(f5, f9, 11.0f, z2));
                path5.close();
                Path.Op op = Path.Op.UNION;
                path3.op(path5, op);
                path3.op(path4, op);
                path.set(path3);
                path2.addPath(path);
                this.f84148h = false;
                return;
            }
            return;
        }
        int i2 = 0;
        path2.reset();
        path.reset();
        RectF rectF2 = this.f84144d ? new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.b, getWidth(), getHeight() - this.b) : new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.b, getWidth(), getHeight() - this.b);
        float f10 = this.f84145e;
        path2.addRoundRect(rectF2, f10, f10, Path.Direction.CW);
        List listJ = a0.j(fValueOf, Float.valueOf(this.b), fValueOf);
        float size = this.f84142a / (listJ.size() - 1.0f);
        PointF pointF = null;
        if (this.f84144d) {
            int size2 = listJ.size();
            while (true) {
                f3 = this.f84143c;
                if (i2 >= size2) {
                    break;
                }
                float f11 = (i2 * size) + f3;
                float f12 = this.b;
                float fFloatValue = f12 - ((((Number) listJ.get(i2)).floatValue() / this.b) * f12);
                PointF pointF2 = new PointF(f11, fFloatValue);
                if (pointF != null) {
                    a(path2, pointF, pointF2);
                } else {
                    path2.moveTo(f11, fFloatValue);
                }
                i2++;
                pointF = pointF2;
            }
            path2.lineTo(f3 + this.f84142a, this.b);
            path2.lineTo(this.f84143c, this.b);
        } else {
            int size3 = listJ.size();
            while (true) {
                f2 = this.f84143c;
                if (i2 >= size3) {
                    break;
                }
                float f13 = (i2 * size) + f2;
                float height = getHeight();
                float f14 = this.b;
                float fFloatValue2 = height - (f14 - ((((Number) listJ.get(i2)).floatValue() / this.b) * f14));
                PointF pointF3 = new PointF(f13, fFloatValue2);
                if (pointF != null) {
                    a(path2, pointF, pointF3);
                } else {
                    path2.moveTo(f13, fFloatValue2);
                }
                i2++;
                pointF = pointF3;
            }
            path2.lineTo(f2 + this.f84142a, getHeight() - this.b);
            path2.lineTo(this.f84143c, getHeight() - this.b);
        }
        path2.close();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        if (this.f84146f) {
            canvas.drawPath(this.f84150j, this.f84151k);
        }
        boolean z = this.o;
        Path path = this.f84149i;
        if (z) {
            canvas.drawPath(path, this.q);
        }
        if (this.p) {
            canvas.drawPath(path, this.f84152l);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (this.f84146f && (i2 != i4 || i3 != i5)) {
            this.f84148h = true;
        }
        if (this.o) {
            d();
        } else {
            e();
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        c();
    }

    public final void setArrowPointingUp(boolean z) {
        this.f84144d = z;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x002e  */
    public final void setChromeConfig(TooltipChromeConfig tooltipChromeConfig) {
        Integer num;
        Float f2;
        TooltipPointerConfig tooltipPointerConfig = tooltipChromeConfig != null ? tooltipChromeConfig.b : null;
        boolean z = (tooltipPointerConfig != null ? tooltipPointerConfig.f79705d : null) == TooltipPointerShape.CURVED_WINGS && tooltipChromeConfig.f79700a != null;
        if (this.f84146f == z) {
            float f3 = this.f84147g;
            Float f4 = tooltipChromeConfig != null ? tooltipChromeConfig.f79700a : null;
            if (f4 == null || f3 != f4.floatValue()) {
                this.f84148h = true;
            }
        } else {
            this.f84148h = true;
        }
        this.f84146f = z;
        this.f84147g = (tooltipChromeConfig == null || (f2 = tooltipChromeConfig.f79700a) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2.floatValue();
        if (tooltipPointerConfig != null && (num = tooltipPointerConfig.f79707f) != null) {
            this.f84151k.setColor(num.intValue());
        }
        c();
        e();
    }
}
