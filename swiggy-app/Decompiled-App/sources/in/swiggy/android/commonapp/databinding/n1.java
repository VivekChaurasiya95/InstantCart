package in.swiggy.android.commonapp.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;

/* JADX INFO: loaded from: classes4.dex */
public final class n1 extends androidx.databinding.z {
    public long A;
    public final CroutonView w;
    public in.swiggy.android.mvvm.home.viewmodel.w x;
    public final FrameLayout y;
    public final com.google.android.material.internal.l z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        CroutonView croutonView = (CroutonView) objArrX[1];
        this.w = croutonView;
        this.z = new com.google.android.material.internal.l(this, 15);
        this.A = -1L;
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
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.mvvm.home.viewmodel.w wVar = (in.swiggy.android.mvvm.home.viewmodel.w) obj;
        R(2, wVar);
        this.x = wVar;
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
        long j3;
        Drawable drawableQ;
        Context context;
        int i2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.mvvm.home.viewmodel.w wVar = this.x;
        long j4 = 31 & j2;
        in.swiggy.dls.componentkit.basecrouton.models.i iVar = null;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j4 != 0) {
            long j5 = j2 & 21;
            j3 = 0;
            if (j5 != 0) {
                ObservableBoolean observableBoolean = wVar != null ? wVar.r4 : null;
                R(0, observableBoolean);
                boolean z = observableBoolean != null ? observableBoolean.b : false;
                if (j5 != 0) {
                    j2 |= z ? 64L : 32L;
                }
                FrameLayout frameLayout = this.y;
                if (z) {
                    context = frameLayout.getContext();
                    i2 = in.swiggy.dls.componentkit.f.dls_ck_gourmet_crouton_container_bg;
                } else {
                    context = frameLayout.getContext();
                    i2 = in.swiggy.dls.componentkit.f.dls_ck_crouton_container_bg;
                }
                drawableQ = com.bumptech.glide.e.q(context, i2);
            } else {
                drawableQ = null;
            }
            if ((j2 & 22) != 0) {
                ObservableFloat observableFloat = wVar != null ? wVar.G3 : null;
                R(1, observableFloat);
                if (observableFloat != null) {
                    f2 = observableFloat.b;
                }
            }
            if ((j2 & 28) != 0) {
                ObservableField observableField = wVar != null ? wVar.k3 : null;
                R(3, observableField);
                if (observableField != null) {
                    iVar = (in.swiggy.dls.componentkit.basecrouton.models.i) observableField.e();
                }
            }
        } else {
            j3 = 0;
            drawableQ = null;
        }
        if ((16 & j2) != j3) {
            in.swiggy.android.utils.m.j(this.w);
            CroutonView croutonView = this.w;
            com.google.android.material.internal.l lVar = this.z;
            croutonView.getClass();
            if (lVar != null) {
                croutonView.getRatingBar().setOnRatingBarChangeListener(new in.swiggy.android.mvvm.bindingadapters.e(lVar, 0));
            }
            CroutonView croutonView2 = this.w;
            com.facebook.appevents.c.W(croutonView2, croutonView2.getResources().getString(in.swiggy.android.commonapp.m.accessibility_go_to_order_rating_page), null, null, null, null);
        }
        if ((j2 & 28) != j3) {
            this.w.setDataModel(iVar);
        }
        if ((j2 & 22) != j3) {
            CroutonView croutonView3 = this.w;
            croutonView3.getClass();
            if (croutonView3.getRatingBar().getRating() != f2) {
                croutonView3.getRatingBar().setRating(f2);
            }
        }
        if ((j2 & 21) != j3) {
            in.swiggy.android.utils.m.k(this.y, drawableQ);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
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
        C();
    }
}
