package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class l1 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public in.swiggy.android.dash.orderdetails.viewmodels.l A;
    public final DlsTextView B;
    public long C;
    public final DlsTextView w;
    public final IconTextView x;
    public final DlsTextView y;
    public final FrameLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.barrier, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, D);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        IconTextView iconTextView = (IconTextView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[4];
        this.w = dlsTextView;
        this.x = iconTextView;
        this.y = dlsTextView2;
        this.z = frameLayout;
        this.C = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[5];
        this.B = dlsTextView3;
        dlsTextView3.setTag(null);
        dlsTextView.setTag(null);
        iconTextView.setTag(null);
        dlsTextView2.setTag(null);
        frameLayout.setTag(null);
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
                this.C |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 2;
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
            this.C |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.dash.orderdetails.viewmodels.l) obj;
        synchronized (this) {
            this.C |= 8;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:38:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        int i3;
        String str;
        String str2;
        String str3;
        int i4;
        ObservableInt observableInt;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.dash.orderdetails.viewmodels.l lVar = this.A;
        int i5 = 0;
        if ((31 & j2) != 0) {
            if ((j2 & 25) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt2 = lVar != null ? lVar.f40895e : null;
                R(0, observableInt2);
                if (observableInt2 != null) {
                    i3 = observableInt2.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & 26) != 0) {
                j3 = 0;
                ObservableField observableField = lVar != null ? lVar.f40896f : null;
                R(1, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                }
                if ((j2 & 24) != j3 || lVar == null) {
                    j5 = 28;
                    i4 = 0;
                    str2 = null;
                    str3 = null;
                } else {
                    str2 = lVar.f40893c;
                    j5 = 28;
                    i4 = lVar.f40892a;
                    str3 = lVar.b;
                }
                if ((j2 & j5) != j3) {
                    if (lVar != null) {
                        observableInt = lVar.f40894d;
                    } else {
                        observableInt = null;
                    }
                    j4 = 24;
                    R(2, observableInt);
                    if (observableInt != null) {
                        i5 = observableInt.b;
                    }
                } else {
                    j4 = 24;
                }
                i2 = i5;
                i5 = i4;
            } else {
                j3 = 0;
            }
            str = null;
            if ((j2 & 24) != j3) {
                j5 = 28;
                i4 = 0;
                str2 = null;
                str3 = null;
            } else {
                j5 = 28;
                i4 = 0;
                str2 = null;
                str3 = null;
            }
            if ((j2 & j5) != j3) {
                if (lVar != null) {
                    observableInt = lVar.f40894d;
                } else {
                    observableInt = null;
                }
                j4 = 24;
                R(2, observableInt);
                if (observableInt != null) {
                    i5 = observableInt.b;
                }
            } else {
                j4 = 24;
            }
            i2 = i5;
            i5 = i4;
        } else {
            j3 = 0;
            j4 = 24;
            j5 = 28;
            i2 = 0;
            i3 = 0;
            str = null;
            str2 = null;
            str3 = null;
        }
        if ((j2 & 26) != j3) {
            com.bumptech.glide.d.y0(this.B, str);
        }
        if ((j2 & j4) != j3) {
            com.bumptech.glide.d.y0(this.w, str2);
            this.x.setFontIcon(i5);
            com.bumptech.glide.d.y0(this.y, str3);
        }
        if ((j2 & j5) != j3) {
            kotlin.jvm.internal.m.d(this.x, i2);
        }
        if ((j2 & 25) != j3) {
            kotlin.jvm.internal.m.d(this.z, i3);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 16L;
        }
        C();
    }
}
