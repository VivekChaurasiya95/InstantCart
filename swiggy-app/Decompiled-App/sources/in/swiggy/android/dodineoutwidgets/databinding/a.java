package in.swiggy.android.dodineoutwidgets.databinding;

import android.view.View;
import in.swiggy.dls.do_component_kit.balanceSummaryWidget.ui.BalanceSummaryWidget;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends androidx.databinding.z {
    public in.swiggy.android.dodineoutwidgets.viewmodels.a w;
    public final BalanceSummaryWidget x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 1, null, null);
        this.y = -1L;
        BalanceSummaryWidget balanceSummaryWidget = (BalanceSummaryWidget) objArrX[0];
        this.x = balanceSummaryWidget;
        balanceSummaryWidget.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.dodineoutwidgets.viewmodels.a) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dodineoutwidgets.viewmodels.a aVar) {
        this.w = aVar;
        synchronized (this) {
            this.y |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() throws Exception {
        long j2;
        in.swiggy.dls.do_component_kit.balanceSummaryWidget.datamodel.a aVarF0;
        in.swiggy.android.clusterwidget.d dVar;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.a aVar = this.w;
        long j3 = j2 & 3;
        if (j3 == 0 || aVar == null) {
            aVarF0 = null;
            dVar = null;
        } else {
            aVarF0 = aVar.F0();
            dVar = aVar.f46685l;
        }
        if (j3 != 0) {
            BalanceSummaryWidget balanceSummaryWidget = this.x;
            balanceSummaryWidget.getClass();
            if (aVarF0 != null) {
                balanceSummaryWidget.setDataModel(aVarF0);
            }
            BalanceSummaryWidget balanceSummaryWidget2 = this.x;
            balanceSummaryWidget2.getClass();
            balanceSummaryWidget2.setOnHeightChangeListener(dVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 2L;
        }
        C();
    }
}
