package in.swiggy.dls.do_component_kit.databinding;

import android.view.View;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.BuyDealSlotHolder;

/* JADX INFO: loaded from: classes8.dex */
public final class i0 extends androidx.databinding.z {
    public in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter.a w;
    public final BuyDealSlotHolder x;
    public androidx.appcompat.app.c y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 1, null, null);
        this.z = -1L;
        BuyDealSlotHolder buyDealSlotHolder = (BuyDealSlotHolder) objArrX[0];
        this.x = buyDealSlotHolder;
        buyDealSlotHolder.setTag(null);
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
        Z((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter.a) obj);
        return true;
    }

    public final void Z(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter.a aVar) {
        this.w = aVar;
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        androidx.appcompat.app.c cVar;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter.a aVar = this.w;
        long j3 = j2 & 3;
        if (j3 == 0 || aVar == null) {
            cVar = null;
            cVar2 = null;
        } else {
            cVar = this.y;
            if (cVar == null) {
                cVar = new androidx.appcompat.app.c(10);
                this.y = cVar;
            }
            cVar.b = aVar;
            cVar2 = aVar.b;
        }
        if (j3 != 0) {
            BuyDealSlotHolder buyDealSlotHolder = this.x;
            buyDealSlotHolder.getClass();
            buyDealSlotHolder.setOnClickListener(cVar);
            this.x.setDataModel(cVar2);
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
            this.z = 2L;
        }
        C();
    }
}
