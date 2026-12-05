package in.swiggy.android.foodcartcommons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import in.swiggy.android.feature.landing.viewmodel.k0;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends z {
    public static final SparseIntArray A;
    public final FrameLayout w;
    public final androidx.compose.runtime.internal.b x;
    public k0 y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.foodcartcommons.c.viewStub4, 1);
    }

    public j(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 2, null, A);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        super(3, view, gVar);
        this.w = frameLayout;
        this.x = bVar;
        this.z = -1L;
        frameLayout.setTag(null);
        bVar.f6555e = this;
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
                this.z |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (k0) obj;
        synchronized (this) {
            this.z |= 8;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        k0 k0Var = this.y;
        long j3 = j2 & 31;
        boolean z4 = false;
        if (j3 != 0) {
            ObservableBoolean observableBoolean = k0Var != null ? k0Var.k2 : null;
            R(0, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            if (j3 != 0) {
                j2 = z ? j2 | 64 : j2 | 32;
            }
            if ((j2 & 25) != 0) {
                j2 |= z ? 256L : 128L;
            }
            i2 = ((j2 & 25) == 0 || z) ? 0 : 8;
        } else {
            i2 = 0;
            z = false;
        }
        if ((64 & j2) == 0) {
            z2 = false;
        } else {
            ObservableBoolean observableBoolean2 = k0Var != null ? k0Var.B2 : null;
            R(1, observableBoolean2);
            if (observableBoolean2 != null) {
                z2 = observableBoolean2.b;
            } else {
                z2 = false;
            }
        }
        long j4 = j2 & 31;
        if (j4 != 0) {
            if (!z) {
                z2 = false;
            }
            if (j4 != 0) {
                j2 = z2 ? j2 | FileUtils.ONE_KB : j2 | 512;
            }
        } else {
            z2 = false;
        }
        if ((j2 & FileUtils.ONE_KB) != 0) {
            ObservableBoolean observableBoolean3 = k0Var != null ? k0Var.K : null;
            R(2, observableBoolean3);
            z3 = true ^ (observableBoolean3 != null ? observableBoolean3.b : false);
        } else {
            z3 = false;
        }
        long j5 = 31 & j2;
        if (j5 != 0 && z2) {
            z4 = z3;
        }
        if ((j2 & 25) != 0) {
            m.d(this.w, i2);
        }
        if (j5 != 0 && !this.x.m()) {
            com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z4);
        }
        if ((j2 & 24) != 0 && this.x.m()) {
            ((z) this.x.b).N(225, k0Var);
        }
        z zVar = (z) this.x.b;
        if (zVar != null) {
            zVar.h();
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
            this.z = 16L;
        }
        C();
    }
}
