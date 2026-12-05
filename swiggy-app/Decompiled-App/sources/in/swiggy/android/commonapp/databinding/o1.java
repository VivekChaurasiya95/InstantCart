package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class o1 extends androidx.databinding.z {
    public static final SparseIntArray z;
    public final androidx.compose.runtime.internal.b w;
    public in.swiggy.android.mvvm.home.viewmodel.w x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.food_rating_crouton_stub, 1);
    }

    public o1(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, z);
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        super(1, view, gVar);
        this.w = bVar;
        this.y = -1L;
        bVar.f6555e = this;
        frameLayout.setTag(null);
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
            this.y |= 1;
        }
        return true;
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
        this.x = wVar;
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
        in.swiggy.android.mvvm.home.viewmodel.w wVar = this.x;
        if ((j2 & 3) != 0 && this.w.m()) {
            ((androidx.databinding.z) this.w.b).N(225, wVar);
        }
        androidx.databinding.z zVar = (androidx.databinding.z) this.w.b;
        if (zVar != null) {
            zVar.h();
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
