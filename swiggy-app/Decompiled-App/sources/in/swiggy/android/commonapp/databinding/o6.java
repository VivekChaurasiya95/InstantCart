package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import in.swiggy.android.dls.button.NormalButton;

/* JADX INFO: loaded from: classes4.dex */
public final class o6 extends androidx.databinding.z {
    public static final SparseIntArray A;
    public in.swiggy.android.viewmodelfactoryutils.f w;
    public final NormalButton x;
    public k y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.error_image, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, A);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.z = -1L;
        NormalButton normalButton = (NormalButton) objArrX[1];
        this.x = normalButton;
        normalButton.setTag(null);
        frameLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 == 0) {
            synchronized (this) {
                this.z |= 1;
            }
            return true;
        }
        if (i3 != 5) {
            return false;
        }
        synchronized (this) {
            this.z |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.viewmodelfactoryutils.f) obj);
        return true;
    }

    public final void Z(in.swiggy.android.viewmodelfactoryutils.f fVar) {
        R(0, fVar);
        this.w = fVar;
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.viewmodelfactoryutils.f fVar = this.w;
        long j3 = j2 & 7;
        k kVar = null;
        if (j3 != 0) {
            in.swiggy.android.commons.utils.e0 e0Var = fVar != null ? fVar.f68436k : null;
            if (e0Var != null) {
                kVar = this.y;
                if (kVar == null) {
                    kVar = new k(2);
                    this.y = kVar;
                }
                kVar.b = e0Var;
            }
        }
        if (j3 != 0) {
            com.facebook.appevents.c.o0(this.x, kVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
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
        C();
    }
}
