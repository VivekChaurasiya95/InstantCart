package in.swiggy.android.mxn.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends androidx.databinding.z {
    public static final androidx.work.impl.model.z A;
    public final ImageView w;
    public in.swiggy.android.mxn.feature.menuv2.viewmodels.a x;
    public final w y;
    public long z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(3);
        A = zVar;
        zVar.Q(0, new String[]{"grid_card_widget"}, new int[]{2}, new int[]{in.swiggy.android.mxn.l.grid_card_widget});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, A, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ImageView imageView = (ImageView) objArrX[1];
        this.w = imageView;
        this.z = -1L;
        w wVar = (w) objArrX[2];
        this.y = wVar;
        if (wVar != null) {
            wVar.f10148k = this;
        }
        constraintLayout.setTag(null);
        imageView.setTag(null);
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
            this.z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.x = (in.swiggy.android.mxn.feature.menuv2.viewmodels.a) obj;
        synchronized (this) {
            this.z |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.mxn.feature.menuv2.viewmodels.a aVar = this.x;
        long j3 = 7 & j2;
        in.swiggy.android.mxn.grid.nativemxn.o oVar = null;
        boolean z = false;
        if (j3 != 0) {
            ObservableBoolean observableBoolean = aVar != null ? aVar.w : null;
            R(0, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            if ((j2 & 6) != 0 && aVar != null) {
                oVar = (in.swiggy.android.mxn.grid.nativemxn.o) aVar.t.getF87262a();
            }
        }
        if ((j2 & 6) != 0) {
            this.y.Z(oVar);
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0(this.w, z);
        }
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.z != 0) {
                    return true;
                }
                return this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 4L;
        }
        this.y.t();
        C();
    }
}
