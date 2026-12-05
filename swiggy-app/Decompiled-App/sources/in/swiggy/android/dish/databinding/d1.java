package in.swiggy.android.dish.databinding;

import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class d1 extends androidx.databinding.z {
    public in.swiggy.android.dish.customisation.viewmodels.b0 A;
    public boolean B;
    public final NormalButton C;
    public final NormalButton D;
    public b1 E;
    public a1 F;
    public long G;
    public final RelativeLayout w;
    public final DlsTextView x;
    public final LinearLayout y;
    public final NestedScrollView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        NestedScrollView nestedScrollView = (NestedScrollView) objArrX[1];
        this.w = relativeLayout;
        this.x = dlsTextView;
        this.y = linearLayout;
        this.z = nestedScrollView;
        this.G = -1L;
        relativeLayout.setTag(null);
        dlsTextView.setTag(null);
        NormalButton normalButton = (NormalButton) objArrX[4];
        this.C = normalButton;
        normalButton.setTag(null);
        NormalButton normalButton2 = (NormalButton) objArrX[5];
        this.D = normalButton2;
        normalButton2.setTag(null);
        linearLayout.setTag(null);
        nestedScrollView.setTag(null);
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
                this.G |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 == 0) {
            synchronized (this) {
                this.G |= 2;
            }
            return true;
        }
        if (i3 != 113) {
            return false;
        }
        synchronized (this) {
            this.G |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            in.swiggy.android.dish.customisation.viewmodels.b0 b0Var = (in.swiggy.android.dish.customisation.viewmodels.b0) obj;
            R(1, b0Var);
            this.A = b0Var;
            synchronized (this) {
                this.G |= 2;
            }
            c(225);
            C();
            return true;
        }
        if (177 != i2) {
            return false;
        }
        this.B = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.G |= 4;
        }
        c(177);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        b1 b1Var;
        String string;
        a1 a1Var;
        Resources resources;
        int i2;
        in.swiggy.android.dish.customisation.viewmodels.z zVar;
        in.swiggy.android.dish.customisation.viewmodels.z zVar2;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.dish.customisation.viewmodels.b0 b0Var = this.A;
        boolean z2 = this.B;
        long j5 = 27 & j2;
        int i3 = 0;
        String strV3 = null;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j5 != 0) {
            if ((j2 & 18) != 0) {
                j3 = 0;
                if (b0Var != null) {
                    zVar = new in.swiggy.android.dish.customisation.viewmodels.z(b0Var, 1);
                    zVar2 = new in.swiggy.android.dish.customisation.viewmodels.z(b0Var, 0);
                } else {
                    zVar = null;
                    zVar2 = null;
                }
                j4 = 26;
                if (zVar != null) {
                    a1Var = this.F;
                    if (a1Var == null) {
                        a1Var = new a1(1);
                        this.F = a1Var;
                    }
                    a1Var.b = zVar;
                } else {
                    a1Var = null;
                }
                if (zVar2 != null) {
                    b1Var = this.E;
                    if (b1Var == null) {
                        b1Var = new b1(1);
                        this.E = b1Var;
                    }
                    b1Var.b = zVar2;
                } else {
                    b1Var = null;
                }
            } else {
                j3 = 0;
                j4 = 26;
                b1Var = null;
                a1Var = null;
            }
            long j6 = j2 & 19;
            if (j6 != j3) {
                ObservableBoolean observableBoolean = b0Var != null ? b0Var.f43404j : null;
                R(0, observableBoolean);
                boolean z3 = observableBoolean != null ? observableBoolean.b : false;
                if (j6 != j3) {
                    j2 |= z3 ? FileUtils.ONE_KB : 512L;
                }
                string = this.D.getResources().getString(z3 ? in.swiggy.android.dish.j.use_defaults : in.swiggy.android.dish.j.repeat_text);
            } else {
                string = null;
            }
            long j7 = j2 & j4;
            if (j7 != j3) {
                strV3 = b0Var != null ? b0Var.V3() : null;
                boolean zIsEmpty = strV3 != null ? strV3.isEmpty() : false;
                if (j7 != j3) {
                    j2 |= zIsEmpty ? 256L : 128L;
                }
                z = !zIsEmpty;
                LinearLayout linearLayout = this.y;
                if (zIsEmpty) {
                    resources = linearLayout.getResources();
                    i2 = in.swiggy.android.dls.h.spacing_x_small;
                } else {
                    resources = linearLayout.getResources();
                    i2 = in.swiggy.android.dls.h.spacing_large;
                }
                dimension = resources.getDimension(i2);
            } else {
                z = false;
            }
        } else {
            j3 = 0;
            j4 = 26;
            z = false;
            b1Var = null;
            string = null;
            a1Var = null;
        }
        float f2 = dimension;
        long j8 = j2 & 20;
        if (j8 != j3) {
            if (j8 != j3) {
                j2 |= z2 ? 64L : 32L;
            }
            if (z2) {
                i3 = 8;
            }
        }
        if ((j2 & 20) != j3) {
            kotlin.jvm.internal.m.d(this.w, i3);
        }
        if ((j2 & j4) != j3) {
            com.bumptech.glide.d.y0(this.x, strV3);
            com.facebook.appevents.c.z0(this.x, z);
            kotlin.jvm.internal.m.j0(this.y, f2);
            com.facebook.appevents.c.z0(this.z, z);
        }
        if ((j2 & 18) != j3) {
            com.facebook.appevents.c.o0(this.C, a1Var);
            com.facebook.appevents.c.o0(this.D, b1Var);
        }
        if ((16 & j2) != j3) {
            NormalButton normalButton = this.C;
            com.facebook.appevents.c.W(normalButton, null, normalButton.getResources().getString(in.swiggy.android.dish.j.accessibility_role_button), null, null, null);
            this.D.setButtonType(ButtonType.Positive);
            NormalButton normalButton2 = this.D;
            com.facebook.appevents.c.W(normalButton2, null, normalButton2.getResources().getString(in.swiggy.android.dish.j.accessibility_role_button), null, null, null);
        }
        if ((j2 & 19) != j3) {
            com.bumptech.glide.d.y0(this.D, string);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 16L;
        }
        C();
    }
}
