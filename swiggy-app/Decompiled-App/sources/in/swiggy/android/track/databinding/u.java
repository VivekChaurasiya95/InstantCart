package in.swiggy.android.track.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class u extends androidx.databinding.z {
    public static final SparseIntArray C;
    public final ConstraintLayout A;
    public long B;
    public final DlsTextView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public in.swiggy.android.track.v4.viewmodels.widgetvm.h z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.title_container, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, C);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[3];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = dlsTextView3;
        this.B = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.A = constraintLayout;
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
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
                this.B |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 2;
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
            this.B |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.track.v4.viewmodels.widgetvm.h) obj;
        synchronized (this) {
            this.B |= 8;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:35:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:40:0x007e  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        int i2;
        in.swiggy.android.dls.span.e eVar;
        in.swiggy.android.dls.span.e eVar2;
        in.swiggy.android.dls.span.e eVar3;
        int i3;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.B;
            j3 = 0;
            this.B = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.widgetvm.h hVar = this.z;
        int i4 = 0;
        in.swiggy.android.dls.span.e eVar4 = null;
        if ((31 & j2) != 0) {
            if ((j2 & 24) == 0 || hVar == null) {
                i3 = 0;
                i2 = 0;
            } else {
                i2 = hVar.f67712h;
                i3 = hVar.f67708d;
            }
            if ((j2 & 25) == j3) {
                eVar2 = null;
            } else {
                ObservableField observableField2 = hVar != null ? hVar.f67711g : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    eVar2 = (in.swiggy.android.dls.span.e) observableField2.e();
                } else {
                    eVar2 = null;
                }
            }
            if ((j2 & 26) != j3) {
                ObservableField observableField3 = hVar != null ? hVar.f67710f : null;
                j4 = 28;
                R(1, observableField3);
                if (observableField3 != null) {
                    eVar3 = (in.swiggy.android.dls.span.e) observableField3.e();
                }
                if ((j2 & j4) != j3) {
                    if (hVar != null) {
                        observableField = hVar.f67709e;
                    } else {
                        observableField = null;
                    }
                    R(2, observableField);
                    if (observableField != null) {
                        eVar4 = (in.swiggy.android.dls.span.e) observableField.e();
                    }
                }
                i4 = i3;
                eVar = eVar4;
            } else {
                j4 = 28;
            }
            eVar3 = null;
            if ((j2 & j4) != j3) {
                if (hVar != null) {
                    observableField = hVar.f67709e;
                } else {
                    observableField = null;
                }
                R(2, observableField);
                if (observableField != null) {
                    eVar4 = (in.swiggy.android.dls.span.e) observableField.e();
                }
            }
            i4 = i3;
            eVar = eVar4;
        } else {
            j3 = 0;
            j4 = 28;
            i2 = 0;
            eVar = null;
            eVar2 = null;
            eVar3 = null;
        }
        if ((24 & j2) != j3) {
            kotlin.jvm.internal.m.X(this.A, i4);
            kotlin.jvm.internal.m.d(this.y, i2);
        }
        if ((j2 & j4) != j3) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.w, eVar);
        }
        if ((j2 & 26) != j3) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.x, eVar3);
        }
        if ((j2 & 25) != j3) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.y, eVar2);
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
            this.B = 16L;
        }
        C();
    }
}
