package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class g0 extends androidx.databinding.z {
    public static final SparseIntArray z;
    public in.swiggy.android.feature.collection.k0 w;
    public final FrameLayout x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.collection_text_loader, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, z);
        this.y = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.x = frameLayout;
        frameLayout.setTag(null);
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
                this.y |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 2;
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
            this.y |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.feature.collection.k0 k0Var = (in.swiggy.android.feature.collection.k0) obj;
        R(1, k0Var);
        this.w = k0Var;
        synchronized (this) {
            this.y |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.feature.collection.k0 k0Var = this.w;
        long j3 = j2 & 15;
        boolean z7 = false;
        if (j3 != 0) {
            ObservableBoolean observableBoolean = k0Var != null ? k0Var.O : null;
            R(2, observableBoolean);
            z2 = observableBoolean != null ? observableBoolean.b : false;
            if (j3 != 0) {
                j2 = z2 ? j2 | 128 : j2 | 64;
            }
        } else {
            z2 = false;
        }
        long j4 = j2 & 128;
        if (j4 != 0) {
            z3 = k0Var != null ? k0Var.D3 : false;
            if (j4 != 0) {
                j2 = z3 ? j2 | 512 : j2 | 256;
            }
        } else {
            z3 = false;
        }
        if ((j2 & 768) != 0) {
            long j5 = j2 & 256;
            if (j5 != 0) {
                in.swiggy.android.feature.collection.u0 u0VarY6 = k0Var != null ? k0Var.y6() : null;
                ObservableBoolean observableBoolean2 = u0VarY6 != null ? u0VarY6.b : null;
                R(0, observableBoolean2);
                boolean z8 = observableBoolean2 != null ? observableBoolean2.b : false;
                z5 = !z8;
                if (j5 != 0) {
                    j2 = !z8 ? j2 | 32 : j2 | 16;
                }
            } else {
                z5 = false;
            }
            if ((512 & j2) != 0) {
                z4 = !(k0Var != null ? k0Var.J : false);
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
            z5 = false;
        }
        if ((j2 & 32) != 0) {
            z6 = !(k0Var != null ? k0Var.V7() : false);
        } else {
            z6 = false;
        }
        if ((j2 & 256) == 0 || !z5) {
            z6 = false;
        }
        if ((j2 & 128) == 0) {
            z4 = false;
        } else if (!z3) {
            z4 = z6;
        }
        long j6 = j2 & 15;
        if (j6 != 0 && z2) {
            z7 = z4;
        }
        if (j6 != 0) {
            com.facebook.appevents.c.z0(this.x, z7);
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
            this.y = 8L;
        }
        C();
    }
}
