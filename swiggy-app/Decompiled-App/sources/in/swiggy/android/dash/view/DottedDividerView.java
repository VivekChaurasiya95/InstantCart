package in.swiggy.android.dash.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.view.f;
import in.swiggy.android.dash.m;

/* JADX INFO: loaded from: classes3.dex */
public class DottedDividerView extends View implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f41342i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f41343j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f41344k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f41345a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f41350g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f41351h;

    public DottedDividerView(Context context) {
        super(context);
        this.f41345a = new Paint(1);
        this.f41349f = 0;
        this.f41350g = 4;
        this.f41351h = false;
        a(null);
    }

    public final void a(AttributeSet attributeSet) {
        f41342i = getResources().getDimensionPixelSize(g.default_dotted_divider_view_gap_between_dots);
        f41343j = getResources().getDimensionPixelSize(g.default_dotted_divider_view_dot_size);
        int color = getContext().getColor(in.swiggy.android.commonsui.ui.f.default_dotted_divider_view_dot_color);
        f41344k = color;
        this.b = f41342i;
        int i2 = f41343j;
        this.f41346c = i2;
        this.f41347d = i2;
        this.f41348e = color;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, m.DottedDividerView);
            this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(m.DottedDividerView_gapBetweenDots, f41342i);
            this.f41346c = typedArrayObtainStyledAttributes.getDimensionPixelSize(m.DottedDividerView_dotWidth, f41343j);
            this.f41347d = typedArrayObtainStyledAttributes.getDimensionPixelSize(m.DottedDividerView_dotHeight, f41343j);
            this.f41348e = typedArrayObtainStyledAttributes.getColor(m.DottedDividerView_dividerDotColor, f41344k);
            try {
                String string = typedArrayObtainStyledAttributes.getString(m.DottedDividerView_dividerDotColorStr);
                if (!TextUtils.isEmpty(string)) {
                    this.f41348e = Color.parseColor(string);
                }
            } catch (Exception e2) {
                w.l("DottedDividerView", e2);
            }
            if (typedArrayObtainStyledAttributes.hasValue(m.DottedDividerView_visibilityWhenLoading)) {
                setVisibilityWhenLoading(typedArrayObtainStyledAttributes.getInteger(m.DottedDividerView_visibilityWhenLoading, 4));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.f41345a;
        paint.setStyle(style);
        paint.setColor(this.f41348e);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) / (this.f41346c + this.b);
        int i2 = 0;
        while (i2 < measuredWidth) {
            Canvas canvas2 = canvas;
            canvas2.drawRect(paddingLeft, paddingTop, this.f41346c + paddingLeft, this.f41347d + paddingTop, this.f41345a);
            paddingLeft += this.f41346c + this.b;
            i2++;
            canvas = canvas2;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        setMeasuredDimension(View.MeasureSpec.getSize(i2), f41343j);
    }

    @Override // in.swiggy.android.commonsui.view.f
    public void setContentLoading(boolean z) {
        if (!z) {
            setVisibility(this.f41349f);
            return;
        }
        this.f41351h = true;
        setVisibility(this.f41350g);
        this.f41351h = false;
    }

    public void setDotColor(int i2) {
        this.f41348e = i2;
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        if (!this.f41351h) {
            this.f41349f = i2;
        }
        super.setVisibility(i2);
    }

    public void setVisibilityWhenLoading(int i2) {
        this.f41350g = i2;
    }

    public DottedDividerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41345a = new Paint(1);
        this.f41349f = 0;
        this.f41350g = 4;
        this.f41351h = false;
        a(attributeSet);
    }

    public DottedDividerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f41345a = new Paint(1);
        this.f41349f = 0;
        this.f41350g = 4;
        this.f41351h = false;
        a(attributeSet);
    }

    public DottedDividerView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f41345a = new Paint(1);
        this.f41349f = 0;
        this.f41350g = 4;
        this.f41351h = false;
        a(attributeSet);
    }
}
