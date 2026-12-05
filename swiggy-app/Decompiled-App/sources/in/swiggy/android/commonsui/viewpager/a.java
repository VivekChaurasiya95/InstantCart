package in.swiggy.android.commonsui.viewpager;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.p;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends ViewPager {
    public final boolean A0;
    public boolean p0;

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p0 = true;
        this.A0 = false;
        if (isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.CommonViewPager);
        try {
            this.p0 = typedArrayObtainStyledAttributes.getBoolean(p.CommonViewPager_swipeable, true);
            this.A0 = typedArrayObtainStyledAttributes.getBoolean(p.CommonViewPager_measureMaxChild, false);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            return this.p0 && super.onInterceptTouchEvent(motionEvent);
        } catch (Throwable th) {
            w.l(a.class.getName(), th);
            return false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final void onMeasure(int i2, int i3) {
        if (this.A0) {
            int i4 = 0;
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                View childAt = getChildAt(i5);
                childAt.measure(i2, View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredHeight > i4) {
                    i4 = measuredHeight;
                }
            }
            if (i4 != 0) {
                i3 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
            }
        }
        super.onMeasure(i2, i3);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            return this.p0 && super.onTouchEvent(motionEvent);
        } catch (Throwable th) {
            w.l(a.class.getName(), th);
            return false;
        }
    }

    public void setSwipable(boolean z) {
        this.p0 = z;
    }
}
