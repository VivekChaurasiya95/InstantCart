package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends androidx.databinding.z {
    public static final androidx.work.impl.model.z A;
    public final a0 w;
    public final b0 x;
    public in.swiggy.android.feature.collection.viewmodel.b y;
    public long z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(3);
        A = zVar;
        zVar.Q(0, new String[]{"collection_masthead_with_image", "collection_masthead_with_image_and_text"}, new int[]{1, 2}, new int[]{in.swiggy.android.commonapp.i.collection_masthead_with_image, in.swiggy.android.commonapp.i.collection_masthead_with_image_and_text});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, A, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        a0 a0Var = (a0) objArrX[2];
        b0 b0Var = (b0) objArrX[1];
        this.w = a0Var;
        this.x = b0Var;
        this.z = -1L;
        constraintLayout.setTag(null);
        if (a0Var != null) {
            a0Var.f10148k = this;
        }
        if (b0Var != null) {
            b0Var.f10148k = this;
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
        this.x.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (in.swiggy.android.feature.collection.viewmodel.b) obj;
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
        int i2;
        int i3;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.feature.collection.viewmodel.b bVar = this.y;
        long j3 = j2 & 12;
        if (j3 == 0 || bVar == null) {
            i2 = 0;
            i3 = 0;
        } else {
            i2 = bVar.f48257h;
            i3 = bVar.f48256g;
        }
        if (j3 != 0) {
            this.w.Z(bVar);
            kotlin.jvm.internal.m.d(this.w.f10142e, i3);
            this.x.Z(bVar);
            kotlin.jvm.internal.m.d(this.x.f10142e, i2);
        }
        this.x.h();
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.z != 0) {
                    return true;
                }
                return this.x.p() || this.w.p();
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
        this.x.t();
        this.w.t();
        C();
    }
}
