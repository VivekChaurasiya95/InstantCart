package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.imagecard.ImageCard;

/* JADX INFO: loaded from: classes4.dex */
public final class n3 extends m3 {
    public static final androidx.work.impl.model.z C;
    public long B;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(3);
        C = zVar;
        zVar.Q(0, new String[]{"dbb_popup_text"}, new int[]{2}, new int[]{in.swiggy.android.commonapp.i.dbb_popup_text});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public n3(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, C, null);
        super(gVar, view, (l0) objArrX[2], (ImageCard) objArrX[1], (LinearLayoutCompat) objArrX[0]);
        this.B = -1L;
        l0 l0Var = this.w;
        if (l0Var != null) {
            l0Var.f10148k = this;
        }
        this.x.setTag(null);
        this.y.setTag(null);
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
                this.B |= 1;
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
            this.B |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.feature.dbbpopup.view.viewmodel.i) obj);
        return true;
    }

    @Override // in.swiggy.android.commonapp.databinding.m3
    public final void Z(in.swiggy.android.feature.dbbpopup.view.viewmodel.i iVar) {
        this.z = iVar;
        synchronized (this) {
            this.B |= 4;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        in.swiggy.android.dls.imageloading.h hVar;
        in.swiggy.android.dls.imageloading.g gVar;
        in.swiggy.android.dls.bottomhalfcards.c cVar;
        String str;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.feature.dbbpopup.view.viewmodel.i iVar = this.z;
        long j3 = 13 & j2;
        int i2 = 0;
        String str2 = null;
        if (j3 != 0) {
            if ((j2 & 12) == 0 || iVar == null) {
                str = null;
                hVar = null;
                gVar = null;
                cVar = null;
            } else {
                str = iVar.w;
                hVar = iVar.x;
                gVar = iVar.y;
                cVar = iVar.v;
            }
            ObservableInt observableInt = iVar != null ? iVar.z : null;
            R(0, observableInt);
            i2 = observableInt != null ? observableInt.b : 0;
            str2 = str;
        } else {
            hVar = null;
            gVar = null;
            cVar = null;
        }
        if ((j2 & 12) != 0) {
            this.w.Z(iVar);
            in.swiggy.android.instamart_widgets.di.a.u(this.x, gVar, hVar, str2);
            this.y.setOnTouchListener(cVar);
        }
        if (j3 != 0) {
            kotlin.jvm.internal.m.d(this.x, i2);
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.B != 0) {
                    return true;
                }
                return this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 8L;
        }
        this.w.t();
        C();
    }
}
