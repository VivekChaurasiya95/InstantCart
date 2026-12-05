package in.swiggy.android.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.x0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class FlowLayout extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68162a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f68164d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f68164d = 8388659;
        b(context, attributeSet);
        a(context, attributeSet, i2, 0);
    }

    public final void a(Context context, AttributeSet attributeSet, int i2, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.gravity}, i2, i3);
        typedArrayObtainStyledAttributes.getClass();
        try {
            int i4 = typedArrayObtainStyledAttributes.getInt(0, 8388659);
            this.f68164d = i4;
            if ((i4 & 112) == 0) {
                this.f68164d = i4 | 48;
            }
            int i5 = this.f68164d;
            if ((i5 & 7) == 0 && (8388615 & i5) == 0) {
                this.f68164d = i5 | 8388611;
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, in.swiggy.android.viewutils.i.FlowLayout, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        this.f68162a = typedArrayObtainStyledAttributes.getDimensionPixelSize(in.swiggy.android.viewutils.i.FlowLayout_lineSpacing, getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_4dp));
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(in.swiggy.android.viewutils.i.FlowLayout_itemSpacing, getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_4dp));
        this.f68163c = typedArrayObtainStyledAttributes.getInteger(in.swiggy.android.viewutils.i.FlowLayout_maxFlowLines, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d3  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6;
        int iMax;
        int i7;
        int iMax2;
        int i8;
        int iL;
        int i9;
        FlowLayout flowLayout = this;
        if (flowLayout.getChildCount() == 0) {
            return;
        }
        WeakHashMap weakHashMap = x0.f10008a;
        int layoutDirection = flowLayout.getLayoutDirection();
        int i10 = 1;
        int i11 = 0;
        boolean z2 = layoutDirection == 1;
        int paddingRight = z2 ? flowLayout.getPaddingRight() : flowLayout.getPaddingLeft();
        int paddingLeft = z2 ? flowLayout.getPaddingLeft() : flowLayout.getPaddingRight();
        int i12 = i4 - i2;
        int i13 = i12 - paddingLeft;
        int i14 = (i12 - paddingRight) - paddingLeft;
        ArrayList arrayList = new ArrayList();
        int paddingTop = flowLayout.getPaddingTop();
        int childCount = flowLayout.getChildCount();
        int measuredWidth = paddingRight;
        int i15 = paddingTop;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = flowLayout.getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    int iM = in.swiggy.android.dovoucher.di.a.m(marginLayoutParams);
                    iL = in.swiggy.android.dovoucher.di.a.l(marginLayoutParams);
                    i8 = iM;
                } else {
                    i8 = 0;
                    iL = 0;
                }
                if (childAt.getMeasuredWidth() + measuredWidth + i8 > i13) {
                    i15 = flowLayout.f68162a + paddingTop;
                    i9 = paddingRight;
                } else {
                    i9 = measuredWidth;
                }
                int i17 = i15;
                childAt.getMeasuredWidth();
                paddingTop = childAt.getMeasuredHeight() + i17;
                arrayList.add(new f(i16, i9, i17, i8, iL));
                measuredWidth = childAt.getMeasuredWidth() + i8 + iL + flowLayout.b + i9;
                i15 = i17;
            }
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(flowLayout.f68164d, layoutDirection);
        int i18 = absoluteGravity & 112;
        for (int i19 = 0; i19 < arrayList.size(); i19 = i6) {
            int i20 = ((f) arrayList.get(i19)).f68208c;
            i6 = i19;
            while (i6 < arrayList.size() && ((f) arrayList.get(i6)).f68208c == i20) {
                i6++;
            }
            List<f> listSubList = arrayList.subList(i19, i6);
            if (listSubList.isEmpty()) {
                iMax = i11;
            } else {
                f fVar = (f) CollectionsKt.U(listSubList);
                f fVar2 = (f) CollectionsKt.c0(listSubList);
                int measuredWidth2 = ((flowLayout.getChildAt(fVar2.f68207a).getMeasuredWidth() + (fVar2.b + fVar2.f68209d)) + fVar2.f68210e) - fVar.b;
                int i21 = absoluteGravity & 7;
                if (i21 == i10) {
                    iMax = Math.max(i11, (i14 - measuredWidth2) / 2);
                } else if (i21 == 3 || i21 != 5) {
                    iMax = i11;
                } else {
                    iMax = Math.max(i11, i14 - measuredWidth2);
                }
            }
            Iterator it = listSubList.iterator();
            int iMax3 = i11;
            while (it.hasNext()) {
                iMax3 = Math.max(iMax3, flowLayout.getChildAt(((f) it.next()).f68207a).getMeasuredHeight());
            }
            for (f fVar3 : listSubList) {
                int i22 = fVar3.f68207a;
                int i23 = fVar3.f68209d;
                View childAt2 = flowLayout.getChildAt(i22);
                int i24 = fVar3.b + iMax;
                int i25 = i24 + i23;
                int measuredWidth3 = childAt2.getMeasuredWidth() + i25;
                int measuredHeight = childAt2.getMeasuredHeight();
                int i26 = absoluteGravity;
                if (i18 == 16) {
                    i7 = 0;
                    iMax2 = Math.max(0, (iMax3 - measuredHeight) / 2);
                } else if (i18 != 80) {
                    iMax2 = 0;
                    i7 = 0;
                } else {
                    i7 = 0;
                    iMax2 = Math.max(0, iMax3 - measuredHeight);
                }
                int i27 = fVar3.f68208c + iMax2;
                int measuredHeight2 = childAt2.getMeasuredHeight() + i27;
                if (z2) {
                    childAt2.layout(i13 - measuredWidth3, i27, (i13 - i24) - i23, measuredHeight2);
                } else {
                    childAt2.layout(i25, i27, measuredWidth3, measuredHeight2);
                }
                flowLayout = this;
                absoluteGravity = i26;
                i11 = i7;
                i10 = 1;
            }
            flowLayout = this;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int size = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i3);
        int i7 = Integer.MIN_VALUE;
        int i8 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i8 - getPaddingRight();
        ArrayList arrayListL = a0.l(0);
        int i9 = paddingTop;
        int i10 = 0;
        int i11 = 0;
        while (i10 < getChildCount()) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i2, i3);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i4 = marginLayoutParams.leftMargin;
                    i5 = marginLayoutParams.rightMargin;
                } else {
                    i4 = 0;
                    i5 = 0;
                }
                int i12 = i4;
                if (childAt.getMeasuredWidth() + paddingLeft + i4 > paddingRight) {
                    paddingLeft = getPaddingLeft();
                    i9 = paddingTop + this.f68162a;
                }
                int measuredWidth = childAt.getMeasuredWidth() + paddingLeft + i12;
                int measuredHeight = childAt.getMeasuredHeight() + i9;
                if (arrayListL.isEmpty()) {
                    i6 = i5;
                } else {
                    i6 = i5;
                    if (measuredHeight > ((Number) CollectionsKt.c0(arrayListL)).intValue()) {
                        arrayListL.add(Integer.valueOf(measuredHeight));
                    }
                }
                if (measuredWidth > i11) {
                    i11 = measuredWidth;
                }
                paddingLeft = childAt.getMeasuredWidth() + i12 + i6 + this.b + paddingLeft;
                paddingTop = measuredHeight;
            }
            i10++;
            i7 = Integer.MIN_VALUE;
        }
        if (mode == i7) {
            size = Math.min(i11, size);
        } else if (mode != 1073741824) {
            size = i11;
        }
        if (this.f68163c > 0) {
            int size3 = arrayListL.size();
            int i13 = this.f68163c;
            if (size3 > i13) {
                paddingTop = ((Number) arrayListL.get(i13)).intValue();
            }
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(paddingTop, size2);
        } else if (mode2 != 1073741824) {
            size2 = paddingTop;
        }
        setMeasuredDimension(size, size2);
    }

    public final void setMaxLines(int i2) {
        this.f68163c = i2;
        requestLayout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlowLayout(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ FlowLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowLayout(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        context.getClass();
        this.f68164d = 8388659;
        b(context, attributeSet);
        a(context, attributeSet, i2, i3);
    }
}
