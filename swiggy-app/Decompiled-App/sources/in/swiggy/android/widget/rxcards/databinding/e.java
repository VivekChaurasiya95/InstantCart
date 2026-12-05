package in.swiggy.android.widget.rxcards.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends z {
    public static final androidx.work.impl.model.z B;
    public long A;
    public final ConstraintLayout w;
    public in.swiggy.android.widget.rxcards.viewmodels.a x;
    public final w y;
    public in.swiggy.android.splash_revamped.databinding.c z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(2);
        B = zVar;
        zVar.Q(0, new String[]{"search_restaurant_item_dls_wt_theme"}, new int[]{1}, new int[]{in.swiggy.android.widget.rxcards.f.search_restaurant_item_dls_wt_theme});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, B, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = constraintLayout;
        this.A = -1L;
        constraintLayout.setTag(null);
        w wVar = (w) objArrX[1];
        this.y = wVar;
        if (wVar != null) {
            wVar.f10148k = this;
        }
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.x = (in.swiggy.android.widget.rxcards.viewmodels.a) obj;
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
        in.swiggy.android.splash_revamped.databinding.c cVar;
        int iF;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.a aVar = this.x;
        long j3 = j2 & 3;
        Integer num = null;
        if (j3 != 0) {
            if (aVar != null) {
                in.swiggy.android.splash_revamped.databinding.c cVar2 = this.z;
                if (cVar2 == null) {
                    cVar2 = new in.swiggy.android.splash_revamped.databinding.c(18);
                    this.z = cVar2;
                }
                cVar2.b = aVar;
                cVar = cVar2;
                num = aVar.F2;
            } else {
                cVar = null;
            }
            iF = z.F(num);
        } else {
            cVar = null;
            iF = 0;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.l0(this.w, iF);
            com.facebook.appevents.c.o0(this.w, cVar);
            this.y.Z(aVar);
        }
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.A != 0) {
                    return true;
                }
                return this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 2L;
        }
        this.y.t();
        C();
    }
}
