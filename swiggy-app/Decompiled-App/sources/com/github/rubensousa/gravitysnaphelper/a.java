package com.github.rubensousa.gravitysnaphelper;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i1;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.imPdp.i;
import in.swiggy.android.imPdp.views.IMPdpChildLayout;
import in.swiggy.android.mxn.k;
import in.swiggy.dls.componentkit.databinding.l;
import in.swiggy.dls.componentkit.databinding.m;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16515a;

    public a(b bVar) {
        this.f16515a = 0;
    }

    @Override // androidx.recyclerview.widget.i1
    public void c(RecyclerView recyclerView, int i2) {
        switch (this.f16515a) {
            case 0:
                break;
            case 5:
                Object tag = recyclerView.getTag(k.tag_grid_scroll_effect_spec);
                in.swiggy.android.mxn.grid.usecase.a aVarI = tag instanceof in.swiggy.android.mxn.grid.usecase.a ? (in.swiggy.android.mxn.grid.usecase.a) tag : null;
                if (aVarI == null) {
                    aVarI = in.swiggy.android.widget.grid.meals.view.di.a.i(null);
                }
                in.swiggy.android.widget.grid.meals.view.di.a.h(recyclerView, aVarI);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.i1
    public void d(final RecyclerView recyclerView, int i2, int i3) {
        switch (this.f16515a) {
            case 1:
                IMPdpChildLayout iMPdpChildLayoutC = i.c(recyclerView);
                if (iMPdpChildLayoutC != null && IMPdpChildLayout.s(recyclerView)) {
                    iMPdpChildLayoutC.v(IMPdpChildLayout.u(recyclerView));
                    break;
                }
                break;
            case 3:
                final int i4 = 0;
                in.swiggy.android.orderdetails.utils.b.m(recyclerView, new Function1() { // from class: in.swiggy.android.mxn.feature.dineout.entityTile.ui.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        l lVar;
                        l lVar2;
                        m mVar;
                        m mVar2;
                        int i5 = i4;
                        RecyclerView recyclerView2 = recyclerView;
                        int iIntValue = ((Integer) obj).intValue();
                        switch (i5) {
                            case 0:
                                w1 w1VarR = recyclerView2.R(recyclerView2.getChildAt(iIntValue));
                                in.swiggy.dls.componentkit.rdpmasthead.ui.b bVar = w1VarR instanceof in.swiggy.dls.componentkit.rdpmasthead.ui.b ? (in.swiggy.dls.componentkit.rdpmasthead.ui.b) w1VarR : null;
                                if (bVar == null || (lVar = bVar.u) == null) {
                                    return null;
                                }
                                return lVar.w;
                            case 1:
                                w1 w1VarR2 = recyclerView2.R(recyclerView2.getChildAt(iIntValue));
                                in.swiggy.dls.componentkit.rdpmasthead.ui.b bVar2 = w1VarR2 instanceof in.swiggy.dls.componentkit.rdpmasthead.ui.b ? (in.swiggy.dls.componentkit.rdpmasthead.ui.b) w1VarR2 : null;
                                if (bVar2 == null || (lVar2 = bVar2.u) == null) {
                                    return null;
                                }
                                return lVar2.w;
                            case 2:
                                w1 w1VarR3 = recyclerView2.R(recyclerView2.getChildAt(iIntValue));
                                in.swiggy.dls.componentkit.view.recycler.d dVar = w1VarR3 instanceof in.swiggy.dls.componentkit.view.recycler.d ? (in.swiggy.dls.componentkit.view.recycler.d) w1VarR3 : null;
                                if (dVar == null || (mVar = dVar.u) == null) {
                                    return null;
                                }
                                return mVar.w;
                            default:
                                w1 w1VarR4 = recyclerView2.R(recyclerView2.getChildAt(iIntValue));
                                in.swiggy.dls.componentkit.view.recycler.d dVar2 = w1VarR4 instanceof in.swiggy.dls.componentkit.view.recycler.d ? (in.swiggy.dls.componentkit.view.recycler.d) w1VarR4 : null;
                                if (dVar2 == null || (mVar2 = dVar2.u) == null) {
                                    return null;
                                }
                                return mVar2.w;
                        }
                    }
                });
                break;
            case 4:
                final int i5 = 1;
                in.swiggy.android.orderdetails.utils.b.m(recyclerView, new Function1() { // from class: in.swiggy.android.mxn.feature.dineout.entityTile.ui.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        l lVar;
                        l lVar2;
                        m mVar;
                        m mVar2;
                        int i6 = i5;
                        RecyclerView recyclerView2 = recyclerView;
                        int iIntValue = ((Integer) obj).intValue();
                        switch (i6) {
                            case 0:
                                w1 w1VarR = recyclerView2.R(recyclerView2.getChildAt(iIntValue));
                                in.swiggy.dls.componentkit.rdpmasthead.ui.b bVar = w1VarR instanceof in.swiggy.dls.componentkit.rdpmasthead.ui.b ? (in.swiggy.dls.componentkit.rdpmasthead.ui.b) w1VarR : null;
                                if (bVar == null || (lVar = bVar.u) == null) {
                                    return null;
                                }
                                return lVar.w;
                            case 1:
                                w1 w1VarR2 = recyclerView2.R(recyclerView2.getChildAt(iIntValue));
                                in.swiggy.dls.componentkit.rdpmasthead.ui.b bVar2 = w1VarR2 instanceof in.swiggy.dls.componentkit.rdpmasthead.ui.b ? (in.swiggy.dls.componentkit.rdpmasthead.ui.b) w1VarR2 : null;
                                if (bVar2 == null || (lVar2 = bVar2.u) == null) {
                                    return null;
                                }
                                return lVar2.w;
                            case 2:
                                w1 w1VarR3 = recyclerView2.R(recyclerView2.getChildAt(iIntValue));
                                in.swiggy.dls.componentkit.view.recycler.d dVar = w1VarR3 instanceof in.swiggy.dls.componentkit.view.recycler.d ? (in.swiggy.dls.componentkit.view.recycler.d) w1VarR3 : null;
                                if (dVar == null || (mVar = dVar.u) == null) {
                                    return null;
                                }
                                return mVar.w;
                            default:
                                w1 w1VarR4 = recyclerView2.R(recyclerView2.getChildAt(iIntValue));
                                in.swiggy.dls.componentkit.view.recycler.d dVar2 = w1VarR4 instanceof in.swiggy.dls.componentkit.view.recycler.d ? (in.swiggy.dls.componentkit.view.recycler.d) w1VarR4 : null;
                                if (dVar2 == null || (mVar2 = dVar2.u) == null) {
                                    return null;
                                }
                                return mVar2.w;
                        }
                    }
                });
                break;
            case 5:
                Object tag = recyclerView.getTag(k.tag_grid_scroll_effect_spec);
                in.swiggy.android.mxn.grid.usecase.a aVarI = tag instanceof in.swiggy.android.mxn.grid.usecase.a ? (in.swiggy.android.mxn.grid.usecase.a) tag : null;
                if (aVarI == null) {
                    aVarI = in.swiggy.android.widget.grid.meals.view.di.a.i(null);
                }
                in.swiggy.android.widget.grid.meals.view.di.a.h(recyclerView, aVarI);
                break;
            case 6:
                final int i6 = 2;
                in.swiggy.android.orderdetails.utils.b.m(recyclerView, new Function1() { // from class: in.swiggy.android.mxn.feature.dineout.entityTile.ui.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        l lVar;
                        l lVar2;
                        m mVar;
                        m mVar2;
                        int i7 = i6;
                        RecyclerView recyclerView2 = recyclerView;
                        int iIntValue = ((Integer) obj).intValue();
                        switch (i7) {
                            case 0:
                                w1 w1VarR = recyclerView2.R(recyclerView2.getChildAt(iIntValue));
                                in.swiggy.dls.componentkit.rdpmasthead.ui.b bVar = w1VarR instanceof in.swiggy.dls.componentkit.rdpmasthead.ui.b ? (in.swiggy.dls.componentkit.rdpmasthead.ui.b) w1VarR : null;
                                if (bVar == null || (lVar = bVar.u) == null) {
                                    return null;
                                }
                                return lVar.w;
                            case 1:
                                w1 w1VarR2 = recyclerView2.R(recyclerView2.getChildAt(iIntValue));
                                in.swiggy.dls.componentkit.rdpmasthead.ui.b bVar2 = w1VarR2 instanceof in.swiggy.dls.componentkit.rdpmasthead.ui.b ? (in.swiggy.dls.componentkit.rdpmasthead.ui.b) w1VarR2 : null;
                                if (bVar2 == null || (lVar2 = bVar2.u) == null) {
                                    return null;
                                }
                                return lVar2.w;
                            case 2:
                                w1 w1VarR3 = recyclerView2.R(recyclerView2.getChildAt(iIntValue));
                                in.swiggy.dls.componentkit.view.recycler.d dVar = w1VarR3 instanceof in.swiggy.dls.componentkit.view.recycler.d ? (in.swiggy.dls.componentkit.view.recycler.d) w1VarR3 : null;
                                if (dVar == null || (mVar = dVar.u) == null) {
                                    return null;
                                }
                                return mVar.w;
                            default:
                                w1 w1VarR4 = recyclerView2.R(recyclerView2.getChildAt(iIntValue));
                                in.swiggy.dls.componentkit.view.recycler.d dVar2 = w1VarR4 instanceof in.swiggy.dls.componentkit.view.recycler.d ? (in.swiggy.dls.componentkit.view.recycler.d) w1VarR4 : null;
                                if (dVar2 == null || (mVar2 = dVar2.u) == null) {
                                    return null;
                                }
                                return mVar2.w;
                        }
                    }
                });
                break;
            case 7:
                final int i7 = 3;
                in.swiggy.android.orderdetails.utils.b.m(recyclerView, new Function1() { // from class: in.swiggy.android.mxn.feature.dineout.entityTile.ui.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        l lVar;
                        l lVar2;
                        m mVar;
                        m mVar2;
                        int i8 = i7;
                        RecyclerView recyclerView2 = recyclerView;
                        int iIntValue = ((Integer) obj).intValue();
                        switch (i8) {
                            case 0:
                                w1 w1VarR = recyclerView2.R(recyclerView2.getChildAt(iIntValue));
                                in.swiggy.dls.componentkit.rdpmasthead.ui.b bVar = w1VarR instanceof in.swiggy.dls.componentkit.rdpmasthead.ui.b ? (in.swiggy.dls.componentkit.rdpmasthead.ui.b) w1VarR : null;
                                if (bVar == null || (lVar = bVar.u) == null) {
                                    return null;
                                }
                                return lVar.w;
                            case 1:
                                w1 w1VarR2 = recyclerView2.R(recyclerView2.getChildAt(iIntValue));
                                in.swiggy.dls.componentkit.rdpmasthead.ui.b bVar2 = w1VarR2 instanceof in.swiggy.dls.componentkit.rdpmasthead.ui.b ? (in.swiggy.dls.componentkit.rdpmasthead.ui.b) w1VarR2 : null;
                                if (bVar2 == null || (lVar2 = bVar2.u) == null) {
                                    return null;
                                }
                                return lVar2.w;
                            case 2:
                                w1 w1VarR3 = recyclerView2.R(recyclerView2.getChildAt(iIntValue));
                                in.swiggy.dls.componentkit.view.recycler.d dVar = w1VarR3 instanceof in.swiggy.dls.componentkit.view.recycler.d ? (in.swiggy.dls.componentkit.view.recycler.d) w1VarR3 : null;
                                if (dVar == null || (mVar = dVar.u) == null) {
                                    return null;
                                }
                                return mVar.w;
                            default:
                                w1 w1VarR4 = recyclerView2.R(recyclerView2.getChildAt(iIntValue));
                                in.swiggy.dls.componentkit.view.recycler.d dVar2 = w1VarR4 instanceof in.swiggy.dls.componentkit.view.recycler.d ? (in.swiggy.dls.componentkit.view.recycler.d) w1VarR4 : null;
                                if (dVar2 == null || (mVar2 = dVar2.u) == null) {
                                    return null;
                                }
                                return mVar2.w;
                        }
                    }
                });
                break;
        }
    }

    public /* synthetic */ a(int i2) {
        this.f16515a = i2;
    }

    private final void e(RecyclerView recyclerView, int i2) {
    }
}
