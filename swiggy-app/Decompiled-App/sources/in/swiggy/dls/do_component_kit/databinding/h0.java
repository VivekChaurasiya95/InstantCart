package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public final CardContainer A;
    public long B;
    public final ImageView w;
    public final MaterialTextView x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.guideline, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.slots_container, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.slots_info, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.slot_time_text, 4);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.slot_offer_text, 5);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.prime_tag_container, 6);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.prime_text, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h0(androidx.databinding.g gVar, View[] viewArr) {
        Object[] objArrY = androidx.databinding.z.y(gVar, viewArr, 8, null, C);
        View view = viewArr[0];
        ImageView imageView = (ImageView) objArrY[6];
        MaterialTextView materialTextView = (MaterialTextView) objArrY[7];
        DlsTextView dlsTextView = (DlsTextView) objArrY[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrY[4];
        CardContainer cardContainer = (CardContainer) objArrY[2];
        super(0, view, gVar);
        this.w = imageView;
        this.x = materialTextView;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.A = cardContainer;
        this.B = -1L;
        ((CardContainer) objArrY[0]).setTag(null);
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
