package in.swiggy.android.imOverlay.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.imOverlay.multivariant.viewmodel.s;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends z {
    public static final androidx.work.impl.model.z B;
    public static final SparseIntArray C;
    public long A;
    public final View w;
    public final c x;
    public final in.swiggy.android.instamart_widgets.databinding.g y;
    public s z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(4);
        B = zVar;
        zVar.Q(0, new String[]{"item_detail_strip", "im_pdp_price_header_layout"}, new int[]{1, 2}, new int[]{in.swiggy.android.imOverlay.f.item_detail_strip, in.swiggy.android.instamart_widgets.f.im_pdp_price_header_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imOverlay.e.divider, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, B, C);
        View view2 = (View) objArrX[3];
        c cVar = (c) objArrX[1];
        in.swiggy.android.instamart_widgets.databinding.g gVar2 = (in.swiggy.android.instamart_widgets.databinding.g) objArrX[2];
        this.w = view2;
        this.x = cVar;
        this.y = gVar2;
        this.A = -1L;
        if (cVar != null) {
            cVar.f10148k = this;
        }
        ((LinearLayout) objArrX[0]).setTag(null);
        if (gVar2 != null) {
            gVar2.f10148k = this;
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
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (s) obj;
        synchronized (this) {
            this.A |= 4;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        in.swiggy.android.instamart_widgets.multivariant.viewmodel.h hVar;
        in.swiggy.android.imOverlay.multivariant.viewmodel.c cVar;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        s sVar = this.z;
        long j3 = 12 & j2;
        if (j3 == 0 || sVar == null) {
            hVar = null;
            cVar = null;
        } else {
            hVar = (in.swiggy.android.instamart_widgets.multivariant.viewmodel.h) sVar.N.getF87262a();
            cVar = (in.swiggy.android.imOverlay.multivariant.viewmodel.c) sVar.K.getF87262a();
        }
        if ((j2 & 8) != 0) {
            this.x.Z(true);
        }
        if (j3 != 0) {
            this.x.a0(cVar);
            this.y.Z(hVar);
        }
        this.x.h();
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.A != 0) {
                    return true;
                }
                return this.x.p() || this.y.p();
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
        this.x.t();
        this.y.t();
        C();
    }
}
