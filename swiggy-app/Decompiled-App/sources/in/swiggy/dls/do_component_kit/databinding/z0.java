package in.swiggy.dls.do_component_kit.databinding;

import android.view.View;
import in.swiggy.dls.do_component_kit.offerwidget.v2.OfferTabLayoutV2;

/* JADX INFO: loaded from: classes8.dex */
public final class z0 extends androidx.databinding.z {
    public final View w;
    public final OfferTabLayoutV2 x;
    public long y;

    /* JADX WARN: Illegal instructions before constructor call */
    public z0(androidx.databinding.g gVar, View[] viewArr) {
        Object[] objArrY = androidx.databinding.z.y(gVar, viewArr, 2, null, null);
        View view = viewArr[0];
        View view2 = (View) objArrY[1];
        OfferTabLayoutV2 offerTabLayoutV2 = (OfferTabLayoutV2) objArrY[0];
        super(0, view, gVar);
        this.w = view2;
        this.x = offerTabLayoutV2;
        this.y = -1L;
        view2.setTag(null);
        offerTabLayoutV2.setTag(null);
        L(viewArr);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.y = 0L;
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
            this.y = 1L;
        }
        C();
    }
}
