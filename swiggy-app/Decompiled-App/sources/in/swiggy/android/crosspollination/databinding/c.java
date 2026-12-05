package in.swiggy.android.crosspollination.databinding;

import android.view.View;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.crosspollination.feature.productexpiryalert.view.ProductExpiryAlert;
import in.swiggy.android.track.v4.viewmodels.p;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends z {
    public p w;
    public final ProductExpiryAlert x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 1, null, null);
        this.y = -1L;
        ProductExpiryAlert productExpiryAlert = (ProductExpiryAlert) objArrX[0];
        this.x = productExpiryAlert;
        productExpiryAlert.setTag(null);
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
        if (126 != i2) {
            return false;
        }
        Z((p) obj);
        return true;
    }

    public final void Z(p pVar) {
        this.w = pVar;
        synchronized (this) {
            this.y |= 2;
        }
        c(126);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        p pVar = this.w;
        long j3 = j2 & 7;
        in.swiggy.android.crosspollination.feature.productexpiryalert.datamodel.a aVar = null;
        if (j3 != 0) {
            ObservableField observableField = pVar != null ? pVar.Z2 : null;
            R(0, observableField);
            if (observableField != null) {
                aVar = (in.swiggy.android.crosspollination.feature.productexpiryalert.datamodel.a) observableField.e();
            }
        }
        if (j3 != 0) {
            ProductExpiryAlert productExpiryAlert = this.x;
            productExpiryAlert.getClass();
            if (aVar != null) {
                productExpiryAlert.setDataModel(aVar);
                return;
            }
            productExpiryAlert.setVisibility(8);
            in.swiggy.android.crosspollination.feature.productexpiryalert.viewmodel.c cVar = productExpiryAlert.b;
            if (cVar != null) {
                cVar.f39194i = true;
            }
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
