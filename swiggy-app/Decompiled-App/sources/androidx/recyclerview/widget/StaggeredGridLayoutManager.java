package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class StaggeredGridLayoutManager extends d1 implements q1 {
    public int A;
    public final f2 B;
    public int C;
    public boolean D;
    public boolean E;
    public SavedState F;
    public final Rect G;
    public final c2 H;
    public final boolean I;
    public int[] J;
    public final androidx.appcompat.app.y K;
    public int p;
    public h2[] q;
    public final n0 r;
    public final n0 s;
    public final int t;
    public int u;
    public final c0 v;
    public boolean w;
    public boolean x;
    public BitSet y;
    public int z;

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new g2();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11363a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11364c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int[] f11365d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f11366e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int[] f11367f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ArrayList f11368g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f11369h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f11370i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f11371j;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.f11363a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.f11364c);
            if (this.f11364c > 0) {
                parcel.writeIntArray(this.f11365d);
            }
            parcel.writeInt(this.f11366e);
            if (this.f11366e > 0) {
                parcel.writeIntArray(this.f11367f);
            }
            parcel.writeInt(this.f11369h ? 1 : 0);
            parcel.writeInt(this.f11370i ? 1 : 0);
            parcel.writeInt(this.f11371j ? 1 : 0);
            parcel.writeList(this.f11368g);
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        this.p = -1;
        this.w = false;
        this.x = false;
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.B = new f2();
        this.C = 2;
        this.G = new Rect();
        this.H = new c2(this);
        this.I = true;
        this.K = new androidx.appcompat.app.y(this, 13);
        c1 c1VarT = d1.T(context, attributeSet, i2, i3);
        int i4 = c1VarT.f11399a;
        if (i4 != 0 && i4 != 1) {
            com.google.gson.internal.c.t("invalid orientation.");
            throw null;
        }
        n(null);
        if (i4 != this.t) {
            this.t = i4;
            n0 n0Var = this.r;
            this.r = this.s;
            this.s = n0Var;
            B0();
        }
        p1(c1VarT.b);
        boolean z = c1VarT.f11400c;
        n(null);
        SavedState savedState = this.F;
        if (savedState != null && savedState.f11369h != z) {
            savedState.f11369h = z;
        }
        this.w = z;
        B0();
        this.v = new c0();
        this.r = n0.b(this, this.t);
        this.s = n0.b(this, 1 - this.t);
    }

    public static int s1(int i2, int i3, int i4) {
        int mode;
        return (!(i3 == 0 && i4 == 0) && ((mode = View.MeasureSpec.getMode(i2)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - i3) - i4), mode) : i2;
    }

    @Override // androidx.recyclerview.widget.d1
    public final int A(s1 s1Var) {
        if (H() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return t.f(s1Var, this.r, U0(z), T0(z), this, this.I);
    }

    @Override // androidx.recyclerview.widget.d1
    public final int C0(int i2, l1 l1Var, s1 s1Var) {
        return m1(i2, l1Var, s1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final e1 D() {
        return this.t == 0 ? new d2(-2, -1) : new d2(-1, -2);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void D0(int i2) {
        SavedState savedState = this.F;
        if (savedState != null && savedState.f11363a != i2) {
            savedState.f11365d = null;
            savedState.f11364c = 0;
            savedState.f11363a = -1;
            savedState.b = -1;
        }
        this.z = i2;
        this.A = Integer.MIN_VALUE;
        B0();
    }

    @Override // androidx.recyclerview.widget.d1
    public final e1 E(Context context, AttributeSet attributeSet) {
        return new d2(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.d1
    public final int E0(int i2, l1 l1Var, s1 s1Var) {
        return m1(i2, l1Var, s1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final e1 F(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new d2((ViewGroup.MarginLayoutParams) layoutParams) : new d2(layoutParams);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void H0(Rect rect, int i2, int i3) {
        int iS;
        int iS2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.t == 1) {
            int iHeight = rect.height() + paddingBottom;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
            iS2 = d1.s(i3, iHeight, recyclerView.getMinimumHeight());
            iS = d1.s(i2, (this.u * this.p) + paddingRight, this.b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + paddingRight;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = androidx.core.view.x0.f10008a;
            iS = d1.s(i2, iWidth, recyclerView2.getMinimumWidth());
            iS2 = d1.s(i3, (this.u * this.p) + paddingBottom, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(iS, iS2);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void N0(RecyclerView recyclerView, s1 s1Var, int i2) {
        h0 h0Var = new h0(recyclerView.getContext());
        h0Var.f11538a = i2;
        O0(h0Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean P0() {
        return this.F == null;
    }

    public final boolean Q0() {
        int iX0;
        if (H() != 0 && this.C != 0 && this.f11424g) {
            if (this.x) {
                iX0 = Y0();
                X0();
            } else {
                iX0 = X0();
                Y0();
            }
            if (iX0 == 0 && c1() != null) {
                this.B.a();
                this.f11423f = true;
                B0();
                return true;
            }
        }
        return false;
    }

    public final int R0(s1 s1Var) {
        if (H() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return t.e(s1Var, this.r, U0(z), T0(z), this, this.I, this.x);
    }

    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    public final int S0(l1 l1Var, c0 c0Var, s1 s1Var) {
        h2 h2Var;
        ?? r6;
        int iH;
        int iE;
        int iE2;
        int i2;
        int i3;
        int i4;
        l1 l1Var2 = l1Var;
        int i5 = 0;
        int i6 = 1;
        this.y.set(0, this.p, true);
        c0 c0Var2 = this.v;
        int i7 = c0Var2.f11398i ? c0Var.f11394e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : c0Var.f11394e == 1 ? c0Var.f11396g + c0Var.b : c0Var.f11395f - c0Var.b;
        int i8 = c0Var.f11394e;
        for (int i9 = 0; i9 < this.p; i9++) {
            if (!this.q[i9].f11466a.isEmpty()) {
                r1(this.q[i9], i8, i7);
            }
        }
        boolean z = this.x;
        n0 n0Var = this.r;
        int i10 = z ? n0Var.i() : n0Var.m();
        boolean z2 = false;
        while (true) {
            int i11 = c0Var.f11392c;
            int i12 = -1;
            if (i11 < 0 || i11 >= s1Var.b() || (!c0Var2.f11398i && this.y.isEmpty())) {
                break;
            }
            View viewD = l1Var2.d(c0Var.f11392c);
            c0Var.f11392c += c0Var.f11393d;
            d2 d2Var = (d2) viewD.getLayoutParams();
            int iS = d2Var.f11439a.s();
            f2 f2Var = this.B;
            int[] iArr = (int[]) f2Var.f11454a;
            int i13 = (iArr == null || iS >= iArr.length) ? -1 : iArr[iS];
            if (i13 == -1) {
                boolean zG1 = g1(c0Var.f11394e);
                int i14 = this.p;
                if (zG1) {
                    i4 = i14 - 1;
                    i3 = -1;
                } else {
                    i3 = i6;
                    i12 = i14;
                    i4 = i5;
                }
                h2 h2Var2 = null;
                if (c0Var.f11394e == i6) {
                    int iM = n0Var.m();
                    int i15 = Integer.MAX_VALUE;
                    while (i4 != i12) {
                        int i16 = i3;
                        h2 h2Var3 = this.q[i4];
                        int i17 = i4;
                        int iF = h2Var3.f(iM);
                        if (iF < i15) {
                            h2Var2 = h2Var3;
                            i15 = iF;
                        }
                        i4 = i17 + i16;
                        i3 = i16;
                    }
                } else {
                    int i18 = i3;
                    int i19 = n0Var.i();
                    int i20 = Integer.MIN_VALUE;
                    while (i4 != i12) {
                        h2 h2Var4 = this.q[i4];
                        int i21 = i4;
                        int iH2 = h2Var4.h(i19);
                        if (iH2 > i20) {
                            h2Var2 = h2Var4;
                            i20 = iH2;
                        }
                        i4 = i21 + i18;
                    }
                }
                h2Var = h2Var2;
                f2Var.b(iS);
                ((int[]) f2Var.f11454a)[iS] = h2Var.f11469e;
            } else {
                h2Var = this.q[i13];
            }
            d2Var.f11431e = h2Var;
            if (c0Var.f11394e == 1) {
                l(viewD);
                r6 = 0;
            } else {
                r6 = 0;
                m(viewD, 0, false);
            }
            int i22 = this.t;
            if (i22 == 1) {
                e1(viewD, d1.I(r6, this.u, this.f11429l, r6, ((ViewGroup.MarginLayoutParams) d2Var).width), d1.I(true, this.o, this.f11430m, getPaddingBottom() + getPaddingTop(), ((ViewGroup.MarginLayoutParams) d2Var).height));
            } else {
                e1(viewD, d1.I(true, this.n, this.f11429l, getPaddingRight() + getPaddingLeft(), ((ViewGroup.MarginLayoutParams) d2Var).width), d1.I(false, this.u, this.f11430m, 0, ((ViewGroup.MarginLayoutParams) d2Var).height));
            }
            if (c0Var.f11394e == 1) {
                iE = h2Var.f(i10);
                iH = n0Var.e(viewD) + iE;
            } else {
                iH = h2Var.h(i10);
                iE = iH - n0Var.e(viewD);
            }
            int i23 = c0Var.f11394e;
            h2 h2Var5 = d2Var.f11431e;
            if (i23 == 1) {
                h2Var5.getClass();
                d2 d2Var2 = (d2) viewD.getLayoutParams();
                d2Var2.f11431e = h2Var5;
                ArrayList arrayList = h2Var5.f11466a;
                arrayList.add(viewD);
                h2Var5.f11467c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    h2Var5.b = Integer.MIN_VALUE;
                }
                if (d2Var2.f11439a.z() || d2Var2.f11439a.C()) {
                    h2Var5.f11468d = h2Var5.f11470f.r.e(viewD) + h2Var5.f11468d;
                }
            } else {
                h2Var5.getClass();
                d2 d2Var3 = (d2) viewD.getLayoutParams();
                d2Var3.f11431e = h2Var5;
                ArrayList arrayList2 = h2Var5.f11466a;
                arrayList2.add(0, viewD);
                h2Var5.b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    h2Var5.f11467c = Integer.MIN_VALUE;
                }
                if (d2Var3.f11439a.z() || d2Var3.f11439a.C()) {
                    h2Var5.f11468d = h2Var5.f11470f.r.e(viewD) + h2Var5.f11468d;
                }
            }
            boolean zD1 = d1();
            n0 n0Var2 = this.s;
            if (zD1 && i22 == 1) {
                i2 = n0Var2.i() - (((this.p - 1) - h2Var.f11469e) * this.u);
                iE2 = i2 - n0Var2.e(viewD);
            } else {
                int iM2 = (h2Var.f11469e * this.u) + n0Var2.m();
                int iE3 = n0Var2.e(viewD) + iM2;
                iE2 = iM2;
                i2 = iE3;
            }
            if (i22 == 1) {
                d1.Y(viewD, iE2, iE, i2, iH);
            } else {
                d1.Y(viewD, iE, iE2, iH, i2);
            }
            r1(h2Var, c0Var2.f11394e, i7);
            l1Var2 = l1Var;
            i1(l1Var2, c0Var2);
            if (c0Var2.f11397h && viewD.hasFocusable()) {
                this.y.set(h2Var.f11469e, false);
            }
            i6 = 1;
            z2 = true;
            i5 = 0;
        }
        if (!z2) {
            i1(l1Var2, c0Var2);
        }
        int iM3 = c0Var2.f11394e == -1 ? n0Var.m() - a1(n0Var.m()) : Z0(n0Var.i()) - n0Var.i();
        if (iM3 > 0) {
            return Math.min(c0Var.b, iM3);
        }
        return 0;
    }

    public final View T0(boolean z) {
        n0 n0Var = this.r;
        int iM = n0Var.m();
        int i2 = n0Var.i();
        View view = null;
        for (int iH = H() - 1; iH >= 0; iH--) {
            View viewG = G(iH);
            int iG = n0Var.g(viewG);
            int iD = n0Var.d(viewG);
            if (iD > iM && iG < i2) {
                if (iD <= i2 || !z) {
                    return viewG;
                }
                if (view == null) {
                    view = viewG;
                }
            }
        }
        return view;
    }

    public final View U0(boolean z) {
        n0 n0Var = this.r;
        int iM = n0Var.m();
        int i2 = n0Var.i();
        int iH = H();
        View view = null;
        for (int i3 = 0; i3 < iH; i3++) {
            View viewG = G(i3);
            int iG = n0Var.g(viewG);
            if (n0Var.d(viewG) > iM && iG < i2) {
                if (iG >= iM || !z) {
                    return viewG;
                }
                if (view == null) {
                    view = viewG;
                }
            }
        }
        return view;
    }

    public final void V0(l1 l1Var, s1 s1Var, boolean z) {
        int i2;
        int iZ0 = Z0(Integer.MIN_VALUE);
        if (iZ0 != Integer.MIN_VALUE && (i2 = this.r.i() - iZ0) > 0) {
            int i3 = i2 - (-m1(-i2, l1Var, s1Var));
            if (!z || i3 <= 0) {
                return;
            }
            this.r.r(i3);
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean W() {
        return this.C != 0;
    }

    public final void W0(l1 l1Var, s1 s1Var, boolean z) {
        int iM;
        int iA1 = a1(Integer.MAX_VALUE);
        if (iA1 != Integer.MAX_VALUE && (iM = iA1 - this.r.m()) > 0) {
            int iM1 = iM - m1(iM, l1Var, s1Var);
            if (!z || iM1 <= 0) {
                return;
            }
            this.r.r(-iM1);
        }
    }

    public final int X0() {
        if (H() == 0) {
            return 0;
        }
        return d1.S(G(0));
    }

    public final int Y0() {
        int iH = H();
        if (iH == 0) {
            return 0;
        }
        return d1.S(G(iH - 1));
    }

    public final int Z0(int i2) {
        int iF = this.q[0].f(i2);
        for (int i3 = 1; i3 < this.p; i3++) {
            int iF2 = this.q[i3].f(i2);
            if (iF2 > iF) {
                iF = iF2;
            }
        }
        return iF;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    @Override // androidx.recyclerview.widget.q1
    public final PointF a(int i2) {
        int i3 = -1;
        if (H() != 0) {
            if ((i2 < X0()) == this.x) {
                i3 = 1;
            }
        } else if (this.x) {
            i3 = 1;
        }
        PointF pointF = new PointF();
        if (i3 == 0) {
            return null;
        }
        if (this.t == 0) {
            pointF.x = i3;
            pointF.y = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            return pointF;
        }
        pointF.x = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        pointF.y = i3;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void a0(int i2) {
        super.a0(i2);
        for (int i3 = 0; i3 < this.p; i3++) {
            h2 h2Var = this.q[i3];
            int i4 = h2Var.b;
            if (i4 != Integer.MIN_VALUE) {
                h2Var.b = i4 + i2;
            }
            int i5 = h2Var.f11467c;
            if (i5 != Integer.MIN_VALUE) {
                h2Var.f11467c = i5 + i2;
            }
        }
    }

    public final int a1(int i2) {
        int iH = this.q[0].h(i2);
        for (int i3 = 1; i3 < this.p; i3++) {
            int iH2 = this.q[i3].h(i2);
            if (iH2 < iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void b0(int i2) {
        super.b0(i2);
        for (int i3 = 0; i3 < this.p; i3++) {
            h2 h2Var = this.q[i3];
            int i4 = h2Var.b;
            if (i4 != Integer.MIN_VALUE) {
                h2Var.b = i4 + i2;
            }
            int i5 = h2Var.f11467c;
            if (i5 != Integer.MIN_VALUE) {
                h2Var.f11467c = i5 + i2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0035  */
    /* JADX WARN: Code duplicated, block: B:22:0x0037  */
    /* JADX WARN: Code duplicated, block: B:24:0x003e  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d A[LOOP:0: B:23:0x003c->B:27:0x004d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x0074 A[LOOP:1: B:32:0x0063->B:36:0x0074, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:43:0x009d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:61:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0051 A[EDGE_INSN: B:62:0x0051->B:29:0x0051 BREAK  A[LOOP:0: B:23:0x003c->B:27:0x004d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0078 A[EDGE_INSN: B:64:0x0078->B:38:0x0078 BREAK  A[LOOP:1: B:32:0x0063->B:36:0x0074], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public final void b1(int i2, int i3, int i4) {
        int i5;
        int i6;
        f2 f2Var;
        int[] iArr;
        int iY0;
        ArrayList arrayList;
        int size;
        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
        int size2;
        int i7;
        int i8;
        int[] iArr2;
        int iY1 = this.x ? Y0() : X0();
        if (i4 == 8) {
            if (i2 < i3) {
                i5 = i3 + 1;
            } else {
                i5 = i2 + 1;
                i6 = i3;
            }
            f2Var = this.B;
            iArr = (int[]) f2Var.f11454a;
            if (iArr != null && i6 < iArr.length) {
                arrayList = (ArrayList) f2Var.b;
                if (arrayList == null) {
                    i8 = -1;
                } else {
                    size = arrayList.size() - 1;
                    while (true) {
                        if (size >= 0) {
                            staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = null;
                            break;
                        }
                        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) f2Var.b).get(size);
                        if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f11360a == i6) {
                            break;
                        } else {
                            size--;
                        }
                    }
                    if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem != null) {
                        ((ArrayList) f2Var.b).remove(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem);
                    }
                    size2 = ((ArrayList) f2Var.b).size();
                    i7 = 0;
                    while (true) {
                        if (i7 < size2) {
                            i7 = -1;
                            break;
                        } else if (((StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) f2Var.b).get(i7)).f11360a >= i6) {
                            break;
                        } else {
                            i7++;
                        }
                    }
                    if (i7 != -1) {
                        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2 = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) f2Var.b).get(i7);
                        ((ArrayList) f2Var.b).remove(i7);
                        i8 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.f11360a;
                    } else {
                        i8 = -1;
                    }
                }
                iArr2 = (int[]) f2Var.f11454a;
                if (i8 == -1) {
                    Arrays.fill(iArr2, i6, iArr2.length, -1);
                    int length = ((int[]) f2Var.f11454a).length;
                } else {
                    Arrays.fill((int[]) f2Var.f11454a, i6, Math.min(i8 + 1, iArr2.length), -1);
                }
            }
            if (i4 != 1) {
                f2Var.e(i2, i3);
            } else if (i4 != 2) {
                f2Var.f(i2, i3);
            } else if (i4 == 8) {
                f2Var.f(i2, 1);
                f2Var.e(i3, 1);
            }
            if (i5 <= iY1) {
                return;
            }
            if (this.x) {
                iY0 = X0();
            } else {
                iY0 = Y0();
            }
            if (i6 <= iY0) {
                B0();
            }
        }
        i5 = i2 + i3;
        i6 = i2;
        f2Var = this.B;
        iArr = (int[]) f2Var.f11454a;
        if (iArr != null) {
            arrayList = (ArrayList) f2Var.b;
            if (arrayList == null) {
                i8 = -1;
            } else {
                size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = null;
                        break;
                    }
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) f2Var.b).get(size);
                    if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f11360a == i6) {
                        break;
                        break;
                    }
                    size--;
                }
                if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem != null) {
                    ((ArrayList) f2Var.b).remove(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem);
                }
                size2 = ((ArrayList) f2Var.b).size();
                i7 = 0;
                while (true) {
                    if (i7 < size2) {
                        i7 = -1;
                        break;
                    } else {
                        if (((StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) f2Var.b).get(i7)).f11360a >= i6) {
                            break;
                            break;
                        }
                        i7++;
                    }
                }
                if (i7 != -1) {
                    StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem3 = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) f2Var.b).get(i7);
                    ((ArrayList) f2Var.b).remove(i7);
                    i8 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem3.f11360a;
                } else {
                    i8 = -1;
                }
            }
            iArr2 = (int[]) f2Var.f11454a;
            if (i8 == -1) {
                Arrays.fill(iArr2, i6, iArr2.length, -1);
                int length2 = ((int[]) f2Var.f11454a).length;
            } else {
                Arrays.fill((int[]) f2Var.f11454a, i6, Math.min(i8 + 1, iArr2.length), -1);
            }
        }
        if (i4 != 1) {
            f2Var.e(i2, i3);
        } else if (i4 != 2) {
            f2Var.f(i2, i3);
        } else if (i4 == 8) {
            f2Var.f(i2, 1);
            f2Var.e(i3, 1);
        }
        if (i5 <= iY1) {
            return;
        }
        if (this.x) {
            iY0 = X0();
        } else {
            iY0 = Y0();
        }
        if (i6 <= iY0) {
            B0();
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final void c0() {
        this.B.a();
        for (int i2 = 0; i2 < this.p; i2++) {
            this.q[i2].b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x002c A[SYNTHETIC] */
    public final View c1() {
        boolean z;
        boolean z2;
        int iH = H();
        int i2 = iH - 1;
        BitSet bitSet = new BitSet(this.p);
        bitSet.set(0, this.p, true);
        byte b = (this.t == 1 && d1()) ? (byte) 1 : (byte) -1;
        if (this.x) {
            iH = -1;
        } else {
            i2 = 0;
        }
        int i3 = i2 < iH ? 1 : -1;
        while (i2 != iH) {
            View viewG = G(i2);
            d2 d2Var = (d2) viewG.getLayoutParams();
            boolean z3 = bitSet.get(d2Var.f11431e.f11469e);
            n0 n0Var = this.r;
            if (z3) {
                h2 h2Var = d2Var.f11431e;
                if (this.x) {
                    int i4 = h2Var.f11467c;
                    if (i4 == Integer.MIN_VALUE) {
                        h2Var.a();
                        i4 = h2Var.f11467c;
                    }
                    if (i4 < n0Var.i()) {
                        ((d2) ((View) androidx.camera.camera2.internal.l.g(1, h2Var.f11466a)).getLayoutParams()).getClass();
                        return viewG;
                    }
                } else {
                    int i5 = h2Var.b;
                    ArrayList arrayList = h2Var.f11466a;
                    if (i5 == Integer.MIN_VALUE) {
                        View view = (View) arrayList.get(0);
                        d2 d2Var2 = (d2) view.getLayoutParams();
                        h2Var.b = h2Var.f11470f.r.g(view);
                        d2Var2.getClass();
                        i5 = h2Var.b;
                    }
                    if (i5 > n0Var.m()) {
                        ((d2) ((View) arrayList.get(0)).getLayoutParams()).getClass();
                        return viewG;
                    }
                }
                bitSet.clear(d2Var.f11431e.f11469e);
            }
            i2 += i3;
            if (i2 != iH) {
                View viewG2 = G(i2);
                if (this.x) {
                    int iD = n0Var.d(viewG);
                    int iD2 = n0Var.d(viewG2);
                    if (iD >= iD2) {
                        if (iD == iD2) {
                            if (d2Var.f11431e.f11469e - ((d2) viewG2.getLayoutParams()).f11431e.f11469e < 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (b < 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z != z2) {
                            }
                        } else {
                            continue;
                        }
                    }
                    return viewG;
                }
                int iG = n0Var.g(viewG);
                int iG2 = n0Var.g(viewG2);
                if (iG <= iG2) {
                    if (iG == iG2) {
                        if (d2Var.f11431e.f11469e - ((d2) viewG2.getLayoutParams()).f11431e.f11469e < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z != z2) {
                        }
                    } else {
                        continue;
                    }
                }
                return viewG;
            }
        }
        return null;
    }

    public final boolean d1() {
        return R() == 1;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void e0(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.K);
        }
        for (int i2 = 0; i2 < this.p; i2++) {
            this.q[i2].b();
        }
        recyclerView.requestLayout();
    }

    public final void e1(View view, int i2, int i3) {
        Rect rect = this.G;
        o(rect, view);
        d2 d2Var = (d2) view.getLayoutParams();
        int iS1 = s1(i2, ((ViewGroup.MarginLayoutParams) d2Var).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) d2Var).rightMargin + rect.right);
        int iS2 = s1(i3, ((ViewGroup.MarginLayoutParams) d2Var).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) d2Var).bottomMargin + rect.bottom);
        if (K0(view, iS1, iS2, d2Var)) {
            view.measure(iS1, iS2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0048  */
    /* JADX WARN: Code duplicated, block: B:34:0x004f  */
    @Override // androidx.recyclerview.widget.d1
    public final View f0(View view, int i2, l1 l1Var, s1 s1Var) {
        View viewH;
        int i3;
        if (H() != 0) {
            RecyclerView recyclerView = this.b;
            if (recyclerView == null || (viewH = recyclerView.H(view)) == null || ((ArrayList) this.f11419a.f12686d).contains(viewH)) {
                viewH = null;
            }
            if (viewH != null) {
                l1();
                int i4 = this.t;
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 17) {
                            if (i2 != 33) {
                                if (i2 == 66 ? i4 == 0 : !(i2 != 130 || i4 != 1)) {
                                    i3 = 1;
                                }
                            } else if (i4 == 1) {
                                i3 = -1;
                            }
                            i3 = Integer.MIN_VALUE;
                        } else if (i4 == 0) {
                            i3 = -1;
                        } else {
                            i3 = Integer.MIN_VALUE;
                        }
                    } else if (i4 != 1 && d1()) {
                        i3 = -1;
                    } else {
                        i3 = 1;
                    }
                } else if (i4 != 1 && d1()) {
                    i3 = 1;
                } else {
                    i3 = -1;
                }
                if (i3 != Integer.MIN_VALUE) {
                    d2 d2Var = (d2) viewH.getLayoutParams();
                    d2Var.getClass();
                    h2 h2Var = d2Var.f11431e;
                    int iY0 = i3 == 1 ? Y0() : X0();
                    q1(iY0, s1Var);
                    o1(i3);
                    c0 c0Var = this.v;
                    c0Var.f11392c = c0Var.f11393d + iY0;
                    c0Var.b = (int) (this.r.n() * 0.33333334f);
                    c0Var.f11397h = true;
                    c0Var.f11391a = false;
                    S0(l1Var, c0Var, s1Var);
                    this.D = this.x;
                    View viewG = h2Var.g(iY0, i3);
                    if (viewG != null && viewG != viewH) {
                        return viewG;
                    }
                    if (g1(i3)) {
                        for (int i5 = this.p - 1; i5 >= 0; i5--) {
                            View viewG2 = this.q[i5].g(iY0, i3);
                            if (viewG2 != null && viewG2 != viewH) {
                                return viewG2;
                            }
                        }
                    } else {
                        for (int i6 = 0; i6 < this.p; i6++) {
                            View viewG3 = this.q[i6].g(iY0, i3);
                            if (viewG3 != null && viewG3 != viewH) {
                                return viewG3;
                            }
                        }
                    }
                    boolean z = (this.w ^ true) == (i3 == -1);
                    View viewC = C(z ? h2Var.c() : h2Var.d());
                    if (viewC != null && viewC != viewH) {
                        return viewC;
                    }
                    if (g1(i3)) {
                        for (int i7 = this.p - 1; i7 >= 0; i7--) {
                            if (i7 != h2Var.f11469e) {
                                h2[] h2VarArr = this.q;
                                View viewC2 = C(z ? h2VarArr[i7].c() : h2VarArr[i7].d());
                                if (viewC2 != null && viewC2 != viewH) {
                                    return viewC2;
                                }
                            }
                        }
                    } else {
                        for (int i8 = 0; i8 < this.p; i8++) {
                            h2[] h2VarArr2 = this.q;
                            View viewC3 = C(z ? h2VarArr2[i8].c() : h2VarArr2[i8].d());
                            if (viewC3 != null && viewC3 != viewH) {
                                return viewC3;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x018e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0190  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:131:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:133:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:253:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:264:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x01de A[SYNTHETIC] */
    public final void f1(l1 l1Var, s1 s1Var, boolean z) {
        boolean z2;
        SavedState savedState;
        h2[] h2VarArr;
        int iH;
        int i2;
        int iS;
        int iS2;
        int iH2;
        int i3;
        boolean z3;
        SavedState savedState2 = this.F;
        c2 c2Var = this.H;
        if (!(savedState2 == null && this.z == -1) && s1Var.b() == 0) {
            x0(l1Var);
            c2Var.a();
            return;
        }
        boolean z4 = c2Var.f11405e;
        StaggeredGridLayoutManager staggeredGridLayoutManager = c2Var.f11407g;
        boolean z5 = (z4 && this.z == -1 && this.F == null) ? false : true;
        f2 f2Var = this.B;
        if (z5) {
            c2Var.a();
            SavedState savedState3 = this.F;
            n0 n0Var = this.r;
            if (savedState3 != null) {
                int i4 = savedState3.f11364c;
                if (i4 > 0) {
                    if (i4 == this.p) {
                        for (int i5 = 0; i5 < this.p; i5++) {
                            this.q[i5].b();
                            SavedState savedState4 = this.F;
                            int i6 = savedState4.f11365d[i5];
                            if (i6 != Integer.MIN_VALUE) {
                                i6 += savedState4.f11370i ? n0Var.i() : n0Var.m();
                            }
                            h2 h2Var = this.q[i5];
                            h2Var.b = i6;
                            h2Var.f11467c = i6;
                        }
                    } else {
                        savedState3.f11365d = null;
                        savedState3.f11364c = 0;
                        savedState3.f11366e = 0;
                        savedState3.f11367f = null;
                        savedState3.f11368g = null;
                        savedState3.f11363a = savedState3.b;
                    }
                }
                SavedState savedState5 = this.F;
                this.E = savedState5.f11371j;
                boolean z6 = savedState5.f11369h;
                n(null);
                SavedState savedState6 = this.F;
                if (savedState6 != null && savedState6.f11369h != z6) {
                    savedState6.f11369h = z6;
                }
                this.w = z6;
                B0();
                l1();
                SavedState savedState7 = this.F;
                int i7 = savedState7.f11363a;
                if (i7 != -1) {
                    this.z = i7;
                    c2Var.f11403c = savedState7.f11370i;
                } else {
                    c2Var.f11403c = this.x;
                }
                if (savedState7.f11366e > 1) {
                    f2Var.f11454a = savedState7.f11367f;
                    f2Var.b = savedState7.f11368g;
                }
            } else {
                l1();
                c2Var.f11403c = this.x;
            }
            if (s1Var.f11555g || (i3 = this.z) == -1) {
                if (this.D) {
                    int iB = s1Var.b();
                    iH2 = H() - 1;
                    while (true) {
                        if (iH2 < 0) {
                            iS2 = 0;
                            break;
                        }
                        iS2 = d1.S(G(iH2));
                        if (iS2 < 0 && iS2 < iB) {
                            break;
                        } else {
                            iH2--;
                        }
                    }
                } else {
                    int iB2 = s1Var.b();
                    iH = H();
                    i2 = 0;
                    while (true) {
                        if (i2 >= iH) {
                            iS2 = 0;
                            break;
                        }
                        iS = d1.S(G(i2));
                        if (iS < 0 && iS < iB2) {
                            iS2 = iS;
                            break;
                        }
                        i2++;
                    }
                }
                c2Var.f11402a = iS2;
                c2Var.b = Integer.MIN_VALUE;
            } else if (i3 < 0 || i3 >= s1Var.b()) {
                this.z = -1;
                this.A = Integer.MIN_VALUE;
                if (this.D) {
                    int iB3 = s1Var.b();
                    iH2 = H() - 1;
                    while (true) {
                        if (iH2 < 0) {
                            iS2 = 0;
                            break;
                        } else {
                            iS2 = d1.S(G(iH2));
                            if (iS2 < 0) {
                            }
                            iH2--;
                        }
                    }
                } else {
                    int iB4 = s1Var.b();
                    iH = H();
                    i2 = 0;
                    while (true) {
                        if (i2 >= iH) {
                            iS2 = 0;
                            break;
                        } else {
                            iS = d1.S(G(i2));
                            if (iS < 0) {
                            }
                            i2++;
                        }
                    }
                }
                c2Var.f11402a = iS2;
                c2Var.b = Integer.MIN_VALUE;
            } else {
                SavedState savedState8 = this.F;
                if (savedState8 == null || savedState8.f11363a == -1 || savedState8.f11364c < 1) {
                    View viewC = C(this.z);
                    if (viewC != null) {
                        c2Var.f11402a = this.x ? Y0() : X0();
                        if (this.A != Integer.MIN_VALUE) {
                            if (c2Var.f11403c) {
                                c2Var.b = (n0Var.i() - this.A) - n0Var.d(viewC);
                            } else {
                                c2Var.b = (n0Var.m() + this.A) - n0Var.g(viewC);
                            }
                        } else if (n0Var.e(viewC) > n0Var.n()) {
                            c2Var.b = c2Var.f11403c ? n0Var.i() : n0Var.m();
                        } else {
                            int iG = n0Var.g(viewC) - n0Var.m();
                            if (iG < 0) {
                                c2Var.b = -iG;
                            } else {
                                int i8 = n0Var.i() - n0Var.d(viewC);
                                if (i8 < 0) {
                                    c2Var.b = i8;
                                } else {
                                    c2Var.b = Integer.MIN_VALUE;
                                }
                            }
                        }
                    } else {
                        int i9 = this.z;
                        c2Var.f11402a = i9;
                        int i10 = this.A;
                        if (i10 == Integer.MIN_VALUE) {
                            if (H() != 0) {
                                if ((i9 < X0()) != this.x) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                            } else if (this.x) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            c2Var.f11403c = z3;
                            n0 n0Var2 = staggeredGridLayoutManager.r;
                            c2Var.b = z3 ? n0Var2.i() : n0Var2.m();
                        } else {
                            boolean z7 = c2Var.f11403c;
                            n0 n0Var3 = staggeredGridLayoutManager.r;
                            if (z7) {
                                c2Var.b = n0Var3.i() - i10;
                            } else {
                                c2Var.b = n0Var3.m() + i10;
                            }
                        }
                        c2Var.f11404d = true;
                    }
                } else {
                    c2Var.b = Integer.MIN_VALUE;
                    c2Var.f11402a = this.z;
                }
            }
            c2Var.f11405e = true;
        }
        if (this.F == null && this.z == -1 && (c2Var.f11403c != this.D || d1() != this.E)) {
            f2Var.a();
            c2Var.f11404d = true;
        }
        if (H() > 0 && ((savedState = this.F) == null || savedState.f11364c < 1)) {
            if (c2Var.f11404d) {
                for (int i11 = 0; i11 < this.p; i11++) {
                    this.q[i11].b();
                    int i12 = c2Var.b;
                    if (i12 != Integer.MIN_VALUE) {
                        h2 h2Var2 = this.q[i11];
                        h2Var2.b = i12;
                        h2Var2.f11467c = i12;
                    }
                }
            } else if (z5 || c2Var.f11406f == null) {
                int i13 = 0;
                while (true) {
                    int i14 = this.p;
                    h2VarArr = this.q;
                    if (i13 >= i14) {
                        break;
                    }
                    h2 h2Var3 = h2VarArr[i13];
                    boolean z8 = this.x;
                    int i15 = c2Var.b;
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = h2Var3.f11470f;
                    int iF = z8 ? h2Var3.f(Integer.MIN_VALUE) : h2Var3.h(Integer.MIN_VALUE);
                    h2Var3.b();
                    if (iF != Integer.MIN_VALUE && ((!z8 || iF >= staggeredGridLayoutManager2.r.i()) && (z8 || iF <= staggeredGridLayoutManager2.r.m()))) {
                        if (i15 != Integer.MIN_VALUE) {
                            iF += i15;
                        }
                        h2Var3.f11467c = iF;
                        h2Var3.b = iF;
                    }
                    i13++;
                }
                int length = h2VarArr.length;
                int[] iArr = c2Var.f11406f;
                if (iArr == null || iArr.length < length) {
                    c2Var.f11406f = new int[staggeredGridLayoutManager.q.length];
                }
                for (int i16 = 0; i16 < length; i16++) {
                    c2Var.f11406f[i16] = h2VarArr[i16].h(Integer.MIN_VALUE);
                }
            } else {
                for (int i17 = 0; i17 < this.p; i17++) {
                    h2 h2Var4 = this.q[i17];
                    h2Var4.b();
                    int i18 = c2Var.f11406f[i17];
                    h2Var4.b = i18;
                    h2Var4.f11467c = i18;
                }
            }
        }
        B(l1Var);
        c0 c0Var = this.v;
        c0Var.f11391a = false;
        n0 n0Var4 = this.s;
        int iN = n0Var4.n();
        this.u = iN / this.p;
        View.MeasureSpec.makeMeasureSpec(iN, n0Var4.k());
        q1(c2Var.f11402a, s1Var);
        if (c2Var.f11403c) {
            o1(-1);
            S0(l1Var, c0Var, s1Var);
            o1(1);
            c0Var.f11392c = c2Var.f11402a + c0Var.f11393d;
            S0(l1Var, c0Var, s1Var);
        } else {
            o1(1);
            S0(l1Var, c0Var, s1Var);
            o1(-1);
            c0Var.f11392c = c2Var.f11402a + c0Var.f11393d;
            S0(l1Var, c0Var, s1Var);
        }
        if (n0Var4.k() != 1073741824) {
            int iH3 = H();
            float fMax = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            for (int i19 = 0; i19 < iH3; i19++) {
                View viewG = G(i19);
                float fE = n0Var4.e(viewG);
                if (fE >= fMax) {
                    ((d2) viewG.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, fE);
                }
            }
            int i20 = this.u;
            int iRound = Math.round(fMax * this.p);
            if (n0Var4.k() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, n0Var4.n());
            }
            this.u = iRound / this.p;
            View.MeasureSpec.makeMeasureSpec(iRound, n0Var4.k());
            if (this.u != i20) {
                for (int i21 = 0; i21 < iH3; i21++) {
                    View viewG2 = G(i21);
                    d2 d2Var = (d2) viewG2.getLayoutParams();
                    d2Var.getClass();
                    boolean zD1 = d1();
                    int i22 = this.t;
                    if (zD1 && i22 == 1) {
                        int i23 = -((this.p - 1) - d2Var.f11431e.f11469e);
                        viewG2.offsetLeftAndRight((this.u * i23) - (i23 * i20));
                    } else {
                        int i24 = d2Var.f11431e.f11469e;
                        int i25 = this.u * i24;
                        int i26 = i24 * i20;
                        if (i22 == 1) {
                            viewG2.offsetLeftAndRight(i25 - i26);
                        } else {
                            viewG2.offsetTopAndBottom(i25 - i26);
                        }
                    }
                }
            }
        }
        if (H() > 0) {
            if (this.x) {
                V0(l1Var, s1Var, true);
                W0(l1Var, s1Var, false);
            } else {
                W0(l1Var, s1Var, true);
                V0(l1Var, s1Var, false);
            }
        }
        if (z && !s1Var.f11555g && this.C != 0 && H() > 0 && c1() != null) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.K);
            }
            z2 = Q0();
        }
        if (s1Var.f11555g) {
            c2Var.a();
        }
        this.D = c2Var.f11403c;
        this.E = d1();
        if (z2) {
            c2Var.a();
            f1(l1Var, s1Var, false);
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final void g0(AccessibilityEvent accessibilityEvent) {
        super.g0(accessibilityEvent);
        if (H() > 0) {
            View viewU0 = U0(false);
            View viewT0 = T0(false);
            if (viewU0 == null || viewT0 == null) {
                return;
            }
            int iA = ((e1) viewU0.getLayoutParams()).a();
            int iA2 = ((e1) viewT0.getLayoutParams()).a();
            if (iA < iA2) {
                accessibilityEvent.setFromIndex(iA);
                accessibilityEvent.setToIndex(iA2);
            } else {
                accessibilityEvent.setFromIndex(iA2);
                accessibilityEvent.setToIndex(iA);
            }
        }
    }

    public final boolean g1(int i2) {
        if (this.t == 0) {
            return (i2 == -1) != this.x;
        }
        return ((i2 == -1) == this.x) == d1();
    }

    public final void h1(int i2, s1 s1Var) {
        int iX0;
        int i3;
        if (i2 > 0) {
            iX0 = Y0();
            i3 = 1;
        } else {
            iX0 = X0();
            i3 = -1;
        }
        c0 c0Var = this.v;
        c0Var.f11391a = true;
        q1(iX0, s1Var);
        o1(i3);
        c0Var.f11392c = iX0 + c0Var.f11393d;
        c0Var.b = Math.abs(i2);
    }

    public final void i1(l1 l1Var, c0 c0Var) {
        if (!c0Var.f11391a || c0Var.f11398i) {
            return;
        }
        int i2 = c0Var.b;
        int i3 = c0Var.f11394e;
        if (i2 == 0) {
            if (i3 == -1) {
                j1(l1Var, c0Var.f11396g);
                return;
            } else {
                k1(l1Var, c0Var.f11395f);
                return;
            }
        }
        int i4 = 1;
        if (i3 == -1) {
            int i5 = c0Var.f11395f;
            int iH = this.q[0].h(i5);
            while (i4 < this.p) {
                int iH2 = this.q[i4].h(i5);
                if (iH2 > iH) {
                    iH = iH2;
                }
                i4++;
            }
            int i6 = i5 - iH;
            int iMin = c0Var.f11396g;
            if (i6 >= 0) {
                iMin -= Math.min(i6, c0Var.b);
            }
            j1(l1Var, iMin);
            return;
        }
        int i7 = c0Var.f11396g;
        int iF = this.q[0].f(i7);
        while (i4 < this.p) {
            int iF2 = this.q[i4].f(i7);
            if (iF2 < iF) {
                iF = iF2;
            }
            i4++;
        }
        int i8 = iF - c0Var.f11396g;
        int iMin2 = c0Var.f11395f;
        if (i8 >= 0) {
            iMin2 += Math.min(i8, c0Var.b);
        }
        k1(l1Var, iMin2);
    }

    public final void j1(l1 l1Var, int i2) {
        for (int iH = H() - 1; iH >= 0; iH--) {
            View viewG = G(iH);
            n0 n0Var = this.r;
            if (n0Var.g(viewG) < i2 || n0Var.q(viewG) < i2) {
                return;
            }
            d2 d2Var = (d2) viewG.getLayoutParams();
            d2Var.getClass();
            if (d2Var.f11431e.f11466a.size() == 1) {
                return;
            }
            h2 h2Var = d2Var.f11431e;
            ArrayList arrayList = h2Var.f11466a;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            d2 d2Var2 = (d2) view.getLayoutParams();
            d2Var2.f11431e = null;
            if (d2Var2.f11439a.z() || d2Var2.f11439a.C()) {
                h2Var.f11468d -= h2Var.f11470f.r.e(view);
            }
            if (size == 1) {
                h2Var.b = Integer.MIN_VALUE;
            }
            h2Var.f11467c = Integer.MIN_VALUE;
            z0(viewG, l1Var);
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final void k0(int i2, int i3) {
        b1(i2, i3, 1);
    }

    public final void k1(l1 l1Var, int i2) {
        while (H() > 0) {
            View viewG = G(0);
            n0 n0Var = this.r;
            if (n0Var.d(viewG) > i2 || n0Var.p(viewG) > i2) {
                return;
            }
            d2 d2Var = (d2) viewG.getLayoutParams();
            d2Var.getClass();
            if (d2Var.f11431e.f11466a.size() == 1) {
                return;
            }
            h2 h2Var = d2Var.f11431e;
            ArrayList arrayList = h2Var.f11466a;
            View view = (View) arrayList.remove(0);
            d2 d2Var2 = (d2) view.getLayoutParams();
            d2Var2.f11431e = null;
            if (arrayList.size() == 0) {
                h2Var.f11467c = Integer.MIN_VALUE;
            }
            if (d2Var2.f11439a.z() || d2Var2.f11439a.C()) {
                h2Var.f11468d -= h2Var.f11470f.r.e(view);
            }
            h2Var.b = Integer.MIN_VALUE;
            z0(viewG, l1Var);
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final void l0() {
        this.B.a();
        B0();
    }

    public final void l1() {
        if (this.t == 1 || !d1()) {
            this.x = this.w;
        } else {
            this.x = !this.w;
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final void m0(int i2, int i3) {
        b1(i2, i3, 8);
    }

    public final int m1(int i2, l1 l1Var, s1 s1Var) {
        if (H() == 0 || i2 == 0) {
            return 0;
        }
        h1(i2, s1Var);
        c0 c0Var = this.v;
        int iS0 = S0(l1Var, c0Var, s1Var);
        if (c0Var.b >= iS0) {
            i2 = i2 < 0 ? -iS0 : iS0;
        }
        this.r.r(-i2);
        this.D = this.x;
        c0Var.b = 0;
        i1(l1Var, c0Var);
        return i2;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void n(String str) {
        if (this.F == null) {
            super.n(str);
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final void n0(int i2, int i3) {
        b1(i2, i3, 2);
    }

    public final void n1() {
        n(null);
        if (this.C == 0) {
            return;
        }
        this.C = 0;
        B0();
    }

    public final void o1(int i2) {
        c0 c0Var = this.v;
        c0Var.f11394e = i2;
        c0Var.f11393d = this.x != (i2 == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean p() {
        return this.t == 0;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void p0(RecyclerView recyclerView, int i2, int i3) {
        b1(i2, i3, 4);
    }

    public final void p1(int i2) {
        n(null);
        if (i2 != this.p) {
            this.B.a();
            B0();
            this.p = i2;
            this.y = new BitSet(this.p);
            this.q = new h2[this.p];
            for (int i3 = 0; i3 < this.p; i3++) {
                this.q[i3] = new h2(this, i3);
            }
            B0();
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean q() {
        return this.t == 1;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void q0(l1 l1Var, s1 s1Var) {
        f1(l1Var, s1Var, true);
    }

    public final void q1(int i2, s1 s1Var) {
        int iN;
        int iN2;
        int i3;
        c0 c0Var = this.v;
        boolean z = false;
        c0Var.b = 0;
        c0Var.f11392c = i2;
        r1 r1Var = this.f11422e;
        n0 n0Var = this.r;
        if (r1Var == null || !r1Var.d() || (i3 = s1Var.f11550a) == -1) {
            iN = 0;
            iN2 = 0;
        } else {
            if (this.x == (i3 < i2)) {
                iN = n0Var.n();
                iN2 = 0;
            } else {
                iN2 = n0Var.n();
                iN = 0;
            }
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || !recyclerView.f11353h) {
            c0Var.f11396g = n0Var.h() + iN;
            c0Var.f11395f = -iN2;
        } else {
            c0Var.f11395f = n0Var.m() - iN2;
            c0Var.f11396g = n0Var.i() + iN;
        }
        c0Var.f11397h = false;
        c0Var.f11391a = true;
        if (n0Var.k() == 0 && n0Var.h() == 0) {
            z = true;
        }
        c0Var.f11398i = z;
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean r(e1 e1Var) {
        return e1Var instanceof d2;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void r0(s1 s1Var) {
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.F = null;
        this.H.a();
    }

    public final void r1(h2 h2Var, int i2, int i3) {
        int i4 = h2Var.f11468d;
        int i5 = h2Var.f11469e;
        if (i2 != -1) {
            int i6 = h2Var.f11467c;
            if (i6 == Integer.MIN_VALUE) {
                h2Var.a();
                i6 = h2Var.f11467c;
            }
            if (i6 - i4 >= i3) {
                this.y.set(i5, false);
                return;
            }
            return;
        }
        int i7 = h2Var.b;
        if (i7 == Integer.MIN_VALUE) {
            View view = (View) h2Var.f11466a.get(0);
            d2 d2Var = (d2) view.getLayoutParams();
            h2Var.b = h2Var.f11470f.r.g(view);
            d2Var.getClass();
            i7 = h2Var.b;
        }
        if (i7 + i4 <= i3) {
            this.y.set(i5, false);
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final void s0(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.F = savedState;
            if (this.z != -1) {
                savedState.f11363a = -1;
                savedState.b = -1;
                savedState.f11365d = null;
                savedState.f11364c = 0;
                savedState.f11366e = 0;
                savedState.f11367f = null;
                savedState.f11368g = null;
            }
            B0();
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final void t(int i2, int i3, s1 s1Var, androidx.compose.runtime.composer.gapbuffer.changelist.m0 m0Var) {
        c0 c0Var;
        int iF;
        int iH;
        if (this.t != 0) {
            i2 = i3;
        }
        if (H() == 0 || i2 == 0) {
            return;
        }
        h1(i2, s1Var);
        int[] iArr = this.J;
        if (iArr == null || iArr.length < this.p) {
            this.J = new int[this.p];
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = this.p;
            c0Var = this.v;
            if (i4 >= i6) {
                break;
            }
            if (c0Var.f11393d == -1) {
                iF = c0Var.f11395f;
                iH = this.q[i4].h(iF);
            } else {
                iF = this.q[i4].f(c0Var.f11396g);
                iH = c0Var.f11396g;
            }
            int i7 = iF - iH;
            if (i7 >= 0) {
                this.J[i5] = i7;
                i5++;
            }
            i4++;
        }
        Arrays.sort(this.J, 0, i5);
        for (int i8 = 0; i8 < i5; i8++) {
            int i9 = c0Var.f11392c;
            if (i9 < 0 || i9 >= s1Var.b()) {
                return;
            }
            m0Var.b(c0Var.f11392c, this.J[i8]);
            c0Var.f11392c += c0Var.f11393d;
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final Parcelable t0() {
        int iH;
        int iM;
        int[] iArr;
        SavedState savedState = this.F;
        if (savedState != null) {
            SavedState savedState2 = new SavedState();
            savedState2.f11364c = savedState.f11364c;
            savedState2.f11363a = savedState.f11363a;
            savedState2.b = savedState.b;
            savedState2.f11365d = savedState.f11365d;
            savedState2.f11366e = savedState.f11366e;
            savedState2.f11367f = savedState.f11367f;
            savedState2.f11369h = savedState.f11369h;
            savedState2.f11370i = savedState.f11370i;
            savedState2.f11371j = savedState.f11371j;
            savedState2.f11368g = savedState.f11368g;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        savedState3.f11369h = this.w;
        savedState3.f11370i = this.D;
        savedState3.f11371j = this.E;
        f2 f2Var = this.B;
        if (f2Var == null || (iArr = (int[]) f2Var.f11454a) == null) {
            savedState3.f11366e = 0;
        } else {
            savedState3.f11367f = iArr;
            savedState3.f11366e = iArr.length;
            savedState3.f11368g = (ArrayList) f2Var.b;
        }
        if (H() <= 0) {
            savedState3.f11363a = -1;
            savedState3.b = -1;
            savedState3.f11364c = 0;
            return savedState3;
        }
        savedState3.f11363a = this.D ? Y0() : X0();
        View viewT0 = this.x ? T0(true) : U0(true);
        savedState3.b = viewT0 != null ? ((e1) viewT0.getLayoutParams()).f11439a.s() : -1;
        int i2 = this.p;
        savedState3.f11364c = i2;
        savedState3.f11365d = new int[i2];
        for (int i3 = 0; i3 < this.p; i3++) {
            boolean z = this.D;
            h2[] h2VarArr = this.q;
            n0 n0Var = this.r;
            if (z) {
                iH = h2VarArr[i3].f(Integer.MIN_VALUE);
                if (iH != Integer.MIN_VALUE) {
                    iM = n0Var.i();
                    iH -= iM;
                }
            } else {
                iH = h2VarArr[i3].h(Integer.MIN_VALUE);
                if (iH != Integer.MIN_VALUE) {
                    iM = n0Var.m();
                    iH -= iM;
                }
            }
            savedState3.f11365d[i3] = iH;
        }
        return savedState3;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void u0(int i2) {
        if (i2 == 0) {
            Q0();
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final int v(s1 s1Var) {
        if (H() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return t.d(s1Var, this.r, U0(z), T0(z), this, this.I);
    }

    @Override // androidx.recyclerview.widget.d1
    public final int w(s1 s1Var) {
        return R0(s1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final int x(s1 s1Var) {
        if (H() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return t.f(s1Var, this.r, U0(z), T0(z), this, this.I);
    }

    @Override // androidx.recyclerview.widget.d1
    public final int y(s1 s1Var) {
        if (H() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return t.d(s1Var, this.r, U0(z), T0(z), this, this.I);
    }

    @Override // androidx.recyclerview.widget.d1
    public final int z(s1 s1Var) {
        return R0(s1Var);
    }

    public StaggeredGridLayoutManager(int i2) {
        this.p = -1;
        this.w = false;
        this.x = false;
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.B = new f2();
        this.C = 2;
        this.G = new Rect();
        this.H = new c2(this);
        this.I = true;
        this.K = new androidx.appcompat.app.y(this, 13);
        this.t = 0;
        p1(i2);
        this.v = new c0();
        this.r = n0.b(this, this.t);
        this.s = n0.b(this, 1 - this.t);
    }
}
