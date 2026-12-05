package in.swiggy.android.dodineoutwidgets.databinding;

import android.view.View;
import in.swiggy.dls.do_component_kit.nudgecallout.ui.NudgeCallOutView;

/* JADX INFO: loaded from: classes6.dex */
public final class z extends androidx.databinding.z {
    public in.swiggy.android.dodineoutwidgets.viewmodels.f w;
    public final NudgeCallOutView x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 1, null, null);
        this.y = -1L;
        NudgeCallOutView nudgeCallOutView = (NudgeCallOutView) objArrX[0];
        this.x = nudgeCallOutView;
        nudgeCallOutView.setTag(null);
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
        Z((in.swiggy.android.dodineoutwidgets.viewmodels.f) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dodineoutwidgets.viewmodels.f fVar) {
        this.w = fVar;
        synchronized (this) {
            this.y |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.f fVar = this.w;
        long j3 = j2 & 3;
        in.swiggy.dls.common_component_kit.model.k kVarF0 = (j3 == 0 || fVar == null) ? null : fVar.F0();
        if (j3 != 0) {
            this.x.setNudgeCallOutModel(kVarF0);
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
