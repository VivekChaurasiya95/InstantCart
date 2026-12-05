package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends d1 implements q1 {
    public final d0 A;
    public final e0 B;
    public int C;
    public final int[] D;
    public int p;
    public f0 q;
    public n0 r;
    public boolean s;
    public final boolean t;
    public boolean u;
    public boolean v;
    public final boolean w;
    public int x;
    public int y;
    public SavedState z;

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new d0();
        this.B = new e0();
        this.C = 2;
        this.D = new int[2];
        c1 c1VarT = d1.T(context, attributeSet, i2, i3);
        u1(c1VarT.f11399a);
        boolean z = c1VarT.f11400c;
        n(null);
        if (z != this.t) {
            this.t = z;
            B0();
        }
        v1(c1VarT.f11401d);
    }

    @Override // androidx.recyclerview.widget.d1
    public int A(s1 s1Var) {
        return U0(s1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final View C(int i2) {
        int iH = H();
        if (iH == 0) {
            return null;
        }
        int iS = i2 - d1.S(G(0));
        if (iS >= 0 && iS < iH) {
            View viewG = G(iS);
            if (d1.S(viewG) == i2) {
                return viewG;
            }
        }
        return super.C(i2);
    }

    @Override // androidx.recyclerview.widget.d1
    public int C0(int i2, l1 l1Var, s1 s1Var) {
        if (this.p == 1) {
            return 0;
        }
        return s1(i2, l1Var, s1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public e1 D() {
        return new e1(-2, -2);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void D0(int i2) {
        this.x = i2;
        this.y = Integer.MIN_VALUE;
        SavedState savedState = this.z;
        if (savedState != null) {
            savedState.b();
        }
        B0();
    }

    @Override // androidx.recyclerview.widget.d1
    public int E0(int i2, l1 l1Var, s1 s1Var) {
        if (this.p == 0) {
            return 0;
        }
        return s1(i2, l1Var, s1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean L0() {
        if (this.f11430m != 1073741824 && this.f11429l != 1073741824) {
            int iH = H();
            for (int i2 = 0; i2 < iH; i2++) {
                ViewGroup.LayoutParams layoutParams = G(i2).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.d1
    public void N0(RecyclerView recyclerView, s1 s1Var, int i2) {
        h0 h0Var = new h0(recyclerView.getContext());
        h0Var.k(i2);
        O0(h0Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public boolean P0() {
        return this.z == null && this.s == this.v;
    }

    public void Q0(s1 s1Var, int[] iArr) {
        int i2;
        int iL1 = l1(s1Var);
        if (this.q.f11447f == -1) {
            i2 = 0;
        } else {
            i2 = iL1;
            iL1 = 0;
        }
        iArr[0] = iL1;
        iArr[1] = i2;
    }

    public void R0(s1 s1Var, f0 f0Var, androidx.compose.runtime.composer.gapbuffer.changelist.m0 m0Var) {
        int i2 = f0Var.f11445d;
        if (i2 < 0 || i2 >= s1Var.b()) {
            return;
        }
        m0Var.b(i2, Math.max(0, f0Var.f11448g));
    }

    public final int S0(s1 s1Var) {
        if (H() == 0) {
            return 0;
        }
        W0();
        n0 n0Var = this.r;
        boolean z = !this.w;
        return t.d(s1Var, n0Var, a1(z), Z0(z), this, this.w);
    }

    public final int T0(s1 s1Var) {
        if (H() == 0) {
            return 0;
        }
        W0();
        n0 n0Var = this.r;
        boolean z = !this.w;
        return t.e(s1Var, n0Var, a1(z), Z0(z), this, this.w, this.u);
    }

    public final int U0(s1 s1Var) {
        if (H() == 0) {
            return 0;
        }
        W0();
        n0 n0Var = this.r;
        boolean z = !this.w;
        return t.f(s1Var, n0Var, a1(z), Z0(z), this, this.w);
    }

    public final int V0(int i2) {
        if (i2 == 1) {
            return (this.p != 1 && m1()) ? 1 : -1;
        }
        if (i2 == 2) {
            return (this.p != 1 && m1()) ? -1 : 1;
        }
        if (i2 == 17) {
            return this.p == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i2 == 33) {
            return this.p == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i2 != 66) {
            return (i2 == 130 && this.p == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.p == 0 ? 1 : Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean W() {
        return true;
    }

    public final void W0() {
        if (this.q == null) {
            f0 f0Var = new f0();
            f0Var.f11443a = true;
            f0Var.f11449h = 0;
            f0Var.f11450i = 0;
            f0Var.f11452k = null;
            this.q = f0Var;
        }
    }

    public final int X0(l1 l1Var, f0 f0Var, s1 s1Var, boolean z) {
        int i2;
        int i3 = f0Var.f11444c;
        int i4 = f0Var.f11448g;
        if (i4 != Integer.MIN_VALUE) {
            if (i3 < 0) {
                f0Var.f11448g = i4 + i3;
            }
            p1(l1Var, f0Var);
        }
        int i5 = f0Var.f11444c + f0Var.f11449h;
        while (true) {
            if ((!f0Var.f11453l && i5 <= 0) || (i2 = f0Var.f11445d) < 0 || i2 >= s1Var.b()) {
                break;
            }
            e0 e0Var = this.B;
            e0Var.f11436a = 0;
            e0Var.b = false;
            e0Var.f11437c = false;
            e0Var.f11438d = false;
            n1(l1Var, s1Var, f0Var, e0Var);
            if (!e0Var.b) {
                int i6 = f0Var.b;
                int i7 = e0Var.f11436a;
                f0Var.b = (f0Var.f11447f * i7) + i6;
                if (!e0Var.f11437c || f0Var.f11452k != null || !s1Var.f11555g) {
                    f0Var.f11444c -= i7;
                    i5 -= i7;
                }
                int i8 = f0Var.f11448g;
                if (i8 != Integer.MIN_VALUE) {
                    int i9 = i8 + i7;
                    f0Var.f11448g = i9;
                    int i10 = f0Var.f11444c;
                    if (i10 < 0) {
                        f0Var.f11448g = i9 + i10;
                    }
                    p1(l1Var, f0Var);
                }
                if (z && e0Var.f11438d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i3 - f0Var.f11444c;
    }

    public final int Y0() {
        View viewF1 = f1(0, H(), true, false);
        if (viewF1 == null) {
            return -1;
        }
        return ((e1) viewF1.getLayoutParams()).a();
    }

    public final View Z0(boolean z) {
        return this.u ? f1(0, H(), z, true) : f1(H() - 1, -1, z, true);
    }

    @Override // androidx.recyclerview.widget.q1
    public final PointF a(int i2) {
        if (H() == 0) {
            return null;
        }
        int i3 = (i2 < d1.S(G(0))) != this.u ? -1 : 1;
        return this.p == 0 ? new PointF(i3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : new PointF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i3);
    }

    public final View a1(boolean z) {
        return this.u ? f1(H() - 1, -1, z, true) : f1(0, H(), z, true);
    }

    public final int b1() {
        View viewF1 = f1(0, H(), false, true);
        if (viewF1 == null) {
            return -1;
        }
        return ((e1) viewF1.getLayoutParams()).a();
    }

    public final int c1() {
        View viewF1 = f1(H() - 1, -1, true, false);
        if (viewF1 == null) {
            return -1;
        }
        return ((e1) viewF1.getLayoutParams()).a();
    }

    public final int d1() {
        View viewF1 = f1(H() - 1, -1, false, true);
        if (viewF1 == null) {
            return -1;
        }
        return ((e1) viewF1.getLayoutParams()).a();
    }

    public final View e1(int i2, int i3) {
        int i4;
        int i5;
        W0();
        if (i3 <= i2 && i3 >= i2) {
            return G(i2);
        }
        if (this.r.g(G(i2)) < this.r.m()) {
            i4 = 16644;
            i5 = 16388;
        } else {
            i4 = 4161;
            i5 = 4097;
        }
        return this.p == 0 ? this.f11420c.h(i2, i3, i4, i5) : this.f11421d.h(i2, i3, i4, i5);
    }

    @Override // androidx.recyclerview.widget.d1
    public View f0(View view, int i2, l1 l1Var, s1 s1Var) {
        int iV0;
        View viewE1;
        r1();
        if (H() != 0 && (iV0 = V0(i2)) != Integer.MIN_VALUE) {
            W0();
            w1(iV0, (int) (this.r.n() * 0.33333334f), false, s1Var);
            f0 f0Var = this.q;
            f0Var.f11448g = Integer.MIN_VALUE;
            f0Var.f11443a = false;
            X0(l1Var, f0Var, s1Var, true);
            boolean z = this.u;
            if (iV0 == -1) {
                viewE1 = z ? e1(H() - 1, -1) : e1(0, H());
            } else {
                viewE1 = z ? e1(0, H()) : e1(H() - 1, -1);
            }
            View viewK1 = iV0 == -1 ? k1() : j1();
            if (!viewK1.hasFocusable()) {
                return viewE1;
            }
            if (viewE1 != null) {
                return viewK1;
            }
        }
        return null;
    }

    public final View f1(int i2, int i3, boolean z, boolean z2) {
        W0();
        int i4 = z ? 24579 : 320;
        int i5 = z2 ? 320 : 0;
        return this.p == 0 ? this.f11420c.h(i2, i3, i4, i5) : this.f11421d.h(i2, i3, i4, i5);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void g0(AccessibilityEvent accessibilityEvent) {
        super.g0(accessibilityEvent);
        if (H() > 0) {
            accessibilityEvent.setFromIndex(b1());
            accessibilityEvent.setToIndex(d1());
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    public View g1(l1 l1Var, s1 s1Var, boolean z, boolean z2) {
        int i2;
        int iH;
        int i3;
        W0();
        int iH2 = H();
        if (z2) {
            iH = H() - 1;
            i2 = -1;
            i3 = -1;
        } else {
            i2 = iH2;
            iH = 0;
            i3 = 1;
        }
        int iB = s1Var.b();
        int iM = this.r.m();
        int i4 = this.r.i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iH != i2) {
            View viewG = G(iH);
            int iS = d1.S(viewG);
            int iG = this.r.g(viewG);
            int iD = this.r.d(viewG);
            if (iS >= 0 && iS < iB) {
                if (!((e1) viewG.getLayoutParams()).c()) {
                    boolean z3 = iD <= iM && iG < iM;
                    boolean z4 = iG >= i4 && iD > i4;
                    if (!z3 && !z4) {
                        return viewG;
                    }
                    if (z) {
                        if (z4) {
                            view2 = viewG;
                        } else if (view == null) {
                            view = viewG;
                        }
                    } else if (z3) {
                        view2 = viewG;
                    } else if (view == null) {
                        view = viewG;
                    }
                } else if (view3 == null) {
                    view3 = viewG;
                }
            }
            iH += i3;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    public final int h1(int i2, l1 l1Var, s1 s1Var, boolean z) {
        int i3;
        int i4 = this.r.i() - i2;
        if (i4 <= 0) {
            return 0;
        }
        int i5 = -s1(-i4, l1Var, s1Var);
        int i6 = i2 + i5;
        if (!z || (i3 = this.r.i() - i6) <= 0) {
            return i5;
        }
        this.r.r(i3);
        return i3 + i5;
    }

    public final int i1(int i2, l1 l1Var, s1 s1Var, boolean z) {
        int iM;
        int iM2 = i2 - this.r.m();
        if (iM2 <= 0) {
            return 0;
        }
        int i3 = -s1(iM2, l1Var, s1Var);
        int i4 = i2 + i3;
        if (!z || (iM = i4 - this.r.m()) <= 0) {
            return i3;
        }
        this.r.r(-iM);
        return i3 - iM;
    }

    public final View j1() {
        return G(this.u ? 0 : H() - 1);
    }

    public final View k1() {
        return G(this.u ? H() - 1 : 0);
    }

    public int l1(s1 s1Var) {
        if (s1Var.f11550a != -1) {
            return this.r.n();
        }
        return 0;
    }

    public final boolean m1() {
        return R() == 1;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void n(String str) {
        if (this.z == null) {
            super.n(str);
        }
    }

    public void n1(l1 l1Var, s1 s1Var, f0 f0Var, e0 e0Var) {
        int i2;
        int iF;
        int i3;
        int iF2;
        View viewB = f0Var.b(l1Var);
        if (viewB == null) {
            e0Var.b = true;
            return;
        }
        e1 e1Var = (e1) viewB.getLayoutParams();
        List list = f0Var.f11452k;
        boolean z = this.u;
        int i4 = f0Var.f11447f;
        if (list == null) {
            if (z == (i4 == -1)) {
                l(viewB);
            } else {
                m(viewB, 0, false);
            }
        } else {
            if (z == (i4 == -1)) {
                m(viewB, -1, true);
            } else {
                m(viewB, 0, true);
            }
        }
        Z(viewB);
        e0Var.f11436a = this.r.e(viewB);
        if (this.p == 1) {
            if (m1()) {
                iF2 = this.n - getPaddingRight();
                iF = iF2 - this.r.f(viewB);
            } else {
                int paddingLeft = getPaddingLeft();
                iF2 = this.r.f(viewB) + paddingLeft;
                iF = paddingLeft;
            }
            int i5 = f0Var.f11447f;
            i3 = f0Var.b;
            int i6 = e0Var.f11436a;
            if (i5 == -1) {
                int i7 = i3 - i6;
                i2 = i3;
                i3 = i7;
            } else {
                i2 = i6 + i3;
            }
        } else {
            int paddingTop = getPaddingTop();
            int iF3 = this.r.f(viewB) + paddingTop;
            int i8 = f0Var.f11447f;
            int i9 = f0Var.b;
            int i10 = e0Var.f11436a;
            if (i8 == -1) {
                int i11 = i9 - i10;
                iF2 = i9;
                i3 = paddingTop;
                i2 = iF3;
                iF = i11;
            } else {
                int i12 = i9 + i10;
                i2 = iF3;
                iF = i9;
                i3 = paddingTop;
                iF2 = i12;
            }
        }
        d1.Y(viewB, iF, i3, iF2, i2);
        if (e1Var.c() || e1Var.b()) {
            e0Var.f11437c = true;
        }
        e0Var.f11438d = viewB.hasFocusable();
    }

    public void o1(l1 l1Var, s1 s1Var, d0 d0Var, int i2) {
    }

    @Override // androidx.recyclerview.widget.d1
    public boolean p() {
        return this.p == 0;
    }

    public final void p1(l1 l1Var, f0 f0Var) {
        if (!f0Var.f11443a || f0Var.f11453l) {
            return;
        }
        int i2 = f0Var.f11448g;
        int i3 = f0Var.f11450i;
        if (f0Var.f11447f == -1) {
            int iH = H();
            if (i2 < 0) {
                return;
            }
            int iH2 = (this.r.h() - i2) + i3;
            if (this.u) {
                for (int i4 = 0; i4 < iH; i4++) {
                    View viewG = G(i4);
                    if (this.r.g(viewG) < iH2 || this.r.q(viewG) < iH2) {
                        q1(l1Var, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = iH - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View viewG2 = G(i6);
                if (this.r.g(viewG2) < iH2 || this.r.q(viewG2) < iH2) {
                    q1(l1Var, i5, i6);
                    return;
                }
            }
            return;
        }
        if (i2 < 0) {
            return;
        }
        int i7 = i2 - i3;
        int iH3 = H();
        if (!this.u) {
            for (int i8 = 0; i8 < iH3; i8++) {
                View viewG3 = G(i8);
                if (this.r.d(viewG3) > i7 || this.r.p(viewG3) > i7) {
                    q1(l1Var, 0, i8);
                    return;
                }
            }
            return;
        }
        int i9 = iH3 - 1;
        for (int i10 = i9; i10 >= 0; i10--) {
            View viewG4 = G(i10);
            if (this.r.d(viewG4) > i7 || this.r.p(viewG4) > i7) {
                q1(l1Var, i9, i10);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public boolean q() {
        return this.p == 1;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01af  */
    /* JADX WARN: Code duplicated, block: B:107:0x01da  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:114:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:115:0x0208  */
    /* JADX WARN: Code duplicated, block: B:118:0x0214  */
    /* JADX WARN: Code duplicated, block: B:122:0x0234 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x0238  */
    /* JADX WARN: Code duplicated, block: B:126:0x023b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x023f  */
    /* JADX WARN: Code duplicated, block: B:130:0x0242 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x0244  */
    /* JADX WARN: Code duplicated, block: B:133:0x0248  */
    /* JADX WARN: Code duplicated, block: B:135:0x024c  */
    /* JADX WARN: Code duplicated, block: B:137:0x0253  */
    /* JADX WARN: Code duplicated, block: B:138:0x0259  */
    /* JADX WARN: Code duplicated, block: B:91:0x0195  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ac  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v14 */
    @Override // androidx.recyclerview.widget.d1
    public void q0(l1 l1Var, s1 s1Var) {
        View focusedChild;
        int iB;
        RecyclerView recyclerView;
        View focusedChild2;
        boolean z;
        boolean z2;
        View viewG1;
        boolean z3;
        n0 n0Var;
        int iG;
        int iD;
        int iM;
        int i2;
        boolean z4;
        boolean z5;
        e1 e1Var;
        int i3;
        int i4;
        int i5;
        ?? r4;
        List list;
        int i6;
        int i7;
        int iH1;
        int i8;
        View viewC;
        int iG2;
        int i9;
        int i10 = -1;
        if (!(this.z == null && this.x == -1) && s1Var.b() == 0) {
            x0(l1Var);
            return;
        }
        SavedState savedState = this.z;
        if (savedState != null && savedState.a()) {
            this.x = this.z.f11345a;
        }
        W0();
        boolean z6 = false;
        this.q.f11443a = false;
        r1();
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 == null || (focusedChild = recyclerView2.getFocusedChild()) == null || ((ArrayList) this.f11419a.f12686d).contains(focusedChild)) {
            focusedChild = null;
        }
        d0 d0Var = this.A;
        if (!d0Var.f11418e || this.x != -1 || this.z != null) {
            d0Var.c();
            d0Var.f11417d = this.u ^ this.v;
            if (s1Var.f11555g || (i3 = this.x) == -1) {
                if (H() != 0) {
                    recyclerView = this.b;
                    if (recyclerView != null || (focusedChild2 = recyclerView.getFocusedChild()) == null || ((ArrayList) this.f11419a.f12686d).contains(focusedChild2)) {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        e1Var = (e1) focusedChild2.getLayoutParams();
                        if (!e1Var.c() || e1Var.a() < 0 || e1Var.a() >= s1Var.b()) {
                            z = this.s;
                            z2 = this.v;
                            if (z == z2 || (viewG1 = g1(l1Var, s1Var, d0Var.f11417d, z2)) == null) {
                                d0Var.a();
                                if (this.v) {
                                    iB = s1Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                d0Var.b = iB;
                            } else {
                                int iA = ((e1) viewG1.getLayoutParams()).a();
                                z3 = d0Var.f11417d;
                                n0Var = d0Var.f11415a;
                                if (z3) {
                                    d0Var.f11416c = d0Var.f11415a.o() + n0Var.d(viewG1);
                                } else {
                                    d0Var.f11416c = n0Var.g(viewG1);
                                }
                                d0Var.b = iA;
                                if (!s1Var.f11555g && P0()) {
                                    iG = this.r.g(viewG1);
                                    iD = this.r.d(viewG1);
                                    iM = this.r.m();
                                    i2 = this.r.i();
                                    if (iD <= iM || iG >= iM) {
                                        z4 = false;
                                    } else {
                                        z4 = true;
                                    }
                                    if (iG >= i2 || iD <= i2) {
                                        z5 = false;
                                    } else {
                                        z5 = true;
                                    }
                                    if (z4 || z5) {
                                        if (d0Var.f11417d) {
                                            iM = i2;
                                        }
                                        d0Var.f11416c = iM;
                                    }
                                }
                            }
                        } else {
                            d0Var.b(focusedChild2, ((e1) focusedChild2.getLayoutParams()).a());
                        }
                    } else {
                        z = this.s;
                        z2 = this.v;
                        if (z == z2) {
                            d0Var.a();
                            if (this.v) {
                                iB = s1Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            d0Var.b = iB;
                        } else {
                            int iA2 = ((e1) viewG1.getLayoutParams()).a();
                            z3 = d0Var.f11417d;
                            n0Var = d0Var.f11415a;
                            if (z3) {
                                d0Var.f11416c = d0Var.f11415a.o() + n0Var.d(viewG1);
                            } else {
                                d0Var.f11416c = n0Var.g(viewG1);
                            }
                            d0Var.b = iA2;
                            if (!s1Var.f11555g) {
                                iG = this.r.g(viewG1);
                                iD = this.r.d(viewG1);
                                iM = this.r.m();
                                i2 = this.r.i();
                                if (iD <= iM) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (iG >= i2) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                if (z4) {
                                    if (d0Var.f11417d) {
                                        iM = i2;
                                    }
                                    d0Var.f11416c = iM;
                                } else {
                                    if (d0Var.f11417d) {
                                        iM = i2;
                                    }
                                    d0Var.f11416c = iM;
                                }
                            }
                        }
                    }
                } else {
                    d0Var.a();
                    if (this.v) {
                        iB = s1Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    d0Var.b = iB;
                }
            } else if (i3 < 0 || i3 >= s1Var.b()) {
                this.x = -1;
                this.y = Integer.MIN_VALUE;
                if (H() != 0) {
                    recyclerView = this.b;
                    if (recyclerView != null) {
                        focusedChild2 = null;
                    } else {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        e1Var = (e1) focusedChild2.getLayoutParams();
                        if (e1Var.c()) {
                            z = this.s;
                            z2 = this.v;
                            if (z == z2) {
                                d0Var.a();
                                if (this.v) {
                                    iB = s1Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                d0Var.b = iB;
                            } else {
                                int iA3 = ((e1) viewG1.getLayoutParams()).a();
                                z3 = d0Var.f11417d;
                                n0Var = d0Var.f11415a;
                                if (z3) {
                                    d0Var.f11416c = d0Var.f11415a.o() + n0Var.d(viewG1);
                                } else {
                                    d0Var.f11416c = n0Var.g(viewG1);
                                }
                                d0Var.b = iA3;
                                if (!s1Var.f11555g) {
                                    iG = this.r.g(viewG1);
                                    iD = this.r.d(viewG1);
                                    iM = this.r.m();
                                    i2 = this.r.i();
                                    if (iD <= iM) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                    if (iG >= i2) {
                                        z5 = false;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z4) {
                                        if (d0Var.f11417d) {
                                            iM = i2;
                                        }
                                        d0Var.f11416c = iM;
                                    } else {
                                        if (d0Var.f11417d) {
                                            iM = i2;
                                        }
                                        d0Var.f11416c = iM;
                                    }
                                }
                            }
                        } else {
                            z = this.s;
                            z2 = this.v;
                            if (z == z2) {
                                d0Var.a();
                                if (this.v) {
                                    iB = s1Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                d0Var.b = iB;
                            } else {
                                int iA4 = ((e1) viewG1.getLayoutParams()).a();
                                z3 = d0Var.f11417d;
                                n0Var = d0Var.f11415a;
                                if (z3) {
                                    d0Var.f11416c = d0Var.f11415a.o() + n0Var.d(viewG1);
                                } else {
                                    d0Var.f11416c = n0Var.g(viewG1);
                                }
                                d0Var.b = iA4;
                                if (!s1Var.f11555g) {
                                    iG = this.r.g(viewG1);
                                    iD = this.r.d(viewG1);
                                    iM = this.r.m();
                                    i2 = this.r.i();
                                    if (iD <= iM) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                    if (iG >= i2) {
                                        z5 = false;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z4) {
                                        if (d0Var.f11417d) {
                                            iM = i2;
                                        }
                                        d0Var.f11416c = iM;
                                    } else {
                                        if (d0Var.f11417d) {
                                            iM = i2;
                                        }
                                        d0Var.f11416c = iM;
                                    }
                                }
                            }
                        }
                    } else {
                        z = this.s;
                        z2 = this.v;
                        if (z == z2) {
                            d0Var.a();
                            if (this.v) {
                                iB = s1Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            d0Var.b = iB;
                        } else {
                            int iA5 = ((e1) viewG1.getLayoutParams()).a();
                            z3 = d0Var.f11417d;
                            n0Var = d0Var.f11415a;
                            if (z3) {
                                d0Var.f11416c = d0Var.f11415a.o() + n0Var.d(viewG1);
                            } else {
                                d0Var.f11416c = n0Var.g(viewG1);
                            }
                            d0Var.b = iA5;
                            if (!s1Var.f11555g) {
                                iG = this.r.g(viewG1);
                                iD = this.r.d(viewG1);
                                iM = this.r.m();
                                i2 = this.r.i();
                                if (iD <= iM) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (iG >= i2) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                if (z4) {
                                    if (d0Var.f11417d) {
                                        iM = i2;
                                    }
                                    d0Var.f11416c = iM;
                                } else {
                                    if (d0Var.f11417d) {
                                        iM = i2;
                                    }
                                    d0Var.f11416c = iM;
                                }
                            }
                        }
                    }
                } else {
                    d0Var.a();
                    if (this.v) {
                        iB = s1Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    d0Var.b = iB;
                }
            } else {
                d0Var.b = this.x;
                SavedState savedState2 = this.z;
                if (savedState2 != null && savedState2.a()) {
                    boolean z7 = this.z.f11346c;
                    d0Var.f11417d = z7;
                    n0 n0Var2 = this.r;
                    if (z7) {
                        d0Var.f11416c = n0Var2.i() - this.z.b;
                    } else {
                        d0Var.f11416c = n0Var2.m() + this.z.b;
                    }
                } else if (this.y == Integer.MIN_VALUE) {
                    View viewC2 = C(this.x);
                    if (viewC2 == null) {
                        if (H() > 0) {
                            d0Var.f11417d = (this.x < d1.S(G(0))) == this.u;
                        }
                        d0Var.a();
                    } else if (this.r.e(viewC2) > this.r.n()) {
                        d0Var.a();
                    } else {
                        int iG3 = this.r.g(viewC2) - this.r.m();
                        n0 n0Var3 = this.r;
                        if (iG3 < 0) {
                            d0Var.f11416c = n0Var3.m();
                            d0Var.f11417d = false;
                        } else if (n0Var3.i() - this.r.d(viewC2) < 0) {
                            d0Var.f11416c = this.r.i();
                            d0Var.f11417d = true;
                        } else {
                            boolean z8 = d0Var.f11417d;
                            n0 n0Var4 = this.r;
                            d0Var.f11416c = z8 ? this.r.o() + n0Var4.d(viewC2) : n0Var4.g(viewC2);
                        }
                    }
                } else {
                    boolean z9 = this.u;
                    d0Var.f11417d = z9;
                    n0 n0Var5 = this.r;
                    if (z9) {
                        d0Var.f11416c = n0Var5.i() - this.y;
                    } else {
                        d0Var.f11416c = n0Var5.m() + this.y;
                    }
                }
            }
            d0Var.f11418e = true;
        } else if (focusedChild != null && (this.r.g(focusedChild) >= this.r.i() || this.r.d(focusedChild) <= this.r.m())) {
            d0Var.b(focusedChild, ((e1) focusedChild.getLayoutParams()).a());
        }
        f0 f0Var = this.q;
        f0Var.f11447f = f0Var.f11451j >= 0 ? 1 : -1;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        Q0(s1Var, iArr);
        int iM2 = this.r.m() + Math.max(0, iArr[0]);
        int iJ = this.r.j() + Math.max(0, iArr[1]);
        if (s1Var.f11555g && (i8 = this.x) != -1 && this.y != Integer.MIN_VALUE && (viewC = C(i8)) != null) {
            boolean z10 = this.u;
            n0 n0Var6 = this.r;
            if (z10) {
                i9 = n0Var6.i() - this.r.d(viewC);
                iG2 = this.y;
            } else {
                iG2 = n0Var6.g(viewC) - this.r.m();
                i9 = this.y;
            }
            int i11 = i9 - iG2;
            if (i11 > 0) {
                iM2 += i11;
            } else {
                iJ -= i11;
            }
        }
        boolean z11 = d0Var.f11417d;
        boolean z12 = this.u;
        if (!z11 ? !z12 : z12) {
            i10 = 1;
        }
        o1(l1Var, s1Var, d0Var, i10);
        B(l1Var);
        this.q.f11453l = this.r.k() == 0 && this.r.h() == 0;
        this.q.getClass();
        this.q.f11450i = 0;
        boolean z13 = d0Var.f11417d;
        int i12 = d0Var.b;
        if (z13) {
            y1(i12, d0Var.f11416c);
            f0 f0Var2 = this.q;
            f0Var2.f11449h = iM2;
            X0(l1Var, f0Var2, s1Var, false);
            f0 f0Var3 = this.q;
            i5 = f0Var3.b;
            int i13 = f0Var3.f11445d;
            int i14 = f0Var3.f11444c;
            if (i14 > 0) {
                iJ += i14;
            }
            x1(d0Var.b, d0Var.f11416c);
            f0 f0Var4 = this.q;
            f0Var4.f11449h = iJ;
            f0Var4.f11445d += f0Var4.f11446e;
            X0(l1Var, f0Var4, s1Var, false);
            f0 f0Var5 = this.q;
            i4 = f0Var5.b;
            int i15 = f0Var5.f11444c;
            if (i15 > 0) {
                y1(i13, i5);
                f0 f0Var6 = this.q;
                f0Var6.f11449h = i15;
                X0(l1Var, f0Var6, s1Var, false);
                i5 = this.q.b;
            }
        } else {
            x1(i12, d0Var.f11416c);
            f0 f0Var7 = this.q;
            f0Var7.f11449h = iJ;
            X0(l1Var, f0Var7, s1Var, false);
            f0 f0Var8 = this.q;
            i4 = f0Var8.b;
            int i16 = f0Var8.f11445d;
            int i17 = f0Var8.f11444c;
            if (i17 > 0) {
                iM2 += i17;
            }
            y1(d0Var.b, d0Var.f11416c);
            f0 f0Var9 = this.q;
            f0Var9.f11449h = iM2;
            f0Var9.f11445d += f0Var9.f11446e;
            X0(l1Var, f0Var9, s1Var, false);
            f0 f0Var10 = this.q;
            int i18 = f0Var10.b;
            int i19 = f0Var10.f11444c;
            if (i19 > 0) {
                x1(i16, i4);
                f0 f0Var11 = this.q;
                f0Var11.f11449h = i19;
                X0(l1Var, f0Var11, s1Var, false);
                i4 = this.q.b;
            }
            i5 = i18;
        }
        if (H() > 0) {
            if (this.u ^ this.v) {
                int iH2 = h1(i4, l1Var, s1Var, true);
                i6 = i5 + iH2;
                i7 = i4 + iH2;
                iH1 = i1(i6, l1Var, s1Var, false);
            } else {
                int iI1 = i1(i5, l1Var, s1Var, true);
                i6 = i5 + iI1;
                i7 = i4 + iI1;
                iH1 = h1(i7, l1Var, s1Var, false);
            }
            i5 = i6 + iH1;
            i4 = i7 + iH1;
        }
        if (s1Var.f11559k && H() != 0 && !s1Var.f11555g && P0()) {
            List list2 = l1Var.f11507d;
            int size = list2.size();
            int iS = d1.S(G(0));
            int i20 = 0;
            int iE = 0;
            int iE2 = 0;
            while (i20 < size) {
                w1 w1Var = (w1) list2.get(i20);
                boolean z14 = w1Var.z();
                View view = w1Var.f11577a;
                if (!z14) {
                    boolean z15 = w1Var.s() < iS ? true : z6;
                    boolean z16 = this.u;
                    n0 n0Var7 = this.r;
                    if (z15 != z16) {
                        iE += n0Var7.e(view);
                    } else {
                        iE2 += n0Var7.e(view);
                    }
                }
                i20++;
                z6 = false;
            }
            this.q.f11452k = list2;
            if (iE > 0) {
                y1(d1.S(k1()), i5);
                f0 f0Var12 = this.q;
                f0Var12.f11449h = iE;
                r4 = 0;
                f0Var12.f11444c = 0;
                f0Var12.a(null);
                X0(l1Var, this.q, s1Var, false);
            } else {
                r4 = 0;
            }
            if (iE2 > 0) {
                x1(d1.S(j1()), i4);
                f0 f0Var13 = this.q;
                f0Var13.f11449h = iE2;
                f0Var13.f11444c = r4;
                list = null;
                f0Var13.a(null);
                X0(l1Var, this.q, s1Var, r4);
            } else {
                list = null;
            }
            this.q.f11452k = list;
        }
        if (s1Var.f11555g) {
            d0Var.c();
        } else {
            n0 n0Var8 = this.r;
            n0Var8.f11519a = n0Var8.n();
        }
        this.s = this.v;
    }

    public final void q1(l1 l1Var, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        if (i3 <= i2) {
            while (i2 > i3) {
                View viewG = G(i2);
                if (G(i2) != null) {
                    androidx.work.impl.model.z zVar = this.f11419a;
                    int iX = zVar.x(i2);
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
                i2--;
            }
            return;
        }
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            View viewG2 = G(i4);
            if (G(i4) != null) {
                androidx.work.impl.model.z zVar2 = this.f11419a;
                int iX2 = zVar2.x(i4);
                t0 t0Var2 = (t0) zVar2.b;
                View childAt2 = t0Var2.f11563a.getChildAt(iX2);
                if (childAt2 != null) {
                    if (((f) zVar2.f12685c).f(iX2)) {
                        zVar2.V(childAt2);
                    }
                    t0Var2.a(iX2);
                }
            }
            l1Var.i(viewG2);
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public void r0(s1 s1Var) {
        this.z = null;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.A.c();
    }

    public final void r1() {
        if (this.p == 1 || !m1()) {
            this.u = this.t;
        } else {
            this.u = !this.t;
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final void s0(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.z = savedState;
            if (this.x != -1) {
                savedState.b();
            }
            B0();
        }
    }

    public final int s1(int i2, l1 l1Var, s1 s1Var) {
        if (H() != 0 && i2 != 0) {
            W0();
            this.q.f11443a = true;
            int i3 = i2 > 0 ? 1 : -1;
            int iAbs = Math.abs(i2);
            w1(i3, iAbs, true, s1Var);
            f0 f0Var = this.q;
            int iX0 = X0(l1Var, f0Var, s1Var, false) + f0Var.f11448g;
            if (iX0 >= 0) {
                if (iAbs > iX0) {
                    i2 = i3 * iX0;
                }
                this.r.r(-i2);
                this.q.f11451j = i2;
                return i2;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void t(int i2, int i3, s1 s1Var, androidx.compose.runtime.composer.gapbuffer.changelist.m0 m0Var) {
        if (this.p != 0) {
            i2 = i3;
        }
        if (H() == 0 || i2 == 0) {
            return;
        }
        W0();
        w1(i2 > 0 ? 1 : -1, Math.abs(i2), true, s1Var);
        R0(s1Var, this.q, m0Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final Parcelable t0() {
        SavedState savedState = this.z;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        if (H() <= 0) {
            savedState2.b();
            return savedState2;
        }
        W0();
        boolean z = this.s ^ this.u;
        savedState2.f11346c = z;
        if (z) {
            View viewJ1 = j1();
            savedState2.b = this.r.i() - this.r.d(viewJ1);
            savedState2.f11345a = ((e1) viewJ1.getLayoutParams()).a();
            return savedState2;
        }
        View viewK1 = k1();
        savedState2.f11345a = d1.S(viewK1);
        savedState2.b = this.r.g(viewK1) - this.r.m();
        return savedState2;
    }

    public final void t1(int i2, int i3) {
        this.x = i2;
        this.y = i3;
        SavedState savedState = this.z;
        if (savedState != null) {
            savedState.b();
        }
        B0();
    }

    @Override // androidx.recyclerview.widget.d1
    public final void u(int i2, androidx.compose.runtime.composer.gapbuffer.changelist.m0 m0Var) {
        boolean z;
        int i3;
        SavedState savedState = this.z;
        if (savedState == null || !savedState.a()) {
            r1();
            z = this.u;
            i3 = this.x;
            if (i3 == -1) {
                i3 = z ? i2 - 1 : 0;
            }
        } else {
            SavedState savedState2 = this.z;
            z = savedState2.f11346c;
            i3 = savedState2.f11345a;
        }
        int i4 = z ? -1 : 1;
        for (int i5 = 0; i5 < this.C && i3 >= 0 && i3 < i2; i5++) {
            m0Var.b(i3, 0);
            i3 += i4;
        }
    }

    public final void u1(int i2) {
        if (i2 != 0 && i2 != 1) {
            com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i2, "invalid orientation:"));
            return;
        }
        n(null);
        if (i2 != this.p || this.r == null) {
            n0 n0VarB = n0.b(this, i2);
            this.r = n0VarB;
            this.A.f11415a = n0VarB;
            this.p = i2;
            B0();
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final int v(s1 s1Var) {
        return S0(s1Var);
    }

    public void v1(boolean z) {
        n(null);
        if (this.v == z) {
            return;
        }
        this.v = z;
        B0();
    }

    @Override // androidx.recyclerview.widget.d1
    public int w(s1 s1Var) {
        return T0(s1Var);
    }

    public final void w1(int i2, int i3, boolean z, s1 s1Var) {
        int iM;
        this.q.f11453l = this.r.k() == 0 && this.r.h() == 0;
        this.q.f11447f = i2;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        Q0(s1Var, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z2 = i2 == 1;
        f0 f0Var = this.q;
        int i4 = z2 ? iMax2 : iMax;
        f0Var.f11449h = i4;
        if (!z2) {
            iMax = iMax2;
        }
        f0Var.f11450i = iMax;
        if (z2) {
            f0Var.f11449h = this.r.j() + i4;
            View viewJ1 = j1();
            f0 f0Var2 = this.q;
            f0Var2.f11446e = this.u ? -1 : 1;
            int iS = d1.S(viewJ1);
            f0 f0Var3 = this.q;
            f0Var2.f11445d = iS + f0Var3.f11446e;
            f0Var3.b = this.r.d(viewJ1);
            iM = this.r.d(viewJ1) - this.r.i();
        } else {
            View viewK1 = k1();
            f0 f0Var4 = this.q;
            f0Var4.f11449h = this.r.m() + f0Var4.f11449h;
            f0 f0Var5 = this.q;
            f0Var5.f11446e = this.u ? 1 : -1;
            int iS2 = d1.S(viewK1);
            f0 f0Var6 = this.q;
            f0Var5.f11445d = iS2 + f0Var6.f11446e;
            f0Var6.b = this.r.g(viewK1);
            iM = (-this.r.g(viewK1)) + this.r.m();
        }
        f0 f0Var7 = this.q;
        f0Var7.f11444c = i3;
        if (z) {
            f0Var7.f11444c = i3 - iM;
        }
        f0Var7.f11448g = iM;
    }

    @Override // androidx.recyclerview.widget.d1
    public int x(s1 s1Var) {
        return U0(s1Var);
    }

    public final void x1(int i2, int i3) {
        this.q.f11444c = this.r.i() - i3;
        f0 f0Var = this.q;
        f0Var.f11446e = this.u ? -1 : 1;
        f0Var.f11445d = i2;
        f0Var.f11447f = 1;
        f0Var.b = i3;
        f0Var.f11448g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.d1
    public final int y(s1 s1Var) {
        return S0(s1Var);
    }

    public final void y1(int i2, int i3) {
        this.q.f11444c = i3 - this.r.m();
        f0 f0Var = this.q;
        f0Var.f11445d = i2;
        f0Var.f11446e = this.u ? 1 : -1;
        f0Var.f11447f = -1;
        f0Var.b = i3;
        f0Var.f11448g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.d1
    public int z(s1 s1Var) {
        return T0(s1Var);
    }

    /* JADX INFO: loaded from: classes3.dex */
    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new g0();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11345a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f11346c;

        public SavedState(SavedState savedState) {
            this.f11345a = savedState.f11345a;
            this.b = savedState.b;
            this.f11346c = savedState.f11346c;
        }

        public final boolean a() {
            return this.f11345a >= 0;
        }

        public final void b() {
            this.f11345a = -1;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.f11345a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.f11346c ? 1 : 0);
        }

        public SavedState() {
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final void e0(RecyclerView recyclerView) {
    }

    public LinearLayoutManager(Context context, int i2, boolean z) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new d0();
        this.B = new e0();
        this.C = 2;
        this.D = new int[2];
        u1(i2);
        n(null);
        if (z == this.t) {
            return;
        }
        this.t = z;
        B0();
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }
}
