package in.swiggy.dls.dodigitalmenu.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends z {
    public static final androidx.work.impl.model.z B;
    public long A;
    public final FrameLayout w;
    public final s x;
    public final l y;
    public in.swiggy.android.dodigitalmenu.viewmodel.l z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(4);
        B = zVar;
        zVar.Q(0, new String[]{"layout_digital_menu_shimmer", "layout_lda_consent_overlay"}, new int[]{2, 3}, new int[]{in.swiggy.dls.dodigitalmenu.d.layout_digital_menu_shimmer, in.swiggy.dls.dodigitalmenu.d.layout_lda_consent_overlay});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, B, null);
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        s sVar = (s) objArrX[3];
        l lVar = (l) objArrX[2];
        this.w = frameLayout;
        this.x = sVar;
        this.y = lVar;
        this.A = -1L;
        frameLayout.setTag(null);
        if (sVar != null) {
            sVar.f10148k = this;
        }
        ((ConstraintLayout) objArrX[0]).setTag(null);
        if (lVar != null) {
            lVar.f10148k = this;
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
        this.y.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.dodigitalmenu.viewmodel.l) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dodigitalmenu.viewmodel.l lVar) {
        this.z = lVar;
        synchronized (this) {
            this.A |= 8;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        int i3;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.dodigitalmenu.viewmodel.l lVar = this.z;
        long j3 = j2 & 25;
        in.swiggy.android.dodigitalmenu.lda.d dVar = null;
        if (j3 != 0) {
            ObservableBoolean observableBoolean = lVar != null ? lVar.f46440h : null;
            R(0, observableBoolean);
            boolean z = observableBoolean != null ? observableBoolean.b : false;
            if (j3 != 0) {
                j2 |= z ? 320L : 160L;
            }
            i3 = z ? 0 : 8;
            i2 = z ? 8 : 0;
            if ((j2 & 24) != 0 && lVar != null) {
                dVar = lVar.f46438f;
            }
        } else {
            i2 = 0;
            i3 = 0;
        }
        if ((25 & j2) != 0) {
            kotlin.jvm.internal.m.d(this.w, i2);
            kotlin.jvm.internal.m.d(this.y.f10142e, i3);
        }
        if ((16 & j2) != 0) {
            u.f(this.w, false, true);
        }
        if ((j2 & 24) != 0) {
            this.x.Z(dVar);
            this.y.Z(lVar);
        }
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
                return this.y.p() || this.x.p();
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
        this.y.t();
        this.x.t();
        C();
    }
}
