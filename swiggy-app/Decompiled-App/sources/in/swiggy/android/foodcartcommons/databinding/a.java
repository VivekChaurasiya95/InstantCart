package in.swiggy.android.foodcartcommons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import in.swiggy.android.feature.landing.viewmodel.k0;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes.dex */
public final class a extends z {
    public static final SparseIntArray B;
    public long A;
    public final androidx.compose.runtime.internal.b w;
    public final FrameLayout x;
    public final androidx.compose.runtime.internal.b y;
    public k0 z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.foodcartcommons.c.food_cart_crouton_stub, 1);
        sparseIntArray.put(in.swiggy.android.foodcartcommons.c.multi_cart_crouton_stub, 2);
    }

    public a(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 3, null, B);
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        super(1, view, gVar);
        this.w = bVar;
        this.x = frameLayout;
        this.y = bVar2;
        this.A = -1L;
        bVar.f6555e = this;
        frameLayout.setTag(null);
        bVar2.f6555e = this;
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
        if (225 != i2) {
            return false;
        }
        Z((k0) obj);
        return true;
    }

    public final void Z(k0 k0Var) {
        this.z = k0Var;
        synchronized (this) {
            this.A |= 2;
        }
        c(225);
        C();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        int i2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        k0 k0Var = this.z;
        long j3 = j2 & 7;
        int i3 = 0;
        if (j3 != 0) {
            ObservableBoolean observableBoolean = k0Var != null ? k0Var.L : null;
            R(0, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            if (j3 != 0) {
                j2 = z ? j2 | 16 : j2 | 8;
            }
        } else {
            z = false;
        }
        if ((j2 & 16) != 0) {
            i2 = !(k0Var != null ? k0Var.f49387e : 0);
        } else {
            i2 = 0;
        }
        long j4 = j2 & 7;
        if (j4 != 0) {
            i3 = z ? i2 : 0;
            if (j4 != 0) {
                j2 |= i3 != 0 ? 64L : 32L;
            }
            i3 = i3 != 0 ? -1 : -2;
        }
        if ((6 & j2) != 0) {
            if (this.w.m()) {
                ((z) this.w.b).N(225, k0Var);
            }
            if (this.y.m()) {
                ((z) this.y.b).N(225, k0Var);
            }
        }
        if ((j2 & 7) != 0) {
            m.c0(i3, this.x);
        }
        z zVar = (z) this.w.b;
        if (zVar != null) {
            zVar.h();
        }
        z zVar2 = (z) this.y.b;
        if (zVar2 != null) {
            zVar2.h();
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
            this.A = 4L;
        }
        C();
    }
}
