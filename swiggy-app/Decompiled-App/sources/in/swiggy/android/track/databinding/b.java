package in.swiggy.android.track.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends androidx.databinding.z {
    public static final androidx.work.impl.model.z C;
    public in.swiggy.android.splash_revamped.databinding.c A;
    public long B;
    public final l w;
    public final DlsTextView x;
    public in.swiggy.android.track.v4.viewmodels.widgetvm.c y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(4);
        C = zVar;
        zVar.Q(0, new String[]{"item_images_layout"}, new int[]{3}, new int[]{in.swiggy.android.track.k.item_images_layout});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, C, null);
        l lVar = (l) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = lVar;
        this.x = dlsTextView;
        this.B = -1L;
        if (lVar != null) {
            lVar.f10148k = this;
        }
        ((ConstraintLayout) objArrX[0]).setTag(null);
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        this.z = dlsTextView2;
        dlsTextView2.setTag(null);
        dlsTextView.setTag(null);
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
            this.B |= 1;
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
        Z((in.swiggy.android.track.v4.viewmodels.widgetvm.c) obj);
        return true;
    }

    public final void Z(in.swiggy.android.track.v4.viewmodels.widgetvm.c cVar) {
        this.y = cVar;
        synchronized (this) {
            this.B |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        in.swiggy.android.dls.span.e eVar;
        in.swiggy.android.dls.span.e eVar2;
        in.swiggy.android.splash_revamped.databinding.c cVar;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.widgetvm.c cVar2 = this.y;
        long j3 = j2 & 6;
        if (j3 == 0 || cVar2 == null) {
            eVar = null;
            eVar2 = null;
            cVar = null;
        } else {
            eVar = cVar2.f67667m;
            eVar2 = cVar2.f67666l;
            cVar = this.A;
            if (cVar == null) {
                cVar = new in.swiggy.android.splash_revamped.databinding.c(2);
                this.A = cVar;
            }
            cVar.b = cVar2;
        }
        if (j3 != 0) {
            this.w.Z(cVar2);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.z, eVar2);
            com.facebook.appevents.c.o0(this.x, cVar);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.x, eVar);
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
            this.B = 4L;
        }
        this.w.t();
        C();
    }
}
