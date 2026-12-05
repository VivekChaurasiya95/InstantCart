package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.BuyDealSlotsWidget;
import in.swiggy.dls.do_component_kit.offerwidget.v2.OfferTabLayoutV2;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends androidx.databinding.z {
    public static final SparseIntArray F;
    public final DlsTextView A;
    public final View B;
    public final CardContainer C;
    public final BuyDealSlotsWidget D;
    public long E;
    public final DlsTextView w;
    public final AppCompatImageView x;
    public final ConstraintLayout y;
    public final OfferTabLayoutV2 z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.linear, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.meal_time_tab_layout, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.single_slot_label, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.single_slot_label_separator, 4);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.slots_list_item, 5);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.faded_view, 6);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.dls_ck_view_all, 7);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.expand_chevron_icon, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g(androidx.databinding.g gVar, View[] viewArr) {
        Object[] objArrY = androidx.databinding.z.y(gVar, viewArr, 9, null, F);
        View view = viewArr[0];
        DlsTextView dlsTextView = (DlsTextView) objArrY[7];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrY[8];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrY[6];
        OfferTabLayoutV2 offerTabLayoutV2 = (OfferTabLayoutV2) objArrY[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrY[3];
        View view2 = (View) objArrY[4];
        CardContainer cardContainer = (CardContainer) objArrY[0];
        BuyDealSlotsWidget buyDealSlotsWidget = (BuyDealSlotsWidget) objArrY[5];
        super(0, view, gVar);
        this.w = dlsTextView;
        this.x = appCompatImageView;
        this.y = constraintLayout;
        this.z = offerTabLayoutV2;
        this.A = dlsTextView2;
        this.B = view2;
        this.C = cardContainer;
        this.D = buyDealSlotsWidget;
        this.E = -1L;
        cardContainer.setTag(null);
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
            this.E = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 1L;
        }
        C();
    }
}
