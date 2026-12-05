package androidx.compose.ui.window;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.core.view.k2;
import androidx.core.view.o0;
import androidx.core.view.x;
import androidx.core.view.x0;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends androidx.compose.ui.platform.a implements x {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Window f8838j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h1 f8839k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f8840l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f8841m;
    public boolean n;
    public boolean o;

    public l(Context context, Window window) {
        super(context);
        this.f8838j = window;
        this.f8839k = androidx.compose.runtime.t.p(j.f8836a);
        WeakHashMap weakHashMap = x0.f10008a;
        o0.m(this, this);
        x0.q(this, new androidx.compose.ui.viewinterop.a(1, this));
    }

    @Override // androidx.compose.ui.platform.a
    public final void a(androidx.compose.runtime.m mVar, final int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1735448596);
        int i3 = (i0Var.i(this) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            ((Function2) ((w2) this.f8839k).getValue()).invoke(i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(i2) { // from class: androidx.compose.ui.window.DialogLayout$Content$4
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iT = androidx.compose.runtime.j.t(1);
                    this.b.a((androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    @Override // androidx.compose.ui.platform.a
    public final void g(boolean z, int i2, int i3, int i4, int i5) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i6 = i4 - i2;
        int i7 = i5 - i3;
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int paddingLeft = (((i6 - measuredWidth) - paddingRight) / 2) + getPaddingLeft();
        int paddingTop = (((i7 - measuredHeight) - paddingBottom) / 2) + getPaddingTop();
        childAt.layout(paddingLeft, paddingTop, measuredWidth + paddingLeft, measuredHeight + paddingTop);
    }

    @Override // androidx.compose.ui.platform.a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.o;
    }

    @Override // androidx.core.view.x
    public final k2 h(View view, k2 k2Var) {
        if (!this.f8841m) {
            View childAt = getChildAt(0);
            int iMax = Math.max(0, childAt.getLeft());
            int iMax2 = Math.max(0, childAt.getTop());
            int iMax3 = Math.max(0, getWidth() - childAt.getRight());
            int iMax4 = Math.max(0, getHeight() - childAt.getBottom());
            if (iMax != 0 || iMax2 != 0 || iMax3 != 0 || iMax4 != 0) {
                return k2Var.f9964a.n(iMax, iMax2, iMax3, iMax4);
            }
        }
        return k2Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    @Override // androidx.compose.ui.platform.a
    public final void i(int i2, int i3) {
        int iA;
        int iMin;
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.i(i2, i3);
            return;
        }
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        int mode = View.MeasureSpec.getMode(i3);
        Window window = this.f8838j;
        if (mode != Integer.MIN_VALUE || this.f8840l || window.getAttributes().height != -2) {
            iA = size2;
        } else if (this.f8841m) {
            int i4 = Build.VERSION.SDK_INT;
            if (i4 < 30) {
                iA = g.f8833a.a(window);
            } else if (i4 < 32) {
                iA = i.f8835a.a(window);
            } else {
                iA = size2;
            }
        } else {
            iA = size2 + 1;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i5 = size - paddingRight;
        if (i5 < 0) {
            i5 = 0;
        }
        int i6 = iA - paddingBottom;
        int i7 = i6 >= 0 ? i6 : 0;
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE);
        }
        if (mode != 0) {
            i3 = View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE);
        }
        childAt.measure(i2, i3);
        if (mode2 == Integer.MIN_VALUE) {
            size = Math.min(size, childAt.getMeasuredWidth() + paddingRight);
        } else if (mode2 != 1073741824) {
            size = childAt.getMeasuredWidth() + paddingRight;
        }
        if (mode != Integer.MIN_VALUE) {
            iMin = mode != 1073741824 ? childAt.getMeasuredHeight() + paddingBottom : size2;
        } else {
            iMin = Math.min(size2, childAt.getMeasuredHeight() + paddingBottom);
        }
        setMeasuredDimension(size, iMin);
        if (this.f8841m || childAt.getMeasuredHeight() + paddingBottom <= size2 || window.getAttributes().height != -2) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        if (this.f8840l) {
            return;
        }
        window.setLayout(-1, -1);
    }
}
