package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.lazy.grid.w;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c1;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.h0;
import androidx.recyclerview.widget.l1;
import androidx.recyclerview.widget.m0;
import androidx.recyclerview.widget.n0;
import androidx.recyclerview.widget.q1;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.t0;
import androidx.work.impl.model.z;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class FlexboxLayoutManager extends d1 implements a, q1 {
    public static final Rect O = new Rect();
    public h A;
    public n0 C;
    public n0 D;
    public SavedState E;
    public final Context K;
    public View L;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean u;
    public boolean v;
    public l1 y;
    public s1 z;
    public final int t = -1;
    public List w = new ArrayList();
    public final d x = new d(this);
    public final f B = new f(this);
    public int F = -1;
    public int G = Integer.MIN_VALUE;
    public int H = Integer.MIN_VALUE;
    public int I = Integer.MIN_VALUE;
    public final SparseArray J = new SparseArray();
    public int M = -1;
    public final w N = new w();

    public static class LayoutParams extends e1 implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new g();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f19962e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f19963f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f19964g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f19965h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f19966i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f19967j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f19968k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f19969l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f19970m;

        @Override // com.google.android.flexbox.FlexItem
        public final void D0(int i2) {
            this.f19966i = i2;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int E0() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int H0() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int P() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final void S(int i2) {
            this.f19967j = i2;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final float U() {
            return this.f19962e;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final float X() {
            return this.f19965h;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final boolean b0() {
            return this.f19970m;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int g0() {
            return this.f19968k;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int g1() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getOrder() {
            return 1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int j1() {
            return this.f19967j;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int k() {
            return this.f19964g;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int n1() {
            return this.f19969l;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final float q() {
            return this.f19963f;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int v() {
            return this.f19966i;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeFloat(this.f19962e);
            parcel.writeFloat(this.f19963f);
            parcel.writeInt(this.f19964g);
            parcel.writeFloat(this.f19965h);
            parcel.writeInt(this.f19966i);
            parcel.writeInt(this.f19967j);
            parcel.writeInt(this.f19968k);
            parcel.writeInt(this.f19969l);
            parcel.writeByte(this.f19970m ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new i();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f19971a;
        public int b;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SavedState{mAnchorPosition=");
            sb.append(this.f19971a);
            sb.append(", mAnchorOffset=");
            return defpackage.w.o(sb, this.b, '}');
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.f19971a);
            parcel.writeInt(this.b);
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        c1 c1VarT = d1.T(context, attributeSet, i2, i3);
        int i4 = c1VarT.f11399a;
        if (i4 != 0) {
            if (i4 == 1) {
                if (c1VarT.f11400c) {
                    h1(3);
                } else {
                    h1(2);
                }
            }
        } else if (c1VarT.f11400c) {
            h1(1);
        } else {
            h1(0);
        }
        i1(1);
        g1(4);
        this.K = context;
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

    @Override // androidx.recyclerview.widget.d1
    public final int A(s1 s1Var) {
        return S0(s1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final int C0(int i2, l1 l1Var, s1 s1Var) {
        if (!k() || this.q == 0) {
            int iD1 = d1(i2, l1Var, s1Var);
            this.J.clear();
            return iD1;
        }
        int iE1 = e1(i2);
        this.B.f20003d += iE1;
        this.D.r(-iE1);
        return iE1;
    }

    @Override // androidx.recyclerview.widget.d1
    public final e1 D() {
        LayoutParams layoutParams = new LayoutParams(-2, -2);
        layoutParams.f19962e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        layoutParams.f19963f = 1.0f;
        layoutParams.f19964g = -1;
        layoutParams.f19965h = -1.0f;
        layoutParams.f19968k = 16777215;
        layoutParams.f19969l = 16777215;
        return layoutParams;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void D0(int i2) {
        this.F = i2;
        this.G = Integer.MIN_VALUE;
        SavedState savedState = this.E;
        if (savedState != null) {
            savedState.f19971a = -1;
        }
        B0();
    }

    @Override // androidx.recyclerview.widget.d1
    public final e1 E(Context context, AttributeSet attributeSet) {
        LayoutParams layoutParams = new LayoutParams(context, attributeSet);
        layoutParams.f19962e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        layoutParams.f19963f = 1.0f;
        layoutParams.f19964g = -1;
        layoutParams.f19965h = -1.0f;
        layoutParams.f19968k = 16777215;
        layoutParams.f19969l = 16777215;
        return layoutParams;
    }

    @Override // androidx.recyclerview.widget.d1
    public final int E0(int i2, l1 l1Var, s1 s1Var) {
        if (k() || (this.q == 0 && !k())) {
            int iD1 = d1(i2, l1Var, s1Var);
            this.J.clear();
            return iD1;
        }
        int iE1 = e1(i2);
        this.B.f20003d += iE1;
        this.D.r(-iE1);
        return iE1;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void N0(RecyclerView recyclerView, s1 s1Var, int i2) {
        h0 h0Var = new h0(recyclerView.getContext());
        h0Var.f11538a = i2;
        O0(h0Var);
    }

    public final int Q0(s1 s1Var) {
        if (H() == 0) {
            return 0;
        }
        int iB = s1Var.b();
        T0();
        View viewV0 = V0(iB);
        View viewX0 = X0(iB);
        if (s1Var.b() == 0 || viewV0 == null || viewX0 == null) {
            return 0;
        }
        return Math.min(this.C.n(), this.C.d(viewX0) - this.C.g(viewV0));
    }

    public final int R0(s1 s1Var) {
        if (H() == 0) {
            return 0;
        }
        int iB = s1Var.b();
        View viewV0 = V0(iB);
        View viewX0 = X0(iB);
        if (s1Var.b() == 0 || viewV0 == null || viewX0 == null) {
            return 0;
        }
        int iS = ((e1) viewV0.getLayoutParams()).f11439a.s();
        int iS2 = ((e1) viewX0.getLayoutParams()).f11439a.s();
        int iAbs = Math.abs(this.C.d(viewX0) - this.C.g(viewV0));
        int[] iArr = this.x.f19986c;
        int i2 = iArr[iS];
        if (i2 == 0 || i2 == -1) {
            return 0;
        }
        return Math.round((i2 * (iAbs / ((iArr[iS2] - i2) + 1))) + (this.C.m() - this.C.g(viewV0)));
    }

    public final int S0(s1 s1Var) {
        if (H() != 0) {
            int iB = s1Var.b();
            View viewV0 = V0(iB);
            View viewX0 = X0(iB);
            if (s1Var.b() != 0 && viewV0 != null && viewX0 != null) {
                View viewZ0 = Z0(0, H());
                int iS = viewZ0 == null ? -1 : ((e1) viewZ0.getLayoutParams()).f11439a.s();
                View viewZ1 = Z0(H() - 1, -1);
                return (int) ((Math.abs(this.C.d(viewX0) - this.C.g(viewV0)) / (((viewZ1 != null ? ((e1) viewZ1.getLayoutParams()).f11439a.s() : -1) - iS) + 1)) * s1Var.b());
            }
        }
        return 0;
    }

    public final void T0() {
        if (this.C != null) {
            return;
        }
        boolean zK = k();
        int i2 = this.q;
        if (zK) {
            if (i2 == 0) {
                this.C = new m0(this, 0);
                this.D = new m0(this, 1);
                return;
            } else {
                this.C = new m0(this, 1);
                this.D = new m0(this, 0);
                return;
            }
        }
        if (i2 == 0) {
            this.C = new m0(this, 1);
            this.D = new m0(this, 0);
        } else {
            this.C = new m0(this, 0);
            this.D = new m0(this, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:122:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:123:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:125:0x030c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0338  */
    /* JADX WARN: Code duplicated, block: B:129:0x0344  */
    /* JADX WARN: Code duplicated, block: B:132:0x0379 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x037b  */
    /* JADX WARN: Code duplicated, block: B:134:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:135:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:137:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:138:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:63:0x0116  */
    /* JADX WARN: Code duplicated, block: B:65:0x011c  */
    /* JADX WARN: Code duplicated, block: B:66:0x012b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0134  */
    /* JADX WARN: Code duplicated, block: B:70:0x013c  */
    /* JADX WARN: Code duplicated, block: B:73:0x015d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0195  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bc  */
    public final int U0(l1 l1Var, s1 s1Var, h hVar) {
        int i2;
        boolean z;
        int i3;
        int i4;
        float f2;
        float f3;
        float f4;
        float f5;
        float fMax;
        int i5;
        float measuredHeight;
        int i6;
        int i7;
        int i8;
        int i9;
        View viewD;
        int i10;
        int i11;
        int i12;
        LayoutParams layoutParams;
        float f6;
        float f7;
        Rect rect;
        int i13;
        int i14;
        boolean z2;
        boolean z3;
        int i15;
        d dVar;
        int i16;
        int i17;
        boolean z4;
        int i18;
        int i19;
        float f8;
        float f9;
        float f10;
        float f11;
        float measuredWidth;
        float fMax2;
        int i20;
        int i21;
        int i22;
        View viewD2;
        int i23;
        int i24;
        LayoutParams layoutParams2;
        float f12;
        float f13;
        int i25;
        boolean z5;
        d dVar2;
        Rect rect2;
        View view;
        int i26 = hVar.f20012f;
        if (i26 != Integer.MIN_VALUE) {
            int i27 = hVar.f20008a;
            if (i27 < 0) {
                hVar.f20012f = i26 + i27;
            }
            f1(l1Var, hVar);
        }
        int i28 = hVar.f20008a;
        boolean zK = k();
        int i29 = i28;
        int i30 = 0;
        while (true) {
            if (i29 <= 0 && !this.A.b) {
                break;
            }
            List list = this.w;
            int i31 = hVar.f20010d;
            if (i31 < 0 || i31 >= s1Var.b() || (i2 = hVar.f20009c) < 0 || i2 >= list.size()) {
                break;
            }
            b bVar = (b) this.w.get(hVar.f20009c);
            hVar.f20010d = bVar.o;
            boolean zK2 = k();
            f fVar = this.B;
            boolean z6 = false;
            Rect rect3 = O;
            d dVar3 = this.x;
            if (zK2) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i32 = this.n;
                int i33 = hVar.f20011e;
                if (hVar.f20014h == -1) {
                    i33 -= bVar.f19977g;
                }
                int i34 = i33;
                int i35 = hVar.f20010d;
                int i36 = this.r;
                if (i36 != 0) {
                    i19 = i34;
                    if (i36 != 1) {
                        if (i36 == 2) {
                            float f14 = paddingLeft;
                            float f15 = (i32 - bVar.f19975e) / 2.0f;
                            f9 = (i32 - paddingRight) - f15;
                            f8 = f14 + f15;
                        } else if (i36 == 3) {
                            f8 = paddingLeft;
                            int i37 = bVar.f19978h;
                            f10 = (i32 - bVar.f19975e) / (i37 != 1 ? i37 - 1 : 1.0f);
                            f9 = i32 - paddingRight;
                        } else if (i36 == 4) {
                            int i38 = bVar.f19978h;
                            f10 = i38 != 0 ? (i32 - bVar.f19975e) / i38 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            float f16 = f10 / 2.0f;
                            f8 = paddingLeft + f16;
                            f9 = (i32 - paddingRight) - f16;
                        } else {
                            if (i36 != 5) {
                                com.facebook.appevents.h.e(this.r, "Invalid justifyContent is set: ");
                                return 0;
                            }
                            int i39 = bVar.f19978h;
                            f10 = i39 != 0 ? (i32 - bVar.f19975e) / (i39 + 1) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f8 = paddingLeft + f10;
                            f9 = (i32 - paddingRight) - f10;
                        }
                        float f17 = fVar.f20003d;
                        f11 = f8 - f17;
                        measuredWidth = f9 - f17;
                        fMax2 = Math.max(f10, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        i20 = bVar.f19978h;
                        i21 = i35;
                        i22 = 0;
                        while (i21 < i35 + i20) {
                            viewD2 = d(i21);
                            if (viewD2 == null) {
                                dVar3 = dVar3;
                                i21 = i21;
                                rect2 = rect3;
                            } else {
                                float f18 = measuredWidth;
                                if (hVar.f20014h == 1) {
                                    o(rect3, viewD2);
                                    l(viewD2);
                                } else {
                                    o(rect3, viewD2);
                                    m(viewD2, i22, z6);
                                    i22++;
                                }
                                int i40 = i22;
                                long j2 = dVar3.f19987d[i21];
                                i23 = (int) j2;
                                i24 = (int) (j2 >> 32);
                                layoutParams2 = (LayoutParams) viewD2.getLayoutParams();
                                if (j1(viewD2, i23, i24, layoutParams2)) {
                                    viewD2.measure(i23, i24);
                                }
                                f12 = f11 + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((e1) viewD2.getLayoutParams()).b.left;
                                f13 = f18 - (((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + ((e1) viewD2.getLayoutParams()).b.right);
                                i25 = i19 + ((e1) viewD2.getLayoutParams()).b.top;
                                z5 = this.u;
                                dVar2 = this.x;
                                if (z5) {
                                    view = viewD2;
                                    rect2 = rect3;
                                    dVar2.o(view, bVar, Math.round(f13) - viewD2.getMeasuredWidth(), i25, Math.round(f13), viewD2.getMeasuredHeight() + i25);
                                } else {
                                    rect2 = rect3;
                                    view = viewD2;
                                    dVar2.o(view, bVar, Math.round(f12), i25, view.getMeasuredWidth() + Math.round(f12), view.getMeasuredHeight() + i25);
                                }
                                float measuredWidth2 = view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + ((e1) view.getLayoutParams()).b.right + fMax2 + f12;
                                i22 = i40;
                                measuredWidth = f13 - (((view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin) + ((e1) view.getLayoutParams()).b.left) + fMax2);
                                f11 = measuredWidth2;
                            }
                            i21++;
                            i20 = i20;
                            i35 = i35;
                            zK = zK;
                            rect3 = rect2;
                            dVar3 = dVar3;
                            z6 = false;
                        }
                        z = zK;
                        hVar.f20009c += this.A.f20014h;
                        i8 = bVar.f19977g;
                    } else {
                        int i41 = bVar.f19975e;
                        float f19 = (i32 - i41) + paddingRight;
                        float f20 = i41 - paddingLeft;
                        f8 = f19;
                        f9 = f20;
                    }
                } else {
                    i19 = i34;
                    f8 = paddingLeft;
                    f9 = i32 - paddingRight;
                }
                f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float f110 = fVar.f20003d;
                f11 = f8 - f110;
                measuredWidth = f9 - f110;
                fMax2 = Math.max(f10, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i20 = bVar.f19978h;
                i21 = i35;
                i22 = 0;
                while (i21 < i35 + i20) {
                    viewD2 = d(i21);
                    if (viewD2 == null) {
                        dVar3 = dVar3;
                        i21 = i21;
                        rect2 = rect3;
                    } else {
                        float f111 = measuredWidth;
                        if (hVar.f20014h == 1) {
                            o(rect3, viewD2);
                            l(viewD2);
                        } else {
                            o(rect3, viewD2);
                            m(viewD2, i22, z6);
                            i22++;
                        }
                        int i42 = i22;
                        long j3 = dVar3.f19987d[i21];
                        i23 = (int) j3;
                        i24 = (int) (j3 >> 32);
                        layoutParams2 = (LayoutParams) viewD2.getLayoutParams();
                        if (j1(viewD2, i23, i24, layoutParams2)) {
                            viewD2.measure(i23, i24);
                        }
                        f12 = f11 + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((e1) viewD2.getLayoutParams()).b.left;
                        f13 = f111 - (((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + ((e1) viewD2.getLayoutParams()).b.right);
                        i25 = i19 + ((e1) viewD2.getLayoutParams()).b.top;
                        z5 = this.u;
                        dVar2 = this.x;
                        if (z5) {
                            view = viewD2;
                            rect2 = rect3;
                            dVar2.o(view, bVar, Math.round(f13) - viewD2.getMeasuredWidth(), i25, Math.round(f13), viewD2.getMeasuredHeight() + i25);
                        } else {
                            rect2 = rect3;
                            view = viewD2;
                            dVar2.o(view, bVar, Math.round(f12), i25, view.getMeasuredWidth() + Math.round(f12), view.getMeasuredHeight() + i25);
                        }
                        float measuredWidth3 = view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + ((e1) view.getLayoutParams()).b.right + fMax2 + f12;
                        i22 = i42;
                        measuredWidth = f13 - (((view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin) + ((e1) view.getLayoutParams()).b.left) + fMax2);
                        f11 = measuredWidth3;
                    }
                    i21++;
                    i20 = i20;
                    i35 = i35;
                    zK = zK;
                    rect3 = rect2;
                    dVar3 = dVar3;
                    z6 = false;
                }
                z = zK;
                hVar.f20009c += this.A.f20014h;
                i8 = bVar.f19977g;
            } else {
                z = zK;
                Rect rect4 = rect3;
                boolean z7 = true;
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int i43 = this.o;
                int i44 = hVar.f20011e;
                if (hVar.f20014h == -1) {
                    int i45 = bVar.f19977g;
                    i4 = i44 + i45;
                    i3 = i44 - i45;
                } else {
                    i3 = i44;
                    i4 = i3;
                }
                int i46 = hVar.f20010d;
                int i47 = this.r;
                if (i47 == 0) {
                    f2 = paddingTop;
                    f3 = i43 - paddingBottom;
                } else if (i47 != 1) {
                    if (i47 == 2) {
                        float f21 = (i43 - bVar.f19975e) / 2.0f;
                        f2 = paddingTop + f21;
                        f3 = (i43 - paddingBottom) - f21;
                    } else if (i47 == 3) {
                        f2 = paddingTop;
                        int i48 = bVar.f19978h;
                        f4 = (i43 - bVar.f19975e) / (i48 != 1 ? i48 - 1 : 1.0f);
                        f3 = i43 - paddingBottom;
                    } else if (i47 == 4) {
                        int i49 = bVar.f19978h;
                        f4 = i49 != 0 ? (i43 - bVar.f19975e) / i49 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float f22 = f4 / 2.0f;
                        f2 = paddingTop + f22;
                        f3 = (i43 - paddingBottom) - f22;
                    } else {
                        if (i47 != 5) {
                            com.facebook.appevents.h.e(this.r, "Invalid justifyContent is set: ");
                            return 0;
                        }
                        int i50 = bVar.f19978h;
                        f4 = i50 != 0 ? (i43 - bVar.f19975e) / (i50 + 1) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f2 = paddingTop + f4;
                        f3 = (i43 - paddingBottom) - f4;
                    }
                    float f23 = fVar.f20003d;
                    f5 = f2 - f23;
                    float f24 = f3 - f23;
                    fMax = Math.max(f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    i5 = bVar.f19978h;
                    measuredHeight = f24;
                    i6 = i46;
                    i7 = 0;
                    while (i6 < i46 + i5) {
                        i9 = i46;
                        viewD = d(i6);
                        if (viewD == null) {
                            z4 = z7;
                            i10 = i3;
                            i17 = i5;
                            i18 = i9;
                            rect = rect4;
                            i16 = i6;
                        } else {
                            float f25 = f5;
                            long j4 = dVar3.f19987d[i6];
                            i10 = i3;
                            i11 = (int) j4;
                            i12 = (int) (j4 >> 32);
                            layoutParams = (LayoutParams) viewD.getLayoutParams();
                            if (j1(viewD, i11, i12, layoutParams)) {
                                viewD.measure(i11, i12);
                            }
                            f6 = f25 + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((e1) viewD.getLayoutParams()).b.top;
                            f7 = measuredHeight - (((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + ((e1) viewD.getLayoutParams()).b.bottom);
                            if (hVar.f20014h == 1) {
                                rect = rect4;
                                o(rect, viewD);
                                l(viewD);
                            } else {
                                rect = rect4;
                                o(rect, viewD);
                                m(viewD, i7, false);
                                i7++;
                            }
                            i13 = i10 + ((e1) viewD.getLayoutParams()).b.left;
                            i14 = i4 - ((e1) viewD.getLayoutParams()).b.right;
                            z2 = this.u;
                            z3 = this.v;
                            i15 = i5;
                            dVar = this.x;
                            if (z2) {
                                i16 = i6;
                                i17 = i15;
                                z4 = true;
                                i18 = i9;
                                if (z3) {
                                    dVar.p(viewD, bVar, z2, i13, Math.round(f7) - viewD.getMeasuredHeight(), viewD.getMeasuredWidth() + i13, Math.round(f7));
                                } else {
                                    dVar.p(viewD, bVar, z2, i13, Math.round(f6), viewD.getMeasuredWidth() + i13, viewD.getMeasuredHeight() + Math.round(f6));
                                }
                            } else if (z3) {
                                i16 = i6;
                                z4 = true;
                                i17 = i15;
                                i18 = i9;
                                dVar.p(viewD, bVar, z2, i14 - viewD.getMeasuredWidth(), Math.round(f7) - viewD.getMeasuredHeight(), i14, Math.round(f7));
                            } else {
                                i16 = i6;
                                i17 = i15;
                                z4 = true;
                                i18 = i9;
                                dVar.p(viewD, bVar, z2, i14 - viewD.getMeasuredWidth(), Math.round(f6), i14, viewD.getMeasuredHeight() + Math.round(f6));
                            }
                            float measuredHeight2 = viewD.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((e1) viewD.getLayoutParams()).b.bottom + fMax + f6;
                            measuredHeight = f7 - (((viewD.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) + ((e1) viewD.getLayoutParams()).b.top) + fMax);
                            f5 = measuredHeight2;
                        }
                        i6 = i16 + 1;
                        rect4 = rect;
                        i3 = i10;
                        i46 = i18;
                        i5 = i17;
                        z7 = z4;
                    }
                    hVar.f20009c += this.A.f20014h;
                    i8 = bVar.f19977g;
                } else {
                    int i51 = bVar.f19975e;
                    float f26 = (i43 - i51) + paddingBottom;
                    f3 = i51 - paddingTop;
                    f2 = f26;
                }
                f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float f27 = fVar.f20003d;
                f5 = f2 - f27;
                float f28 = f3 - f27;
                fMax = Math.max(f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i5 = bVar.f19978h;
                measuredHeight = f28;
                i6 = i46;
                i7 = 0;
                while (i6 < i46 + i5) {
                    i9 = i46;
                    viewD = d(i6);
                    if (viewD == null) {
                        z4 = z7;
                        i10 = i3;
                        i17 = i5;
                        i18 = i9;
                        rect = rect4;
                        i16 = i6;
                    } else {
                        float f29 = f5;
                        long j5 = dVar3.f19987d[i6];
                        i10 = i3;
                        i11 = (int) j5;
                        i12 = (int) (j5 >> 32);
                        layoutParams = (LayoutParams) viewD.getLayoutParams();
                        if (j1(viewD, i11, i12, layoutParams)) {
                            viewD.measure(i11, i12);
                        }
                        f6 = f29 + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((e1) viewD.getLayoutParams()).b.top;
                        f7 = measuredHeight - (((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + ((e1) viewD.getLayoutParams()).b.bottom);
                        if (hVar.f20014h == 1) {
                            rect = rect4;
                            o(rect, viewD);
                            l(viewD);
                        } else {
                            rect = rect4;
                            o(rect, viewD);
                            m(viewD, i7, false);
                            i7++;
                        }
                        i13 = i10 + ((e1) viewD.getLayoutParams()).b.left;
                        i14 = i4 - ((e1) viewD.getLayoutParams()).b.right;
                        z2 = this.u;
                        z3 = this.v;
                        i15 = i5;
                        dVar = this.x;
                        if (z2) {
                            i16 = i6;
                            i17 = i15;
                            z4 = true;
                            i18 = i9;
                            if (z3) {
                                dVar.p(viewD, bVar, z2, i13, Math.round(f7) - viewD.getMeasuredHeight(), viewD.getMeasuredWidth() + i13, Math.round(f7));
                            } else {
                                dVar.p(viewD, bVar, z2, i13, Math.round(f6), viewD.getMeasuredWidth() + i13, viewD.getMeasuredHeight() + Math.round(f6));
                            }
                        } else if (z3) {
                            i16 = i6;
                            z4 = true;
                            i17 = i15;
                            i18 = i9;
                            dVar.p(viewD, bVar, z2, i14 - viewD.getMeasuredWidth(), Math.round(f7) - viewD.getMeasuredHeight(), i14, Math.round(f7));
                        } else {
                            i16 = i6;
                            i17 = i15;
                            z4 = true;
                            i18 = i9;
                            dVar.p(viewD, bVar, z2, i14 - viewD.getMeasuredWidth(), Math.round(f6), i14, viewD.getMeasuredHeight() + Math.round(f6));
                        }
                        float measuredHeight3 = viewD.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((e1) viewD.getLayoutParams()).b.bottom + fMax + f6;
                        measuredHeight = f7 - (((viewD.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) + ((e1) viewD.getLayoutParams()).b.top) + fMax);
                        f5 = measuredHeight3;
                    }
                    i6 = i16 + 1;
                    rect4 = rect;
                    i3 = i10;
                    i46 = i18;
                    i5 = i17;
                    z7 = z4;
                }
                hVar.f20009c += this.A.f20014h;
                i8 = bVar.f19977g;
            }
            i30 += i8;
            if (z || !this.u) {
                hVar.f20011e += bVar.f19977g * hVar.f20014h;
            } else {
                hVar.f20011e -= bVar.f19977g * hVar.f20014h;
            }
            i29 -= bVar.f19977g;
            zK = z;
            i28 = i28;
        }
        int i52 = i28;
        int i53 = hVar.f20008a - i30;
        hVar.f20008a = i53;
        int i54 = hVar.f20012f;
        if (i54 != Integer.MIN_VALUE) {
            int i55 = i54 + i30;
            hVar.f20012f = i55;
            if (i53 < 0) {
                hVar.f20012f = i55 + i53;
            }
            f1(l1Var, hVar);
        }
        return i52 - hVar.f20008a;
    }

    public final View V0(int i2) {
        View viewA1 = a1(0, H(), i2);
        if (viewA1 == null) {
            return null;
        }
        int i3 = this.x.f19986c[((e1) viewA1.getLayoutParams()).f11439a.s()];
        if (i3 == -1) {
            return null;
        }
        return W0(viewA1, (b) this.w.get(i3));
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean W() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    public final View W0(View view, b bVar) {
        boolean zK = k();
        int i2 = bVar.f19978h;
        for (int i3 = 1; i3 < i2; i3++) {
            View viewG = G(i3);
            if (viewG != null && viewG.getVisibility() != 8) {
                if (!this.u || zK) {
                    if (this.C.g(view) > this.C.g(viewG)) {
                        view = viewG;
                    }
                } else if (this.C.d(view) < this.C.d(viewG)) {
                    view = viewG;
                }
            }
        }
        return view;
    }

    public final View X0(int i2) {
        View viewA1 = a1(H() - 1, -1, i2);
        if (viewA1 == null) {
            return null;
        }
        return Y0(viewA1, (b) this.w.get(this.x.f19986c[((e1) viewA1.getLayoutParams()).f11439a.s()]));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    public final View Y0(View view, b bVar) {
        boolean zK = k();
        int iH = (H() - bVar.f19978h) - 1;
        for (int iH2 = H() - 2; iH2 > iH; iH2--) {
            View viewG = G(iH2);
            if (viewG != null && viewG.getVisibility() != 8) {
                if (!this.u || zK) {
                    if (this.C.d(view) < this.C.d(viewG)) {
                        view = viewG;
                    }
                } else if (this.C.g(view) > this.C.g(viewG)) {
                    view = viewG;
                }
            }
        }
        return view;
    }

    public final View Z0(int i2, int i3) {
        int i4 = i3 > i2 ? 1 : -1;
        while (i2 != i3) {
            View viewG = G(i2);
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int paddingRight = this.n - getPaddingRight();
            int paddingBottom = this.o - getPaddingBottom();
            int iL = d1.L(viewG) - ((ViewGroup.MarginLayoutParams) ((e1) viewG.getLayoutParams())).leftMargin;
            int iP = d1.P(viewG) - ((ViewGroup.MarginLayoutParams) ((e1) viewG.getLayoutParams())).topMargin;
            int iO = d1.O(viewG) + ((ViewGroup.MarginLayoutParams) ((e1) viewG.getLayoutParams())).rightMargin;
            int iK = d1.K(viewG) + ((ViewGroup.MarginLayoutParams) ((e1) viewG.getLayoutParams())).bottomMargin;
            boolean z = iL >= paddingRight || iO >= paddingLeft;
            boolean z2 = iP >= paddingBottom || iK >= paddingTop;
            if (z && z2) {
                return viewG;
            }
            i2 += i4;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.q1
    public final PointF a(int i2) {
        View viewG;
        if (H() == 0 || (viewG = G(0)) == null) {
            return null;
        }
        int i3 = i2 < ((e1) viewG.getLayoutParams()).a() ? -1 : 1;
        return k() ? new PointF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i3) : new PointF(i3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public final View a1(int i2, int i3, int i4) {
        int iS;
        T0();
        if (this.A == null) {
            h hVar = new h();
            hVar.f20014h = 1;
            this.A = hVar;
        }
        int iM = this.C.m();
        int i5 = this.C.i();
        int i6 = i3 <= i2 ? -1 : 1;
        View view = null;
        View view2 = null;
        while (i2 != i3) {
            View viewG = G(i2);
            if (viewG != null && (iS = ((e1) viewG.getLayoutParams()).f11439a.s()) >= 0 && iS < i4) {
                if (((e1) viewG.getLayoutParams()).f11439a.z()) {
                    if (view2 == null) {
                        view2 = viewG;
                    }
                } else {
                    if (this.C.g(viewG) >= iM && this.C.d(viewG) <= i5) {
                        return viewG;
                    }
                    if (view == null) {
                        view = viewG;
                    }
                }
            }
            i2 += i6;
        }
        return view != null ? view : view2;
    }

    @Override // com.google.android.flexbox.a
    public final void b(View view, int i2, int i3, b bVar) {
        o(O, view);
        if (k()) {
            int i4 = ((e1) view.getLayoutParams()).b.left + ((e1) view.getLayoutParams()).b.right;
            bVar.f19975e += i4;
            bVar.f19976f += i4;
        } else {
            int i5 = ((e1) view.getLayoutParams()).b.top + ((e1) view.getLayoutParams()).b.bottom;
            bVar.f19975e += i5;
            bVar.f19976f += i5;
        }
    }

    public final int b1(int i2, l1 l1Var, s1 s1Var, boolean z) {
        int iD1;
        int i3;
        if (k() || !this.u) {
            int i4 = this.C.i() - i2;
            if (i4 <= 0) {
                return 0;
            }
            iD1 = -d1(-i4, l1Var, s1Var);
        } else {
            int iM = i2 - this.C.m();
            if (iM <= 0) {
                return 0;
            }
            iD1 = d1(iM, l1Var, s1Var);
        }
        int i5 = i2 + iD1;
        if (!z || (i3 = this.C.i() - i5) <= 0) {
            return iD1;
        }
        this.C.r(i3);
        return i3 + iD1;
    }

    @Override // com.google.android.flexbox.a
    public final int c(int i2, int i3, int i4) {
        return d1.I(p(), this.n, this.f11429l, i3, i4);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void c0() {
        w0();
    }

    public final int c1(int i2, l1 l1Var, s1 s1Var, boolean z) {
        int iD1;
        int iM;
        if (k() || !this.u) {
            int iM2 = i2 - this.C.m();
            if (iM2 <= 0) {
                return 0;
            }
            iD1 = -d1(iM2, l1Var, s1Var);
        } else {
            int i3 = this.C.i() - i2;
            if (i3 <= 0) {
                return 0;
            }
            iD1 = d1(-i3, l1Var, s1Var);
        }
        int i4 = i2 + iD1;
        if (!z || (iM = i4 - this.C.m()) <= 0) {
            return iD1;
        }
        this.C.r(-iM);
        return iD1 - iM;
    }

    @Override // com.google.android.flexbox.a
    public final View d(int i2) {
        View view = (View) this.J.get(i2);
        return view != null ? view : this.y.d(i2);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void d0(RecyclerView recyclerView) {
        this.L = (View) recyclerView.getParent();
    }

    /* JADX WARN: Code duplicated, block: B:75:0x01f7  */
    public final int d1(int i2, l1 l1Var, s1 s1Var) {
        int i3;
        if (H() != 0 && i2 != 0) {
            T0();
            this.A.f20015i = true;
            boolean z = !k() && this.u;
            int i4 = (!z ? i2 > 0 : i2 < 0) ? -1 : 1;
            int iAbs = Math.abs(i2);
            this.A.f20014h = i4;
            boolean zK = k();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.n, this.f11429l);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.o, this.f11430m);
            boolean z2 = !zK && this.u;
            d dVar = this.x;
            if (i4 == 1) {
                View viewG = G(H() - 1);
                if (viewG != null) {
                    this.A.f20011e = this.C.d(viewG);
                    int iS = ((e1) viewG.getLayoutParams()).f11439a.s();
                    View viewY0 = Y0(viewG, (b) this.w.get(dVar.f19986c[iS]));
                    h hVar = this.A;
                    hVar.getClass();
                    int i5 = iS + 1;
                    hVar.f20010d = i5;
                    int[] iArr = dVar.f19986c;
                    if (iArr.length <= i5) {
                        hVar.f20009c = -1;
                    } else {
                        hVar.f20009c = iArr[i5];
                    }
                    n0 n0Var = this.C;
                    if (z2) {
                        hVar.f20011e = n0Var.g(viewY0);
                        this.A.f20012f = this.C.m() + (-this.C.g(viewY0));
                        h hVar2 = this.A;
                        hVar2.f20012f = Math.max(hVar2.f20012f, 0);
                    } else {
                        hVar.f20011e = n0Var.d(viewY0);
                        this.A.f20012f = this.C.d(viewY0) - this.C.i();
                    }
                    int i6 = this.A.f20009c;
                    if ((i6 == -1 || i6 > this.w.size() - 1) && this.A.f20010d <= this.z.b()) {
                        h hVar3 = this.A;
                        int i7 = iAbs - hVar3.f20012f;
                        w wVar = this.N;
                        wVar.b = null;
                        wVar.f3871a = 0;
                        if (i7 > 0) {
                            d dVar2 = this.x;
                            if (zK) {
                                dVar2.b(wVar, iMakeMeasureSpec, iMakeMeasureSpec2, i7, hVar3.f20010d, -1, this.w);
                            } else {
                                dVar2.b(wVar, iMakeMeasureSpec2, iMakeMeasureSpec, i7, hVar3.f20010d, -1, this.w);
                                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                                iMakeMeasureSpec = iMakeMeasureSpec;
                            }
                            dVar.h(iMakeMeasureSpec, iMakeMeasureSpec2, this.A.f20010d);
                            dVar.u(this.A.f20010d);
                        }
                    }
                    h hVar4 = this.A;
                    hVar4.f20008a = iAbs - hVar4.f20012f;
                }
            } else {
                View viewG2 = G(0);
                if (viewG2 != null) {
                    this.A.f20011e = this.C.g(viewG2);
                    int iS2 = ((e1) viewG2.getLayoutParams()).f11439a.s();
                    View viewW0 = W0(viewG2, (b) this.w.get(dVar.f19986c[iS2]));
                    h hVar5 = this.A;
                    hVar5.getClass();
                    int i8 = dVar.f19986c[iS2];
                    if (i8 == -1) {
                        i8 = 0;
                    }
                    if (i8 > 0) {
                        this.A.f20010d = iS2 - ((b) this.w.get(i8 - 1)).f19978h;
                    } else {
                        hVar5.f20010d = -1;
                    }
                    h hVar6 = this.A;
                    hVar6.f20009c = i8 > 0 ? i8 - 1 : 0;
                    n0 n0Var2 = this.C;
                    if (z2) {
                        hVar6.f20011e = n0Var2.d(viewW0);
                        this.A.f20012f = this.C.d(viewW0) - this.C.i();
                        h hVar7 = this.A;
                        hVar7.f20012f = Math.max(hVar7.f20012f, 0);
                    } else {
                        hVar6.f20011e = n0Var2.g(viewW0);
                        this.A.f20012f = this.C.m() + (-this.C.g(viewW0));
                    }
                    h hVar8 = this.A;
                    hVar8.f20008a = iAbs - hVar8.f20012f;
                }
            }
            h hVar9 = this.A;
            int iU0 = U0(l1Var, s1Var, hVar9) + hVar9.f20012f;
            if (iU0 >= 0) {
                if (z) {
                    if (iAbs > iU0) {
                        i3 = (-i4) * iU0;
                    } else {
                        i3 = i2;
                    }
                } else if (iAbs > iU0) {
                    i3 = i4 * iU0;
                } else {
                    i3 = i2;
                }
                this.C.r(-i3);
                this.A.f20013g = i3;
                return i3;
            }
        }
        return 0;
    }

    @Override // com.google.android.flexbox.a
    public final int e(int i2, int i3, int i4) {
        return d1.I(q(), this.o, this.f11430m, i3, i4);
    }

    public final int e1(int i2) {
        if (H() == 0 || i2 == 0) {
            return 0;
        }
        T0();
        boolean zK = k();
        View view = this.L;
        int width = zK ? view.getWidth() : view.getHeight();
        int i3 = zK ? this.n : this.o;
        int iR = R();
        f fVar = this.B;
        if (iR == 1) {
            int iAbs = Math.abs(i2);
            if (i2 < 0) {
                return -Math.min((i3 + fVar.f20003d) - width, iAbs);
            }
            int i4 = fVar.f20003d;
            if (i4 + i2 > 0) {
                return -i4;
            }
        } else {
            if (i2 > 0) {
                return Math.min((i3 - fVar.f20003d) - width, i2);
            }
            int i5 = fVar.f20003d;
            if (i5 + i2 < 0) {
                return -i5;
            }
        }
        return i2;
    }

    @Override // com.google.android.flexbox.a
    public final void f(View view, int i2) {
        this.J.put(i2, view);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0152 A[EDGE_INSN: B:108:0x0152->B:117:? BREAK  A[LOOP:2: B:61:0x00f9->B:80:0x014e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x006f  */
    /* JADX WARN: Code duplicated, block: B:34:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0083  */
    /* JADX WARN: Code duplicated, block: B:74:0x0126  */
    /* JADX WARN: Code duplicated, block: B:76:0x0136  */
    /* JADX WARN: Code duplicated, block: B:79:0x0141  */
    /* JADX WARN: Code duplicated, block: B:94:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0090 A[SYNTHETIC] */
    public final void f1(l1 l1Var, h hVar) {
        int iH;
        int i2;
        int iH2;
        int i3;
        View viewG;
        int i4;
        if (hVar.f20015i) {
            int i5 = hVar.f20014h;
            int i6 = hVar.f20012f;
            d dVar = this.x;
            int i7 = -1;
            if (i5 == -1) {
                if (i6 < 0 || (iH2 = H()) == 0 || (viewG = G((i3 = iH2 - 1))) == null || (i4 = dVar.f19986c[((e1) viewG.getLayoutParams()).f11439a.s()]) == -1) {
                    return;
                }
                b bVar = (b) this.w.get(i4);
                for (int i8 = i3; i8 >= 0; i8--) {
                    View viewG2 = G(i8);
                    if (viewG2 != null) {
                        int i9 = hVar.f20012f;
                        if (!k() && this.u) {
                            if (this.C.d(viewG2) > i9) {
                                break;
                            }
                            if (bVar.o != ((e1) viewG2.getLayoutParams()).f11439a.s()) {
                                continue;
                            } else if (i4 <= 0) {
                                iH2 = i8;
                                break;
                            } else {
                                i4 += hVar.f20014h;
                                bVar = (b) this.w.get(i4);
                                iH2 = i8;
                            }
                        } else {
                            if (this.C.g(viewG2) < this.C.h() - i9) {
                                break;
                            }
                            if (bVar.o != ((e1) viewG2.getLayoutParams()).f11439a.s()) {
                                continue;
                            } else if (i4 <= 0) {
                                iH2 = i8;
                                break;
                            } else {
                                i4 += hVar.f20014h;
                                bVar = (b) this.w.get(i4);
                                iH2 = i8;
                            }
                        }
                    }
                }
                while (i3 >= iH2) {
                    View viewG3 = G(i3);
                    if (G(i3) != null) {
                        z zVar = this.f11419a;
                        int iX = zVar.x(i3);
                        t0 t0Var = (t0) zVar.b;
                        View childAt = t0Var.f11563a.getChildAt(iX);
                        if (childAt != null) {
                            if (((androidx.recyclerview.widget.f) zVar.f12685c).f(iX)) {
                                zVar.V(childAt);
                            }
                            t0Var.a(iX);
                        }
                    }
                    l1Var.i(viewG3);
                    i3--;
                }
                return;
            }
            if (i6 >= 0 && (iH = H()) != 0) {
                int i10 = 0;
                View viewG4 = G(0);
                if (viewG4 == null || (i2 = dVar.f19986c[((e1) viewG4.getLayoutParams()).f11439a.s()]) == -1) {
                    return;
                }
                b bVar2 = (b) this.w.get(i2);
                while (true) {
                    if (i10 < iH) {
                        View viewG5 = G(i10);
                        if (viewG5 != null) {
                            int i11 = hVar.f20012f;
                            if (k() || !this.u) {
                                if (this.C.d(viewG5) <= i11) {
                                    if (bVar2.p != ((e1) viewG5.getLayoutParams()).f11439a.s()) {
                                        continue;
                                    } else {
                                        if (i2 >= this.w.size() - 1) {
                                            break;
                                        }
                                        i2 += hVar.f20014h;
                                        bVar2 = (b) this.w.get(i2);
                                        i7 = i10;
                                    }
                                }
                            } else if (this.C.h() - this.C.g(viewG5) <= i11) {
                                if (bVar2.p != ((e1) viewG5.getLayoutParams()).f11439a.s()) {
                                    continue;
                                } else if (i2 >= this.w.size() - 1) {
                                    break;
                                    break;
                                } else {
                                    i2 += hVar.f20014h;
                                    bVar2 = (b) this.w.get(i2);
                                    i7 = i10;
                                }
                            }
                        }
                        i10++;
                    }
                    i10 = i7;
                    break;
                }
                while (i10 >= 0) {
                    View viewG6 = G(i10);
                    if (G(i10) != null) {
                        z zVar2 = this.f11419a;
                        int iX2 = zVar2.x(i10);
                        t0 t0Var2 = (t0) zVar2.b;
                        View childAt2 = t0Var2.f11563a.getChildAt(iX2);
                        if (childAt2 != null) {
                            if (((androidx.recyclerview.widget.f) zVar2.f12685c).f(iX2)) {
                                zVar2.V(childAt2);
                            }
                            t0Var2.a(iX2);
                        }
                    }
                    l1Var.i(viewG6);
                    i10--;
                }
            }
        }
    }

    @Override // com.google.android.flexbox.a
    public final int g(View view) {
        int i2;
        int i3;
        if (k()) {
            i2 = ((e1) view.getLayoutParams()).b.top;
            i3 = ((e1) view.getLayoutParams()).b.bottom;
        } else {
            i2 = ((e1) view.getLayoutParams()).b.left;
            i3 = ((e1) view.getLayoutParams()).b.right;
        }
        return i2 + i3;
    }

    public final void g1(int i2) {
        int i3 = this.s;
        if (i3 != i2) {
            if (i3 == 4 || i2 == 4) {
                w0();
                this.w.clear();
                f fVar = this.B;
                f.b(fVar);
                fVar.f20003d = 0;
            }
            this.s = i2;
            B0();
        }
    }

    @Override // com.google.android.flexbox.a
    public final int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.a
    public final int getAlignItems() {
        return this.s;
    }

    @Override // com.google.android.flexbox.a
    public final int getFlexDirection() {
        return this.p;
    }

    @Override // com.google.android.flexbox.a
    public final int getFlexItemCount() {
        return this.z.b();
    }

    @Override // com.google.android.flexbox.a
    public final List getFlexLinesInternal() {
        return this.w;
    }

    @Override // com.google.android.flexbox.a
    public final int getFlexWrap() {
        return this.q;
    }

    @Override // com.google.android.flexbox.a
    public final int getLargestMainSize() {
        if (this.w.size() == 0) {
            return 0;
        }
        int size = this.w.size();
        int iMax = Integer.MIN_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            iMax = Math.max(iMax, ((b) this.w.get(i2)).f19975e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.a
    public final int getMaxLine() {
        return this.t;
    }

    @Override // com.google.android.flexbox.a
    public final int getSumOfCrossSize() {
        int size = this.w.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += ((b) this.w.get(i3)).f19977g;
        }
        return i2;
    }

    @Override // com.google.android.flexbox.a
    public final void h(b bVar) {
    }

    public final void h1(int i2) {
        if (this.p != i2) {
            w0();
            this.p = i2;
            this.C = null;
            this.D = null;
            this.w.clear();
            f fVar = this.B;
            f.b(fVar);
            fVar.f20003d = 0;
            B0();
        }
    }

    @Override // com.google.android.flexbox.a
    public final View i(int i2) {
        return d(i2);
    }

    public final void i1(int i2) {
        if (i2 == 2) {
            kotlinx.io.a.y("wrap_reverse is not supported in FlexboxLayoutManager");
            return;
        }
        int i3 = this.q;
        if (i3 != i2) {
            if (i3 == 0 || i2 == 0) {
                w0();
                this.w.clear();
                f fVar = this.B;
                f.b(fVar);
                fVar.f20003d = 0;
            }
            this.q = i2;
            this.C = null;
            this.D = null;
            B0();
        }
    }

    @Override // com.google.android.flexbox.a
    public final int j(View view, int i2, int i3) {
        int i4;
        int i5;
        if (k()) {
            i4 = ((e1) view.getLayoutParams()).b.left;
            i5 = ((e1) view.getLayoutParams()).b.right;
        } else {
            i4 = ((e1) view.getLayoutParams()).b.top;
            i5 = ((e1) view.getLayoutParams()).b.bottom;
        }
        return i4 + i5;
    }

    public final boolean j1(View view, int i2, int i3, LayoutParams layoutParams) {
        return (!view.isLayoutRequested() && this.f11425h && X(view.getWidth(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).width) && X(view.getHeight(), i3, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
    }

    @Override // com.google.android.flexbox.a
    public final boolean k() {
        int i2 = this.p;
        return i2 == 0 || i2 == 1;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void k0(int i2, int i3) {
        k1(i2);
    }

    public final void k1(int i2) {
        View viewZ0 = Z0(H() - 1, -1);
        if (i2 >= (viewZ0 != null ? ((e1) viewZ0.getLayoutParams()).f11439a.s() : -1)) {
            return;
        }
        int iH = H();
        d dVar = this.x;
        dVar.j(iH);
        dVar.k(iH);
        dVar.i(iH);
        if (i2 >= dVar.f19986c.length) {
            return;
        }
        this.M = i2;
        View viewG = G(0);
        if (viewG == null) {
            return;
        }
        this.F = ((e1) viewG.getLayoutParams()).f11439a.s();
        if (k() || !this.u) {
            this.G = this.C.g(viewG) - this.C.m();
        } else {
            this.G = this.C.j() + this.C.d(viewG);
        }
    }

    public final void l1(f fVar, boolean z, boolean z2) {
        int i2;
        if (z2) {
            int i3 = k() ? this.f11430m : this.f11429l;
            this.A.b = i3 == 0 || i3 == Integer.MIN_VALUE;
        } else {
            this.A.b = false;
        }
        if (k() || !this.u) {
            this.A.f20008a = this.C.i() - fVar.f20002c;
        } else {
            this.A.f20008a = fVar.f20002c - getPaddingRight();
        }
        h hVar = this.A;
        hVar.f20010d = fVar.f20001a;
        hVar.f20014h = 1;
        hVar.f20011e = fVar.f20002c;
        hVar.f20012f = Integer.MIN_VALUE;
        hVar.f20009c = fVar.b;
        if (!z || this.w.size() <= 1 || (i2 = fVar.b) < 0 || i2 >= this.w.size() - 1) {
            return;
        }
        b bVar = (b) this.w.get(fVar.b);
        h hVar2 = this.A;
        hVar2.f20009c++;
        hVar2.f20010d += bVar.f19978h;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void m0(int i2, int i3) {
        k1(Math.min(i2, i3));
    }

    public final void m1(f fVar, boolean z, boolean z2) {
        if (z2) {
            int i2 = k() ? this.f11430m : this.f11429l;
            this.A.b = i2 == 0 || i2 == Integer.MIN_VALUE;
        } else {
            this.A.b = false;
        }
        if (k() || !this.u) {
            this.A.f20008a = fVar.f20002c - this.C.m();
        } else {
            this.A.f20008a = (this.L.getWidth() - fVar.f20002c) - this.C.m();
        }
        h hVar = this.A;
        hVar.f20010d = fVar.f20001a;
        hVar.f20014h = -1;
        hVar.f20011e = fVar.f20002c;
        hVar.f20012f = Integer.MIN_VALUE;
        int i3 = fVar.b;
        hVar.f20009c = i3;
        if (!z || i3 <= 0) {
            return;
        }
        int size = this.w.size();
        int i4 = fVar.b;
        if (size > i4) {
            b bVar = (b) this.w.get(i4);
            h hVar2 = this.A;
            hVar2.f20009c--;
            hVar2.f20010d -= bVar.f19978h;
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final void n0(int i2, int i3) {
        k1(i2);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void o0(int i2) {
        k1(i2);
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean p() {
        if (this.q == 0) {
            return k();
        }
        if (!k()) {
            return true;
        }
        int i2 = this.n;
        View view = this.L;
        return i2 > (view != null ? view.getWidth() : 0);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void p0(RecyclerView recyclerView, int i2, int i3) {
        k1(i2);
        k1(i2);
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean q() {
        if (this.q == 0) {
            return !k();
        }
        if (!k()) {
            int i2 = this.o;
            View view = this.L;
            if (i2 <= (view != null ? view.getHeight() : 0)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x017f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0196  */
    /* JADX WARN: Code duplicated, block: B:111:0x01af  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:114:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:118:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:119:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:128:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:130:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:131:0x0202  */
    /* JADX WARN: Code duplicated, block: B:135:0x021d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0223  */
    /* JADX WARN: Code duplicated, block: B:142:0x0230  */
    /* JADX WARN: Code duplicated, block: B:143:0x023d  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:79:0x0106  */
    /* JADX WARN: Code duplicated, block: B:80:0x010b  */
    /* JADX WARN: Code duplicated, block: B:82:0x011c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0126  */
    /* JADX WARN: Code duplicated, block: B:85:0x0133  */
    /* JADX WARN: Code duplicated, block: B:86:0x013f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0145  */
    /* JADX WARN: Code duplicated, block: B:89:0x0151  */
    /* JADX WARN: Code duplicated, block: B:91:0x0159  */
    /* JADX WARN: Code duplicated, block: B:97:0x0175  */
    /* JADX WARN: Code duplicated, block: B:98:0x0177  */
    @Override // androidx.recyclerview.widget.d1
    public final void q0(l1 l1Var, s1 s1Var) {
        View viewV0;
        FlexboxLayoutManager flexboxLayoutManager;
        n0 n0Var;
        int iA;
        int i2;
        int size;
        int i3;
        int i4;
        View viewC;
        View viewG;
        boolean z;
        int iG;
        n0 n0Var2;
        boolean z2;
        n0 n0Var3;
        int iG2;
        boolean z3;
        int i5;
        boolean z4;
        int i6;
        int i7;
        int i8;
        this.y = l1Var;
        this.z = s1Var;
        int iB = s1Var.b();
        if (iB == 0 && s1Var.f11555g) {
            return;
        }
        int iR = R();
        int i9 = this.p;
        if (i9 == 0) {
            this.u = iR == 1;
            this.v = this.q == 2;
        } else if (i9 == 1) {
            this.u = iR != 1;
            this.v = this.q == 2;
        } else if (i9 == 2) {
            boolean z5 = iR == 1;
            this.u = z5;
            if (this.q == 2) {
                this.u = !z5;
            }
            this.v = false;
        } else if (i9 != 3) {
            this.u = false;
            this.v = false;
        } else {
            boolean z6 = iR == 1;
            this.u = z6;
            if (this.q == 2) {
                this.u = !z6;
            }
            this.v = true;
        }
        T0();
        if (this.A == null) {
            h hVar = new h();
            hVar.f20014h = 1;
            this.A = hVar;
        }
        d dVar = this.x;
        dVar.j(iB);
        dVar.k(iB);
        dVar.i(iB);
        this.A.f20015i = false;
        SavedState savedState = this.E;
        if (savedState != null && (i8 = savedState.f19971a) >= 0 && i8 < iB) {
            this.F = i8;
        }
        f fVar = this.B;
        if (!fVar.f20005f || this.F != -1 || savedState != null) {
            f.b(fVar);
            SavedState savedState2 = this.E;
            if (s1Var.f11555g || (i4 = this.F) == -1) {
                if (H() != 0) {
                    if (fVar.f20004e) {
                        viewV0 = X0(s1Var.b());
                    } else {
                        viewV0 = V0(s1Var.b());
                    }
                    if (viewV0 != null) {
                        flexboxLayoutManager = fVar.f20007h;
                        if (flexboxLayoutManager.q == 0) {
                            n0Var = flexboxLayoutManager.D;
                        } else {
                            n0Var = flexboxLayoutManager.C;
                        }
                        if (flexboxLayoutManager.k() && flexboxLayoutManager.u) {
                            if (fVar.f20004e) {
                                fVar.f20002c = n0Var.o() + n0Var.g(viewV0);
                            } else {
                                fVar.f20002c = n0Var.d(viewV0);
                            }
                        } else if (fVar.f20004e) {
                            fVar.f20002c = n0Var.o() + n0Var.d(viewV0);
                        } else {
                            fVar.f20002c = n0Var.g(viewV0);
                        }
                        iA = ((e1) viewV0.getLayoutParams()).a();
                        fVar.f20001a = iA;
                        fVar.f20006g = false;
                        int[] iArr = flexboxLayoutManager.x.f19986c;
                        if (iA == -1) {
                            iA = 0;
                        }
                        i2 = iArr[iA];
                        if (i2 == -1) {
                            i2 = 0;
                        }
                        fVar.b = i2;
                        size = flexboxLayoutManager.w.size();
                        i3 = fVar.b;
                        if (size > i3) {
                            fVar.f20001a = ((b) flexboxLayoutManager.w.get(i3)).o;
                        }
                    } else {
                        f.a(fVar);
                        fVar.f20001a = 0;
                        fVar.b = 0;
                    }
                } else {
                    f.a(fVar);
                    fVar.f20001a = 0;
                    fVar.b = 0;
                }
            } else if (i4 < 0 || i4 >= s1Var.b()) {
                this.F = -1;
                this.G = Integer.MIN_VALUE;
                if (H() != 0) {
                    if (fVar.f20004e) {
                        viewV0 = X0(s1Var.b());
                    } else {
                        viewV0 = V0(s1Var.b());
                    }
                    if (viewV0 != null) {
                        flexboxLayoutManager = fVar.f20007h;
                        if (flexboxLayoutManager.q == 0) {
                            n0Var = flexboxLayoutManager.D;
                        } else {
                            n0Var = flexboxLayoutManager.C;
                        }
                        if (flexboxLayoutManager.k()) {
                            if (fVar.f20004e) {
                                fVar.f20002c = n0Var.o() + n0Var.d(viewV0);
                            } else {
                                fVar.f20002c = n0Var.g(viewV0);
                            }
                        } else if (fVar.f20004e) {
                            fVar.f20002c = n0Var.o() + n0Var.d(viewV0);
                        } else {
                            fVar.f20002c = n0Var.g(viewV0);
                        }
                        iA = ((e1) viewV0.getLayoutParams()).a();
                        fVar.f20001a = iA;
                        fVar.f20006g = false;
                        int[] iArr2 = flexboxLayoutManager.x.f19986c;
                        if (iA == -1) {
                            iA = 0;
                        }
                        i2 = iArr2[iA];
                        if (i2 == -1) {
                            i2 = 0;
                        }
                        fVar.b = i2;
                        size = flexboxLayoutManager.w.size();
                        i3 = fVar.b;
                        if (size > i3) {
                            fVar.f20001a = ((b) flexboxLayoutManager.w.get(i3)).o;
                        }
                    } else {
                        f.a(fVar);
                        fVar.f20001a = 0;
                        fVar.b = 0;
                    }
                } else {
                    f.a(fVar);
                    fVar.f20001a = 0;
                    fVar.b = 0;
                }
            } else {
                int i10 = this.F;
                fVar.f20001a = i10;
                fVar.b = dVar.f19986c[i10];
                SavedState savedState3 = this.E;
                if (savedState3 != null) {
                    int iB2 = s1Var.b();
                    int i11 = savedState3.f19971a;
                    if (i11 >= 0 && i11 < iB2) {
                        fVar.f20002c = this.C.m() + savedState2.b;
                        fVar.f20006g = true;
                        fVar.b = -1;
                    } else if (this.G == Integer.MIN_VALUE) {
                        viewC = C(this.F);
                        if (viewC != null) {
                            if (H() > 0 && (viewG = G(0)) != null) {
                                if (this.F < ((e1) viewG.getLayoutParams()).f11439a.s()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                fVar.f20004e = z;
                            }
                            f.a(fVar);
                        } else if (this.C.e(viewC) > this.C.n()) {
                            f.a(fVar);
                        } else {
                            iG = this.C.g(viewC) - this.C.m();
                            n0Var2 = this.C;
                            if (iG < 0) {
                                fVar.f20002c = n0Var2.m();
                                fVar.f20004e = false;
                            } else if (n0Var2.i() - this.C.d(viewC) < 0) {
                                fVar.f20002c = this.C.i();
                                fVar.f20004e = true;
                            } else {
                                z2 = fVar.f20004e;
                                n0Var3 = this.C;
                                if (z2) {
                                    iG2 = this.C.o() + n0Var3.d(viewC);
                                } else {
                                    iG2 = n0Var3.g(viewC);
                                }
                                fVar.f20002c = iG2;
                            }
                        }
                    } else if (k() && this.u) {
                        fVar.f20002c = this.G - this.C.j();
                    } else {
                        fVar.f20002c = this.C.m() + this.G;
                    }
                } else if (this.G == Integer.MIN_VALUE) {
                    viewC = C(this.F);
                    if (viewC != null) {
                        if (H() > 0) {
                            if (this.F < ((e1) viewG.getLayoutParams()).f11439a.s()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            fVar.f20004e = z;
                        }
                        f.a(fVar);
                    } else if (this.C.e(viewC) > this.C.n()) {
                        f.a(fVar);
                    } else {
                        iG = this.C.g(viewC) - this.C.m();
                        n0Var2 = this.C;
                        if (iG < 0) {
                            fVar.f20002c = n0Var2.m();
                            fVar.f20004e = false;
                        } else if (n0Var2.i() - this.C.d(viewC) < 0) {
                            fVar.f20002c = this.C.i();
                            fVar.f20004e = true;
                        } else {
                            z2 = fVar.f20004e;
                            n0Var3 = this.C;
                            if (z2) {
                                iG2 = this.C.o() + n0Var3.d(viewC);
                            } else {
                                iG2 = n0Var3.g(viewC);
                            }
                            fVar.f20002c = iG2;
                        }
                    }
                } else if (k()) {
                    fVar.f20002c = this.C.m() + this.G;
                } else {
                    fVar.f20002c = this.C.m() + this.G;
                }
            }
            fVar.f20005f = true;
        }
        B(l1Var);
        if (fVar.f20004e) {
            m1(fVar, false, true);
        } else {
            l1(fVar, false, true);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.n, this.f11429l);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.o, this.f11430m);
        int i12 = this.n;
        int i13 = this.o;
        boolean zK = k();
        Context context = this.K;
        if (zK) {
            int i14 = this.H;
            z3 = (i14 == Integer.MIN_VALUE || i14 == i12) ? false : true;
            h hVar2 = this.A;
            i5 = hVar2.b ? context.getResources().getDisplayMetrics().heightPixels : hVar2.f20008a;
        } else {
            int i15 = this.I;
            z3 = (i15 == Integer.MIN_VALUE || i15 == i13) ? false : true;
            h hVar3 = this.A;
            i5 = hVar3.b ? context.getResources().getDisplayMetrics().widthPixels : hVar3.f20008a;
        }
        int i16 = i5;
        this.H = i12;
        this.I = i13;
        int i17 = this.M;
        w wVar = this.N;
        if (i17 != -1 || (this.F == -1 && !z3)) {
            int iMin = fVar.f20001a;
            if (i17 != -1) {
                iMin = Math.min(i17, iMin);
            }
            wVar.b = null;
            wVar.f3871a = 0;
            boolean zK2 = k();
            List list = this.w;
            if (zK2) {
                if (list.size() > 0) {
                    dVar.d(iMin, this.w);
                    this.x.b(this.N, iMakeMeasureSpec, iMakeMeasureSpec2, i16, iMin, fVar.f20001a, this.w);
                } else {
                    dVar.i(iB);
                    this.x.b(this.N, iMakeMeasureSpec, iMakeMeasureSpec2, i16, 0, -1, this.w);
                }
            } else if (list.size() > 0) {
                dVar.d(iMin, this.w);
                int i18 = iMin;
                this.x.b(this.N, iMakeMeasureSpec2, iMakeMeasureSpec, i16, i18, fVar.f20001a, this.w);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
                iMin = i18;
            } else {
                dVar.i(iB);
                this.x.b(this.N, iMakeMeasureSpec2, iMakeMeasureSpec, i16, 0, -1, this.w);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
            }
            this.w = wVar.b;
            dVar.h(iMakeMeasureSpec, iMakeMeasureSpec2, iMin);
            dVar.u(iMin);
        } else if (!fVar.f20004e) {
            this.w.clear();
            wVar.b = null;
            wVar.f3871a = 0;
            boolean zK3 = k();
            int i19 = fVar.f20001a;
            d dVar2 = this.x;
            w wVar2 = this.N;
            if (zK3) {
                dVar2.b(wVar2, iMakeMeasureSpec, iMakeMeasureSpec2, i16, 0, i19, this.w);
            } else {
                dVar2.b(wVar2, iMakeMeasureSpec2, iMakeMeasureSpec, i16, 0, i19, this.w);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
            }
            this.w = wVar.b;
            dVar.h(iMakeMeasureSpec, iMakeMeasureSpec2, 0);
            dVar.u(0);
            int i20 = dVar.f19986c[fVar.f20001a];
            fVar.b = i20;
            this.A.f20009c = i20;
        }
        U0(l1Var, s1Var, this.A);
        boolean z7 = fVar.f20004e;
        h hVar4 = this.A;
        if (z7) {
            i7 = hVar4.f20011e;
            z4 = true;
            l1(fVar, true, false);
            U0(l1Var, s1Var, this.A);
            i6 = this.A.f20011e;
        } else {
            z4 = true;
            i6 = hVar4.f20011e;
            m1(fVar, true, false);
            U0(l1Var, s1Var, this.A);
            i7 = this.A.f20011e;
        }
        if (H() > 0) {
            if (fVar.f20004e) {
                c1(b1(i6, l1Var, s1Var, z4) + i7, l1Var, s1Var, false);
            } else {
                b1(c1(i7, l1Var, s1Var, z4) + i6, l1Var, s1Var, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean r(e1 e1Var) {
        return e1Var instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void r0(s1 s1Var) {
        this.E = null;
        this.F = -1;
        this.G = Integer.MIN_VALUE;
        this.M = -1;
        f.b(this.B);
        this.J.clear();
    }

    @Override // androidx.recyclerview.widget.d1
    public final void s0(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.E = (SavedState) parcelable;
            B0();
        }
    }

    @Override // com.google.android.flexbox.a
    public final void setFlexLines(List list) {
        this.w = list;
    }

    @Override // androidx.recyclerview.widget.d1
    public final Parcelable t0() {
        SavedState savedState = this.E;
        if (savedState != null) {
            SavedState savedState2 = new SavedState();
            savedState2.f19971a = savedState.f19971a;
            savedState2.b = savedState.b;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        if (H() <= 0) {
            savedState3.f19971a = -1;
            return savedState3;
        }
        View viewG = G(0);
        savedState3.f19971a = d1.S(viewG);
        savedState3.b = this.C.g(viewG) - this.C.m();
        return savedState3;
    }

    @Override // androidx.recyclerview.widget.d1
    public final int v(s1 s1Var) {
        return Q0(s1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final int w(s1 s1Var) {
        return R0(s1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final int x(s1 s1Var) {
        return S0(s1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final int y(s1 s1Var) {
        return Q0(s1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final int z(s1 s1Var) {
        return R0(s1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void e0(RecyclerView recyclerView) {
    }

    public FlexboxLayoutManager(Context context) {
        h1(0);
        i1(1);
        g1(4);
        this.K = context;
    }
}
