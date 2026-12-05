package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.BuyDealSlotTabLayoutView;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends androidx.databinding.z {
    public static final androidx.work.impl.model.z H;
    public static final SparseIntArray I;
    public final BuyDealSlotTabLayoutView A;
    public final d0 B;
    public final FrameLayout C;
    public final n1 D;
    public final DlsTextView E;
    public final CardContainer F;
    public long G;
    public final RecyclerView w;
    public final DlsTextView x;
    public final RecyclerView y;
    public final ShimmerFrameLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(10);
        H = zVar;
        zVar.Q(1, new String[]{"dls_ck_inventory_slot_group_shimmer_v2"}, new int[]{3}, new int[]{in.swiggy.dls.do_component_kit.g.dls_ck_inventory_slot_group_shimmer_v2});
        zVar.Q(2, new String[]{"dls_ck_slots_error_layout"}, new int[]{4}, new int[]{in.swiggy.dls.do_component_kit.g.dls_ck_slots_error_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.primary_text, 5);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.buy_deal_date_recyclerview, 6);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.buy_deal_secondary_title, 7);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.buy_deal_slot_recyclerview, 8);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.buy_deal_slot_tab_widget, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f(androidx.databinding.g gVar, View[] viewArr) {
        Object[] objArrY = androidx.databinding.z.y(gVar, viewArr, 10, H, I);
        View view = viewArr[0];
        RecyclerView recyclerView = (RecyclerView) objArrY[6];
        DlsTextView dlsTextView = (DlsTextView) objArrY[7];
        RecyclerView recyclerView2 = (RecyclerView) objArrY[8];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrY[1];
        BuyDealSlotTabLayoutView buyDealSlotTabLayoutView = (BuyDealSlotTabLayoutView) objArrY[9];
        d0 d0Var = (d0) objArrY[3];
        FrameLayout frameLayout = (FrameLayout) objArrY[2];
        n1 n1Var = (n1) objArrY[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrY[5];
        CardContainer cardContainer = (CardContainer) objArrY[0];
        super(2, view, gVar);
        this.w = recyclerView;
        this.x = dlsTextView;
        this.y = recyclerView2;
        this.z = shimmerFrameLayout;
        this.A = buyDealSlotTabLayoutView;
        this.B = d0Var;
        this.C = frameLayout;
        this.D = n1Var;
        this.E = dlsTextView2;
        this.F = cardContainer;
        this.G = -1L;
        shimmerFrameLayout.setTag(null);
        if (d0Var != null) {
            d0Var.f10148k = this;
        }
        frameLayout.setTag(null);
        if (n1Var != null) {
            n1Var.f10148k = this;
        }
        cardContainer.setTag(null);
        L(viewArr);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.G |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
        this.D.J(lifecycleOwner);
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
        this.B.h();
        this.D.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.G != 0) {
                    return true;
                }
                return this.B.p() || this.D.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 4L;
        }
        this.B.t();
        this.D.t();
        C();
    }
}
