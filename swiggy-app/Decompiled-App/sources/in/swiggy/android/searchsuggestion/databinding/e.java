package in.swiggy.android.searchsuggestion.databinding;

import android.graphics.drawable.ColorDrawable;
import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mxn.bindingadapters.c0;
import in.swiggy.android.mxn.databinding.c1;
import in.swiggy.android.mxn.n;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.searchsuggestion.j;
import in.swiggy.android.searchsuggestion.j0;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends z {
    public static final SparseIntArray D;
    public j0 A;
    public c1 B;
    public long C;
    public final View w;
    public final AppCompatImageView x;
    public final ConstraintLayout y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(j.divider_view, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, D);
        View view2 = (View) objArrX[3];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = view2;
        this.x = appCompatImageView;
        this.y = constraintLayout;
        this.z = dlsTextView;
        this.C = -1L;
        appCompatImageView.setTag(null);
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
        this.A = (j0) obj;
        synchronized (this) {
            this.C |= 8;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:38:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        int i2;
        c1 c1Var;
        ColorDrawable colorDrawable;
        SpannableStringBuilder spannableStringBuilder;
        ObservableInt observableInt;
        synchronized (this) {
            j2 = this.C;
            j3 = 0;
            this.C = 0L;
        }
        j0 j0Var = this.A;
        int i3 = 0;
        if ((31 & j2) != 0) {
            if ((j2 & 24) == 0 || j0Var == null) {
                c1Var = null;
                spannableStringBuilder = null;
            } else {
                spannableStringBuilder = j0Var.f64190g;
                c1Var = this.B;
                if (c1Var == null) {
                    c1Var = new c1(29);
                    this.B = c1Var;
                }
                c1Var.b = j0Var;
            }
            if ((j2 & 25) == j3) {
                colorDrawable = null;
            } else {
                ObservableField observableField = j0Var != null ? j0Var.f64193j : null;
                R(0, observableField);
                if (observableField != null) {
                    colorDrawable = (ColorDrawable) observableField.e();
                } else {
                    colorDrawable = null;
                }
            }
            if ((j2 & 26) != j3) {
                j4 = 28;
                ObservableInt observableInt2 = j0Var != null ? (ObservableInt) j0Var.f64194k.getF87262a() : null;
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i2 = observableInt2.b;
                }
                if ((j2 & j4) != j3) {
                    observableInt = j0Var != null ? (ObservableInt) j0Var.f64189f.getF87262a() : null;
                    R(2, observableInt);
                    if (observableInt != null) {
                        i3 = observableInt.b;
                    }
                }
            } else {
                j4 = 28;
            }
            i2 = 0;
            if ((j2 & j4) != j3) {
                observableInt = j0Var != null ? (ObservableInt) j0Var.f64189f.getF87262a() : null;
                R(2, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                }
            }
        } else {
            j3 = 0;
            j4 = 28;
            i2 = 0;
            c1Var = null;
            colorDrawable = null;
            spannableStringBuilder = null;
        }
        if ((j2 & j4) != j3) {
            AppCompatImageView appCompatImageView = this.x;
            int i4 = c0.f58299a;
            appCompatImageView.getClass();
            appCompatImageView.setColorFilter(i3);
        }
        if ((24 & j2) != j3) {
            if (z.p >= 4) {
                this.y.setContentDescription(spannableStringBuilder);
            }
            com.facebook.appevents.c.o0(this.y, c1Var);
            com.bumptech.glide.d.y0(this.z, spannableStringBuilder);
        }
        if ((j2 & 26) != j3) {
            v.F(this.y, i2);
        }
        if ((j2 & 25) != j3) {
            this.y.setBackground(colorDrawable);
        }
        if ((j2 & 16) != j3) {
            ConstraintLayout constraintLayout = this.y;
            com.facebook.appevents.c.W(constraintLayout, constraintLayout.getResources().getString(n.action_open), null, null, null, null);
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
