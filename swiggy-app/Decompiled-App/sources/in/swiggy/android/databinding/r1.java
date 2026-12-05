package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.dls.componentkit.addressSelector.AddressSelectorItem;

/* JADX INFO: loaded from: classes6.dex */
public final class r1 extends androidx.databinding.z {
    public static final SparseIntArray z;
    public final AddressSelectorItem w;
    public final AppCompatImageView x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.address_bar, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, z);
        AddressSelectorItem addressSelectorItem = (AddressSelectorItem) objArrX[2];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = addressSelectorItem;
        this.x = appCompatImageView;
        this.y = -1L;
        appCompatImageView.setTag(null);
        constraintLayout.setTag(null);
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
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        if ((j2 & 1) != 0) {
            AppCompatImageView appCompatImageView = this.x;
            com.facebook.appevents.c.W(appCompatImageView, appCompatImageView.getResources().getString(in.swiggy.android.w.home_back_button_content_description), this.x.getResources().getString(in.swiggy.android.w.accessibility_role_button), null, null, null);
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
            this.y = 1L;
        }
        C();
    }
}
