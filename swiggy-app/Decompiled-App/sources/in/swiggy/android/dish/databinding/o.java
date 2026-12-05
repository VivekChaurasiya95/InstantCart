package in.swiggy.android.dish.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends androidx.databinding.z {
    public static final androidx.work.impl.model.z A;
    public static final SparseIntArray B;
    public final androidx.compose.runtime.internal.b w;
    public final q x;
    public in.swiggy.android.dish.dishviewmodels.c0 y;
    public long z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(3);
        A = zVar;
        zVar.Q(0, new String[]{"item_dish_v4_info_dish_only"}, new int[]{2}, new int[]{in.swiggy.android.dish.h.item_dish_v4_info_dish_only});
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.viewStub1, 1);
    }

    public o(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, A, B);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        q qVar = (q) objArrX[2];
        super(1, view, gVar);
        this.w = bVar;
        this.x = qVar;
        this.z = -1L;
        frameLayout.setTag(null);
        bVar.f6555e = this;
        if (qVar != null) {
            qVar.f10148k = this;
        }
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
            this.z |= 1;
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
        this.y = (in.swiggy.android.dish.dishviewmodels.c0) obj;
        synchronized (this) {
            this.z |= 2;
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
        in.swiggy.android.dish.dishviewmodels.c0 c0Var = this.y;
        long j3 = j2 & 6;
        boolean z2 = false;
        if (j3 != 0) {
            z2 = c0Var != null ? c0Var.p1 : false;
            z = !z2;
        } else {
            z = false;
        }
        if (j3 != 0) {
            if (!this.w.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z2);
            }
            if (this.w.m()) {
                ((androidx.databinding.z) this.w.b).N(225, c0Var);
            }
            com.facebook.appevents.c.z0(this.x.f10142e, z);
            this.x.Z(c0Var);
        }
        this.x.h();
        androidx.databinding.z zVar = (androidx.databinding.z) this.w.b;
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
                return this.x.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 4L;
        }
        this.x.t();
        C();
    }
}
