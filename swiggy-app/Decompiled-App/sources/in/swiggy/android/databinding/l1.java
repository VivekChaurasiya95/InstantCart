package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class l1 extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final ConstraintLayout w;
    public final DlsTextView x;
    public in.swiggy.android.feature.search.searchbar.a y;
    public final com.google.android.material.internal.l z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.searchIcon, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, B);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = constraintLayout;
        this.x = dlsTextView;
        this.z = new com.google.android.material.internal.l(this, 22);
        this.A = -1L;
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 1;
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
            this.A |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (in.swiggy.android.feature.search.searchbar.a) obj;
        synchronized (this) {
            this.A |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.feature.search.searchbar.a aVar = this.y;
        int i2 = 0;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                str = null;
            } else {
                ObservableField observableField = aVar != null ? aVar.f50494g : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 14) != 0) {
                ObservableInt observableInt = aVar != null ? aVar.f50493f : null;
                R(1, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                }
            }
        } else {
            str = null;
        }
        if ((14 & j2) != 0) {
            ConstraintLayout constraintLayout = this.w;
            constraintLayout.getClass();
            if (i2 != 0) {
                constraintLayout.setBackground(constraintLayout.getContext().getDrawable(i2));
            }
        }
        if ((j2 & 13) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & 8) != 0) {
            com.bumptech.glide.d.z0(this.x, null, this.z);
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
            this.A = 8L;
        }
        C();
    }
}
