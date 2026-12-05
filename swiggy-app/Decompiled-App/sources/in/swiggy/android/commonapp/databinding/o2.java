package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes.dex */
public final class o2 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z B;
    public static final SparseIntArray C;
    public long A;
    public final androidx.compose.runtime.internal.b w;
    public final r2 x;
    public final androidx.compose.runtime.internal.b y;
    public in.swiggy.android.mvvm.home.viewmodel.w z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(4);
        B = zVar;
        zVar.Q(0, new String[]{"home_crouton_stack_light"}, new int[]{2}, new int[]{in.swiggy.android.commonapp.i.home_crouton_stack_light});
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.home_crouton_stack_dark_stub, 1);
        sparseIntArray.put(in.swiggy.android.commonapp.h.overlay_track_crouton, 3);
    }

    public o2(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, B, C);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        r2 r2Var = (r2) objArrX[2];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        super(2, view, gVar);
        this.w = bVar;
        this.x = r2Var;
        this.y = bVar2;
        this.A = -1L;
        frameLayout.setTag(null);
        bVar.f6555e = this;
        if (r2Var != null) {
            r2Var.f10148k = this;
        }
        bVar2.f6555e = this;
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
                this.A |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mvvm.home.viewmodel.w) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mvvm.home.viewmodel.w wVar) {
        R(0, wVar);
        this.z = wVar;
        synchronized (this) {
            this.A |= 1;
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
        in.swiggy.android.mvvm.home.viewmodel.w wVar = this.z;
        if ((j2 & 5) != 0) {
            if (this.w.m()) {
                ((androidx.databinding.z) this.w.b).N(225, wVar);
            }
            this.x.Z(wVar);
        }
        this.x.h();
        androidx.databinding.z zVar = (androidx.databinding.z) this.w.b;
        if (zVar != null) {
            zVar.h();
        }
        androidx.databinding.z zVar2 = (androidx.databinding.z) this.y.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.A != 0) {
                    return true;
                }
                return this.x.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 4L;
        }
        this.x.t();
        C();
    }
}
