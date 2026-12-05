package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.databinding.ObservableInt;
import in.swiggy.android.view.SwiggyRecyclerView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class y1 extends androidx.databinding.z {
    public final SwiggyRecyclerView w;
    public in.swiggy.android.locationhalfcard.pageviewmodels.c x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        SwiggyRecyclerView swiggyRecyclerView = (SwiggyRecyclerView) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = swiggyRecyclerView;
        this.y = -1L;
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
                this.y |= 1;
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
            this.y |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.x = (in.swiggy.android.locationhalfcard.pageviewmodels.c) obj;
        synchronized (this) {
            this.y |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003d A[PHI: r11
  0x003d: PHI (r11v1 int) = (r11v0 int), (r11v3 int) binds: [B:7:0x0017, B:17:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        androidx.databinding.q qVar;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.locationhalfcard.pageviewmodels.c cVar = this.x;
        int i2 = 0;
        if ((15 & j2) == 0) {
            qVar = null;
        } else {
            if ((j2 & 13) != 0) {
                ObservableInt observableInt = cVar != null ? cVar.x : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                }
            }
            if ((j2 & 14) != 0) {
                qVar = cVar != null ? cVar.w : null;
                T(1, qVar);
            } else {
                qVar = null;
            }
        }
        long j3 = 8 & j2;
        HashMap map = j3 != 0 ? (HashMap) in.swiggy.android.commonapp.a.f31305i.getF87262a() : null;
        if (j3 != 0) {
            in.swiggy.android.g.a(this.w);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.w, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((13 & j2) != 0) {
            kotlin.jvm.internal.m.X(this.w, i2);
        }
        if ((j2 & 14) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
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
            this.y = 8L;
        }
        C();
    }
}
