package in.swiggy.android.widget.rxcards.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes8.dex */
public final class y extends z {
    public static final androidx.work.impl.model.z A;
    public static final SparseIntArray B;
    public final v w;
    public final androidx.compose.runtime.internal.b x;
    public in.swiggy.android.widget.rxcards.viewmodels.p y;
    public long z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(3);
        A = zVar;
        zVar.Q(0, new String[]{"search_restaurant_item_dls_with_background"}, new int[]{2}, new int[]{in.swiggy.android.widget.rxcards.f.search_restaurant_item_dls_with_background});
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widget.rxcards.e.viewStub1, 1);
    }

    public y(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 3, A, B);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        v vVar = (v) objArrX[2];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        super(2, view, gVar);
        this.w = vVar;
        this.x = bVar;
        this.z = -1L;
        frameLayout.setTag(null);
        if (vVar != null) {
            vVar.f10148k = this;
        }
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
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (in.swiggy.android.widget.rxcards.viewmodels.p) obj;
        synchronized (this) {
            this.z |= 4;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.p pVar = this.y;
        long j3 = 14 & j2;
        boolean z2 = false;
        if (j3 != 0) {
            ObservableBoolean observableBoolean = pVar != null ? pVar.c0 : null;
            R(1, observableBoolean);
            z2 = observableBoolean != null ? observableBoolean.b : false;
            z = !z2;
        } else {
            z = false;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0(this.w.f10142e, z2);
            if (!this.x.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z);
            }
        }
        if ((j2 & 12) != 0) {
            this.w.Z(pVar);
            if (this.x.m()) {
                ((z) this.x.b).N(225, pVar);
            }
        }
        this.w.h();
        z zVar = (z) this.x.b;
        if (zVar != null) {
            zVar.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.z != 0) {
                    return true;
                }
                return this.w.p();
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
        this.w.t();
        C();
    }
}
