package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends androidx.databinding.z {
    public static final SparseIntArray A;
    public in.swiggy.android.dash.tracking.bottomsheet.a w;
    public final Button x;
    public com.example.widget_inline_filters.databinding.b y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.title, 2);
        sparseIntArray.put(in.swiggy.android.dash.h.batchingCalloutsContainer, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, A);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.z = -1L;
        Button button = (Button) objArrX[1];
        this.x = button;
        button.setTag(null);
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
        this.w = (in.swiggy.android.dash.tracking.bottomsheet.a) obj;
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
        in.swiggy.android.dash.tracking.bottomsheet.a aVar = this.w;
        long j3 = j2 & 3;
        if (j3 == 0 || aVar == null) {
            bVar = null;
        } else {
            bVar = this.y;
            if (bVar == null) {
                bVar = new com.example.widget_inline_filters.databinding.b(24);
                this.y = bVar;
            }
            bVar.b = aVar;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.o0(this.x, bVar);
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
