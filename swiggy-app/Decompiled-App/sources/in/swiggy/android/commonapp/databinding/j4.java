package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.view.SwiggyToolbar;

/* JADX INFO: loaded from: classes4.dex */
public final class j4 extends androidx.databinding.z {
    public final SwiggyToolbar w;
    public in.swiggy.android.discovery.pageviewmodels.k x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        SwiggyToolbar swiggyToolbar = (SwiggyToolbar) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = swiggyToolbar;
        this.y = -1L;
        swiggyToolbar.setTag(null);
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
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.x = (in.swiggy.android.discovery.pageviewmodels.k) obj;
        synchronized (this) {
            this.y |= 16;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        in.swiggy.android.discovery.usecases.y yVarS4;
        in.swiggy.android.discovery.usecases.o0 o0VarT4;
        ObservableBoolean observableBooleanH4;
        in.swiggy.android.discovery.usecases.f fVarB4;
        in.swiggy.android.discovery.usecases.t1 t1VarW4;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.k kVar = this.x;
        long j3 = j2 & 63;
        boolean z = false;
        if (j3 != 0) {
            if (kVar != null) {
                yVarS4 = kVar.s4();
                o0VarT4 = kVar.t4();
            } else {
                yVarS4 = null;
                o0VarT4 = null;
            }
            ObservableBoolean observableBoolean = yVarS4 != null ? yVarS4.g1 : null;
            R(0, observableBoolean);
            if (o0VarT4 != null) {
                fVarB4 = o0VarT4.b4();
                t1VarW4 = o0VarT4.w4();
                observableBooleanH4 = o0VarT4.h4();
            } else {
                observableBooleanH4 = null;
                fVarB4 = null;
                t1VarW4 = null;
            }
            R(3, observableBooleanH4);
            boolean z2 = observableBoolean != null ? observableBoolean.b : false;
            ObservableBoolean observableBoolean2 = fVarB4 != null ? fVarB4.f42822h : null;
            R(2, observableBoolean2);
            ObservableBoolean observableBoolean3 = t1VarW4 != null ? t1VarW4.B : null;
            R(1, observableBoolean3);
            boolean z3 = observableBooleanH4 != null ? observableBooleanH4.b : false;
            boolean z4 = observableBoolean2 != null ? observableBoolean2.b : false;
            boolean z5 = observableBoolean3 != null ? observableBoolean3.b : false;
            if (kVar != null && z2 && !z5 && (!z4 || z3)) {
                z = true;
            }
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0(this.w, z);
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
            this.y = 32L;
        }
        C();
    }
}
