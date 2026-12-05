package in.swiggy.android.food.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.food.pageviewmodels.y;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends z {
    public static final androidx.work.impl.model.z C;
    public final r A;
    public long B;
    public final FrameLayout w;
    public y x;
    public in.swiggy.android.feature.landing.viewmodel.m y;
    public Boolean z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(2);
        C = zVar;
        zVar.Q(0, new String[]{"pathway_unavailable"}, new int[]{1}, new int[]{in.swiggy.android.food.e.pathway_unavailable});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, C, null);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.w = frameLayout;
        this.B = -1L;
        r rVar = (r) objArrX[1];
        this.A = rVar;
        if (rVar != null) {
            rVar.f10148k = this;
        }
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
            this.B |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (109 == i2) {
            this.z = (Boolean) obj;
            synchronized (this) {
                this.B |= 2;
            }
            c(109);
            C();
            return true;
        }
        if (225 == i2) {
            in.swiggy.android.feature.landing.viewmodel.m mVar = (in.swiggy.android.feature.landing.viewmodel.m) obj;
            R(0, mVar);
            this.y = mVar;
            synchronized (this) {
                this.B |= 1;
            }
            c(225);
            C();
            return true;
        }
        if (64 != i2) {
            return false;
        }
        this.x = (y) obj;
        synchronized (this) {
            this.B |= 4;
        }
        c(64);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        Boolean bool = this.z;
        in.swiggy.android.feature.landing.viewmodel.m mVar = this.y;
        y yVar = this.x;
        long j3 = j2 & 10;
        int i2 = 0;
        if (j3 != 0) {
            boolean zG = z.G(bool);
            if (j3 != 0) {
                j2 |= zG ? 32L : 16L;
            }
            if (!zG) {
                i2 = 8;
            }
        }
        long j4 = 9 & j2;
        long j5 = 12 & j2;
        if ((j2 & 10) != 0) {
            this.A.a0(bool);
            kotlin.jvm.internal.m.d(this.w, i2);
        }
        if (j5 != 0) {
            this.A.Z(yVar);
        }
        if (j4 != 0) {
            this.A.c0(mVar);
        }
        this.A.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.B != 0) {
                    return true;
                }
                return this.A.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 8L;
        }
        this.A.t();
        C();
    }
}
