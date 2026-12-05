package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class v1 extends t1 {
    public static final SparseIntArray E;
    public final FrameLayout B;
    public u1 C;
    public long D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.image_view, 1);
        sparseIntArray.put(in.swiggy.android.commonapp.h.video_view, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.lottie_view, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.container, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public v1(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, E);
        super(gVar, view, (FrameLayout) objArrX[4], new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]), new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]), new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]));
        this.D = -1L;
        this.x.f6555e = this;
        this.y.f6555e = this;
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.B = frameLayout;
        frameLayout.setTag(null);
        this.z.f6555e = this;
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
        a0((in.swiggy.android.mvvm.viewmodels.dynamicWidget.a) obj);
        return true;
    }

    @Override // in.swiggy.android.commonapp.databinding.t1
    public final void a0(in.swiggy.android.mvvm.viewmodels.dynamicWidget.a aVar) {
        this.A = aVar;
        synchronized (this) {
            this.D |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        u1 u1Var;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.dynamicWidget.a aVar = this.A;
        long j3 = 3 & j2;
        if (j3 == 0 || aVar == null) {
            u1Var = null;
        } else {
            u1Var = this.C;
            if (u1Var == null) {
                u1Var = new u1(0);
                this.C = u1Var;
            }
            u1Var.b = aVar;
        }
        if (j3 != 0) {
            if (this.x.m()) {
                ((androidx.databinding.z) this.x.b).N(225, aVar);
            }
            if (this.y.m()) {
                ((androidx.databinding.z) this.y.b).N(225, aVar);
            }
            com.facebook.appevents.c.o0(this.B, u1Var);
            if (this.z.m()) {
                ((androidx.databinding.z) this.z.b).N(225, aVar);
            }
        }
        if ((j2 & 2) != 0) {
            kotlin.jvm.internal.u.f(this.B, false, true);
        }
        androidx.databinding.z zVar = (androidx.databinding.z) this.x.b;
        if (zVar != null) {
            zVar.h();
        }
        androidx.databinding.z zVar2 = (androidx.databinding.z) this.y.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        androidx.databinding.z zVar3 = (androidx.databinding.z) this.z.b;
        if (zVar3 != null) {
            zVar3.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 2L;
        }
        C();
    }
}
