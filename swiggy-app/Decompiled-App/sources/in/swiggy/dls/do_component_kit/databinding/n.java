package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final CardContainer w;
    public final RecyclerView x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.header_text, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.buy_deal_offer_item_recyclerview, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.footer_text, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public n(androidx.databinding.g gVar, View[] viewArr) {
        Object[] objArrY = androidx.databinding.z.y(gVar, viewArr, 4, null, B);
        View view = viewArr[0];
        CardContainer cardContainer = (CardContainer) objArrY[0];
        RecyclerView recyclerView = (RecyclerView) objArrY[2];
        DlsTextView dlsTextView = (DlsTextView) objArrY[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrY[1];
        super(0, view, gVar);
        this.w = cardContainer;
        this.x = recyclerView;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.A = -1L;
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
            this.A = 0L;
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
            this.A = 1L;
        }
        C();
    }
}
