package in.swiggy.android.dash.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dash.m;

/* JADX INFO: loaded from: classes3.dex */
public class DottedVerticalDividerView extends View {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f41352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f41353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f41354h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f41355a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41358e;

    public DottedVerticalDividerView(Context context) {
        super(context);
        this.f41355a = new Paint(1);
        a(null);
    }

    public final void a(AttributeSet attributeSet) {
        f41352f = getResources().getDimensionPixelSize(g.default_dotted_divider_view_gap_between_dots);
        f41353g = getResources().getDimensionPixelSize(g.default_dotted_divider_view_dot_size);
        int color = getContext().getColor(f.default_dotted_divider_view_dot_color);
        f41354h = color;
        this.b = f41352f;
        int i2 = f41353g;
        this.f41356c = i2;
        this.f41357d = i2;
        this.f41358e = color;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, m.DottedDividerView);
            this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(m.DottedDividerView_gapBetweenDots, f41352f);
            this.f41356c = typedArrayObtainStyledAttributes.getDimensionPixelSize(m.DottedDividerView_dotWidth, f41353g);
            this.f41357d = typedArrayObtainStyledAttributes.getDimensionPixelSize(m.DottedDividerView_dotHeight, f41353g);
            this.f41358e = typedArrayObtainStyledAttributes.getColor(m.DottedDividerView_dividerDotColor, f41354h);
            typedArrayObtainStyledAttributes.recycle();
        }
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.f41355a;
        paint.setStyle(style);
        paint.setColor(this.f41358e);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int measuredHeight = ((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) / (this.f41357d + this.b);
        int i2 = 0;
        while (i2 < measuredHeight) {
            Canvas canvas2 = canvas;
            canvas2.drawRect(paddingLeft, paddingTop, this.f41356c + paddingLeft, this.f41357d + paddingTop, this.f41355a);
            paddingTop += this.f41357d + this.b;
            i2++;
            canvas = canvas2;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        setMeasuredDimension(f41353g, View.MeasureSpec.getSize(i3));
    }

    public DottedVerticalDividerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41355a = new Paint(1);
        a(attributeSet);
    }

    public DottedVerticalDividerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f41355a = new Paint(1);
        a(attributeSet);
    }

    public DottedVerticalDividerView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f41355a = new Paint(1);
        a(attributeSet);
    }
}
