package in.swiggy.android.dash.databinding;

import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 extends androidx.databinding.z {
    public static final SparseIntArray A;
    public final View w;
    public in.swiggy.android.dash.timeline.header.a x;
    public final DlsTextView y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.divider_view, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, A);
        View view2 = (View) objArrX[2];
        this.w = view2;
        this.z = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.y = dlsTextView;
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
                this.z |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.dash.timeline.header.a) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dash.timeline.header.a aVar) {
        this.x = aVar;
        synchronized (this) {
            this.z |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        int i2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.dash.timeline.header.a aVar = this.x;
        boolean z = false;
        SpannableString spannableString = null;
        if ((31 & j2) != 0) {
            if ((j2 & 25) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt = aVar != null ? aVar.f40968e : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & 26) != 0) {
                ObservableBoolean observableBoolean = aVar != null ? aVar.f40966c : null;
                j3 = 0;
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                }
            } else {
                j3 = 0;
            }
            if ((j2 & 28) != j3) {
                ObservableField observableField = aVar != null ? aVar.f40967d : null;
                R(2, observableField);
                if (observableField != null) {
                    spannableString = (SpannableString) observableField.e();
                }
            }
        } else {
            j3 = 0;
            i2 = 0;
        }
        if ((j2 & 26) != j3) {
            com.google.android.gms.common.wrappers.b.e(this.y, z);
        }
        if ((j2 & 28) != j3) {
            com.bumptech.glide.d.y0(this.y, spannableString);
        }
        if ((j2 & 25) != j3) {
            kotlin.jvm.internal.m.Y(this.y, i2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 16L;
        }
        C();
    }
}
