package in.swiggy.android.widget.rxcards.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.z;
import in.swiggy.android.view.SwiggyTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class s extends z {
    public static final SparseIntArray z;
    public final SwiggyTextView w;
    public in.swiggy.android.widget.rxcards.viewmodels.item.v x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widget.rxcards.e.sub_layout, 2);
        sparseIntArray.put(in.swiggy.android.widget.rxcards.e.image, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, z);
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.w = swiggyTextView;
        this.y = -1L;
        swiggyTextView.setTag(null);
        linearLayout.setTag(null);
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
        Z((in.swiggy.android.widget.rxcards.viewmodels.item.v) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.rxcards.viewmodels.item.v vVar) {
        this.x = vVar;
        synchronized (this) {
            this.y |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.item.v vVar = this.x;
        long j3 = j2 & 3;
        String str = (j3 == 0 || vVar == null) ? null : vVar.f77975c;
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.w, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 2L;
        }
        C();
    }
}
