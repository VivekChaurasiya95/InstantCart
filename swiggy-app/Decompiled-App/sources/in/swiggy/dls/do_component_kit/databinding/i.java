package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.addbutton.AddItemButton;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final AddItemButton w;
    public final RecyclerView x;
    public final DlsTextView y;
    public final CardContainer z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.guest_counter_layout, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.primary_text, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.addItemButton, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.guest_counter_rv, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i(androidx.databinding.g gVar, View[] viewArr) {
        Object[] objArrY = androidx.databinding.z.y(gVar, viewArr, 5, null, B);
        View view = viewArr[0];
        AddItemButton addItemButton = (AddItemButton) objArrY[3];
        RecyclerView recyclerView = (RecyclerView) objArrY[4];
        DlsTextView dlsTextView = (DlsTextView) objArrY[2];
        CardContainer cardContainer = (CardContainer) objArrY[0];
        super(0, view, gVar);
        this.w = addItemButton;
        this.x = recyclerView;
        this.y = dlsTextView;
        this.z = cardContainer;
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
