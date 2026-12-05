package in.swiggy.android.menupage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.mxn.grid.nativemxn.GridScrollBarView;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends androidx.databinding.z {
    public static final androidx.work.impl.model.z D;
    public static final SparseIntArray E;
    public in.swiggy.android.mxn.grid.nativemxn.o A;
    public final in.swiggy.android.mxn.databinding.d0 B;
    public long C;
    public final LinearLayout w;
    public final View x;
    public final GridScrollBarView y;
    public final SwiggyCommonRecyclerView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(6);
        D = zVar;
        zVar.Q(0, new String[]{"grid_footer_item"}, new int[]{4}, new int[]{in.swiggy.android.mxn.l.grid_footer_item});
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.items_root, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, D, E);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        View view2 = (View) objArrX[2];
        GridScrollBarView gridScrollBarView = (GridScrollBarView) objArrX[3];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[1];
        this.w = linearLayout;
        this.x = view2;
        this.y = gridScrollBarView;
        this.z = swiggyCommonRecyclerView;
        this.C = -1L;
        linearLayout.setTag(null);
        view2.setTag(null);
        gridScrollBarView.setTag(null);
        in.swiggy.android.mxn.databinding.d0 d0Var = (in.swiggy.android.mxn.databinding.d0) objArrX[4];
        this.B = d0Var;
        if (d0Var != null) {
            d0Var.f10148k = this;
        }
        swiggyCommonRecyclerView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.C |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mxn.grid.nativemxn.o) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.grid.nativemxn.o oVar) {
        this.A = oVar;
        synchronized (this) {
            this.C |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:53:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x012d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0136  */
    /* JADX WARN: Code duplicated, block: B:59:0x0140  */
    /* JADX WARN: Code duplicated, block: B:61:0x0174  */
    /* JADX WARN: Code duplicated, block: B:63:0x019f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        in.swiggy.android.dash.timeline.list.viewModel.l lVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        in.swiggy.android.mvvm.recyclerview.adapter.d dVarL1;
        in.swiggy.android.mxn.grid.viewmodels.footer.a aVar;
        int i11;
        int i12;
        boolean z;
        int i13;
        boolean z2;
        HashMap map;
        int i14;
        boolean z3;
        boolean z4;
        GridLayoutOrientation gridLayoutOrientation;
        boolean z5;
        in.swiggy.android.mxn.grid.viewmodels.decorations.a aVar2;
        ArrayList arrayList;
        Function0 function0M1;
        ArrayList arrayList2;
        int i15;
        in.swiggy.android.mxn.grid.viewmodels.footer.a aVar3;
        boolean z6;
        int i16;
        int i17;
        boolean z7;
        int iB;
        boolean z8;
        ObservableInt observableInt;
        ArrayList arrayList3;
        boolean z9;
        int i18;
        in.swiggy.android.mxn.grid.nativemxn.j jVar;
        in.swiggy.android.widget.commons.cardheader.c cVar;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.mxn.grid.nativemxn.o oVar = this.A;
        long j7 = 24;
        if ((31 & j2) != 0) {
            long j8 = j2 & 24;
            if (j8 != 0) {
                if (oVar != null) {
                    dVarL1 = oVar.l1();
                    j4 = 28;
                    z3 = oVar.k2;
                    aVar3 = oVar.u2;
                    j5 = 26;
                    z4 = oVar.F2;
                    z6 = oVar.g3;
                    j6 = 25;
                    lVar = oVar.u3;
                    gridLayoutOrientation = oVar.t2;
                    i16 = oVar.p2;
                    aVar2 = oVar.W2;
                    in.swiggy.android.mxn.grid.nativemxn.j jVarP0 = oVar.P0();
                    i17 = oVar.S2;
                    cVar = oVar.i2;
                    function0M1 = oVar.m1();
                    j3 = j2;
                    jVar = jVarP0;
                } else {
                    j4 = 28;
                    j5 = 26;
                    j6 = 25;
                    j3 = j2;
                    jVar = null;
                    function0M1 = null;
                    cVar = null;
                    dVarL1 = null;
                    z3 = false;
                    aVar3 = null;
                    z4 = false;
                    z6 = false;
                    lVar = null;
                    gridLayoutOrientation = null;
                    i16 = 0;
                    aVar2 = null;
                    i17 = 0;
                }
                map = jVar != null ? (HashMap) jVar.f59462e.getF87262a() : null;
                if (cVar != null) {
                    i15 = cVar.f69540c;
                    i12 = cVar.b;
                } else {
                    i15 = 0;
                    i12 = 0;
                }
            } else {
                j3 = j2;
                j7 = 24;
                j4 = 28;
                j5 = 26;
                j6 = 25;
                i15 = 0;
                function0M1 = null;
                i12 = 0;
                dVarL1 = null;
                z3 = false;
                aVar3 = null;
                z4 = false;
                z6 = false;
                lVar = null;
                gridLayoutOrientation = null;
                i16 = 0;
                aVar2 = null;
                i17 = 0;
                map = null;
            }
            if ((j3 & j6) != 0) {
                i2 = i15;
                in.swiggy.android.mxn.grid.viewmodels.y yVar = oVar != null ? oVar.B2 : null;
                if (j8 == 0 || yVar == null) {
                    i18 = 0;
                    i8 = 0;
                    i9 = 0;
                    i6 = 0;
                    i4 = 0;
                    i5 = 0;
                    i7 = 0;
                    iB = 0;
                } else {
                    int iA = yVar.a();
                    int i19 = yVar.n;
                    i6 = yVar.q;
                    i4 = yVar.p;
                    i5 = yVar.o;
                    i7 = yVar.f59742l;
                    int i20 = yVar.f59741k;
                    iB = yVar.b();
                    i8 = i20;
                    i18 = i19;
                    i9 = iA;
                }
                ObservableBoolean observableBoolean = yVar != null ? yVar.f59740j : null;
                i3 = i18;
                R(0, observableBoolean);
                z7 = observableBoolean != null ? observableBoolean.b : false;
            } else {
                i2 = i15;
                function0M1 = function0M1;
                z7 = false;
                i8 = 0;
                i9 = 0;
                i6 = 0;
                i4 = 0;
                i5 = 0;
                i7 = 0;
                iB = 0;
                i3 = 0;
            }
            if ((j3 & j5) != 0) {
                ObservableBoolean observableBoolean2 = oVar != null ? oVar.v3 : null;
                z5 = z7;
                R(1, observableBoolean2);
                z8 = observableBoolean2 != null ? observableBoolean2.b : false;
                if ((j3 & j4) != 0) {
                    if (oVar != null) {
                        arrayList3 = oVar.I;
                        observableInt = oVar.h3;
                    } else {
                        observableInt = null;
                        arrayList3 = null;
                    }
                    z9 = z8;
                    R(2, observableInt);
                    if (observableInt != null) {
                        int i21 = observableInt.b;
                        in.swiggy.android.mxn.grid.viewmodels.footer.a aVar4 = aVar3;
                        i8 = i8;
                        i5 = i5;
                        gridLayoutOrientation = gridLayoutOrientation;
                        aVar = aVar4;
                        oVar = oVar;
                        lVar = lVar;
                        aVar2 = aVar2;
                        arrayList = arrayList3;
                        i2 = i2;
                        function0M1 = function0M1;
                        z2 = z9;
                        i13 = i21;
                        i3 = i3;
                    } else {
                        aVar = aVar3;
                        arrayList = arrayList3;
                        z2 = z9;
                    }
                    i14 = i16;
                    i11 = i17;
                    z = z6;
                    i10 = iB;
                } else {
                    aVar = aVar3;
                    z2 = z8;
                    arrayList = null;
                }
                i13 = 0;
                i14 = i16;
                i11 = i17;
                z = z6;
                i10 = iB;
            } else {
                z5 = z7;
            }
            if ((j3 & j4) != 0) {
                if (oVar != null) {
                    arrayList3 = oVar.I;
                    observableInt = oVar.h3;
                } else {
                    observableInt = null;
                    arrayList3 = null;
                }
                z9 = z8;
                R(2, observableInt);
                if (observableInt != null) {
                    int i22 = observableInt.b;
                    in.swiggy.android.mxn.grid.viewmodels.footer.a aVar5 = aVar3;
                    i8 = i8;
                    i5 = i5;
                    gridLayoutOrientation = gridLayoutOrientation;
                    aVar = aVar5;
                    oVar = oVar;
                    lVar = lVar;
                    aVar2 = aVar2;
                    arrayList = arrayList3;
                    i2 = i2;
                    function0M1 = function0M1;
                    z2 = z9;
                    i13 = i22;
                    i3 = i3;
                } else {
                    aVar = aVar3;
                    arrayList = arrayList3;
                    z2 = z9;
                }
                i14 = i16;
                i11 = i17;
                z = z6;
                i10 = iB;
            } else {
                aVar = aVar3;
                z2 = z8;
                arrayList = null;
            }
            i13 = 0;
            i14 = i16;
            i11 = i17;
            z = z6;
            i10 = iB;
        } else {
            j3 = j2;
            j7 = 24;
            j4 = 28;
            j5 = 26;
            j6 = 25;
            oVar = oVar;
            lVar = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 0;
            i10 = 0;
            dVarL1 = null;
            aVar = null;
            i11 = 0;
            i12 = 0;
            z = false;
            i13 = 0;
            z2 = false;
            map = null;
            i14 = 0;
            z3 = false;
            z4 = false;
            gridLayoutOrientation = null;
            z5 = false;
            aVar2 = null;
            arrayList = null;
            function0M1 = null;
        }
        if ((j3 & j7) != 0) {
            this.w.setBackgroundColor(i11);
            com.facebook.appevents.c.z0(this.x, false);
            kotlin.jvm.internal.m.g0(this.y, i3);
            kotlin.jvm.internal.m.j0(this.y, i4);
            kotlin.jvm.internal.m.h0(this.y, i5);
            kotlin.jvm.internal.m.e0(this.y, i6);
            com.facebook.appevents.c.k0(this.y, i7);
            com.facebook.appevents.c.l0(this.y, i8);
            this.y.setThumbColor(i9);
            this.y.setTrackColor(i10);
            com.facebook.appevents.c.z0(this.B.f10142e, z);
            this.B.Z(aVar);
            in.swiggy.android.network.interceptors.v.F(this.z, i12);
            in.swiggy.android.network.interceptors.v.A(this.z, i2);
            kotlin.jvm.internal.m.a0(this.z, dVarL1);
            in.swiggy.android.commonsui.bindingadapters.g.m0(this.z, lVar);
            in.swiggy.android.mxn.bindingadapters.w.t(this.z, aVar2);
            arrayList2 = arrayList;
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, arrayList2);
            androidx.compose.foundation.text.contextmenu.internal.z.V(this.z, function0M1);
            in.swiggy.android.mvvm.bindingadapters.b.L0(this.z, map, i14, z3, z4, gridLayoutOrientation, null, false, null, null);
            in.swiggy.android.mxn.bindingadapters.w.p(this.z, this.y, oVar);
        } else {
            arrayList2 = arrayList;
        }
        if ((j3 & j6) != 0) {
            com.facebook.appevents.c.z0(this.y, z5);
        }
        if ((j3 & j5) != 0) {
            in.swiggy.android.mxn.bindingadapters.w.n(this.z, z2);
        }
        if ((j3 & j4) != 0) {
            in.swiggy.android.mxn.bindingadapters.w.i(this.z, arrayList2, i13);
        }
        this.B.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.C != 0) {
                    return true;
                }
                return this.B.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 16L;
        }
        this.B.t();
        C();
    }
}
