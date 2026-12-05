package in.swiggy.android.blpathways.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public final class BlPathwaysFadeContainer extends FrameLayout {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f30663h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f30664a;
    public AdaptiveBlPathwaysTabRow b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BlPathwaysIndicatorView f30665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f30666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f30669g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlPathwaysFadeContainer(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.f30664a = paint;
        this.f30669g = new f(1, this);
    }

    public final View a() {
        View view = this.f30666d;
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(in.swiggy.android.blpathways.j.baseline_view);
        if (viewFindViewById == null) {
            return null;
        }
        this.f30666d = viewFindViewById;
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            this.f30667e = kotlin.comparisons.b.d(marginLayoutParams.getMarginStart(), marginLayoutParams.getMarginEnd(), marginLayoutParams.leftMargin, marginLayoutParams.rightMargin);
        }
        return viewFindViewById;
    }

    public final void b() {
        View viewA;
        if (this.f30668f) {
            return;
        }
        AdaptiveBlPathwaysTabRow adaptiveBlPathwaysTabRow = this.b;
        if (adaptiveBlPathwaysTabRow == null) {
            adaptiveBlPathwaysTabRow = (AdaptiveBlPathwaysTabRow) findViewById(in.swiggy.android.blpathways.j.row_pathways);
            if (adaptiveBlPathwaysTabRow == null) {
                adaptiveBlPathwaysTabRow = null;
            } else {
                this.b = adaptiveBlPathwaysTabRow;
                f fVar = this.f30669g;
                adaptiveBlPathwaysTabRow.h(fVar);
                adaptiveBlPathwaysTabRow.a(fVar);
            }
        }
        if (adaptiveBlPathwaysTabRow == null || (viewA = a()) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewA.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        r rVar = adaptiveBlPathwaysTabRow.f30655g;
        int i2 = (rVar == null || rVar.f30740m || rVar.getScrollX() <= 0 || adaptiveBlPathwaysTabRow.getFadeStartX() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? this.f30667e : 0;
        r rVar2 = adaptiveBlPathwaysTabRow.f30655g;
        int i3 = (rVar2 == null || rVar2.f30740m || rVar2.getScrollX() >= rVar2.u()) ? this.f30667e : 0;
        if (marginLayoutParams.getMarginStart() == i2 && marginLayoutParams.leftMargin == i2 && marginLayoutParams.getMarginEnd() == i3 && marginLayoutParams.rightMargin == i3) {
            return;
        }
        marginLayoutParams.setMarginStart(i2);
        marginLayoutParams.leftMargin = i2;
        marginLayoutParams.setMarginEnd(i3);
        marginLayoutParams.rightMargin = i3;
        viewA.setLayoutParams(marginLayoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        r rVar;
        r rVar2;
        canvas.getClass();
        AdaptiveBlPathwaysTabRow adaptiveBlPathwaysTabRow = this.b;
        View view = null;
        if (adaptiveBlPathwaysTabRow == null) {
            adaptiveBlPathwaysTabRow = (AdaptiveBlPathwaysTabRow) findViewById(in.swiggy.android.blpathways.j.row_pathways);
            if (adaptiveBlPathwaysTabRow == null) {
                adaptiveBlPathwaysTabRow = null;
            } else {
                this.b = adaptiveBlPathwaysTabRow;
                f fVar = this.f30669g;
                adaptiveBlPathwaysTabRow.h(fVar);
                adaptiveBlPathwaysTabRow.a(fVar);
            }
        }
        float f2 = getResources().getDisplayMetrics().density;
        float f3 = (adaptiveBlPathwaysTabRow == null || !adaptiveBlPathwaysTabRow.m()) ? 40.0f * f2 : 32.0f * f2;
        float f4 = f2 * 20.0f;
        float fC = adaptiveBlPathwaysTabRow != null ? kotlin.ranges.r.c(adaptiveBlPathwaysTabRow.getFadeStartX(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getWidth()) : 0.0f;
        float width = getWidth() - fC;
        boolean z = adaptiveBlPathwaysTabRow != null && f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f3 < width && (rVar2 = adaptiveBlPathwaysTabRow.f30655g) != null && !rVar2.f30740m && rVar2.getScrollX() > 0;
        boolean z2 = adaptiveBlPathwaysTabRow != null && f4 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f4 < width && (rVar = adaptiveBlPathwaysTabRow.f30655g) != null && !rVar.f30740m && rVar.getScrollX() < rVar.u();
        if (!z && !z2) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getWidth(), getHeight(), null);
        super.dispatchDraw(canvas);
        Paint paint2 = this.f30664a;
        if (z) {
            float f5 = fC + f3;
            paint2.setShader(new LinearGradient(fC, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, -16777216, Shader.TileMode.CLAMP));
            View viewA = a();
            if (viewA != null && fC > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && viewA.getVisibility() == 0 && viewA.getHeight() > 0) {
                view = viewA;
            }
            if (view == null) {
                paint = paint2;
                canvas.drawRect(fC, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, getHeight(), paint);
            } else {
                paint = paint2;
                canvas.drawRect(fC, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, view.getTop(), paint);
                if (view.getBottom() < getHeight()) {
                    canvas.drawRect(fC, view.getBottom(), f5, getHeight(), paint);
                }
            }
        } else {
            paint = paint2;
        }
        if (z2) {
            float width2 = getWidth() - f4;
            paint.setShader(new LinearGradient(width2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getWidth(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -16777216, 0, Shader.TileMode.CLAMP));
            canvas.drawRect(width2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getWidth(), getHeight(), paint);
        }
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        AdaptiveBlPathwaysTabRow adaptiveBlPathwaysTabRow = this.b;
        if (adaptiveBlPathwaysTabRow != null) {
            adaptiveBlPathwaysTabRow.h(this.f30669g);
        }
        this.b = null;
        this.f30665c = null;
        this.f30666d = null;
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        b();
        invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        BlPathwaysIndicatorView blPathwaysIndicatorView = this.f30665c;
        if (blPathwaysIndicatorView == null) {
            blPathwaysIndicatorView = (BlPathwaysIndicatorView) findViewById(in.swiggy.android.blpathways.j.indicator_view);
            if (blPathwaysIndicatorView != null) {
                this.f30665c = blPathwaysIndicatorView;
            } else {
                blPathwaysIndicatorView = null;
            }
        }
        if (blPathwaysIndicatorView != null) {
            if (blPathwaysIndicatorView.getVisibility() == 8) {
                blPathwaysIndicatorView = null;
            }
            if (blPathwaysIndicatorView == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = blPathwaysIndicatorView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            int paddingRight = getPaddingRight() + getPaddingLeft() + (marginLayoutParams != null ? marginLayoutParams.leftMargin : 0) + (marginLayoutParams != null ? marginLayoutParams.rightMargin : 0);
            int paddingBottom = getPaddingBottom() + getPaddingTop() + (marginLayoutParams != null ? marginLayoutParams.topMargin : 0) + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0);
            int measuredWidth = getMeasuredWidth() - paddingRight;
            if (measuredWidth < 0) {
                measuredWidth = 0;
            }
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int measuredHeight = getMeasuredHeight() - paddingBottom;
            blPathwaysIndicatorView.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight >= 0 ? measuredHeight : 0, 1073741824));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BlPathwaysFadeContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BlPathwaysFadeContainer(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ BlPathwaysFadeContainer(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
