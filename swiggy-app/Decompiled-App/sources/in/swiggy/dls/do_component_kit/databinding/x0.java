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
import in.swiggy.dls.do_component_kit.nudgecallout.ui.NudgeCallOutView;
import in.swiggy.dls.do_component_kit.offerwidget.v3.ArcCardView;
import in.swiggy.dls.do_component_kit.offerwidget.v3.DineCashOfferItem;
import in.swiggy.dls.do_component_kit.offerwidget.v3.OfferTabLayoutV3;

/* JADX INFO: loaded from: classes8.dex */
public final class x0 extends androidx.databinding.z {
    public static final SparseIntArray M;
    public final ViewPager2 A;
    public final ImageView B;
    public final DineCashOfferItem C;
    public final DotIndicator D;
    public final NudgeCallOutView E;
    public final DlsTextView F;
    public final ConstraintLayout G;
    public final DlsTextView H;
    public final OfferTabLayoutV3 I;
    public final ArcCardView J;
    public final ViewPager2 K;
    public long L;
    public final ImageButton w;
    public final ConstraintLayout x;
    public final ConstraintLayout y;
    public final ArcCardView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.offer_panel_title, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.offer_title_container, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.title_offer_card, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.offer_card, 4);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.tab_layout, 5);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.single_offer_label, 6);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.title_offer_view_pager, 7);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.addButton, 8);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.add_on_offer_card, 9);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.add_on_content_container_main, 10);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.add_on_content_container, 11);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.dineCashInCard, 12);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.cardSeparator, 13);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.addOnCouponCard, 14);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.addon_pager, 15);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.dot_indicator, 16);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.nudge_call_out, 17);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 18, null, M);
        ImageButton imageButton = (ImageButton) objArrX[8];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[11];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[14];
        ArcCardView arcCardView = (ArcCardView) objArrX[9];
        ViewPager2 viewPager2 = (ViewPager2) objArrX[15];
        ImageView imageView = (ImageView) objArrX[13];
        DineCashOfferItem dineCashOfferItem = (DineCashOfferItem) objArrX[12];
        DotIndicator dotIndicator = (DotIndicator) objArrX[16];
        NudgeCallOutView nudgeCallOutView = (NudgeCallOutView) objArrX[17];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[6];
        OfferTabLayoutV3 offerTabLayoutV3 = (OfferTabLayoutV3) objArrX[5];
        ArcCardView arcCardView2 = (ArcCardView) objArrX[3];
        ViewPager2 viewPager3 = (ViewPager2) objArrX[7];
        this.w = imageButton;
        this.x = constraintLayout;
        this.y = constraintLayout2;
        this.z = arcCardView;
        this.A = viewPager2;
        this.B = imageView;
        this.C = dineCashOfferItem;
        this.D = dotIndicator;
        this.E = nudgeCallOutView;
        this.F = dlsTextView;
        this.G = constraintLayout3;
        this.H = dlsTextView2;
        this.I = offerTabLayoutV3;
        this.J = arcCardView2;
        this.K = viewPager3;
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
