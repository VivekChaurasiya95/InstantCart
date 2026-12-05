package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.view.snowfall.SnowfallView;

/* JADX INFO: loaded from: classes4.dex */
public final class s6 extends androidx.databinding.z {
    public final SnowfallView w;
    public in.swiggy.android.mvvm.home.viewmodel.w x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        SnowfallView snowfallView = (SnowfallView) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = snowfallView;
        this.y = -1L;
        snowfallView.setTag(null);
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
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 2;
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
            this.y |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.mvvm.home.viewmodel.w wVar = (in.swiggy.android.mvvm.home.viewmodel.w) obj;
        R(1, wVar);
        this.x = wVar;
        synchronized (this) {
            this.y |= 2;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    /* JADX WARN: Code duplicated, block: B:27:0x0047  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        boolean z2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.mvvm.home.viewmodel.w wVar = this.x;
        if ((15 & j2) != 0) {
            in.swiggy.android.view.snowfall.d dVarS5 = wVar != null ? wVar.s5() : null;
            if ((j2 & 11) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean = dVarS5 != null ? dVarS5.f68335g : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & 14) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean2 = dVarS5 != null ? dVarS5.f68334f : null;
                R(2, observableBoolean2);
                if (observableBoolean2 != null) {
                    z = observableBoolean2.b;
                } else {
                    z = false;
                }
            }
        } else {
            z = false;
            z2 = false;
        }
        if ((11 & j2) != 0) {
            SnowfallView snowfallView = this.w;
            float[] fArr = in.swiggy.android.mvvm.bindingadapters.d.f57529a;
            snowfallView.getClass();
            if (z2) {
                snowfallView.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(1000L).withEndAction(new in.swiggy.android.mvvm.bindingadapters.c(snowfallView, 0)).start();
            }
        }
        if ((j2 & 14) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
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
