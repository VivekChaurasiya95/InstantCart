package in.swiggy.android.mxn.databinding;

import android.view.View;
import androidx.databinding.ObservableField;
import in.swiggy.dls.componentkit.ads.ui.NativeAdsView;

/* JADX INFO: loaded from: classes6.dex */
public final class j1 extends androidx.databinding.z {
    public in.swiggy.android.mxn.grid.viewmodels.d w;
    public final NativeAdsView x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 1, null, null);
        this.y = -1L;
        NativeAdsView nativeAdsView = (NativeAdsView) objArrX[0];
        this.x = nativeAdsView;
        nativeAdsView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mxn.grid.viewmodels.d) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.grid.viewmodels.d dVar) {
        this.w = dVar;
        synchronized (this) {
            this.y |= 2;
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
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.mxn.grid.viewmodels.d dVar = this.w;
        long j3 = 7 & j2;
        in.swiggy.dls.componentkit.ads.ui.a aVar = null;
        int i4 = 0;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || dVar == null) {
                i2 = 0;
                i3 = 0;
            } else {
                i2 = dVar.f59553l;
                i3 = dVar.f59552k;
            }
            ObservableField observableField = dVar != null ? dVar.u : null;
            R(0, observableField);
            aVar = observableField != null ? (in.swiggy.dls.componentkit.ads.ui.a) observableField.e() : null;
            i4 = i3;
        } else {
            i2 = 0;
        }
        if ((j2 & 6) != 0) {
            kotlin.jvm.internal.m.k0(i4, this.x);
            kotlin.jvm.internal.m.c0(i2, this.x);
        }
        if (j3 != 0) {
            this.x.setDataModel(aVar);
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
            this.y = 4L;
        }
        C();
    }
}
