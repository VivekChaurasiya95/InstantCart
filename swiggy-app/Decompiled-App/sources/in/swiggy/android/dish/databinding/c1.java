package in.swiggy.android.dish.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class c1 extends androidx.databinding.z {
    public final NormalButton A;
    public b1 B;
    public a1 C;
    public long D;
    public final DlsTextView w;
    public final LinearLayout x;
    public in.swiggy.android.dish.customisation.viewmodels.b0 y;
    public final NormalButton z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[2];
        this.w = dlsTextView;
        this.x = linearLayout;
        this.D = -1L;
        relativeLayout.setTag(null);
        dlsTextView.setTag(null);
        NormalButton normalButton = (NormalButton) objArrX[3];
        this.z = normalButton;
        normalButton.setTag(null);
        NormalButton normalButton2 = (NormalButton) objArrX[4];
        this.A = normalButton2;
        normalButton2.setTag(null);
        linearLayout.setTag(null);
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
        if (i2 != 1) {
            return false;
        }
        if (i3 == 0) {
            synchronized (this) {
                this.D |= 2;
            }
            return true;
        }
        if (i3 != 113) {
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
        Z((in.swiggy.android.dish.customisation.viewmodels.b0) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dish.customisation.viewmodels.b0 b0Var) {
        R(1, b0Var);
        this.y = b0Var;
        synchronized (this) {
            this.D |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        String string;
        a1 a1Var;
        b1 b1Var;
        in.swiggy.android.dish.customisation.viewmodels.z zVar;
        in.swiggy.android.dish.customisation.viewmodels.z zVar2;
        synchronized (this) {
            j2 = this.D;
            j3 = 0;
            this.D = 0L;
        }
        in.swiggy.android.dish.customisation.viewmodels.b0 b0Var = this.y;
        long j5 = 15 & j2;
        boolean zIsEmpty = false;
        String strV3 = null;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j5 != 0) {
            if ((j2 & 10) != 0) {
                if (b0Var != null) {
                    zVar2 = new in.swiggy.android.dish.customisation.viewmodels.z(b0Var, 1);
                    zVar = new in.swiggy.android.dish.customisation.viewmodels.z(b0Var, 0);
                } else {
                    zVar = null;
                    zVar2 = null;
                }
                if (zVar2 != null) {
                    a1Var = this.C;
                    if (a1Var == null) {
                        a1Var = new a1(0);
                        this.C = a1Var;
                    }
                    a1Var.b = zVar2;
                } else {
                    a1Var = null;
                }
                if (zVar != null) {
                    b1Var = this.B;
                    if (b1Var == null) {
                        b1Var = new b1(0);
                        this.B = b1Var;
                    }
                    b1Var.b = zVar;
                } else {
                    b1Var = null;
                }
            } else {
                j3 = 0;
                a1Var = null;
                b1Var = null;
            }
            long j6 = j2 & 11;
            j4 = 14;
            if (j6 != j3) {
                ObservableBoolean observableBoolean = b0Var != null ? b0Var.f43404j : null;
                R(0, observableBoolean);
                boolean z = observableBoolean != null ? observableBoolean.b : false;
                if (j6 != j3) {
                    j2 |= z ? 32L : 16L;
                }
                string = this.A.getResources().getString(z ? in.swiggy.android.dish.j.use_defaults : in.swiggy.android.dish.j.repeat_text);
            } else {
                string = null;
            }
            long j7 = j2 & 14;
            if (j7 != j3) {
                strV3 = b0Var != null ? b0Var.V3() : null;
                zIsEmpty = strV3 != null ? strV3.isEmpty() : false;
                if (j7 != j3) {
                    j2 |= zIsEmpty ? 128L : 64L;
                }
                boolean z2 = !zIsEmpty;
                dimension = this.x.getResources().getDimension(zIsEmpty ? in.swiggy.android.dls.h.spacing_x_small : in.swiggy.android.dls.h.spacing_large);
                zIsEmpty = z2;
            }
        } else {
            j3 = 0;
            j4 = 14;
            string = null;
            a1Var = null;
            b1Var = null;
        }
        if ((j2 & j4) != j3) {
            com.bumptech.glide.d.y0(this.w, strV3);
            com.facebook.appevents.c.z0(this.w, zIsEmpty);
            kotlin.jvm.internal.m.j0(this.x, dimension);
        }
        if ((j2 & 10) != j3) {
            com.facebook.appevents.c.o0(this.z, a1Var);
            com.facebook.appevents.c.o0(this.A, b1Var);
        }
        if ((8 & j2) != j3) {
            NormalButton normalButton = this.z;
            com.facebook.appevents.c.W(normalButton, null, normalButton.getResources().getString(in.swiggy.android.dish.j.accessibility_role_button), null, null, null);
            this.A.setButtonType(ButtonType.Positive);
            NormalButton normalButton2 = this.A;
            com.facebook.appevents.c.W(normalButton2, null, normalButton2.getResources().getString(in.swiggy.android.dish.j.accessibility_role_button), null, null, null);
        }
        if ((j2 & 11) != j3) {
            com.bumptech.glide.d.y0(this.A, string);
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
            this.D = 8L;
        }
        C();
    }
}
