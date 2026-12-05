package in.swiggy.android.dish.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;

/* JADX INFO: loaded from: classes6.dex */
public final class y0 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public in.swiggy.android.dish.customisation.viewmodels.y A;
    public w0 B;
    public long C;
    public final DlsTextView w;
    public final DlsTextView x;
    public final AppCompatImageView y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.row_container, 4);
        sparseIntArray.put(in.swiggy.android.dish.g.dot_indicator, 5);
        sparseIntArray.put(in.swiggy.android.dish.g.view, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, D);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        View view2 = (View) objArrX[6];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = appCompatImageView;
        this.z = view2;
        this.C = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        constraintLayout.setTag(null);
        appCompatImageView.setTag(null);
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
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.C |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.dish.customisation.viewmodels.y) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dish.customisation.viewmodels.y yVar) {
        R(3, yVar);
        this.A = yVar;
        synchronized (this) {
            this.C |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    /* JADX WARN: Code duplicated, block: B:43:0x008a  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String str;
        w0 w0Var;
        String str2;
        String str3;
        synchronized (this) {
            j2 = this.C;
            j3 = 0;
            this.C = 0L;
        }
        in.swiggy.android.dish.customisation.viewmodels.y yVar = this.A;
        String str4 = null;
        if ((31 & j2) != 0) {
            if ((j2 & 24) == 0) {
                w0Var = null;
            } else {
                in.swiggy.android.dish.customisation.viewmodels.v vVar = yVar != null ? new in.swiggy.android.dish.customisation.viewmodels.v(yVar, 0) : null;
                if (vVar != null) {
                    w0Var = this.B;
                    if (w0Var == null) {
                        w0Var = new w0(2);
                        this.B = w0Var;
                    }
                    w0Var.b = vVar;
                } else {
                    w0Var = null;
                }
            }
            if ((j2 & 25) == j3) {
                str3 = null;
            } else {
                ObservableField observableField = yVar != null ? yVar.p : null;
                R(0, observableField);
                if (observableField != null) {
                    str3 = (String) observableField.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 30) == j3) {
                str = null;
                str4 = str3;
                str2 = null;
            } else {
                ObservableField observableField2 = yVar != null ? yVar.o : null;
                R(2, observableField2);
                in.swiggy.android.dish.customisation.viewmodels.i0 i0Var = observableField2 != null ? (in.swiggy.android.dish.customisation.viewmodels.i0) observableField2.e() : null;
                R(1, i0Var);
                Variation variation = i0Var != null ? i0Var.f43449f : null;
                if (variation != null) {
                    String strE = variation.e();
                    str = variation.mName;
                    str4 = str3;
                    str2 = strE;
                } else {
                    str = null;
                    str4 = str3;
                    str2 = null;
                }
            }
        } else {
            j3 = 0;
            str = null;
            w0Var = null;
            str2 = null;
        }
        if ((25 & j2) != j3 && androidx.databinding.z.p >= 4) {
            this.w.setContentDescription(str4);
        }
        if ((j2 & 24) != j3) {
            com.facebook.appevents.c.o0(this.w, w0Var);
        }
        if ((j2 & 30) != j3) {
            com.bumptech.glide.d.y0(this.x, str);
            in.swiggy.android.commonapp.bindingadapters.c.p0(this.y, str2);
            if (androidx.databinding.z.p >= 4) {
                this.y.setContentDescription(str2);
            }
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
