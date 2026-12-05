package in.swiggy.dls.im.componentkit.items.tooltip;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.camera.camera2.internal.l;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.tooltip.TooltipChromeConfig;
import in.swiggy.dls.common_component_kit.model.tooltip.TooltipPointerConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.r;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class SpotlightTooltipView extends FrameLayout {
    public static final /* synthetic */ int z = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f84098a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f84099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f84100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f84101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function0 f84102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f84103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TooltipChromeConfig f84104h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f84105i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f84106j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f84107k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f84108l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f84109m;
    public float n;
    public float o;
    public float p;
    public boolean q;
    public float r;
    public final Paint s;
    public final Paint t;
    public final Paint u;
    public final Path v;
    public final RectF w;
    public final Path x;
    public a y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpotlightTooltipView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f84098a = new a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, Color.parseColor("#CC000000"), 0.8f, false, null);
        this.b = getResources().getDisplayMetrics().density * 16.0f;
        this.f84099c = Integer.MIN_VALUE;
        this.f84100d = true;
        this.f84105i = getResources().getDisplayMetrics().density * 240.0f;
        this.f84106j = getResources().getDisplayMetrics().density * 126.0f;
        this.f84109m = getResources().getDisplayMetrics().density * 16.0f;
        this.n = getResources().getDisplayMetrics().density * 30.0f;
        this.o = getResources().getDisplayMetrics().density * 12.0f;
        this.r = getResources().getDisplayMetrics().density * 16.0f;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.s = paint;
        Paint paint2 = new Paint(1);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.t = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        paint3.setMaskFilter(new BlurMaskFilter(this.b, BlurMaskFilter.Blur.NORMAL));
        this.u = paint3;
        this.v = new Path();
        this.w = new RectF();
        this.x = new Path();
        setLayerType(2, null);
        setWillNotDraw(false);
        paint.setColor(this.f84098a.f84138f);
        paint.setAlpha((int) (255.0f * this.f84098a.f84139g));
        paint3.setColor(this.f84099c);
    }

    public final void a(Path path) {
        CornerRadius cornerRadius = this.f84098a.f84137e;
        RectF rectF = this.w;
        if (cornerRadius == null || !cornerRadius.a()) {
            path.addRect(rectF, Path.Direction.CW);
            return;
        }
        Float f2 = cornerRadius.f79598a;
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fFloatValue2 = f2 != null ? f2.floatValue() : 0.0f;
        Float f3 = cornerRadius.b;
        float fFloatValue3 = f3 != null ? f3.floatValue() : 0.0f;
        Float f4 = cornerRadius.f79600d;
        float fFloatValue4 = f4 != null ? f4.floatValue() : 0.0f;
        Float f5 = cornerRadius.f79599c;
        if (f5 != null) {
            fFloatValue = f5.floatValue();
        }
        path.addRoundRect(rectF, new float[]{fFloatValue2, fFloatValue2, fFloatValue3, fFloatValue3, fFloatValue4, fFloatValue4, fFloatValue, fFloatValue}, Path.Direction.CW);
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00d5 A[PHI: r1
  0x00d5: PHI (r1v12 float) = (r1v5 float), (r1v14 float) binds: [B:70:0x00e2, B:66:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    public final void b() {
        float fA;
        f fVar;
        float f2;
        float fFloatValue;
        TooltipPointerConfig tooltipPointerConfig;
        Float f3;
        TooltipPointerConfig tooltipPointerConfig2;
        Float f4;
        a aVar = this.f84098a;
        if (aVar.f84135c <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || aVar.f84136d <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        if (width <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || height <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        a aVar2 = this.f84098a;
        float f5 = aVar2.b;
        float f6 = height - (aVar2.f84136d + f5);
        float f7 = this.f84106j;
        boolean z2 = f5 < f7 || f6 < f7 ? !(f5 < f7 && (f6 >= f7 || f5 <= f6)) : f5 > f6;
        float f8 = ((aVar2.f84135c / 2.0f) + aVar2.f84134a) - (this.f84105i / 2.0f);
        TooltipChromeConfig tooltipChromeConfig = this.f84104h;
        RectF rectF = aVar2.f84141i;
        Integer num = null;
        if ((tooltipChromeConfig != null ? tooltipChromeConfig.f79701c : null) != null) {
            rectF = null;
        }
        float f9 = this.f84109m;
        float fFloatValue2 = (tooltipChromeConfig == null || (f4 = tooltipChromeConfig.f79701c) == null) ? f9 : f4.floatValue();
        float f10 = rectF != null ? rectF.left : fFloatValue2;
        float f11 = rectF != null ? rectF.right - this.f84105i : (width - this.f84105i) - fFloatValue2;
        if (f11 >= f10) {
            fA = f8;
        } else {
            fA = rectF != null ? l.a(rectF.width(), this.f84105i, 2.0f, rectF.left) : (width - this.f84105i) / 2.0f;
        }
        if (f11 < f10) {
            fVar = new f(fA, false, false);
        } else {
            fVar = new f(r.c(f8, f10, f11), f8 < f10, f8 > f11);
        }
        float f12 = fVar.f84158a;
        this.f84107k = f12;
        a aVar3 = this.f84098a;
        if (z2) {
            f2 = aVar3.b - this.f84106j;
            if (f2 >= f9) {
                f9 = f2;
            }
        } else {
            float f13 = aVar3.b + aVar3.f84136d;
            f2 = (height - this.f84106j) - f9;
            if (f13 > f2) {
                f9 = f2;
            } else {
                f9 = f13;
            }
        }
        this.f84108l = f9;
        this.q = !z2;
        if (tooltipChromeConfig != null && (tooltipPointerConfig2 = tooltipChromeConfig.b) != null) {
            this.n = tooltipPointerConfig2.f79703a;
            this.o = tooltipPointerConfig2.b;
            this.r = tooltipPointerConfig2.f79704c;
        }
        float f14 = ((aVar3.f84135c / 2.0f) + aVar3.f84134a) - f12;
        boolean z3 = fVar.f84159c;
        boolean z4 = fVar.b;
        if (tooltipChromeConfig == null || (f3 = tooltipChromeConfig.f79702d) == null) {
            fFloatValue = f14 - (this.n / 2.0f);
        } else {
            fFloatValue = f3.floatValue();
            float f15 = this.f84105i;
            float f16 = this.n;
            if (!z4) {
                fFloatValue = z3 ? (f15 - fFloatValue) - f16 : f14 - (f16 / 2.0f);
            }
        }
        float f17 = this.f84105i - this.n;
        float f18 = f17 - 8.0f;
        this.p = f18 >= 8.0f ? r.c(fFloatValue, 8.0f, f18) : f17 / 2.0f;
        c cVar = this.f84101e;
        if (cVar != null) {
            cVar.setX(this.f84107k);
            cVar.setY(this.f84108l);
            if (tooltipChromeConfig != null && (tooltipPointerConfig = tooltipChromeConfig.b) != null) {
                Integer num2 = tooltipPointerConfig.f79706e;
                Integer num3 = tooltipPointerConfig.f79707f;
                Integer num4 = tooltipPointerConfig.f79708g;
                if (z4) {
                    num = num2;
                } else {
                    num = z3 ? num4 : num3;
                }
            }
            float f19 = this.n;
            float f20 = this.o;
            float f21 = this.p;
            boolean z5 = this.q;
            float f22 = this.r;
            if (cVar.f84142a != f19 || cVar.b != f20 || cVar.f84143c != f21 || cVar.f84144d != z5 || cVar.f84145e != f22) {
                cVar.f84148h = true;
            }
            cVar.f84142a = f19;
            cVar.b = f20;
            cVar.f84143c = f21;
            cVar.f84144d = z5;
            cVar.f84145e = f22;
            if (num != null) {
                cVar.f84151k.setColor(num.intValue());
            }
            cVar.c();
            if (cVar.o) {
                cVar.d();
            } else {
                cVar.e();
            }
            cVar.invalidate();
        }
    }

    public final a c(a aVar) {
        RectF rectF;
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        int i2 = iArr[0];
        if (i2 == 0 && iArr[1] == 0) {
            return aVar;
        }
        float f2 = aVar.f84134a - i2;
        float f3 = aVar.b - iArr[1];
        RectF rectF2 = aVar.f84141i;
        if (rectF2 != null) {
            float f4 = rectF2.left;
            int i3 = iArr[0];
            float f5 = rectF2.top;
            int i4 = iArr[1];
            rectF = new RectF(f4 - i3, f5 - i4, rectF2.right - i3, rectF2.bottom - i4);
        } else {
            rectF = null;
        }
        return new a(f2, f3, aVar.f84135c, aVar.f84136d, aVar.f84137e, aVar.f84138f, aVar.f84139g, aVar.f84140h, rectF);
    }

    public final c getTooltipContainer() {
        return this.f84101e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.v.reset();
        this.x.reset();
        this.s.reset();
        this.t.reset();
        this.u.reset();
        setLayerType(0, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        canvas.drawRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getWidth(), getHeight(), this.s);
        a aVar = this.f84098a;
        float f2 = aVar.f84135c;
        if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            float f3 = aVar.f84136d;
            if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                float f4 = aVar.f84134a;
                float f5 = aVar.b;
                this.w.set(f4, f5, f2 + f4, f3 + f5);
                if (this.f84100d) {
                    Path path = this.x;
                    path.reset();
                    a(path);
                    canvas.drawPath(path, this.u);
                }
                Path path2 = this.v;
                path2.reset();
                a(path2);
                canvas.drawPath(path2, this.t);
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        a aVar = this.y;
        if (aVar != null) {
            this.f84098a = c(aVar);
        }
        b();
    }

    public final void setOnOverlayClickListener(@NotNull Function0<Unit> function0) {
        function0.getClass();
        setOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(23, function0));
    }

    public final void setOnTooltipClickListener(@NotNull Function0<Unit> function0) {
        function0.getClass();
        this.f84102f = function0;
    }

    public final void setSpotlightConfig(@NotNull a aVar) {
        aVar.getClass();
        this.y = aVar;
        a aVarC = c(aVar);
        this.f84098a = aVarC;
        int i2 = aVarC.f84138f;
        Paint paint = this.s;
        paint.setColor(i2);
        paint.setAlpha((int) (255.0f * this.f84098a.f84139g));
        b();
        invalidate();
    }

    public final void setTooltipContainer(c cVar) {
        this.f84101e = cVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpotlightTooltipView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpotlightTooltipView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ SpotlightTooltipView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
