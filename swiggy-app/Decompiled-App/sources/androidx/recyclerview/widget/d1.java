package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.work.impl.model.z f11419a;
    public RecyclerView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.work.impl.model.e f11420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.work.impl.model.e f11421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r1 f11422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11423f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11424g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f11425h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11426i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11427j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11428k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11429l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11430m;
    public int n;
    public int o;

    public d1() {
        androidx.appcompat.app.w wVar = new androidx.appcompat.app.w(this);
        androidx.appcompat.app.v vVar = new androidx.appcompat.app.v(this, 11);
        this.f11420c = new androidx.work.impl.model.e(wVar);
        this.f11421d = new androidx.work.impl.model.e(vVar);
        this.f11423f = false;
        this.f11424g = false;
        this.f11425h = true;
        this.f11426i = true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX WARN: Code duplicated, block: B:5:0x0010  */
    public static int I(boolean z, int i2, int i3, int i4, int i5) {
        int iMax = Math.max(0, i2 - i4);
        if (z) {
            if (i5 >= 0) {
                i3 = 1073741824;
            } else if (i5 != -1 || (i3 != Integer.MIN_VALUE && (i3 == 0 || i3 != 1073741824))) {
                i3 = 0;
                i5 = 0;
            } else {
                i5 = iMax;
            }
        } else if (i5 >= 0) {
            i3 = 1073741824;
        } else if (i5 == -1) {
            i5 = iMax;
        } else if (i5 != -2) {
            i3 = 0;
            i5 = 0;
        } else if (i3 == Integer.MIN_VALUE || i3 == 1073741824) {
            i5 = iMax;
            i3 = Integer.MIN_VALUE;
        } else {
            i5 = iMax;
            i3 = 0;
        }
        return View.MeasureSpec.makeMeasureSpec(i5, i3);
    }

    public static int K(View view) {
        return view.getBottom() + ((e1) view.getLayoutParams()).b.bottom;
    }

    public static int L(View view) {
        return view.getLeft() - ((e1) view.getLayoutParams()).b.left;
    }

    public static int M(View view) {
        Rect rect = ((e1) view.getLayoutParams()).b;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public static int N(View view) {
        Rect rect = ((e1) view.getLayoutParams()).b;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public static int O(View view) {
        return view.getRight() + ((e1) view.getLayoutParams()).b.right;
    }

    public static int P(View view) {
        return view.getTop() - ((e1) view.getLayoutParams()).b.top;
    }

    public static int S(View view) {
        return ((e1) view.getLayoutParams()).a();
    }

    public static c1 T(Context context, AttributeSet attributeSet, int i2, int i3) {
        c1 c1Var = new c1();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.recyclerview.c.RecyclerView, i2, i3);
        c1Var.f11399a = typedArrayObtainStyledAttributes.getInt(androidx.recyclerview.c.RecyclerView_android_orientation, 1);
        c1Var.b = typedArrayObtainStyledAttributes.getInt(androidx.recyclerview.c.RecyclerView_spanCount, 1);
        c1Var.f11400c = typedArrayObtainStyledAttributes.getBoolean(androidx.recyclerview.c.RecyclerView_reverseLayout, false);
        c1Var.f11401d = typedArrayObtainStyledAttributes.getBoolean(androidx.recyclerview.c.RecyclerView_stackFromEnd, false);
        typedArrayObtainStyledAttributes.recycle();
        return c1Var;
    }

    public static boolean X(int i2, int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (i4 > 0 && i2 != i4) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i2;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i2;
        }
        return true;
    }

    public static void Y(View view, int i2, int i3, int i4, int i5) {
        e1 e1Var = (e1) view.getLayoutParams();
        Rect rect = e1Var.b;
        view.layout(i2 + rect.left + ((ViewGroup.MarginLayoutParams) e1Var).leftMargin, i3 + rect.top + ((ViewGroup.MarginLayoutParams) e1Var).topMargin, (i4 - rect.right) - ((ViewGroup.MarginLayoutParams) e1Var).rightMargin, (i5 - rect.bottom) - ((ViewGroup.MarginLayoutParams) e1Var).bottomMargin);
    }

    public static int s(int i2, int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? Math.max(i3, i4) : size;
        }
        return Math.min(size, Math.max(i3, i4));
    }

    public int A(s1 s1Var) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
    public boolean A0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = this.n - getPaddingRight();
        int paddingBottom = this.o - getPaddingBottom();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i2 = left - paddingLeft;
        int iMin = Math.min(0, i2);
        int i3 = top - paddingTop;
        int iMin2 = Math.min(0, i3);
        int i4 = iWidth - paddingRight;
        int iMax = Math.max(0, i4);
        int iMax2 = Math.max(0, iHeight - paddingBottom);
        if (R() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i2, iMax);
            }
            iMax = iMin;
        } else if (iMax == 0) {
            iMax = Math.max(iMin, i4);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i3, iMax2);
        }
        int[] iArr = {iMax, iMin2};
        int i5 = iArr[0];
        int i6 = iArr[1];
        if (z2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int paddingLeft2 = getPaddingLeft();
                int paddingTop2 = getPaddingTop();
                int paddingRight2 = this.n - getPaddingRight();
                int paddingBottom2 = this.o - getPaddingBottom();
                Rect rect2 = this.b.f11355j;
                RecyclerView.T(rect2, focusedChild);
                if (rect2.left - i5 < paddingRight2 && rect2.right - i5 > paddingLeft2 && rect2.top - i6 < paddingBottom2 && rect2.bottom - i6 > paddingTop2) {
                    if (i5 == 0) {
                    }
                    if (z) {
                        recyclerView.scrollBy(i5, i6);
                        return true;
                    }
                    recyclerView.x0(i5, i6, null);
                    return true;
                }
            }
        } else if (i5 == 0 || i6 != 0) {
            if (z) {
                recyclerView.scrollBy(i5, i6);
                return true;
            }
            recyclerView.x0(i5, i6, null);
            return true;
        }
        return false;
    }

    public final void B(l1 l1Var) {
        for (int iH = H() - 1; iH >= 0; iH--) {
            View viewG = G(iH);
            w1 w1VarS = RecyclerView.S(viewG);
            if (!w1VarS.N()) {
                if (!w1VarS.x() || w1VarS.z() || this.b.f11358m.b) {
                    G(iH);
                    this.f11419a.f(iH);
                    l1Var.k(viewG);
                    this.b.f11352g.k(w1VarS);
                } else {
                    if (G(iH) != null) {
                        androidx.work.impl.model.z zVar = this.f11419a;
                        int iX = zVar.x(iH);
                        t0 t0Var = (t0) zVar.b;
                        View childAt = t0Var.f11563a.getChildAt(iX);
                        if (childAt != null) {
                            if (((f) zVar.f12685c).f(iX)) {
                                zVar.V(childAt);
                            }
                            t0Var.a(iX);
                        }
                    }
                    l1Var.j(w1VarS);
                }
            }
        }
    }

    public final void B0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public View C(int i2) {
        int iH = H();
        for (int i3 = 0; i3 < iH; i3++) {
            View viewG = G(i3);
            w1 w1VarS = RecyclerView.S(viewG);
            if (w1VarS != null && w1VarS.s() == i2 && !w1VarS.N() && (this.b.p1.f11555g || !w1VarS.z())) {
                return viewG;
            }
        }
        return null;
    }

    public abstract int C0(int i2, l1 l1Var, s1 s1Var);

    public abstract e1 D();

    public abstract void D0(int i2);

    public e1 E(Context context, AttributeSet attributeSet) {
        return new e1(context, attributeSet);
    }

    public int E0(int i2, l1 l1Var, s1 s1Var) {
        return 0;
    }

    public e1 F(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof e1) {
            return new e1((e1) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new e1((ViewGroup.MarginLayoutParams) layoutParams) : new e1(layoutParams);
    }

    public final void F0(RecyclerView recyclerView) {
        G0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public final View G(int i2) {
        androidx.work.impl.model.z zVar = this.f11419a;
        if (zVar != null) {
            return zVar.l(i2);
        }
        return null;
    }

    public final void G0(int i2, int i3) {
        this.n = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        this.f11429l = mode;
        if (mode == 0 && !RecyclerView.j2) {
            this.n = 0;
        }
        this.o = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i3);
        this.f11430m = mode2;
        if (mode2 != 0 || RecyclerView.j2) {
            return;
        }
        this.o = 0;
    }

    public final int H() {
        androidx.work.impl.model.z zVar = this.f11419a;
        if (zVar != null) {
            return zVar.n();
        }
        return 0;
    }

    public void H0(Rect rect, int i2, int i3) {
        int paddingRight = getPaddingRight() + getPaddingLeft() + rect.width();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + rect.height();
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        this.b.setMeasuredDimension(s(i2, paddingRight, recyclerView.getMinimumWidth()), s(i3, paddingBottom, this.b.getMinimumHeight()));
    }

    public final void I0(int i2, int i3) {
        int iH = H();
        if (iH == 0) {
            this.b.t(i2, i3);
            return;
        }
        int i4 = Integer.MIN_VALUE;
        int i5 = Integer.MAX_VALUE;
        int i6 = Integer.MIN_VALUE;
        int i7 = Integer.MAX_VALUE;
        for (int i8 = 0; i8 < iH; i8++) {
            View viewG = G(i8);
            Rect rect = this.b.f11355j;
            RecyclerView.T(rect, viewG);
            int i9 = rect.left;
            if (i9 < i7) {
                i7 = i9;
            }
            int i10 = rect.right;
            if (i10 > i4) {
                i4 = i10;
            }
            int i11 = rect.top;
            if (i11 < i5) {
                i5 = i11;
            }
            int i12 = rect.bottom;
            if (i12 > i6) {
                i6 = i12;
            }
        }
        this.b.f11355j.set(i7, i5, i4, i6);
        H0(this.b.f11355j, i2, i3);
    }

    public int J(l1 l1Var, s1 s1Var) {
        return -1;
    }

    public final void J0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.b = null;
            this.f11419a = null;
            this.n = 0;
            this.o = 0;
        } else {
            this.b = recyclerView;
            this.f11419a = recyclerView.f11351f;
            this.n = recyclerView.getWidth();
            this.o = recyclerView.getHeight();
        }
        this.f11429l = 1073741824;
        this.f11430m = 1073741824;
    }

    final boolean K0(View view, int i2, int i3, e1 e1Var) {
        return (!view.isLayoutRequested() && this.f11425h && X(view.getWidth(), i2, ((ViewGroup.MarginLayoutParams) e1Var).width) && X(view.getHeight(), i3, ((ViewGroup.MarginLayoutParams) e1Var).height)) ? false : true;
    }

    public boolean L0() {
        return false;
    }

    public final boolean M0(View view, int i2, int i3, e1 e1Var) {
        return (this.f11425h && X(view.getMeasuredWidth(), i2, ((ViewGroup.MarginLayoutParams) e1Var).width) && X(view.getMeasuredHeight(), i3, ((ViewGroup.MarginLayoutParams) e1Var).height)) ? false : true;
    }

    public void N0(RecyclerView recyclerView, s1 s1Var, int i2) {
        Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
    }

    public final void O0(r1 r1Var) {
        r1 r1Var2 = this.f11422e;
        if (r1Var2 != null && r1Var != r1Var2 && r1Var2.d()) {
            this.f11422e.m();
        }
        this.f11422e = r1Var;
        r1Var.l(this.b, this);
    }

    public boolean P0() {
        return false;
    }

    public final int Q() {
        RecyclerView recyclerView = this.b;
        v0 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.e();
        }
        return 0;
    }

    public final int R() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        return recyclerView.getLayoutDirection();
    }

    public int U(l1 l1Var, s1 s1Var) {
        return -1;
    }

    public final void V(Rect rect, View view) {
        Matrix matrix;
        Rect rect2 = ((e1) view.getLayoutParams()).b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.b.f11357l;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public boolean W() {
        return false;
    }

    public final void Z(View view) {
        e1 e1Var = (e1) view.getLayoutParams();
        Rect rectU = this.b.U(view);
        int i2 = rectU.left + rectU.right;
        int i3 = rectU.top + rectU.bottom;
        int I = I(p(), this.n, this.f11429l, getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) e1Var).leftMargin + ((ViewGroup.MarginLayoutParams) e1Var).rightMargin + i2, ((ViewGroup.MarginLayoutParams) e1Var).width);
        int I2 = I(q(), this.o, this.f11430m, getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) e1Var).topMargin + ((ViewGroup.MarginLayoutParams) e1Var).bottomMargin + i3, ((ViewGroup.MarginLayoutParams) e1Var).height);
        if (K0(view, I, I2, e1Var)) {
            view.measure(I, I2);
        }
    }

    public void a0(int i2) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            int iN = recyclerView.f11351f.n();
            for (int i3 = 0; i3 < iN; i3++) {
                recyclerView.f11351f.l(i3).offsetLeftAndRight(i2);
            }
        }
    }

    public void b0(int i2) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            int iN = recyclerView.f11351f.n();
            for (int i3 = 0; i3 < iN; i3++) {
                recyclerView.f11351f.l(i3).offsetTopAndBottom(i2);
            }
        }
    }

    public void d0(RecyclerView recyclerView) {
    }

    public View f0(View view, int i2, l1 l1Var, s1 s1Var) {
        return null;
    }

    public void g0(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.b;
        l1 l1Var = recyclerView.f11348c;
        s1 s1Var = recyclerView.p1;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z = true;
        if (!recyclerView.canScrollVertically(1) && !this.b.canScrollVertically(-1) && !this.b.canScrollHorizontally(-1) && !this.b.canScrollHorizontally(1)) {
            z = false;
        }
        accessibilityEvent.setScrollable(z);
        v0 v0Var = this.b.f11358m;
        if (v0Var != null) {
            accessibilityEvent.setItemCount(v0Var.e());
        }
    }

    public final int getPaddingBottom() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int getPaddingEnd() {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            return 0;
        }
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        return recyclerView.getPaddingEnd();
    }

    public final int getPaddingLeft() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int getPaddingRight() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int getPaddingStart() {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            return 0;
        }
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        return recyclerView.getPaddingStart();
    }

    public final int getPaddingTop() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public void h0(l1 l1Var, s1 s1Var, androidx.core.view.accessibility.e eVar) {
        if (this.b.canScrollVertically(-1) || this.b.canScrollHorizontally(-1)) {
            eVar.a(8192);
            eVar.y(true);
        }
        if (this.b.canScrollVertically(1) || this.b.canScrollHorizontally(1)) {
            eVar.a(4096);
            eVar.y(true);
        }
        eVar.p(androidx.core.view.accessibility.d.a(U(l1Var, s1Var), J(l1Var, s1Var), 0));
    }

    public final void i0(View view, androidx.core.view.accessibility.e eVar) {
        w1 w1VarS = RecyclerView.S(view);
        if (w1VarS == null || w1VarS.z()) {
            return;
        }
        androidx.work.impl.model.z zVar = this.f11419a;
        if (((ArrayList) zVar.f12686d).contains(w1VarS.f11577a)) {
            return;
        }
        RecyclerView recyclerView = this.b;
        j0(recyclerView.f11348c, recyclerView.p1, view, eVar);
    }

    public void j0(l1 l1Var, s1 s1Var, View view, androidx.core.view.accessibility.e eVar) {
    }

    public final void l(View view) {
        m(view, -1, false);
    }

    public final void m(View view, int i2, boolean z) {
        w1 w1VarS = RecyclerView.S(view);
        if (z || w1VarS.z()) {
            androidx.collection.z0 z0Var = (androidx.collection.z0) this.b.f11352g.f12634a;
            k2 k2VarA = (k2) z0Var.get(w1VarS);
            if (k2VarA == null) {
                k2VarA = k2.a();
                z0Var.put(w1VarS, k2VarA);
            }
            k2VarA.f11499a |= 1;
        } else {
            this.b.f11352g.k(w1VarS);
        }
        e1 e1Var = (e1) view.getLayoutParams();
        if (w1VarS.P() || w1VarS.A()) {
            if (w1VarS.A()) {
                w1VarS.O();
            } else {
                w1VarS.k();
            }
            this.f11419a.d(view, i2, view.getLayoutParams(), false);
        } else {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.b;
            androidx.work.impl.model.z zVar = this.f11419a;
            if (parent == recyclerView) {
                f fVar = (f) zVar.f12685c;
                int iIndexOfChild = ((t0) zVar.b).f11563a.indexOfChild(view);
                int iB = (iIndexOfChild == -1 || fVar.d(iIndexOfChild)) ? -1 : iIndexOfChild - fVar.b(iIndexOfChild);
                if (i2 == -1) {
                    i2 = this.f11419a.n();
                }
                if (iB == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.F());
                }
                if (iB != i2) {
                    d1 d1Var = this.b.n;
                    View viewG = d1Var.G(iB);
                    if (viewG == null) {
                        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iB + d1Var.b.toString());
                    }
                    d1Var.G(iB);
                    d1Var.f11419a.f(iB);
                    e1 e1Var2 = (e1) viewG.getLayoutParams();
                    w1 w1VarS2 = RecyclerView.S(viewG);
                    boolean z2 = w1VarS2.z();
                    RecyclerView recyclerView2 = d1Var.b;
                    if (z2) {
                        androidx.collection.z0 z0Var2 = (androidx.collection.z0) recyclerView2.f11352g.f12634a;
                        k2 k2VarA2 = (k2) z0Var2.get(w1VarS2);
                        if (k2VarA2 == null) {
                            k2VarA2 = k2.a();
                            z0Var2.put(w1VarS2, k2VarA2);
                        }
                        k2VarA2.f11499a = 1 | k2VarA2.f11499a;
                    } else {
                        recyclerView2.f11352g.k(w1VarS2);
                    }
                    d1Var.f11419a.d(viewG, i2, e1Var2, w1VarS2.z());
                }
            } else {
                zVar.c(view, i2, false);
                e1Var.f11440c = true;
                r1 r1Var = this.f11422e;
                if (r1Var != null && r1Var.d()) {
                    this.f11422e.g(view);
                }
            }
        }
        if (e1Var.f11441d) {
            w1VarS.f11577a.invalidate();
            e1Var.f11441d = false;
        }
    }

    public void n(String str) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.m(str);
        }
    }

    public final void o(Rect rect, View view) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.U(view));
        }
    }

    public abstract boolean p();

    public void p0(RecyclerView recyclerView, int i2, int i3) {
        o0(i2);
    }

    public boolean q() {
        return false;
    }

    public abstract void q0(l1 l1Var, s1 s1Var);

    public boolean r(e1 e1Var) {
        return e1Var != null;
    }

    public void r0(s1 s1Var) {
    }

    public void s0(Parcelable parcelable) {
    }

    public Parcelable t0() {
        return null;
    }

    public void u0(int i2) {
    }

    public int v(s1 s1Var) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0063 A[PHI: r9
  0x0063: PHI (r9v8 int) = (r9v5 int), (r9v11 int) binds: [B:29:0x0080, B:20:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    public boolean v0(l1 l1Var, s1 s1Var, int i2, Bundle bundle) {
        int paddingTop;
        int paddingLeft;
        int i3;
        int i4;
        if (this.b == null) {
            return false;
        }
        int iHeight = this.o;
        int iWidth = this.n;
        Rect rect = new Rect();
        if (this.b.getMatrix().isIdentity() && this.b.getGlobalVisibleRect(rect)) {
            iHeight = rect.height();
            iWidth = rect.width();
        }
        if (i2 == 4096) {
            paddingTop = this.b.canScrollVertically(1) ? (iHeight - getPaddingTop()) - getPaddingBottom() : 0;
            if (this.b.canScrollHorizontally(1)) {
                paddingLeft = (iWidth - getPaddingLeft()) - getPaddingRight();
                i3 = paddingTop;
                i4 = paddingLeft;
            } else {
                i3 = paddingTop;
                i4 = 0;
            }
        } else if (i2 != 8192) {
            i4 = 0;
            i3 = 0;
        } else {
            paddingTop = this.b.canScrollVertically(-1) ? -((iHeight - getPaddingTop()) - getPaddingBottom()) : 0;
            if (this.b.canScrollHorizontally(-1)) {
                paddingLeft = -((iWidth - getPaddingLeft()) - getPaddingRight());
                i3 = paddingTop;
                i4 = paddingLeft;
            } else {
                i3 = paddingTop;
                i4 = 0;
            }
        }
        if (i3 == 0 && i4 == 0) {
            return false;
        }
        this.b.w0(i4, i3, null, Integer.MIN_VALUE, true);
        return true;
    }

    public int w(s1 s1Var) {
        return 0;
    }

    public final void w0() {
        for (int iH = H() - 1; iH >= 0; iH--) {
            androidx.work.impl.model.z zVar = this.f11419a;
            int iX = zVar.x(iH);
            t0 t0Var = (t0) zVar.b;
            View childAt = t0Var.f11563a.getChildAt(iX);
            if (childAt != null) {
                if (((f) zVar.f12685c).f(iX)) {
                    zVar.V(childAt);
                }
                t0Var.a(iX);
            }
        }
    }

    public int x(s1 s1Var) {
        return 0;
    }

    public final void x0(l1 l1Var) {
        for (int iH = H() - 1; iH >= 0; iH--) {
            if (!RecyclerView.S(G(iH)).N()) {
                View viewG = G(iH);
                if (G(iH) != null) {
                    androidx.work.impl.model.z zVar = this.f11419a;
                    int iX = zVar.x(iH);
                    t0 t0Var = (t0) zVar.b;
                    View childAt = t0Var.f11563a.getChildAt(iX);
                    if (childAt != null) {
                        if (((f) zVar.f12685c).f(iX)) {
                            zVar.V(childAt);
                        }
                        t0Var.a(iX);
                    }
                }
                l1Var.i(viewG);
            }
        }
    }

    public int y(s1 s1Var) {
        return 0;
    }

    public final void y0(l1 l1Var) {
        ArrayList arrayList;
        int size = l1Var.f11505a.size();
        int i2 = size - 1;
        while (true) {
            arrayList = l1Var.f11505a;
            if (i2 < 0) {
                break;
            }
            View view = ((w1) arrayList.get(i2)).f11577a;
            w1 w1VarS = RecyclerView.S(view);
            if (!w1VarS.N()) {
                w1VarS.K(false);
                if (w1VarS.B()) {
                    this.b.removeDetachedView(view, false);
                }
                a1 a1Var = this.b.M;
                if (a1Var != null) {
                    a1Var.e(w1VarS);
                }
                w1VarS.K(true);
                w1 w1VarS2 = RecyclerView.S(view);
                w1VarS2.n = null;
                w1VarS2.o = false;
                w1VarS2.k();
                l1Var.j(w1VarS2);
            }
            i2--;
        }
        arrayList.clear();
        ArrayList arrayList2 = l1Var.b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.b.invalidate();
        }
    }

    public int z(s1 s1Var) {
        return 0;
    }

    public final void z0(View view, l1 l1Var) {
        androidx.work.impl.model.z zVar = this.f11419a;
        t0 t0Var = (t0) zVar.b;
        int iIndexOfChild = t0Var.f11563a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            if (((f) zVar.f12685c).f(iIndexOfChild)) {
                zVar.V(view);
            }
            t0Var.a(iIndexOfChild);
        }
        l1Var.i(view);
    }

    public void c0() {
    }

    public void l0() {
    }

    public void e0(RecyclerView recyclerView) {
    }

    public void o0(int i2) {
    }

    public void k0(int i2, int i3) {
    }

    public void m0(int i2, int i3) {
    }

    public void n0(int i2, int i3) {
    }

    public void u(int i2, androidx.compose.runtime.composer.gapbuffer.changelist.m0 m0Var) {
    }

    public void t(int i2, int i3, s1 s1Var, androidx.compose.runtime.composer.gapbuffer.changelist.m0 m0Var) {
    }
}
