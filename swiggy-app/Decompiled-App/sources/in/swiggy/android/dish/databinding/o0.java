package in.swiggy.android.dish.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes6.dex */
public final class o0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z E;
    public final r0 A;
    public final r0 B;
    public in.swiggy.android.dish.search.c C;
    public long D;
    public final r0 w;
    public final r0 x;
    public final r0 y;
    public final r0 z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(7);
        E = zVar;
        int i2 = in.swiggy.android.dish.h.menu_pre_search_item;
        zVar.Q(0, new String[]{"menu_pre_search_item", "menu_pre_search_item", "menu_pre_search_item", "menu_pre_search_item", "menu_pre_search_item", "menu_pre_search_item"}, new int[]{1, 2, 3, 4, 5, 6}, new int[]{i2, i2, i2, i2, i2, i2});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, E, null);
        r0 r0Var = (r0) objArrX[1];
        r0 r0Var2 = (r0) objArrX[4];
        r0 r0Var3 = (r0) objArrX[3];
        r0 r0Var4 = (r0) objArrX[6];
        r0 r0Var5 = (r0) objArrX[2];
        r0 r0Var6 = (r0) objArrX[5];
        this.w = r0Var;
        this.x = r0Var2;
        this.y = r0Var3;
        this.z = r0Var4;
        this.A = r0Var5;
        this.B = r0Var6;
        this.D = -1L;
        if (r0Var != null) {
            r0Var.f10148k = this;
        }
        if (r0Var2 != null) {
            r0Var2.f10148k = this;
        }
        if (r0Var3 != null) {
            r0Var3.f10148k = this;
        }
        if (r0Var4 != null) {
            r0Var4.f10148k = this;
        }
        if (r0Var5 != null) {
            r0Var5.f10148k = this;
        }
        if (r0Var6 != null) {
            r0Var6.f10148k = this;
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
                this.D |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.D |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.C = (in.swiggy.android.dish.search.c) obj;
        synchronized (this) {
            this.D |= 64;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        in.swiggy.android.dish.search.b bVar;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        in.swiggy.android.dish.search.b bVar2;
        in.swiggy.android.dish.search.b bVar3;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.dish.search.c cVar = this.C;
        long j3 = j2 & 192;
        in.swiggy.android.dish.search.b bVar4 = null;
        boolean z3 = false;
        if (j3 != 0) {
            if (cVar != null) {
                bVar4 = cVar.f43820g;
                int i4 = cVar.f43822i;
                bVar3 = cVar.f43818e;
                i3 = cVar.f43821h;
                bVar = cVar.f43819f;
                boolean z4 = cVar.f43817d;
                i2 = i4;
                z3 = z4;
            } else {
                bVar3 = null;
                bVar = null;
                i2 = 0;
                i3 = 0;
            }
            z2 = !z3;
            boolean z5 = z3;
            bVar2 = bVar4;
            bVar4 = bVar3;
            z = z5;
        } else {
            bVar = null;
            z = false;
            i2 = 0;
            i3 = 0;
            z2 = false;
            bVar2 = null;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0(this.w.f10142e, z);
            this.w.Z(i2);
            this.w.a0(i2);
            this.w.c0(bVar4);
            com.facebook.appevents.c.z0(this.x.f10142e, z2);
            this.x.Z(i3);
            this.x.a0(i3);
            this.x.c0(bVar4);
            com.facebook.appevents.c.z0(this.y.f10142e, z);
            this.y.Z(i3);
            this.y.a0(i3);
            this.y.c0(bVar2);
            com.facebook.appevents.c.z0(this.z.f10142e, z2);
            this.z.Z(i3);
            this.z.a0(i3);
            this.z.c0(bVar2);
            com.facebook.appevents.c.z0(this.A.f10142e, z);
            this.A.Z(i3);
            this.A.a0(i3);
            this.A.c0(bVar);
            com.facebook.appevents.c.z0(this.B.f10142e, z2);
            this.B.Z(i2);
            this.B.a0(i2);
            this.B.c0(bVar);
        }
        this.w.h();
        this.A.h();
        this.y.h();
        this.x.h();
        this.B.h();
        this.z.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.D != 0) {
                    return true;
                }
                return this.w.p() || this.A.p() || this.y.p() || this.x.p() || this.B.p() || this.z.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 128L;
        }
        this.w.t();
        this.A.t();
        this.y.t();
        this.x.t();
        this.B.t();
        this.z.t();
        C();
    }
}
