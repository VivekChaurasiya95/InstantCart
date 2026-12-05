package in.swiggy.android.nux.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mxn.databinding.c1;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends androidx.databinding.z {
    public static final SparseIntArray E;
    public final RelativeLayout A;
    public in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a B;
    public c1 C;
    public long D;
    public final ConstraintLayout w;
    public final DlsTextView x;
    public final AppCompatImageView y;
    public final NormalButton z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.nux.f.progress_layout, 4);
        sparseIntArray.put(in.swiggy.android.nux.f.tv_heading, 5);
        sparseIntArray.put(in.swiggy.android.nux.f.tv_desc, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, E);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        NormalButton normalButton = (NormalButton) objArrX[2];
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[4];
        this.w = constraintLayout;
        this.x = dlsTextView;
        this.y = appCompatImageView;
        this.z = normalButton;
        this.A = relativeLayout;
        this.D = -1L;
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        appCompatImageView.setTag(null);
        normalButton.setTag(null);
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
                this.D |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 2;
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
            this.D |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a) obj;
        synchronized (this) {
            this.D |= 8;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        ThemeType themeType;
        c1 c1Var;
        in.swiggy.android.dls.button.a aVar;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a aVar2 = this.B;
        int iF = 0;
        if ((31 & j2) != 0) {
            if ((j2 & 25) != 0) {
                ObservableField observableField = aVar2 != null ? aVar2.f60748f : null;
                R(0, observableField);
                iF = androidx.databinding.z.F(observableField != null ? (Integer) observableField.e() : null);
            }
            if ((j2 & 26) == 0) {
                aVar = null;
            } else {
                ObservableField observableField2 = aVar2 != null ? aVar2.f60746d : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    aVar = (in.swiggy.android.dls.button.a) observableField2.e();
                } else {
                    aVar = null;
                }
            }
            if ((j2 & 24) == 0 || aVar2 == null) {
                j3 = 28;
                c1Var = null;
            } else {
                c1Var = this.C;
                if (c1Var == null) {
                    j3 = 28;
                    c1Var = new c1(11);
                    this.C = c1Var;
                } else {
                    j3 = 28;
                }
                c1Var.b = aVar2;
            }
            if ((j2 & j3) == 0) {
                themeType = null;
            } else {
                ObservableField observableField3 = aVar2 != null ? aVar2.f60747e : null;
                R(2, observableField3);
                if (observableField3 != null) {
                    themeType = (ThemeType) observableField3.e();
                } else {
                    themeType = null;
                }
            }
        } else {
            j3 = 28;
            themeType = null;
            c1Var = null;
            aVar = null;
        }
        if ((16 & j2) != 0) {
            kotlin.jvm.internal.u.f(this.w, true, true);
            this.z.setButtonType(ButtonType.Primary);
            this.z.setButtonSize(NormalButtonSize.Large);
        }
        if ((j2 & 24) != 0) {
            com.facebook.appevents.c.o0(this.x, c1Var);
        }
        if ((j2 & 25) != 0) {
            com.facebook.appevents.c.i0(this.y, iF);
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.e.S(this.z, themeType);
        }
        if ((j2 & 26) != 0) {
            com.bumptech.glide.e.R(this.z, aVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 16L;
        }
        C();
    }
}
