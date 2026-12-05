package in.swiggy.android.track.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import in.swiggy.android.track.p;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class ClippedOverflowLayout extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67859a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f67860c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClippedOverflowLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f67859a = -1;
        this.b = -1;
        this.f67860c = 8388659;
        setClipChildren(false);
        setClipToPadding(false);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.ClippedOverflowLayout);
            typedArrayObtainStyledAttributes.getClass();
            this.f67859a = typedArrayObtainStyledAttributes.getDimensionPixelSize(p.ClippedOverflowLayout_maxChildWidth, -1);
            this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(p.ClippedOverflowLayout_maxChildHeight, -1);
            this.f67860c = typedArrayObtainStyledAttributes.getInt(p.ClippedOverflowLayout_childGravity, this.f67860c);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        layoutParams.getClass();
        return layoutParams instanceof ViewGroup.MarginLayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        int iSave = canvas.save();
        canvas.clipRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        attributeSet.getClass();
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public final int getChildGravity() {
        return this.f67860c;
    }

    public final int getMaxChildHeight() {
        return this.b;
    }

    public final int getMaxChildWidth() {
        return this.f67859a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        layoutParams.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int i8 = this.f67860c;
        int i9 = i8 & 7;
        int i10 = i8 & 112;
        if (i9 != 1) {
            i6 = (i9 == 5 || i9 == 8388613) ? (width - measuredWidth) - marginLayoutParams.rightMargin : paddingLeft + marginLayoutParams.leftMargin;
        } else {
            i6 = paddingLeft + (((width - paddingLeft) - measuredWidth) / 2);
        }
        if (i10 != 16) {
            i7 = i10 != 80 ? paddingTop + marginLayoutParams.topMargin : (height - measuredHeight) - marginLayoutParams.bottomMargin;
        } else {
            i7 = paddingTop + (((height - paddingTop) - measuredHeight) / 2);
        }
        childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        View childAt = getChildAt(0);
        if (childAt != null) {
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            layoutParams.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i4 = this.f67859a;
            if (i4 == -1) {
                i4 = size;
            }
            int i5 = this.b;
            if (i5 == -1) {
                i5 = size2;
            }
            childAt.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(i5, 1073741824), getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        }
        setMeasuredDimension(size, size2);
    }

    public final void setChildGravity(int i2) {
        this.f67860c = i2;
    }

    public final void setMaxChildHeight(int i2) {
        this.b = i2;
    }

    public final void setMaxChildWidth(int i2) {
        this.f67859a = i2;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        layoutParams.getClass();
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClippedOverflowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClippedOverflowLayout(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ClippedOverflowLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
