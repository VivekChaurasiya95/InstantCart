package in.swiggy.android.foodcart.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.foodcart.i;
import in.swiggy.android.foodcart.j;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z {
    public static final androidx.work.impl.model.z B;
    public static final SparseIntArray C;
    public long A;
    public final ConstraintLayout w;
    public final c x;
    public final FrameLayout y;
    public in.swiggy.android.foodcart.viewmodels.b z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(3);
        B = zVar;
        zVar.Q(0, new String[]{"menulet"}, new int[]{1}, new int[]{j.menulet});
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(i.viewCartActivityContainer, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, B, C);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        c cVar = (c) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[2];
        this.w = constraintLayout;
        this.x = cVar;
        this.y = frameLayout;
        this.A = -1L;
        constraintLayout.setTag(null);
        if (cVar != null) {
            cVar.f10148k = this;
        }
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
                this.A |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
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
            this.A |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.foodcart.viewmodels.b bVar = (in.swiggy.android.foodcart.viewmodels.b) obj;
        R(0, bVar);
        this.z = bVar;
        synchronized (this) {
            this.A |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.foodcart.viewmodels.b bVar = this.z;
        long j3 = j2 & 11;
        int i2 = 0;
        if (j3 != 0) {
            ObservableBoolean observableBoolean = bVar != null ? bVar.H : null;
            R(1, observableBoolean);
            boolean z = observableBoolean != null ? observableBoolean.b : false;
            if (j3 != 0) {
                j2 |= z ? 32L : 16L;
            }
            if (!z) {
                i2 = 4;
            }
        }
        if ((9 & j2) != 0) {
            this.x.Z(bVar);
        }
        if ((j2 & 11) != 0) {
            m.d(this.x.f10142e, i2);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.A != 0) {
                    return true;
                }
                return this.x.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 8L;
        }
        this.x.t();
        C();
    }
}
