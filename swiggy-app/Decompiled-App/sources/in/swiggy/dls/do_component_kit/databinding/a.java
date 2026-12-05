package in.swiggy.dls.do_component_kit.databinding;

import android.view.View;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.offer.DealOfferListItem;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends androidx.databinding.z {
    public static final /* synthetic */ int z = 0;
    public final DealOfferListItem w;
    public in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter.e x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        DealOfferListItem dealOfferListItem = (DealOfferListItem) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = dealOfferListItem;
        this.y = -1L;
        this.w.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter.e) obj);
        return true;
    }

    public final void Z(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter.e eVar) {
        this.x = eVar;
        synchronized (this) {
            this.y |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter.e eVar = this.x;
        long j3 = j2 & 3;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.c cVar = (j3 == 0 || eVar == null) ? null : eVar.f82493a;
        if (j3 != 0) {
            this.w.setDataModel(cVar);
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
            this.y = 2L;
        }
        C();
    }
}
