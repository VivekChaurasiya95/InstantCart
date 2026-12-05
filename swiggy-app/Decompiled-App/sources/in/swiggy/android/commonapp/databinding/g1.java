package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableField;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;

/* JADX INFO: loaded from: classes4.dex */
public final class g1 extends androidx.databinding.z {
    public final CroutonView w;
    public in.swiggy.android.dodineoutwidgets.viewmodels.h x;
    public final FrameLayout y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        CroutonView croutonView = (CroutonView) objArrX[1];
        this.w = croutonView;
        this.z = -1L;
        croutonView.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.y = frameLayout;
        frameLayout.setTag(null);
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
            this.z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.x = (in.swiggy.android.dodineoutwidgets.viewmodels.h) obj;
        synchronized (this) {
            this.z |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.h hVar = this.x;
        long j3 = 7 & j2;
        in.swiggy.dls.componentkit.basecrouton.models.i iVar = null;
        if (j3 != 0) {
            ObservableField observableField = hVar != null ? hVar.p : null;
            R(0, observableField);
            if (observableField != null) {
                iVar = (in.swiggy.dls.componentkit.basecrouton.models.i) observableField.e();
            }
        }
        if ((j2 & 4) != 0) {
            in.swiggy.android.utils.m.j(this.w);
            FrameLayout frameLayout = this.y;
            in.swiggy.android.utils.m.k(frameLayout, com.bumptech.glide.e.q(frameLayout.getContext(), in.swiggy.dls.componentkit.f.dls_ck_crouton_container_bg_dineout));
        }
        if (j3 != 0) {
            this.w.setDataModel(iVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 4L;
        }
        C();
    }
}
