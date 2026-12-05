package in.swiggy.android.track.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class BottomAlignedOverflowConstraintLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67858a;
    public int b;

    public /* synthetic */ BottomAlignedOverflowConstraintLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    public final int getFixedWrapperHeight() {
        return this.f67858a;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int measuredHeight;
        super.onLayout(z, i2, i3, i4, i5);
        if (this.f67858a > 0 && (measuredHeight = getMeasuredHeight() - this.b) != 0) {
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                getChildAt(i6).offsetTopAndBottom(measuredHeight);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        if (this.f67858a <= 0) {
            super.onMeasure(i2, i3);
            this.b = getMeasuredHeight();
        } else {
            super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(0, 0));
            this.b = getMeasuredHeight();
            setMeasuredDimension(getMeasuredWidthAndState(), View.resolveSizeAndState(this.f67858a, i3, 0));
        }
    }

    public final void setFixedWrapperHeight(int i2) {
        if (this.f67858a == i2) {
            return;
        }
        this.f67858a = i2;
        requestLayout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomAlignedOverflowConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomAlignedOverflowConstraintLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomAlignedOverflowConstraintLayout(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
