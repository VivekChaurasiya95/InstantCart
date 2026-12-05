package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public final DlsTextView A;
    public long B;
    public final CardContainer w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final CardContainer z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.sub_container, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.primary_text, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.secondary_text, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.offers_strip, 4);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.sub_text, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e0(androidx.databinding.g gVar, View[] viewArr) {
        Object[] objArrY = androidx.databinding.z.y(gVar, viewArr, 6, null, C);
        View view = viewArr[0];
        CardContainer cardContainer = (CardContainer) objArrY[0];
        CardContainer cardContainer2 = (CardContainer) objArrY[4];
        DlsTextView dlsTextView = (DlsTextView) objArrY[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrY[3];
        CardContainer cardContainer3 = (CardContainer) objArrY[1];
        DlsTextView dlsTextView3 = (DlsTextView) objArrY[5];
        super(0, view, gVar);
        this.w = cardContainer2;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = cardContainer3;
        this.A = dlsTextView3;
        this.B = -1L;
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
            this.B = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 1L;
        }
        C();
    }
}
