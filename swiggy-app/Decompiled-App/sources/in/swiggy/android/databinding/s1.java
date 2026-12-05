package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class s1 extends androidx.databinding.z {
    public static final SparseIntArray z;
    public in.swiggy.android.searchcommons.error.a w;
    public final ConstraintLayout x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.imageView, 1);
        sparseIntArray.put(in.swiggy.android.s.title, 2);
        sparseIntArray.put(in.swiggy.android.s.subtitle, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, z);
        this.y = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.x = constraintLayout;
        constraintLayout.setTag(null);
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
        this.w = (in.swiggy.android.searchcommons.error.a) obj;
        synchronized (this) {
            this.y |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.searchcommons.error.a aVar = this.w;
        long j3 = 3 & j2;
        int i2 = (j3 == 0 || aVar == null) ? 0 : aVar.f63495d;
        if (j3 != 0) {
            kotlin.jvm.internal.m.e0(this.x, i2);
        }
        if ((j2 & 2) != 0) {
            com.facebook.appevents.c.Q(this.x, true);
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
            this.y = 2L;
        }
        C();
    }
}
