package in.swiggy.android.splash_old.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.g;
import androidx.databinding.z;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends z {
    public static final SparseIntArray A;
    public final androidx.compose.runtime.internal.b w;
    public final androidx.compose.runtime.internal.b x;
    public in.swiggy.android.splashcommon.viewmodels.location.base.c y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.splash_old.c.android_11_or_below_splash, 1);
        sparseIntArray.put(in.swiggy.android.splash_old.c.android_12_or_above_splash, 2);
    }

    public c(g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 3, null, A);
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        super(2, view, gVar);
        this.w = bVar;
        this.x = bVar2;
        this.z = -1L;
        bVar.f6555e = this;
        bVar2.f6555e = this;
        ((LinearLayout) objArrX[0]).setTag(null);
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
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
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
        Z((in.swiggy.android.splashcommon.viewmodels.location.base.c) obj);
        return true;
    }

    public final void Z(in.swiggy.android.splashcommon.viewmodels.location.base.c cVar) {
        this.y = cVar;
        synchronized (this) {
            this.z |= 4;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        boolean z2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.splashcommon.viewmodels.location.base.c cVar = this.y;
        boolean z3 = false;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean = cVar != null ? cVar.f64608g : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & 14) != 0) {
                ObservableBoolean observableBoolean2 = cVar != null ? cVar.f64609h : null;
                R(1, observableBoolean2);
                if (observableBoolean2 != null) {
                    z3 = observableBoolean2.b;
                }
            }
            boolean z4 = z3;
            z3 = z2;
            z = z4;
        } else {
            z = false;
        }
        if ((12 & j2) != 0) {
            if (this.w.m()) {
                ((z) this.w.b).N(225, cVar);
            }
            if (this.x.m()) {
                ((z) this.x.b).N(225, cVar);
            }
        }
        if ((13 & j2) != 0 && !this.w.m()) {
            com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z3);
        }
        if ((j2 & 14) != 0 && !this.x.m()) {
            com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z);
        }
        z zVar = (z) this.w.b;
        if (zVar != null) {
            zVar.h();
        }
        z zVar2 = (z) this.x.b;
        if (zVar2 != null) {
            zVar2.h();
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
            this.z = 8L;
        }
        C();
    }
}
