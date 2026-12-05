package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class l7 extends androidx.databinding.z {
    public static final SparseIntArray A;
    public final ConstraintLayout w;
    public in.swiggy.android.feature.search.e0 x;
    public com.example.widget_inline_filters.databinding.b y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.tick_icon, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.crouton_primary_text, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, A);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        this.w = constraintLayout;
        this.z = -1L;
        constraintLayout.setTag(null);
        ((FrameLayout) objArrX[0]).setTag(null);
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
        this.x = (in.swiggy.android.feature.search.e0) obj;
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
        com.example.widget_inline_filters.databinding.b bVar;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.feature.search.e0 e0Var = this.x;
        long j3 = j2 & 3;
        if (j3 == 0 || e0Var == null) {
            bVar = null;
        } else {
            bVar = this.y;
            if (bVar == null) {
                bVar = new com.example.widget_inline_filters.databinding.b(19);
                this.y = bVar;
            }
            bVar.b = e0Var;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.o0(this.w, bVar);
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
