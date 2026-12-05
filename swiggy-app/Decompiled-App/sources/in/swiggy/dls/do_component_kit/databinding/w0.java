package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.do_component_kit.offerwidget.v2.OfferTabLayoutV2;

/* JADX INFO: loaded from: classes8.dex */
public final class w0 extends androidx.databinding.z {
    public static final SparseIntArray H;
    public final LinearLayout A;
    public final ViewPager2 B;
    public final DlsTextView C;
    public final DlsTextView D;
    public final View E;
    public final OfferTabLayoutV2 F;
    public long G;
    public final ConstraintLayout w;
    public final ViewPager2 x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.offer_panel_title, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.main_container, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.offer_card, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.tab_layout, 4);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.single_offer_label, 5);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.single_offer_label_separator, 6);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.offer_pager, 7);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.addon_offer_container, 8);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.addon_pager, 9);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.addon_pager_indicator, 10);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.addon_title, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 12, null, H);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[8];
        ViewPager2 viewPager2 = (ViewPager2) objArrX[9];
        DlsTextView dlsTextView = (DlsTextView) objArrX[10];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[11];
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        ViewPager2 viewPager3 = (ViewPager2) objArrX[7];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[1];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[5];
        View view2 = (View) objArrX[6];
        OfferTabLayoutV2 offerTabLayoutV2 = (OfferTabLayoutV2) objArrX[4];
        this.w = constraintLayout;
        this.x = viewPager2;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.A = linearLayout;
        this.B = viewPager3;
        this.C = dlsTextView3;
        this.D = dlsTextView4;
        this.E = view2;
        this.F = offerTabLayoutV2;
        this.G = -1L;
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
            this.G = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 1L;
        }
        C();
    }
}
