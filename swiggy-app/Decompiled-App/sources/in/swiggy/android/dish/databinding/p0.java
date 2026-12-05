package in.swiggy.android.dish.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes6.dex */
public final class p0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z B;
    public long A;
    public final r0 w;
    public final r0 x;
    public final r0 y;
    public in.swiggy.android.dish.search.d z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(4);
        B = zVar;
        int i2 = in.swiggy.android.dish.h.menu_pre_search_item;
        zVar.Q(0, new String[]{"menu_pre_search_item", "menu_pre_search_item", "menu_pre_search_item"}, new int[]{1, 2, 3}, new int[]{i2, i2, i2});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, B, null);
        r0 r0Var = (r0) objArrX[1];
        r0 r0Var2 = (r0) objArrX[3];
        r0 r0Var3 = (r0) objArrX[2];
        this.w = r0Var;
        this.x = r0Var2;
        this.y = r0Var3;
        this.A = -1L;
        if (r0Var != null) {
            r0Var.f10148k = this;
        }
        if (r0Var2 != null) {
            r0Var2.f10148k = this;
        }
        if (r0Var3 != null) {
            r0Var3.f10148k = this;
        }
        ((ConstraintLayout) objArrX[0]).setTag(null);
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
        this.w.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.dish.search.d) obj;
        synchronized (this) {
            this.A |= 8;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        in.swiggy.android.dish.search.b bVar;
        int iIntValue;
        in.swiggy.android.dish.search.b bVar2;
        in.swiggy.android.dish.search.b bVar3;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.dish.search.d dVar = this.z;
        long j3 = j2 & 24;
        if (j3 == 0 || dVar == null) {
            bVar = null;
            iIntValue = 0;
            bVar2 = null;
            bVar3 = null;
        } else {
            bVar = dVar.f43827h;
            iIntValue = ((Number) dVar.f43828i.getF87262a()).intValue();
            bVar2 = dVar.f43826g;
            bVar3 = dVar.f43825f;
        }
        if (j3 != 0) {
            this.w.Z(iIntValue);
            this.w.a0(iIntValue);
            this.w.c0(bVar3);
            this.x.Z(iIntValue);
            this.x.a0(iIntValue);
            this.x.c0(bVar);
            this.y.Z(iIntValue);
            this.y.a0(iIntValue);
            this.y.c0(bVar2);
        }
        this.w.h();
        this.y.h();
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.A != 0) {
                    return true;
                }
                return this.w.p() || this.y.p() || this.x.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 16L;
        }
        this.w.t();
        this.y.t();
        this.x.t();
        C();
    }
}
