package in.swiggy.android.utils;

import android.os.Parcelable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import in.swiggy.android.mxn.grid.nativemxn.GridScrollBarView;
import in.swiggy.android.mxn.grid.nativemxn.GridScrollBarViewState;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicatorViewState;
import in.swiggy.dls.componentkit.view.pageIndicator.PageNumberIndicator;
import in.swiggy.dls.componentkit.view.pageIndicator.PageNumberIndicatorViewState;
import kotlin.Unit;

/* JADX INFO: loaded from: classes7.dex */
public final class d0 {
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    public static void a(androidx.viewbinding.a aVar, q qVar) {
        Parcelable parcelable;
        Parcelable parcelable2;
        Parcelable parcelable3;
        Parcelable parcelable4;
        Parcelable parcelable5;
        if (aVar == null && qVar == null) {
            return;
        }
        Unit unit = null;
        if (aVar instanceof in.swiggy.android.mxn.databinding.b0) {
            if (qVar == null) {
                qVar = null;
            }
            if (qVar != null && (parcelable5 = qVar.f68084a) != null) {
                d1 layoutManager = ((in.swiggy.android.mxn.databinding.b0) aVar).z.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.s0(parcelable5);
                    unit = Unit.f87273a;
                }
                if (unit != null) {
                    return;
                }
            }
            ((in.swiggy.android.mxn.databinding.b0) aVar).z.u0(0);
            return;
        }
        if (aVar instanceof in.swiggy.android.mxn.databinding.x) {
            in.swiggy.android.mxn.databinding.u uVar = ((in.swiggy.android.mxn.databinding.x) aVar).B;
            uVar.getClass();
            PageNumberIndicator pageNumberIndicator = uVar.C;
            GridScrollBarView gridScrollBarView = uVar.z;
            DotIndicator dotIndicator = uVar.A;
            RecyclerView recyclerView = uVar.D;
            if (qVar == null) {
                qVar = null;
            }
            if (qVar == null || (parcelable4 = qVar.f68084a) == null) {
                recyclerView.u0(0);
            } else {
                d1 layoutManager2 = recyclerView.getLayoutManager();
                if (layoutManager2 != null) {
                    layoutManager2.s0(parcelable4);
                    unit = Unit.f87273a;
                }
                if (unit == null) {
                    recyclerView.u0(0);
                }
            }
            if (qVar != null && (parcelable3 = qVar.b) != null) {
                dotIndicator.getClass();
                if (dotIndicator.getVisibility() == 0) {
                    dotIndicator.onRestoreInstanceState(parcelable3);
                }
            }
            if (qVar != null && (parcelable2 = qVar.f68085c) != null) {
                gridScrollBarView.getClass();
                if (gridScrollBarView.getVisibility() == 0) {
                    gridScrollBarView.onRestoreInstanceState(parcelable2);
                }
            }
            if (qVar == null || (parcelable = qVar.f68086d) == null) {
                return;
            }
            pageNumberIndicator.getClass();
            if (pageNumberIndicator.getVisibility() == 0) {
                pageNumberIndicator.onRestoreInstanceState(parcelable);
            }
        }
    }

    public static q b(androidx.databinding.z zVar) {
        if (zVar != null) {
            if (zVar instanceof in.swiggy.android.mxn.databinding.b0) {
                d1 layoutManager = ((in.swiggy.android.mxn.databinding.b0) zVar).z.getLayoutManager();
                return new q(layoutManager != null ? layoutManager.t0() : null, null, null, null);
            }
            if (zVar instanceof in.swiggy.android.mxn.databinding.x) {
                in.swiggy.android.mxn.databinding.u uVar = ((in.swiggy.android.mxn.databinding.x) zVar).B;
                uVar.getClass();
                RecyclerView recyclerView = uVar.D;
                PageNumberIndicator pageNumberIndicator = uVar.C;
                GridScrollBarView gridScrollBarView = uVar.z;
                DotIndicator dotIndicator = uVar.A;
                d1 layoutManager2 = recyclerView.getLayoutManager();
                Parcelable parcelableT0 = layoutManager2 != null ? layoutManager2.t0() : null;
                dotIndicator.getClass();
                Parcelable parcelableOnSaveInstanceState = dotIndicator.getVisibility() == 0 ? dotIndicator.onSaveInstanceState() : null;
                gridScrollBarView.getClass();
                Parcelable parcelableOnSaveInstanceState2 = gridScrollBarView.getVisibility() == 0 ? gridScrollBarView.onSaveInstanceState() : null;
                pageNumberIndicator.getClass();
                return new q(parcelableT0, (DotIndicatorViewState) parcelableOnSaveInstanceState, (GridScrollBarViewState) parcelableOnSaveInstanceState2, (PageNumberIndicatorViewState) (pageNumberIndicator.getVisibility() == 0 ? pageNumberIndicator.onSaveInstanceState() : null));
            }
        }
        return null;
    }
}
