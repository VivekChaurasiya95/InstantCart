package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class y0 extends androidx.databinding.z {
    public static final SparseIntArray A;
    public final androidx.compose.runtime.internal.b w;
    public final androidx.compose.runtime.internal.b x;
    public in.swiggy.android.discovery.pageviewmodels.k y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.item_discovery_fragment_appbar_layout_view_stub, 1);
        sparseIntArray.put(in.swiggy.android.commonapp.h.item_discovery_fragment_header_layout_view_stub, 2);
    }

    public y0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, A);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        super(0, view, gVar);
        this.w = bVar;
        this.x = bVar2;
        this.z = -1L;
        frameLayout.setTag(null);
        bVar.f6555e = this;
        bVar2.f6555e = this;
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (in.swiggy.android.discovery.pageviewmodels.k) obj;
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        in.swiggy.android.discovery.usecases.o0 o0VarT4;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.k kVar = this.y;
        long j3 = j2 & 3;
        in.swiggy.android.discovery.usecases.o0 o0Var = null;
        in.swiggy.android.discovery.usecases.q qVar = null;
        boolean zB = false;
        if (j3 != 0) {
            if (kVar != null) {
                o0VarT4 = kVar.t4();
                qVar = kVar.f42242d;
            } else {
                o0VarT4 = null;
            }
            zB = qVar != null ? qVar.b() : false;
            in.swiggy.android.discovery.usecases.o0 o0Var2 = o0VarT4;
            z = !zB;
            o0Var = o0Var2;
        } else {
            z = false;
        }
        if (j3 != 0) {
            if (this.w.m()) {
                ((androidx.databinding.z) this.w.b).N(225, kVar);
            }
            if (this.w.m()) {
                ((androidx.databinding.z) this.w.b).N(117, o0Var);
            }
            if (!this.w.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, zB);
            }
            if (this.x.m()) {
                ((androidx.databinding.z) this.x.b).N(225, kVar);
            }
            if (this.x.m()) {
                ((androidx.databinding.z) this.x.b).N(117, o0Var);
            }
            if (!this.x.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z);
            }
        }
        androidx.databinding.z zVar = (androidx.databinding.z) this.w.b;
        if (zVar != null) {
            zVar.h();
        }
        androidx.databinding.z zVar2 = (androidx.databinding.z) this.x.b;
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
            this.z = 2L;
        }
        C();
    }
}
