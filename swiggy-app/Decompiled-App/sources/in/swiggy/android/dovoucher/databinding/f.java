package in.swiggy.android.dovoucher.databinding;

import android.view.View;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k;
import in.swiggy.android.dovoucher.views.VoucherCartCrouton;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends z {
    public final VoucherCartCrouton w;
    public k x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, View view) {
        super(1, view, gVar);
        VoucherCartCrouton voucherCartCrouton = (VoucherCartCrouton) z.x(gVar, view, 1, null, null)[0];
        this.w = voucherCartCrouton;
        this.y = -1L;
        voucherCartCrouton.setTag(null);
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
        if (131 != i2) {
            return false;
        }
        Z((k) obj);
        return true;
    }

    public final void Z(k kVar) {
        this.x = kVar;
        synchronized (this) {
            this.y |= 2;
        }
        c(131);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        VoucherCartCrouton voucherCartCrouton;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        k kVar = this.x;
        long j3 = 7 & j2;
        boolean z = false;
        if (j3 != 0) {
            ObservableField observableField = kVar != null ? kVar.p : null;
            R(0, observableField);
            in.swiggy.android.docombinedinventory.models.a aVar = observableField != null ? (in.swiggy.android.docombinedinventory.models.a) observableField.e() : null;
            if (aVar != null) {
                z = aVar.f45713a;
            }
        }
        if (j3 != 0) {
            VoucherCartCrouton voucherCartCrouton2 = this.w;
            voucherCartCrouton2.getClass();
            voucherCartCrouton2.animate().cancel();
            if (z && voucherCartCrouton2.getVisibility() != 0) {
                h.g(voucherCartCrouton2.animate().alpha(1.0f).setStartDelay(60L).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)).setListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(voucherCartCrouton2, 10)).setDuration(220L);
            } else if (!z && voucherCartCrouton2.getVisibility() == 0) {
                h.g(voucherCartCrouton2.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationY(voucherCartCrouton2.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_48dp))).setListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(voucherCartCrouton2, 11)).setDuration(240L);
            }
        }
        if ((j2 & 6) == 0 || (voucherCartCrouton = this.w) == null || kVar == null) {
            return;
        }
        voucherCartCrouton.b = kVar;
        voucherCartCrouton.getMViewDataBinding().Z(voucherCartCrouton.b);
        voucherCartCrouton.getMViewDataBinding().w.setOnClickListener(new in.swiggy.android.dogallery.ui.a(kVar, 1));
        voucherCartCrouton.postDelayed(new in.swiggy.android.commonsui.swipeslider.e(voucherCartCrouton, 18), 100L);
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
