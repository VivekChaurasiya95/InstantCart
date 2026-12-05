package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.view.SwiggyImageView;
import in.swiggy.android.view.SwiggyRecyclerView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final SwiggyImageView w;
    public final SwiggyRecyclerView x;
    public in.swiggy.android.mvvm.viewmodels.a y;
    public com.example.widget_inline_filters.databinding.b z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.cartChooseDeliveryAddress, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, B);
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        SwiggyRecyclerView swiggyRecyclerView = (SwiggyRecyclerView) objArrX[2];
        this.w = swiggyImageView;
        this.x = swiggyRecyclerView;
        this.A = -1L;
        swiggyImageView.setTag(null);
        linearLayout.setTag(null);
        swiggyRecyclerView.setTag(null);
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
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.mvvm.viewmodels.a aVar = (in.swiggy.android.mvvm.viewmodels.a) obj;
        R(1, aVar);
        this.y = aVar;
        synchronized (this) {
            this.A |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        androidx.databinding.q qVar;
        com.example.widget_inline_filters.databinding.b bVar;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.a aVar = this.y;
        boolean z = false;
        if ((15 & j2) != 0) {
            if ((j2 & 10) == 0 || aVar == null) {
                bVar = null;
            } else {
                bVar = this.z;
                if (bVar == null) {
                    bVar = new com.example.widget_inline_filters.databinding.b(3);
                    this.z = bVar;
                }
                bVar.b = aVar;
            }
            if ((j2 & 11) != 0) {
                ObservableBoolean observableBoolean = aVar != null ? aVar.F : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                }
            }
            if ((j2 & 14) != 0) {
                qVar = aVar != null ? aVar.G : null;
                T(2, qVar);
            } else {
                qVar = null;
            }
        } else {
            qVar = null;
            bVar = null;
        }
        long j3 = 8 & j2;
        HashMap map = j3 != 0 ? (HashMap) in.swiggy.android.commonapp.a.f31303g.getF87262a() : null;
        if ((10 & j2) != 0) {
            com.facebook.appevents.c.o0(this.w, bVar);
        }
        if ((11 & j2) != 0) {
            com.facebook.appevents.c.z0(this.x, z);
        }
        if ((j2 & 14) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, qVar);
        }
        if (j3 != 0) {
            com.facebook.appevents.c.n0(this.x, true);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.x, map, true, false, null, null, 0, 0, null, false, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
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
        C();
    }
}
