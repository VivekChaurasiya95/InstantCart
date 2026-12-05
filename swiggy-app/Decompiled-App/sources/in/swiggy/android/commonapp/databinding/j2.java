package in.swiggy.android.commonapp.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;

/* JADX INFO: loaded from: classes4.dex */
public final class j2 extends androidx.databinding.z {
    public final CroutonView w;
    public in.swiggy.android.mvvm.home.viewmodel.w x;
    public final FrameLayout y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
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
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 2;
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
            this.z |= 4;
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
            this.z |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        Drawable drawableQ;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.mvvm.home.viewmodel.w wVar = this.x;
        in.swiggy.dls.componentkit.basecrouton.models.i iVar = null;
        if ((15 & j2) != 0) {
            long j3 = j2 & 11;
            if (j3 != 0) {
                ObservableBoolean observableBoolean = wVar != null ? wVar.r4 : null;
                R(0, observableBoolean);
                boolean z = observableBoolean != null ? observableBoolean.b : false;
                if (j3 != 0) {
                    j2 |= z ? 32L : 16L;
                }
                drawableQ = com.bumptech.glide.e.q(this.y.getContext(), z ? in.swiggy.dls.componentkit.f.dls_ck_gourmet_crouton_container_bg : in.swiggy.dls.componentkit.f.dls_ck_crouton_container_bg);
            } else {
                drawableQ = null;
            }
            if ((j2 & 14) != 0) {
                in.swiggy.android.feature.groupcart.c cVarP4 = wVar != null ? wVar.P4() : null;
                ObservableField observableField = cVarP4 != null ? cVarP4.z : null;
                R(2, observableField);
                if (observableField != null) {
                    iVar = (in.swiggy.dls.componentkit.basecrouton.models.i) observableField.e();
                }
            }
        } else {
            drawableQ = null;
        }
        if ((8 & j2) != 0) {
            in.swiggy.android.utils.m.j(this.w);
            CroutonView croutonView = this.w;
            com.facebook.appevents.c.W(croutonView, croutonView.getResources().getString(in.swiggy.android.commonapp.m.accessibility_go_to_cart_page), null, null, null, null);
        }
        if ((14 & j2) != 0) {
            this.w.setDataModel(iVar);
        }
        if ((j2 & 11) != 0) {
            in.swiggy.android.utils.m.k(this.y, drawableQ);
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
            this.z = 8L;
        }
        C();
    }
}
