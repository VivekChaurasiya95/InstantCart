package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean E;
    public int F;
    public int[] G;
    public View[] H;
    public final SparseIntArray I;
    public final SparseIntArray J;
    public final f2 K;
    public final Rect L;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new f2();
        this.L = new Rect();
        H1(d1.T(context, attributeSet, i2, i3).b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final int A(s1 s1Var) {
        return U0(s1Var);
    }

    public final void A1() {
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
    }

    public final int B1(int i2, int i3) {
        if (this.p != 1 || !m1()) {
            int[] iArr = this.G;
            return iArr[i3 + i2] - iArr[i2];
        }
        int[] iArr2 = this.G;
        int i4 = this.F;
        return iArr2[i4 - i2] - iArr2[(i4 - i2) - i3];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final int C0(int i2, l1 l1Var, s1 s1Var) {
        I1();
        A1();
        return super.C0(i2, l1Var, s1Var);
    }

    public final int C1() {
        return this.F;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final e1 D() {
        return this.p == 0 ? new b0(-2, -1) : new b0(-1, -2);
    }

    public final int D1(int i2, l1 l1Var, s1 s1Var) {
        boolean z = s1Var.f11555g;
        f2 f2Var = this.K;
        if (!z) {
            int i3 = this.F;
            f2Var.getClass();
            return f2.c(i2, i3);
        }
        int iB = l1Var.b(i2);
        if (iB != -1) {
            int i4 = this.F;
            f2Var.getClass();
            return f2.c(iB, i4);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i2);
        return 0;
    }

    @Override // androidx.recyclerview.widget.d1
    public final e1 E(Context context, AttributeSet attributeSet) {
        b0 b0Var = new b0(context, attributeSet);
        b0Var.f11387e = -1;
        b0Var.f11388f = 0;
        return b0Var;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final int E0(int i2, l1 l1Var, s1 s1Var) {
        I1();
        A1();
        return super.E0(i2, l1Var, s1Var);
    }

    public final int E1(int i2, l1 l1Var, s1 s1Var) {
        boolean z = s1Var.f11555g;
        f2 f2Var = this.K;
        if (!z) {
            int i3 = this.F;
            f2Var.getClass();
            return i2 % i3;
        }
        int i4 = this.J.get(i2, -1);
        if (i4 != -1) {
            return i4;
        }
        int iB = l1Var.b(i2);
        if (iB != -1) {
            int i5 = this.F;
            f2Var.getClass();
            return iB % i5;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i2);
        return 0;
    }

    @Override // androidx.recyclerview.widget.d1
    public final e1 F(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            b0 b0Var = new b0((ViewGroup.MarginLayoutParams) layoutParams);
            b0Var.f11387e = -1;
            b0Var.f11388f = 0;
            return b0Var;
        }
        b0 b0Var2 = new b0(layoutParams);
        b0Var2.f11387e = -1;
        b0Var2.f11388f = 0;
        return b0Var2;
    }

    public final int F1(int i2, l1 l1Var, s1 s1Var) {
        boolean z = s1Var.f11555g;
        f2 f2Var = this.K;
        if (!z) {
            f2Var.getClass();
            return 1;
        }
        int i3 = this.I.get(i2, -1);
        if (i3 != -1) {
            return i3;
        }
        if (l1Var.b(i2) != -1) {
            f2Var.getClass();
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i2);
        return 1;
    }

    public final void G1(View view, int i2, boolean z) {
        int I;
        int I2;
        b0 b0Var = (b0) view.getLayoutParams();
        Rect rect = b0Var.b;
        int i3 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) b0Var).topMargin + ((ViewGroup.MarginLayoutParams) b0Var).bottomMargin;
        int i4 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) b0Var).leftMargin + ((ViewGroup.MarginLayoutParams) b0Var).rightMargin;
        int iB1 = B1(b0Var.f11387e, b0Var.f11388f);
        if (this.p == 1) {
            I2 = d1.I(false, iB1, i2, i4, ((ViewGroup.MarginLayoutParams) b0Var).width);
            I = d1.I(true, this.r.n(), this.f11430m, i3, ((ViewGroup.MarginLayoutParams) b0Var).height);
        } else {
            int I3 = d1.I(false, iB1, i2, i3, ((ViewGroup.MarginLayoutParams) b0Var).height);
            int I4 = d1.I(true, this.r.n(), this.f11429l, i4, ((ViewGroup.MarginLayoutParams) b0Var).width);
            I = I3;
            I2 = I4;
        }
        e1 e1Var = (e1) view.getLayoutParams();
        if (z ? M0(view, I2, I, e1Var) : K0(view, I2, I, e1Var)) {
            view.measure(I2, I);
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final void H0(Rect rect, int i2, int i3) {
        int iS;
        int iS2;
        if (this.G == null) {
            super.H0(rect, i2, i3);
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.p == 1) {
            int iHeight = rect.height() + paddingBottom;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
            iS2 = d1.s(i3, iHeight, recyclerView.getMinimumHeight());
            int[] iArr = this.G;
            iS = d1.s(i2, iArr[iArr.length - 1] + paddingRight, this.b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + paddingRight;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = androidx.core.view.x0.f10008a;
            iS = d1.s(i2, iWidth, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.G;
            iS2 = d1.s(i3, iArr2[iArr2.length - 1] + paddingBottom, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(iS, iS2);
    }

    public final void H1(int i2) {
        if (i2 == this.F) {
            return;
        }
        this.E = true;
        if (i2 < 1) {
            com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i2, "Span count should be at least 1. Provided "));
            return;
        }
        this.F = i2;
        this.K.d();
        B0();
    }

    public final void I1() {
        int paddingBottom;
        int paddingTop;
        if (this.p == 1) {
            paddingBottom = this.n - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            paddingBottom = this.o - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        z1(paddingBottom - paddingTop);
    }

    @Override // androidx.recyclerview.widget.d1
    public int J(l1 l1Var, s1 s1Var) {
        if (this.p == 1) {
            return this.F;
        }
        if (s1Var.b() < 1) {
            return 0;
        }
        return D1(s1Var.b() - 1, l1Var, s1Var) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final boolean P0() {
        return this.z == null && !this.E;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void R0(s1 s1Var, f0 f0Var, androidx.compose.runtime.composer.gapbuffer.changelist.m0 m0Var) {
        int i2;
        int i3 = this.F;
        for (int i4 = 0; i4 < this.F && (i2 = f0Var.f11445d) >= 0 && i2 < s1Var.b() && i3 > 0; i4++) {
            m0Var.b(f0Var.f11445d, Math.max(0, f0Var.f11448g));
            this.K.getClass();
            i3--;
            f0Var.f11445d += f0Var.f11446e;
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final int U(l1 l1Var, s1 s1Var) {
        if (this.p == 0) {
            return this.F;
        }
        if (s1Var.b() < 1) {
            return 0;
        }
        return D1(s1Var.b() - 1, l1Var, s1Var) + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e2, code lost:
    
        if (r13 == (r2 > r15)) goto L57;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View f0(View view, int i2, l1 l1Var, s1 s1Var) {
        View viewH;
        int iH;
        int i3;
        int iH2;
        View view2;
        View view3;
        int i4;
        int i5;
        l1 l1Var2 = l1Var;
        s1 s1Var2 = s1Var;
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || (viewH = recyclerView.H(view)) == null || ((ArrayList) this.f11419a.f12686d).contains(viewH)) {
            viewH = null;
        }
        if (viewH != null) {
            b0 b0Var = (b0) viewH.getLayoutParams();
            int i6 = b0Var.f11387e;
            int i7 = b0Var.f11388f + i6;
            if (super.f0(view, i2, l1Var, s1Var) != null) {
                if ((V0(i2) == 1) != this.u) {
                    iH2 = H() - 1;
                    iH = -1;
                    i3 = -1;
                } else {
                    iH = H();
                    i3 = 1;
                    iH2 = 0;
                }
                boolean z = this.p == 1 && m1();
                int iD1 = D1(iH2, l1Var2, s1Var2);
                View view4 = null;
                int i8 = -1;
                int i9 = -1;
                int iMin = 0;
                int i10 = iH2;
                int iMin2 = 0;
                View view5 = null;
                while (true) {
                    view2 = view5;
                    if (i10 == iH) {
                        break;
                    }
                    int iD2 = D1(i10, l1Var2, s1Var2);
                    View viewG = G(i10);
                    if (viewG == viewH) {
                        break;
                    }
                    if (!viewG.hasFocusable() || iD2 == iD1) {
                        b0 b0Var2 = (b0) viewG.getLayoutParams();
                        int i11 = b0Var2.f11387e;
                        view3 = viewH;
                        int i12 = b0Var2.f11388f + i11;
                        if (viewG.hasFocusable() && i11 == i6 && i12 == i7) {
                            return viewG;
                        }
                        if (!(viewG.hasFocusable() && view4 == null) && (viewG.hasFocusable() || view2 != null)) {
                            i4 = iH;
                            int iMin3 = Math.min(i12, i7) - Math.max(i11, i6);
                            if (viewG.hasFocusable()) {
                                if (iMin3 <= iMin) {
                                    if (iMin3 == iMin) {
                                    }
                                    i5 = iMin;
                                }
                                i5 = iMin;
                            } else if (view4 == null) {
                                i5 = iMin;
                                if (!this.f11420c.l(viewG) || !this.f11421d.l(viewG)) {
                                    if (iMin3 <= iMin2) {
                                        if (iMin3 == iMin2) {
                                            if (z == (i11 > i8)) {
                                            }
                                        }
                                    }
                                }
                            } else {
                                i5 = iMin;
                            }
                            i10 += i3;
                            l1Var2 = l1Var;
                            s1Var2 = s1Var;
                            viewH = view3;
                            iH = i4;
                        } else {
                            i5 = iMin;
                            i4 = iH;
                        }
                        boolean zHasFocusable = viewG.hasFocusable();
                        int i13 = b0Var2.f11387e;
                        if (zHasFocusable) {
                            iMin = Math.min(i12, i7) - Math.max(i11, i6);
                            view4 = viewG;
                            i9 = i13;
                            view5 = view2;
                        } else {
                            iMin2 = Math.min(i12, i7) - Math.max(i11, i6);
                            i8 = i13;
                            iMin = i5;
                            view5 = viewG;
                        }
                        i10 += i3;
                        l1Var2 = l1Var;
                        s1Var2 = s1Var;
                        viewH = view3;
                        iH = i4;
                    } else {
                        if (view4 != null) {
                            break;
                        }
                        view3 = viewH;
                        i5 = iMin;
                        i4 = iH;
                    }
                    view5 = view2;
                    iMin = i5;
                    i10 += i3;
                    l1Var2 = l1Var;
                    s1Var2 = s1Var;
                    viewH = view3;
                    iH = i4;
                }
                return view4 != null ? view4 : view2;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View g1(l1 l1Var, s1 s1Var, boolean z, boolean z2) {
        int i2;
        int iH;
        int iH2 = H();
        int i3 = 1;
        if (z2) {
            iH = H() - 1;
            i2 = -1;
            i3 = -1;
        } else {
            i2 = iH2;
            iH = 0;
        }
        int iB = s1Var.b();
        W0();
        int iM = this.r.m();
        int i4 = this.r.i();
        View view = null;
        View view2 = null;
        while (iH != i2) {
            View viewG = G(iH);
            int iS = d1.S(viewG);
            if (iS >= 0 && iS < iB && E1(iS, l1Var, s1Var) == 0) {
                if (((e1) viewG.getLayoutParams()).f11439a.z()) {
                    if (view2 == null) {
                        view2 = viewG;
                    }
                } else {
                    if (this.r.g(viewG) < i4 && this.r.d(viewG) >= iM) {
                        return viewG;
                    }
                    if (view == null) {
                        view = viewG;
                    }
                }
            }
            iH += i3;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void h0(l1 l1Var, s1 s1Var, androidx.core.view.accessibility.e eVar) {
        super.h0(l1Var, s1Var, eVar);
        eVar.n(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.d1
    public final void j0(l1 l1Var, s1 s1Var, View view, androidx.core.view.accessibility.e eVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b0)) {
            i0(view, eVar);
            return;
        }
        b0 b0Var = (b0) layoutParams;
        int iD1 = D1(b0Var.f11439a.s(), l1Var, s1Var);
        int i2 = this.p;
        int i3 = b0Var.f11387e;
        int i4 = b0Var.f11388f;
        if (i2 == 0) {
            eVar.q(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.e.a(false, i3, i4, iD1, 1));
        } else {
            eVar.q(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.e.a(false, iD1, 1, i3, i4));
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final void k0(int i2, int i3) {
        f2 f2Var = this.K;
        f2Var.d();
        ((SparseIntArray) f2Var.b).clear();
    }

    @Override // androidx.recyclerview.widget.d1
    public final void l0() {
        f2 f2Var = this.K;
        f2Var.d();
        ((SparseIntArray) f2Var.b).clear();
    }

    @Override // androidx.recyclerview.widget.d1
    public final void m0(int i2, int i3) {
        f2 f2Var = this.K;
        f2Var.d();
        ((SparseIntArray) f2Var.b).clear();
    }

    @Override // androidx.recyclerview.widget.d1
    public final void n0(int i2, int i3) {
        f2 f2Var = this.K;
        f2Var.d();
        ((SparseIntArray) f2Var.b).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void n1(l1 l1Var, s1 s1Var, f0 f0Var, e0 e0Var) {
        int i2;
        int i3;
        int i4;
        int iF;
        int paddingLeft;
        int paddingTop;
        int I;
        int I2;
        boolean z;
        int i5;
        View viewB;
        int iL = this.r.l();
        boolean z2 = iL != 1073741824;
        int i6 = H() > 0 ? this.G[this.F] : 0;
        if (z2) {
            I1();
        }
        boolean z3 = f0Var.f11446e == 1;
        int iE1 = this.F;
        if (!z3) {
            iE1 = E1(f0Var.f11445d, l1Var, s1Var) + F1(f0Var.f11445d, l1Var, s1Var);
        }
        int i7 = 0;
        while (i7 < this.F && (i5 = f0Var.f11445d) >= 0 && i5 < s1Var.b() && iE1 > 0) {
            int i8 = f0Var.f11445d;
            int iF1 = F1(i8, l1Var, s1Var);
            if (iF1 > this.F) {
                com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.r(defpackage.w.u("Item at position ", " requires ", i8, iF1, " spans but GridLayoutManager has only "), this.F, " spans."));
                return;
            }
            iE1 -= iF1;
            if (iE1 < 0 || (viewB = f0Var.b(l1Var)) == null) {
                break;
            }
            this.H[i7] = viewB;
            i7++;
        }
        if (i7 == 0) {
            e0Var.b = true;
            return;
        }
        if (z3) {
            i4 = 1;
            i3 = i7;
            i2 = 0;
        } else {
            i2 = i7 - 1;
            i3 = -1;
            i4 = -1;
        }
        int i9 = 0;
        while (i2 != i3) {
            View view = this.H[i2];
            b0 b0Var = (b0) view.getLayoutParams();
            int iF2 = F1(((e1) view.getLayoutParams()).f11439a.s(), l1Var, s1Var);
            b0Var.f11388f = iF2;
            b0Var.f11387e = i9;
            i9 += iF2;
            i2 += i4;
        }
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        int i10 = 0;
        for (int i11 = 0; i11 < i7; i11++) {
            View view2 = this.H[i11];
            if (f0Var.f11452k != null) {
                z = false;
                if (z3) {
                    m(view2, -1, true);
                } else {
                    m(view2, 0, true);
                }
            } else if (z3) {
                l(view2);
                z = false;
            } else {
                z = false;
                m(view2, 0, false);
            }
            o(this.L, view2);
            G1(view2, iL, z);
            int iE = this.r.e(view2);
            if (iE > i10) {
                i10 = iE;
            }
            float f3 = (this.r.f(view2) * 1.0f) / ((b0) view2.getLayoutParams()).f11388f;
            if (f3 > f2) {
                f2 = f3;
            }
        }
        if (z2) {
            z1(Math.max(Math.round(f2 * this.F), i6));
            i10 = 0;
            for (int i12 = 0; i12 < i7; i12++) {
                View view3 = this.H[i12];
                G1(view3, 1073741824, true);
                int iE2 = this.r.e(view3);
                if (iE2 > i10) {
                    i10 = iE2;
                }
            }
        }
        for (int i13 = 0; i13 < i7; i13++) {
            View view4 = this.H[i13];
            if (this.r.e(view4) != i10) {
                b0 b0Var2 = (b0) view4.getLayoutParams();
                Rect rect = b0Var2.b;
                int i14 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) b0Var2).topMargin + ((ViewGroup.MarginLayoutParams) b0Var2).bottomMargin;
                int i15 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) b0Var2).leftMargin + ((ViewGroup.MarginLayoutParams) b0Var2).rightMargin;
                int iB1 = B1(b0Var2.f11387e, b0Var2.f11388f);
                if (this.p == 1) {
                    I2 = d1.I(false, iB1, 1073741824, i15, ((ViewGroup.MarginLayoutParams) b0Var2).width);
                    I = View.MeasureSpec.makeMeasureSpec(i10 - i14, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10 - i15, 1073741824);
                    I = d1.I(false, iB1, 1073741824, i14, ((ViewGroup.MarginLayoutParams) b0Var2).height);
                    I2 = iMakeMeasureSpec;
                }
                if (M0(view4, I2, I, (e1) view4.getLayoutParams())) {
                    view4.measure(I2, I);
                }
            }
        }
        e0Var.f11436a = i10;
        int i16 = this.p;
        int i17 = f0Var.f11447f;
        int iF3 = f0Var.b;
        if (i16 != 1) {
            if (i17 == -1) {
                paddingLeft = iF3 - i10;
                iF = iF3;
            } else {
                iF = iF3 + i10;
                paddingLeft = iF3;
            }
            paddingTop = 0;
            iF3 = 0;
        } else if (i17 == -1) {
            paddingTop = iF3 - i10;
            paddingLeft = 0;
            iF = 0;
        } else {
            paddingTop = iF3;
            iF = 0;
            iF3 += i10;
            paddingLeft = 0;
        }
        int i18 = 0;
        while (true) {
            View[] viewArr = this.H;
            if (i18 >= i7) {
                Arrays.fill(viewArr, (Object) null);
                return;
            }
            View view5 = viewArr[i18];
            b0 b0Var3 = (b0) view5.getLayoutParams();
            if (this.p != 1) {
                paddingTop = getPaddingTop() + this.G[b0Var3.f11387e];
                iF3 = this.r.f(view5) + paddingTop;
            } else if (m1()) {
                int paddingLeft2 = getPaddingLeft() + this.G[this.F - b0Var3.f11387e];
                iF = paddingLeft2;
                paddingLeft = paddingLeft2 - this.r.f(view5);
            } else {
                paddingLeft = getPaddingLeft() + this.G[b0Var3.f11387e];
                iF = this.r.f(view5) + paddingLeft;
            }
            d1.Y(view5, paddingLeft, paddingTop, iF, iF3);
            if (b0Var3.f11439a.z() || b0Var3.f11439a.C()) {
                e0Var.f11437c = true;
            }
            e0Var.f11438d = view5.hasFocusable() | e0Var.f11438d;
            i18++;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void o1(l1 l1Var, s1 s1Var, d0 d0Var, int i2) {
        I1();
        if (s1Var.b() > 0 && !s1Var.f11555g) {
            boolean z = i2 == 1;
            int iE1 = E1(d0Var.b, l1Var, s1Var);
            if (z) {
                while (iE1 > 0) {
                    int i3 = d0Var.b;
                    if (i3 <= 0) {
                        break;
                    }
                    int i4 = i3 - 1;
                    d0Var.b = i4;
                    iE1 = E1(i4, l1Var, s1Var);
                }
            } else {
                int iB = s1Var.b() - 1;
                int i5 = d0Var.b;
                while (i5 < iB) {
                    int i6 = i5 + 1;
                    int iE2 = E1(i6, l1Var, s1Var);
                    if (iE2 <= iE1) {
                        break;
                    }
                    i5 = i6;
                    iE1 = iE2;
                }
                d0Var.b = i5;
            }
        }
        A1();
    }

    @Override // androidx.recyclerview.widget.d1
    public final void p0(RecyclerView recyclerView, int i2, int i3) {
        f2 f2Var = this.K;
        f2Var.d();
        ((SparseIntArray) f2Var.b).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final void q0(l1 l1Var, s1 s1Var) {
        boolean z = s1Var.f11555g;
        SparseIntArray sparseIntArray = this.J;
        SparseIntArray sparseIntArray2 = this.I;
        if (z) {
            int iH = H();
            for (int i2 = 0; i2 < iH; i2++) {
                b0 b0Var = (b0) G(i2).getLayoutParams();
                int iS = b0Var.f11439a.s();
                sparseIntArray2.put(iS, b0Var.f11388f);
                sparseIntArray.put(iS, b0Var.f11387e);
            }
        }
        super.q0(l1Var, s1Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean r(e1 e1Var) {
        return e1Var instanceof b0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public void r0(s1 s1Var) {
        super.r0(s1Var);
        this.E = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void v1(boolean z) {
        if (z) {
            kotlinx.io.a.y("GridLayoutManager does not support stack from end. Consider using reverse layout");
        } else {
            super.v1(false);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final int w(s1 s1Var) {
        return T0(s1Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final int x(s1 s1Var) {
        return U0(s1Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public int z(s1 s1Var) {
        return T0(s1Var);
    }

    public final void z1(int i2) {
        int i3;
        int[] iArr = this.G;
        int i4 = this.F;
        if (iArr == null || iArr.length != i4 + 1 || iArr[iArr.length - 1] != i2) {
            iArr = new int[i4 + 1];
        }
        int i5 = 0;
        iArr[0] = 0;
        int i6 = i2 / i4;
        int i7 = i2 % i4;
        int i8 = 0;
        for (int i9 = 1; i9 <= i4; i9++) {
            i5 += i7;
            if (i5 <= 0 || i4 - i5 >= i7) {
                i3 = i6;
            } else {
                i3 = i6 + 1;
                i5 -= i4;
            }
            i8 += i3;
            iArr[i9] = i8;
        }
        this.G = iArr;
    }

    public GridLayoutManager(Context context, int i2) {
        super(context);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new f2();
        this.L = new Rect();
        H1(i2);
    }

    public GridLayoutManager(Context context, int i2, int i3, boolean z) {
        super(context, i3, z);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new f2();
        this.L = new Rect();
        H1(i2);
    }
}
