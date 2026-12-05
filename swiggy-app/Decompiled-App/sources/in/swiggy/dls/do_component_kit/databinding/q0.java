package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.do_component_kit.offerwidget.v3.ArcCardView;
import in.swiggy.dls.do_component_kit.offerwidget.v3.DigitalMenuOfferItemV3;
import in.swiggy.dls.do_component_kit.offerwidget.v3.DineCashOfferItem;

/* JADX INFO: loaded from: classes8.dex */
public final class q0 extends androidx.databinding.z {
    public static final SparseIntArray M;
    public final DlsTextView A;
    public final ArcCardView B;
    public final ViewPager2 C;
    public final ImageView D;
    public final DineCashOfferItem E;
    public final DotIndicator F;
    public final DlsTextView G;
    public final ConstraintLayout H;
    public final DlsTextView I;
    public final ArcCardView J;
    public final DigitalMenuOfferItemV3 K;
    public long L;
    public final ImageButton w;
    public final ConstraintLayout x;
    public final ConstraintLayout y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.offer_panel_title, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.offer_details_container, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.offer_title_container, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.title_offer_card, 4);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.title_offer_item, 5);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.addButton, 6);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.add_on_offer_card, 7);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.add_on_content_container_main, 8);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.add_on_content_container, 9);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.dineCashInCard, 10);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.cardSeparator, 11);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.addOnCouponCard, 12);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.addon_pager, 13);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.dot_indicator, 14);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.add_on_cta_container, 15);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.add_on_cta_text, 16);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.pay_bill_cta, 17);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 18, null, M);
        ImageButton imageButton = (ImageButton) objArrX[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[9];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[12];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX[15];
        DlsTextView dlsTextView = (DlsTextView) objArrX[16];
        ArcCardView arcCardView = (ArcCardView) objArrX[7];
        ViewPager2 viewPager2 = (ViewPager2) objArrX[13];
        ImageView imageView = (ImageView) objArrX[11];
        DineCashOfferItem dineCashOfferItem = (DineCashOfferItem) objArrX[10];
        DotIndicator dotIndicator = (DotIndicator) objArrX[14];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrX[3];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[17];
        ArcCardView arcCardView2 = (ArcCardView) objArrX[4];
        DigitalMenuOfferItemV3 digitalMenuOfferItemV3 = (DigitalMenuOfferItemV3) objArrX[5];
        this.w = imageButton;
        this.x = constraintLayout;
        this.y = constraintLayout2;
        this.z = constraintLayout3;
        this.A = dlsTextView;
        this.B = arcCardView;
        this.C = viewPager2;
        this.D = imageView;
        this.E = dineCashOfferItem;
        this.F = dotIndicator;
        this.G = dlsTextView2;
        this.H = constraintLayout4;
        this.I = dlsTextView3;
        this.J = arcCardView2;
        this.K = digitalMenuOfferItemV3;
        this.L = -1L;
        ((CardContainer) objArrX[0]).setTag(null);
        K(view);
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
            this.L = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.L = 1L;
        }
        C();
    }
}
