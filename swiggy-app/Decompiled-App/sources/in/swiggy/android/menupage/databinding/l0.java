package in.swiggy.android.menupage.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.mxn.databinding.s1;
import in.swiggy.android.mxn.grid.nativemxn.GridScrollBarView;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import java.util.ArrayList;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class l0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z H;
    public final m A;
    public final ConstraintLayout B;
    public final a1 C;
    public final SwiggyCommonRecyclerView D;
    public in.swiggy.android.feature.home.grid.nativemn.b E;
    public final in.swiggy.android.mxn.databinding.d0 F;
    public long G;
    public final LinearLayout w;
    public final s1 x;
    public final View y;
    public final GridScrollBarView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(9);
        H = zVar;
        zVar.Q(0, new String[]{"grid_footer_item"}, new int[]{8}, new int[]{in.swiggy.android.mxn.l.grid_footer_item});
        zVar.Q(1, new String[]{"layout_dots_indicator", "offers_swiggy_one_info", "habit_milestone_info"}, new int[]{5, 6, 7}, new int[]{in.swiggy.android.mxn.l.layout_dots_indicator, in.swiggy.android.menupage.j.offers_swiggy_one_info, in.swiggy.android.menupage.j.habit_milestone_info});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(androidx.databinding.g gVar, View view) {
        super(8, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, H, null);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        s1 s1Var = (s1) objArrX[5];
        View view2 = (View) objArrX[3];
        GridScrollBarView gridScrollBarView = (GridScrollBarView) objArrX[4];
        m mVar = (m) objArrX[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        a1 a1Var = (a1) objArrX[6];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[2];
        this.w = linearLayout;
        this.x = s1Var;
        this.y = view2;
        this.z = gridScrollBarView;
        this.A = mVar;
        this.B = constraintLayout;
        this.C = a1Var;
        this.D = swiggyCommonRecyclerView;
        this.G = -1L;
        linearLayout.setTag(null);
        if (s1Var != null) {
            s1Var.f10148k = this;
        }
        view2.setTag(null);
        gridScrollBarView.setTag(null);
        if (mVar != null) {
            mVar.f10148k = this;
        }
        constraintLayout.setTag(null);
        in.swiggy.android.mxn.databinding.d0 d0Var = (in.swiggy.android.mxn.databinding.d0) objArrX[8];
        this.F = d0Var;
        if (d0Var != null) {
            d0Var.f10148k = this;
        }
        if (a1Var != null) {
            a1Var.f10148k = this;
        }
        swiggyCommonRecyclerView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 128;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.C.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
        this.F.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.feature.home.grid.nativemn.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.home.grid.nativemn.b bVar) {
        this.E = bVar;
        synchronized (this) {
            this.G |= 256;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:103:0x03de  */
    /* JADX WARN: Code duplicated, block: B:105:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:108:0x0402  */
    /* JADX WARN: Code duplicated, block: B:111:0x040f  */
    /* JADX WARN: Code duplicated, block: B:114:0x041c  */
    /* JADX WARN: Code duplicated, block: B:57:0x01e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:60:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:63:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:64:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:66:0x01fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:69:0x0205  */
    /* JADX WARN: Code duplicated, block: B:70:0x020a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0216 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0218  */
    /* JADX WARN: Code duplicated, block: B:75:0x021b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0223  */
    /* JADX WARN: Code duplicated, block: B:79:0x0269  */
    /* JADX WARN: Code duplicated, block: B:99:0x031f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        Drawable drawable;
        in.swiggy.android.mxn.feature.home.offer.e eVar;
        in.swiggy.android.mxn.menu.d dVar;
        GridLayoutOrientation gridLayoutOrientation;
        in.swiggy.android.mxn.grid.viewmodels.decorations.a aVar;
        in.swiggy.android.dash.timeline.list.viewModel.l lVar;
        in.swiggy.android.feature.home.grid.nativemn.a aVar2;
        in.swiggy.android.mxn.feature.home.offer.g gVar;
        in.swiggy.android.mxn.grid.viewmodels.footer.a aVar3;
        in.swiggy.android.dodigitalmenu.ui.bottomsheet.b bVar;
        ArrayList arrayList;
        long j8;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z;
        int i11;
        int i12;
        int i13;
        boolean z2;
        boolean z3;
        int i14;
        boolean z4;
        boolean z5;
        boolean z6;
        int i15;
        androidx.recyclerview.widget.u uVar;
        HashMap map;
        in.swiggy.android.feature.home.grid.nativemn.b bVar2;
        boolean z7;
        boolean z8;
        boolean z9;
        long j9;
        ArrayList arrayList2;
        HashMap map2;
        androidx.recyclerview.widget.u uVar2;
        in.swiggy.android.mxn.grid.viewmodels.footer.a aVar4;
        in.swiggy.android.mxn.feature.home.offer.e eVar2;
        in.swiggy.android.dash.timeline.list.viewModel.l lVar2;
        GridLayoutOrientation gridLayoutOrientation2;
        in.swiggy.android.mxn.menu.d dVar2;
        Drawable drawable2;
        in.swiggy.android.mxn.feature.home.offer.g gVar2;
        in.swiggy.android.feature.home.grid.nativemn.a aVar5;
        in.swiggy.android.mxn.grid.viewmodels.decorations.a aVar6;
        in.swiggy.android.dodigitalmenu.ui.bottomsheet.b bVar3;
        int i16;
        int i17;
        int i18;
        boolean z10;
        boolean z11;
        int i19;
        boolean z12;
        int i20;
        int i21;
        boolean z13;
        int i22;
        int i23;
        int i24;
        int i25;
        int iB;
        int i26;
        int i27;
        int i28;
        boolean z14;
        int i29;
        ArrayList arrayList3;
        long j10;
        int i30;
        long j11;
        boolean z15;
        long j12;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        boolean z16;
        ObservableInt observableInt;
        int i31;
        in.swiggy.android.widget.commons.cardheader.c cVar;
        in.swiggy.android.mxn.grid.nativemxn.j jVar;
        in.swiggy.android.mxn.grid.viewmodels.footer.a aVar7;
        in.swiggy.android.mxn.feature.home.offer.e eVar3;
        in.swiggy.android.dash.timeline.list.viewModel.l lVar3;
        GridLayoutOrientation gridLayoutOrientation3;
        in.swiggy.android.mxn.menu.d dVar3;
        Drawable drawable3;
        in.swiggy.android.mxn.feature.home.offer.g gVar3;
        in.swiggy.android.feature.home.grid.nativemn.a aVar8;
        in.swiggy.android.mxn.grid.viewmodels.decorations.a aVar9;
        int i32;
        boolean z17;
        boolean z18;
        int i33;
        boolean z19;
        int i34;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.feature.home.grid.nativemn.b bVar4 = this.E;
        if ((939 & j2) != 0) {
            int i35 = ((j2 & 768) > 0L ? 1 : ((j2 & 768) == 0L ? 0 : -1));
            if (i35 != 0) {
                if (bVar4 != null) {
                    in.swiggy.android.mxn.feature.home.offer.e eVar4 = (in.swiggy.android.mxn.feature.home.offer.e) bVar4.A3.getF87262a();
                    j3 = 896;
                    boolean z20 = bVar4.k2;
                    boolean z21 = bVar4.g3;
                    j4 = 2048;
                    in.swiggy.android.dash.timeline.list.viewModel.l lVar4 = bVar4.u3;
                    GridLayoutOrientation gridLayoutOrientation4 = bVar4.t2;
                    j5 = 777;
                    in.swiggy.android.mxn.menu.d dVar4 = (in.swiggy.android.mxn.menu.d) bVar4.z3.getF87262a();
                    Drawable drawable4 = (Drawable) bVar4.U2.getF87262a();
                    in.swiggy.android.mxn.grid.nativemxn.j jVarP0 = bVar4.P0();
                    j6 = 770;
                    in.swiggy.android.mxn.feature.home.offer.g gVar4 = (in.swiggy.android.mxn.feature.home.offer.g) bVar4.B3.getF87262a();
                    in.swiggy.android.feature.home.grid.nativemn.a aVar10 = bVar4.F3;
                    j7 = 800;
                    int i36 = bVar4.T2;
                    in.swiggy.android.mxn.grid.viewmodels.footer.a aVar11 = bVar4.u2;
                    boolean z22 = bVar4.F2;
                    int i37 = bVar4.p2;
                    z19 = z22;
                    aVar9 = bVar4.W2;
                    i34 = bVar4.S2;
                    in.swiggy.android.widget.commons.cardheader.c cVar2 = bVar4.i2;
                    bVar3 = bVar4.G3;
                    cVar = cVar2;
                    i32 = i37;
                    jVar = jVarP0;
                    i33 = i36;
                    aVar8 = aVar10;
                    gVar3 = gVar4;
                    drawable3 = drawable4;
                    dVar3 = dVar4;
                    gridLayoutOrientation3 = gridLayoutOrientation4;
                    lVar3 = lVar4;
                    z18 = z21;
                    z17 = z20;
                    eVar3 = eVar4;
                    aVar7 = aVar11;
                } else {
                    j3 = 896;
                    j4 = 2048;
                    j5 = 777;
                    j6 = 770;
                    j7 = 800;
                    cVar = null;
                    jVar = null;
                    aVar7 = null;
                    eVar3 = null;
                    lVar3 = null;
                    gridLayoutOrientation3 = null;
                    dVar3 = null;
                    drawable3 = null;
                    gVar3 = null;
                    aVar8 = null;
                    aVar9 = null;
                    bVar3 = null;
                    i32 = 0;
                    z17 = false;
                    z18 = false;
                    i33 = 0;
                    z19 = false;
                    i34 = 0;
                }
                int i38 = i32;
                androidx.recyclerview.widget.u uVar3 = dVar3 != null ? new androidx.recyclerview.widget.u(dVar3, 27) : null;
                map2 = jVar != null ? (HashMap) jVar.f59462e.getF87262a() : null;
                if (cVar != null) {
                    int i39 = cVar.f69540c;
                    i16 = cVar.b;
                    uVar2 = uVar3;
                    i17 = i38;
                    i20 = i34;
                    aVar6 = aVar9;
                    z12 = z19;
                    i19 = i33;
                    aVar5 = aVar8;
                    gVar2 = gVar3;
                    drawable2 = drawable3;
                    dVar2 = dVar3;
                    gridLayoutOrientation2 = gridLayoutOrientation3;
                    lVar2 = lVar3;
                    z11 = z18;
                    z10 = z17;
                    eVar2 = eVar3;
                    aVar4 = aVar7;
                    i18 = i39;
                } else {
                    uVar2 = uVar3;
                    i17 = i38;
                    i16 = 0;
                    i20 = i34;
                    aVar6 = aVar9;
                    z12 = z19;
                    i19 = i33;
                    aVar5 = aVar8;
                    gVar2 = gVar3;
                    drawable2 = drawable3;
                    dVar2 = dVar3;
                    gridLayoutOrientation2 = gridLayoutOrientation3;
                    lVar2 = lVar3;
                    z11 = z18;
                    z10 = z17;
                    eVar2 = eVar3;
                    aVar4 = aVar7;
                    i18 = 0;
                }
            } else {
                j2 = j2;
                i35 = i35;
                j3 = 896;
                j4 = 2048;
                j5 = 777;
                j6 = 770;
                j7 = 800;
                map2 = null;
                uVar2 = null;
                aVar4 = null;
                eVar2 = null;
                lVar2 = null;
                gridLayoutOrientation2 = null;
                dVar2 = null;
                drawable2 = null;
                gVar2 = null;
                aVar5 = null;
                aVar6 = null;
                bVar3 = null;
                i16 = 0;
                i17 = 0;
                i18 = 0;
                z10 = false;
                z11 = false;
                i19 = 0;
                z12 = false;
                i20 = 0;
            }
            if ((j2 & j7) != 0) {
                i21 = i16;
                in.swiggy.android.mxn.grid.viewmodels.y yVar = bVar4 != null ? bVar4.B2 : null;
                if (i35 == 0 || yVar == null) {
                    i31 = 0;
                    i23 = 0;
                    i24 = 0;
                    i25 = 0;
                    iB = 0;
                    i26 = 0;
                    i27 = 0;
                    i28 = 0;
                } else {
                    int iA = yVar.a();
                    int i40 = yVar.q;
                    i25 = yVar.o;
                    int i41 = yVar.f59741k;
                    iB = yVar.b();
                    i26 = i41;
                    i27 = yVar.n;
                    i28 = yVar.p;
                    i23 = yVar.f59742l;
                    i31 = i40;
                    i24 = iA;
                }
                ObservableBoolean observableBoolean3 = yVar != null ? yVar.f59740j : null;
                int i42 = i31;
                R(5, observableBoolean3);
                if (observableBoolean3 != null) {
                    z13 = observableBoolean3.b;
                    i22 = i42;
                } else {
                    i22 = i42;
                    z13 = false;
                }
            } else {
                i21 = i16;
                map2 = map2;
                z13 = false;
                i22 = 0;
                i23 = 0;
                i24 = 0;
                i25 = 0;
                iB = 0;
                i26 = 0;
                i27 = 0;
                i28 = 0;
            }
            if ((j2 & j6) != 0) {
                z14 = z13;
                if (bVar4 != null) {
                    ObservableInt observableInt2 = bVar4.h3;
                    arrayList3 = bVar4.I;
                    observableInt = observableInt2;
                } else {
                    observableInt = null;
                    arrayList3 = null;
                }
                i29 = i22;
                R(1, observableInt);
                int i43 = observableInt != null ? observableInt.b : 0;
                j10 = j2 & j5;
                i30 = i43;
                if (j10 != 0) {
                    if (bVar4 != null) {
                        observableBoolean2 = bVar4.C3;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(3, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z16 = observableBoolean2.b;
                    } else {
                        z16 = false;
                    }
                    if (j10 != 0) {
                        if (z16) {
                            j2 |= j4;
                        } else {
                            j2 |= FileUtils.ONE_KB;
                        }
                    }
                    long j13 = j2;
                    z15 = z16;
                    j11 = j13;
                } else {
                    j11 = j2;
                    z15 = false;
                }
                j12 = j11;
                if ((j11 & j3) == 0) {
                    boolean z23 = z12;
                    z2 = z10;
                    i8 = i20;
                    aVar = aVar6;
                    z3 = z23;
                    drawable = drawable2;
                    bVar = bVar3;
                    map = map2;
                    i11 = i24;
                    i2 = i27;
                    arrayList = arrayList3;
                    i14 = i18;
                    aVar3 = aVar4;
                    gridLayoutOrientation = gridLayoutOrientation2;
                    z6 = z15;
                    i5 = i23;
                    i6 = i25;
                    j8 = j12;
                    uVar = uVar2;
                    eVar = eVar2;
                    lVar = lVar2;
                    i4 = i19;
                    i10 = i28;
                    i7 = i29;
                    i13 = i17;
                    i15 = i21;
                    i3 = i26;
                    z5 = z14;
                    gVar = gVar2;
                    aVar2 = aVar5;
                    i12 = i30;
                    dVar = dVar2;
                    z = z11;
                    i9 = iB;
                    z4 = false;
                } else {
                    if (bVar4 != null) {
                        observableBoolean = bVar4.v3;
                    } else {
                        observableBoolean = null;
                    }
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z24 = z12;
                        z2 = z10;
                        i8 = i20;
                        aVar = aVar6;
                        z3 = z24;
                        bVar = bVar3;
                        map = map2;
                        i2 = i27;
                        arrayList = arrayList3;
                        i14 = i18;
                        aVar3 = aVar4;
                        gridLayoutOrientation = gridLayoutOrientation2;
                        z6 = z15;
                        i5 = i23;
                        i6 = i25;
                        uVar = uVar2;
                        eVar = eVar2;
                        lVar = lVar2;
                        i4 = i19;
                        i10 = i28;
                        i7 = i29;
                        i13 = i17;
                        i15 = i21;
                        i3 = i26;
                        z5 = z14;
                        gVar = gVar2;
                        aVar2 = aVar5;
                        i12 = i30;
                        dVar = dVar2;
                        z = z11;
                        i9 = iB;
                        z4 = observableBoolean.b;
                        drawable = drawable2;
                        i11 = i24;
                        j8 = j12;
                    } else {
                        boolean z25 = z12;
                        z2 = z10;
                        i8 = i20;
                        aVar = aVar6;
                        z3 = z25;
                        drawable = drawable2;
                        bVar = bVar3;
                        map = map2;
                        i11 = i24;
                        i2 = i27;
                        arrayList = arrayList3;
                        i14 = i18;
                        aVar3 = aVar4;
                        gridLayoutOrientation = gridLayoutOrientation2;
                        z6 = z15;
                        i5 = i23;
                        i6 = i25;
                        j8 = j12;
                        uVar = uVar2;
                        eVar = eVar2;
                        lVar = lVar2;
                        i4 = i19;
                        i10 = i28;
                        i7 = i29;
                        i13 = i17;
                        i15 = i21;
                        i3 = i26;
                        z5 = z14;
                        gVar = gVar2;
                        aVar2 = aVar5;
                        i12 = i30;
                        dVar = dVar2;
                        z = z11;
                        i9 = iB;
                        z4 = false;
                    }
                }
            } else {
                z14 = z13;
                i29 = i22;
                arrayList3 = null;
            }
            j10 = j2 & j5;
            i30 = i43;
            if (j10 != 0) {
                if (bVar4 != null) {
                    observableBoolean2 = bVar4.C3;
                } else {
                    observableBoolean2 = null;
                }
                R(3, observableBoolean2);
                if (observableBoolean2 != null) {
                    z16 = observableBoolean2.b;
                } else {
                    z16 = false;
                }
                if (j10 != 0) {
                    if (z16) {
                        j2 |= j4;
                    } else {
                        j2 |= FileUtils.ONE_KB;
                    }
                }
                long j14 = j2;
                z15 = z16;
                j11 = j14;
            } else {
                j11 = j2;
                z15 = false;
            }
            j12 = j11;
            if ((j11 & j3) == 0) {
                boolean z26 = z12;
                z2 = z10;
                i8 = i20;
                aVar = aVar6;
                z3 = z26;
                drawable = drawable2;
                bVar = bVar3;
                map = map2;
                i11 = i24;
                i2 = i27;
                arrayList = arrayList3;
                i14 = i18;
                aVar3 = aVar4;
                gridLayoutOrientation = gridLayoutOrientation2;
                z6 = z15;
                i5 = i23;
                i6 = i25;
                j8 = j12;
                uVar = uVar2;
                eVar = eVar2;
                lVar = lVar2;
                i4 = i19;
                i10 = i28;
                i7 = i29;
                i13 = i17;
                i15 = i21;
                i3 = i26;
                z5 = z14;
                gVar = gVar2;
                aVar2 = aVar5;
                i12 = i30;
                dVar = dVar2;
                z = z11;
                i9 = iB;
                z4 = false;
            } else {
                if (bVar4 != null) {
                    observableBoolean = bVar4.v3;
                } else {
                    observableBoolean = null;
                }
                R(7, observableBoolean);
                if (observableBoolean != null) {
                    boolean z27 = z12;
                    z2 = z10;
                    i8 = i20;
                    aVar = aVar6;
                    z3 = z27;
                    bVar = bVar3;
                    map = map2;
                    i2 = i27;
                    arrayList = arrayList3;
                    i14 = i18;
                    aVar3 = aVar4;
                    gridLayoutOrientation = gridLayoutOrientation2;
                    z6 = z15;
                    i5 = i23;
                    i6 = i25;
                    uVar = uVar2;
                    eVar = eVar2;
                    lVar = lVar2;
                    i4 = i19;
                    i10 = i28;
                    i7 = i29;
                    i13 = i17;
                    i15 = i21;
                    i3 = i26;
                    z5 = z14;
                    gVar = gVar2;
                    aVar2 = aVar5;
                    i12 = i30;
                    dVar = dVar2;
                    z = z11;
                    i9 = iB;
                    z4 = observableBoolean.b;
                    drawable = drawable2;
                    i11 = i24;
                    j8 = j12;
                } else {
                    boolean z28 = z12;
                    z2 = z10;
                    i8 = i20;
                    aVar = aVar6;
                    z3 = z28;
                    drawable = drawable2;
                    bVar = bVar3;
                    map = map2;
                    i11 = i24;
                    i2 = i27;
                    arrayList = arrayList3;
                    i14 = i18;
                    aVar3 = aVar4;
                    gridLayoutOrientation = gridLayoutOrientation2;
                    z6 = z15;
                    i5 = i23;
                    i6 = i25;
                    j8 = j12;
                    uVar = uVar2;
                    eVar = eVar2;
                    lVar = lVar2;
                    i4 = i19;
                    i10 = i28;
                    i7 = i29;
                    i13 = i17;
                    i15 = i21;
                    i3 = i26;
                    z5 = z14;
                    gVar = gVar2;
                    aVar2 = aVar5;
                    i12 = i30;
                    dVar = dVar2;
                    z = z11;
                    i9 = iB;
                    z4 = false;
                }
            }
        } else {
            j3 = 896;
            j4 = 2048;
            j5 = 777;
            j6 = 770;
            j7 = 800;
            drawable = null;
            eVar = null;
            dVar = null;
            gridLayoutOrientation = null;
            aVar = null;
            lVar = null;
            aVar2 = null;
            gVar = null;
            aVar3 = null;
            bVar = null;
            arrayList = null;
            j8 = j2;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 0;
            i10 = 0;
            z = false;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            z2 = false;
            z3 = false;
            i14 = 0;
            z4 = false;
            z5 = false;
            z6 = false;
            i15 = 0;
            uVar = null;
            map = null;
        }
        if ((j8 & j4) != 0) {
            z7 = z;
            ObservableBoolean observableBoolean4 = bVar4 != null ? bVar4.D3 : null;
            bVar2 = bVar4;
            z8 = false;
            R(0, observableBoolean4);
            if (observableBoolean4 != null) {
                z9 = observableBoolean4.b;
            }
            j9 = j8 & j5;
            if (j9 != 0 && z6) {
                z8 = z9;
            }
            if ((j8 & 768) != 0) {
                this.w.setBackgroundColor(i8);
                this.x.Z(dVar);
                kotlin.jvm.internal.m.g0(this.z, i2);
                kotlin.jvm.internal.m.j0(this.z, i10);
                kotlin.jvm.internal.m.h0(this.z, i6);
                kotlin.jvm.internal.m.e0(this.z, i7);
                com.facebook.appevents.c.k0(this.z, i5);
                com.facebook.appevents.c.l0(this.z, i3);
                this.z.setThumbColor(i11);
                this.z.setTrackColor(i9);
                this.A.Z(eVar);
                float f2 = i4;
                kotlin.jvm.internal.m.i0(this.B, f2);
                kotlin.jvm.internal.m.f0(this.B, f2);
                this.B.setBackground(drawable);
                com.facebook.appevents.c.z0(this.F.f10142e, z7);
                this.F.Z(aVar3);
                this.C.Z(gVar);
                in.swiggy.android.network.interceptors.v.F(this.D, i15);
                in.swiggy.android.network.interceptors.v.A(this.D, i14);
                in.swiggy.android.mvvm.bindingadapters.b.x0(this.D, aVar2);
                in.swiggy.android.commonsui.bindingadapters.g.m0(this.D, lVar);
                in.swiggy.android.mxn.bindingadapters.w.t(this.D, aVar);
                arrayList2 = arrayList;
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.D, arrayList2);
                in.swiggy.android.mvvm.bindingadapters.b.C0(this.D, uVar);
                androidx.compose.foundation.text.contextmenu.internal.z.V(this.D, bVar);
                in.swiggy.android.mvvm.bindingadapters.b.L0(this.D, map, i13, z2, z3, gridLayoutOrientation, null, false, null, null);
                in.swiggy.android.mxn.bindingadapters.w.p(this.D, this.z, bVar2);
            } else {
                arrayList2 = arrayList;
            }
            if ((j8 & 776) != 0) {
                boolean z29 = z6;
                com.facebook.appevents.c.z0(this.x.f10142e, z29);
                com.facebook.appevents.c.z0(this.A.f10142e, z29);
                com.facebook.appevents.c.z0(this.C.f10142e, z29);
            }
            if (j9 != 0) {
                com.facebook.appevents.c.z0(this.y, z8);
            }
            if ((j8 & j7) != 0) {
                com.facebook.appevents.c.z0(this.z, z5);
            }
            if ((j8 & j3) != 0) {
                in.swiggy.android.mxn.bindingadapters.w.n(this.D, z4);
            }
            if ((j8 & j6) != 0) {
                in.swiggy.android.mxn.bindingadapters.w.i(this.D, arrayList2, i12);
            }
            this.x.h();
            this.C.h();
            this.A.h();
            this.F.h();
        }
        bVar2 = bVar4;
        z7 = z;
        z8 = false;
        z9 = z8;
        j9 = j8 & j5;
        if (j9 != 0) {
            z8 = z9;
        }
        if ((j8 & 768) != 0) {
            this.w.setBackgroundColor(i8);
            this.x.Z(dVar);
            kotlin.jvm.internal.m.g0(this.z, i2);
            kotlin.jvm.internal.m.j0(this.z, i10);
            kotlin.jvm.internal.m.h0(this.z, i6);
            kotlin.jvm.internal.m.e0(this.z, i7);
            com.facebook.appevents.c.k0(this.z, i5);
            com.facebook.appevents.c.l0(this.z, i3);
            this.z.setThumbColor(i11);
            this.z.setTrackColor(i9);
            this.A.Z(eVar);
            float f3 = i4;
            kotlin.jvm.internal.m.i0(this.B, f3);
            kotlin.jvm.internal.m.f0(this.B, f3);
            this.B.setBackground(drawable);
            com.facebook.appevents.c.z0(this.F.f10142e, z7);
            this.F.Z(aVar3);
            this.C.Z(gVar);
            in.swiggy.android.network.interceptors.v.F(this.D, i15);
            in.swiggy.android.network.interceptors.v.A(this.D, i14);
            in.swiggy.android.mvvm.bindingadapters.b.x0(this.D, aVar2);
            in.swiggy.android.commonsui.bindingadapters.g.m0(this.D, lVar);
            in.swiggy.android.mxn.bindingadapters.w.t(this.D, aVar);
            arrayList2 = arrayList;
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.D, arrayList2);
            in.swiggy.android.mvvm.bindingadapters.b.C0(this.D, uVar);
            androidx.compose.foundation.text.contextmenu.internal.z.V(this.D, bVar);
            in.swiggy.android.mvvm.bindingadapters.b.L0(this.D, map, i13, z2, z3, gridLayoutOrientation, null, false, null, null);
            in.swiggy.android.mxn.bindingadapters.w.p(this.D, this.z, bVar2);
        } else {
            arrayList2 = arrayList;
        }
        if ((j8 & 776) != 0) {
            boolean z210 = z6;
            com.facebook.appevents.c.z0(this.x.f10142e, z210);
            com.facebook.appevents.c.z0(this.A.f10142e, z210);
            com.facebook.appevents.c.z0(this.C.f10142e, z210);
        }
        if (j9 != 0) {
            com.facebook.appevents.c.z0(this.y, z8);
        }
        if ((j8 & j7) != 0) {
            com.facebook.appevents.c.z0(this.z, z5);
        }
        if ((j8 & j3) != 0) {
            in.swiggy.android.mxn.bindingadapters.w.n(this.D, z4);
        }
        if ((j8 & j6) != 0) {
            in.swiggy.android.mxn.bindingadapters.w.i(this.D, arrayList2, i12);
        }
        this.x.h();
        this.C.h();
        this.A.h();
        this.F.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.G != 0) {
                    return true;
                }
                return this.x.p() || this.C.p() || this.A.p() || this.F.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 512L;
        }
        this.x.t();
        this.C.t();
        this.A.t();
        this.F.t();
        C();
    }
}
