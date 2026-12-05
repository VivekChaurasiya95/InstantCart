package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;

/* JADX INFO: loaded from: classes4.dex */
public final class f6 extends androidx.databinding.z {
    public e6 A;
    public long B;
    public final NormalButton w;
    public final AppCompatImageView x;
    public final DlsTextView y;
    public in.swiggy.android.feature.rating.sampling.viewmodel.c z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, null);
        NormalButton normalButton = (NormalButton) objArrX[3];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = normalButton;
        this.x = appCompatImageView;
        this.y = dlsTextView;
        this.B = -1L;
        normalButton.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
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
        Z((in.swiggy.android.feature.rating.sampling.viewmodel.c) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.rating.sampling.viewmodel.c cVar) {
        this.z = cVar;
        synchronized (this) {
            this.B |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        String str;
        String str2;
        String str3;
        e6 e6Var;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.feature.rating.sampling.viewmodel.c cVar = this.z;
        e6 e6Var2 = null;
        str = null;
        String str4 = null;
        if ((31 & j2) != 0) {
            j3 = 0;
            if ((j2 & 24) == 0 || cVar == null) {
                e6Var = null;
            } else {
                e6Var = this.A;
                if (e6Var == null) {
                    e6Var = new e6(0);
                    this.A = e6Var;
                }
                e6Var.b = cVar;
            }
            if ((j2 & 25) == 0) {
                str2 = null;
            } else {
                ObservableField observableField2 = cVar != null ? cVar.t : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 26) != 0) {
                ObservableField observableField3 = cVar != null ? cVar.u : null;
                j4 = 28;
                R(1, observableField3);
                if (observableField3 != null) {
                    str3 = (String) observableField3.e();
                }
                if ((j2 & j4) != 0) {
                    if (cVar != null) {
                        observableField = cVar.v;
                    } else {
                        observableField = null;
                    }
                    R(2, observableField);
                    if (observableField != null) {
                        str4 = (String) observableField.e();
                    }
                }
                str = str4;
                e6Var2 = e6Var;
            } else {
                j4 = 28;
            }
            str3 = null;
            if ((j2 & j4) != 0) {
                if (cVar != null) {
                    observableField = cVar.v;
                } else {
                    observableField = null;
                }
                R(2, observableField);
                if (observableField != null) {
                    str4 = (String) observableField.e();
                }
            }
            str = str4;
            e6Var2 = e6Var;
        } else {
            j3 = 0;
            j4 = 28;
            str = null;
            str2 = null;
            str3 = null;
        }
        if ((j2 & 24) != j3) {
            com.facebook.appevents.c.o0(this.w, e6Var2);
        }
        if ((j2 & j4) != j3) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if ((16 & j2) != j3) {
            this.w.setButtonType(ButtonType.Primary);
            com.bumptech.glide.e.S(this.w, ThemeType.INSTAMART_LIGHT);
        }
        if ((j2 & 25) != j3) {
            com.google.android.play.core.splitinstall.l.N(this.x, str2, BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j2 & 26) != j3) {
            com.bumptech.glide.d.y0(this.y, str3);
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
