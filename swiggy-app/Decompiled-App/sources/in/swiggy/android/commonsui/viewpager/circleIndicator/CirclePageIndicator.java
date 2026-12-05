package in.swiggy.android.commonsui.viewpager.circleIndicator;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import com.google.gson.internal.c;
import in.swiggy.android.commonsui.ui.d;
import in.swiggy.android.commonsui.ui.e;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.ui.k;
import in.swiggy.android.commonsui.ui.p;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;

/* JADX INFO: loaded from: classes4.dex */
public class CirclePageIndicator extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f33016a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f33017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f33018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33021g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f33022h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f33023i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f33024j;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33025a;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f33025a);
        }
    }

    public CirclePageIndicator(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.f33017c = paint2;
        Paint paint3 = new Paint(1);
        this.f33018d = paint3;
        this.f33024j = 0;
        if (isInEditMode()) {
            return;
        }
        Resources resources = getResources();
        int color = context.getColor(f.default_circle_indicator_page_color);
        int color2 = context.getColor(f.default_circle_indicator_fill_color);
        int integer = resources.getInteger(k.default_circle_indicator_orientation);
        int color3 = context.getColor(f.default_circle_indicator_stroke_color);
        float dimension = resources.getDimension(g.default_circle_indicator_stroke_width);
        float dimension2 = resources.getDimension(g.default_circle_indicator_radius);
        boolean z = resources.getBoolean(e.default_circle_indicator_centered);
        boolean z2 = resources.getBoolean(e.default_circle_indicator_snap);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.CirclePageIndicator, i2, 0);
        this.f33022h = typedArrayObtainStyledAttributes.getBoolean(p.CirclePageIndicator_centered, z);
        this.f33021g = typedArrayObtainStyledAttributes.getInt(p.CirclePageIndicator_android_orientation, integer);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(typedArrayObtainStyledAttributes.getColor(p.CirclePageIndicator_pageColor, color));
        paint2.setStyle(style);
        paint2.setColor(typedArrayObtainStyledAttributes.getColor(p.CirclePageIndicator_strokeColor, color3));
        paint2.setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(p.CirclePageIndicator_strokeWidth, dimension));
        paint3.setStyle(style);
        paint3.setColor(typedArrayObtainStyledAttributes.getColor(p.CirclePageIndicator_fillColor, color2));
        this.f33016a = typedArrayObtainStyledAttributes.getDimension(p.CirclePageIndicator_radius, dimension2);
        this.f33023i = typedArrayObtainStyledAttributes.getBoolean(p.CirclePageIndicator_snap, z2);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(p.CirclePageIndicator_android_background);
        if (drawable != null) {
            setBackgroundDrawable(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int a(int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            return size;
        }
        int i3 = this.f33024j;
        float paddingRight = getPaddingRight() + getPaddingLeft();
        float f2 = this.f33016a;
        int i4 = (int) (((i3 - 1) * f2) + (i3 * 2 * f2) + paddingRight + 1.0f);
        return mode == Integer.MIN_VALUE ? Math.min(i4, size) : i4;
    }

    public final int b(int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            return size;
        }
        int paddingTop = (int) ((this.f33016a * 2.0f) + getPaddingTop() + getPaddingBottom() + 1.0f);
        return mode == Integer.MIN_VALUE ? Math.min(paddingTop, size) : paddingTop;
    }

    public int getFillColor() {
        return this.f33018d.getColor();
    }

    public int getOrientation() {
        return this.f33021g;
    }

    public int getPageColor() {
        return this.b.getColor();
    }

    public float getRadius() {
        return this.f33016a;
    }

    public int getStrokeColor() {
        return this.f33017c.getColor();
    }

    public float getStrokeWidth() {
        return this.f33017c.getStrokeWidth();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int height;
        int paddingTop;
        int paddingBottom;
        int paddingLeft;
        float f2;
        float f3;
        super.onDraw(canvas);
        int i2 = this.f33024j;
        if (i2 == 0) {
            return;
        }
        if (this.f33019e >= i2) {
            setCurrentItem(i2 - 1);
            return;
        }
        if (this.f33021g == 0) {
            height = getWidth();
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
            paddingLeft = getPaddingTop();
        } else {
            height = getHeight();
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
            paddingLeft = getPaddingLeft();
        }
        float strokeWidth = this.f33016a;
        float f4 = 4.0f * strokeWidth;
        float f5 = paddingLeft + strokeWidth;
        float f6 = paddingTop + strokeWidth;
        if (this.f33022h) {
            f6 += (((height - paddingTop) - paddingBottom) / 2.0f) - ((i2 * f4) / 2.0f);
        }
        Paint paint = this.f33017c;
        if (paint.getStrokeWidth() > b.DEFAULT_ASPECT_RATIO) {
            strokeWidth -= paint.getStrokeWidth() / 2.0f;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            float f7 = (i3 * f4) + f6;
            if (this.f33021g == 0) {
                f3 = f5;
            } else {
                f3 = f7;
                f7 = f5;
            }
            Paint paint2 = this.b;
            if (paint2.getAlpha() > 0) {
                canvas.drawCircle(f7, f3, strokeWidth, paint2);
            }
            float f8 = this.f33016a;
            if (strokeWidth != f8) {
                canvas.drawCircle(f7, f3, f8, paint);
            }
        }
        boolean z = this.f33023i;
        float f9 = (z ? this.f33020f : this.f33019e) * f4;
        if (!z) {
            f9 += b.DEFAULT_ASPECT_RATIO * f4;
        }
        if (this.f33021g == 0) {
            float f10 = f6 + f9;
            f2 = f5;
            f5 = f10;
        } else {
            f2 = f6 + f9;
        }
        canvas.drawCircle(f5, f2, this.f33016a, this.f33018d);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        if (this.f33021g == 0) {
            setMeasuredDimension(a(i2), b(i3));
        } else {
            setMeasuredDimension(b(i2), a(i3));
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i2 = savedState.f33025a;
        this.f33019e = i2;
        this.f33020f = i2;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f33025a = this.f33019e;
        return savedState;
    }

    public void setCentered(boolean z) {
        this.f33022h = z;
        invalidate();
    }

    public void setCurrentItem(int i2) {
        this.f33019e = i2;
        this.f33020f = i2;
        invalidate();
    }

    public void setFillColor(int i2) {
        this.f33018d.setColor(i2);
        invalidate();
    }

    public void setOrientation(int i2) {
        if (i2 != 0 && i2 != 1) {
            c.t("Orientation must be either HORIZONTAL or VERTICAL.");
        } else {
            this.f33021g = i2;
            requestLayout();
        }
    }

    public void setPageColor(int i2) {
        this.b.setColor(i2);
        invalidate();
    }

    public void setRadius(float f2) {
        this.f33016a = f2;
        invalidate();
    }

    public void setSnap(boolean z) {
        this.f33023i = z;
        invalidate();
    }

    public void setStrokeColor(int i2) {
        this.f33017c.setColor(i2);
        invalidate();
    }

    public void setStrokeWidth(float f2) {
        this.f33017c.setStrokeWidth(f2);
        invalidate();
    }

    public void setTotalPagesCount(int i2) {
        if (this.f33024j == i2) {
            return;
        }
        this.f33024j = i2;
        requestLayout();
    }

    public CirclePageIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, d.vpiCirclePageIndicatorStyle);
    }

    public CirclePageIndicator(Context context) {
        this(context, null);
    }
}
