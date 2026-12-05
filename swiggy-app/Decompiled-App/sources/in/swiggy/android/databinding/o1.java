package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class o1 extends androidx.databinding.z {
    public static final SparseIntArray z;
    public final ConstraintLayout w;
    public final TextView x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.icon, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, z);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        TextView textView = (TextView) objArrX[1];
        this.w = constraintLayout;
        this.x = textView;
        this.y = -1L;
        constraintLayout.setTag(null);
        textView.setTag(null);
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
        if (obj != null) {
            defpackage.e.c();
            return false;
        }
        synchronized (this) {
            this.y |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        if ((3 & j2) != 0) {
            if (androidx.databinding.z.p >= 4) {
                this.w.setContentDescription(null);
            }
            com.facebook.appevents.c.o0(this.w, null);
            com.bumptech.glide.d.y0(this.x, null);
        }
        if ((j2 & 2) != 0) {
            ConstraintLayout constraintLayout = this.w;
            com.facebook.appevents.c.W(constraintLayout, constraintLayout.getResources().getString(in.swiggy.android.searchresults.m.action_open), null, null, null, null);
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
