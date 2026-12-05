package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class d0 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public in.swiggy.android.dinersone.dineoutHalfCard.h A;
    public long B;
    public final AppCompatImageView w;
    public final ConstraintLayout x;
    public final RecyclerView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.title_text, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, C);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        RecyclerView recyclerView = (RecyclerView) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        this.w = appCompatImageView;
        this.x = constraintLayout;
        this.y = recyclerView;
        this.z = dlsTextView;
        this.B = -1L;
        appCompatImageView.setTag(null);
        constraintLayout.setTag(null);
        recyclerView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.dinersone.dineoutHalfCard.h) obj;
        synchronized (this) {
            this.B |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        Integer num;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.dinersone.dineoutHalfCard.h hVar = this.A;
        long j3 = 7 & j2;
        in.swiggy.android.dataencryption.c cVar = null;
        if (j3 != 0) {
            ObservableField observableField = hVar != null ? hVar.f41551f : null;
            R(0, observableField);
            num = observableField != null ? (Integer) observableField.e() : null;
            if ((j2 & 6) != 0 && hVar != null) {
                cVar = new in.swiggy.android.dataencryption.c(hVar, 1);
            }
        } else {
            num = null;
        }
        if ((6 & j2) != 0) {
            com.facebook.appevents.c.o0(this.w, cVar);
        }
        if (j3 != 0) {
            ConstraintLayout constraintLayout = this.x;
            if (num != null && constraintLayout != null) {
                constraintLayout.setBackgroundColor(num.intValue());
            }
        }
        if ((j2 & 4) != 0) {
            kotlin.jvm.internal.u.h(this.y, false, true, false);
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
            this.B = 4L;
        }
        C();
    }
}
