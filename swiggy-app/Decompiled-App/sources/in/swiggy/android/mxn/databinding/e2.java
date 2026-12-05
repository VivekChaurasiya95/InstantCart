package in.swiggy.android.mxn.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import in.swiggy.dls.componentkit.progresswheel.DlsCkProgressWheel;

/* JADX INFO: loaded from: classes6.dex */
public final class e2 extends d2 {
    public long A;
    public final ConstraintLayout y;
    public final DlsCkProgressWheel z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        this.A = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.y = constraintLayout;
        constraintLayout.setTag(null);
        DlsCkProgressWheel dlsCkProgressWheel = (DlsCkProgressWheel) objArrX[1];
        this.z = dlsCkProgressWheel;
        dlsCkProgressWheel.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.mxn.instamart.pathways.e) obj);
            return true;
        }
        if (58 != i2) {
            return false;
        }
        Z(((Integer) obj).intValue());
        return true;
    }

    @Override // in.swiggy.android.mxn.databinding.d2
    public final void Z(int i2) {
        this.x = i2;
        synchronized (this) {
            this.A |= 4;
        }
        c(58);
        C();
    }

    @Override // in.swiggy.android.mxn.databinding.d2
    public final void a0(in.swiggy.android.mxn.instamart.pathways.e eVar) {
        this.w = eVar;
        synchronized (this) {
            this.A |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.mxn.instamart.pathways.e eVar = this.w;
        int i2 = this.x;
        long j3 = 11 & j2;
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b c0105b = null;
        int i3 = 0;
        if (j3 != 0) {
            int i4 = ((j2 & 10) == 0 || eVar == null) ? 0 : eVar.f59908d;
            ObservableField observableField = eVar != null ? eVar.f59909e : null;
            R(0, observableField);
            c0105b = observableField != null ? (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b) observableField.e() : null;
            i3 = i4;
        }
        long j4 = 12 & j2;
        if ((j2 & 10) != 0) {
            in.swiggy.android.network.interceptors.v.F(this.y, i3);
        }
        if (j3 != 0) {
            in.swiggy.android.mxn.bindingadapters.w.q(this.y, c0105b);
        }
        if (j4 != 0) {
            kotlin.jvm.internal.m.j0(this.z, i2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 8L;
        }
        C();
    }
}
