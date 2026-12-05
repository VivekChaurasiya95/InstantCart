package in.swiggy.android.commonapp.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class n2 extends androidx.databinding.z {
    public final DlsIcon A;
    public Boolean B;
    public in.swiggy.android.discovery.viewmodels.i C;
    public l2 D;
    public l2 E;
    public long F;
    public final DlsTextView w;
    public final AppCompatImageView x;
    public final DlsTextView y;
    public final ConstraintLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsIcon dlsIcon = (DlsIcon) objArrX[1];
        this.w = dlsTextView;
        this.x = appCompatImageView;
        this.y = dlsTextView2;
        this.z = constraintLayout;
        this.A = dlsIcon;
        this.F = -1L;
        dlsTextView.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView2.setTag(null);
        constraintLayout.setTag(null);
        dlsIcon.setTag(null);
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
                this.F |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.F |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.discovery.viewmodels.i) obj);
            return true;
        }
        if (223 != i2) {
            return false;
        }
        Z((Boolean) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.B = bool;
        synchronized (this) {
            this.F |= 128;
        }
        c(223);
        C();
    }

    public final void a0(in.swiggy.android.discovery.viewmodels.i iVar) {
        this.C = iVar;
        synchronized (this) {
            this.F |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ae  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        String string;
        Drawable drawableQ;
        String str;
        l2 l2Var;
        String str2;
        Icon icon;
        l2 l2Var2;
        String str3;
        ObservableField observableField;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        in.swiggy.android.discovery.viewmodels.i iVar = this.C;
        Boolean bool = this.B;
        long j6 = 324;
        boolean z = false;
        if ((383 & j2) != 0) {
            long j7 = j2 & 321;
            j4 = 320;
            if (j7 != 0) {
                ObservableBoolean observableBoolean = iVar != null ? iVar.f43258g : null;
                R(0, observableBoolean);
                z = observableBoolean != null ? observableBoolean.b : false;
                if (j7 != 0) {
                    j2 |= z ? FileUtils.ONE_KB : 512L;
                }
                drawableQ = com.bumptech.glide.e.q(this.z.getContext(), z ? in.swiggy.android.commonsui.ui.h.ripple_rectangle : in.swiggy.android.dash.g.white_100_radius_3);
            } else {
                drawableQ = null;
            }
            if ((j2 & 322) == 0) {
                str = null;
            } else {
                ObservableField observableField3 = iVar != null ? iVar.R : null;
                R(1, observableField3);
                if (observableField3 != null) {
                    str = (String) observableField3.e();
                } else {
                    str = null;
                }
            }
            j5 = 368;
            if ((j2 & 324) == 0) {
                str2 = null;
            } else {
                ObservableField observableField4 = iVar != null ? iVar.K : null;
                R(2, observableField4);
                if (observableField4 != null) {
                    str2 = (String) observableField4.e();
                } else {
                    str2 = null;
                }
            }
            j3 = 328;
            if ((j2 & 328) == 0) {
                icon = null;
            } else {
                ObservableField observableField5 = iVar != null ? iVar.z : null;
                R(3, observableField5);
                if (observableField5 != null) {
                    icon = (Icon) observableField5.e();
                } else {
                    icon = null;
                }
            }
            if ((j2 & 368) != 0) {
                if (iVar != null) {
                    observableField = iVar.S;
                    observableField2 = iVar.Q;
                } else {
                    observableField = null;
                    observableField2 = null;
                }
                R(4, observableField);
                R(5, observableField2);
                String str4 = observableField != null ? (String) observableField.e() : null;
                str3 = observableField2 != null ? (String) observableField2.e() : null;
                string = this.w.getResources().getString(in.swiggy.android.commonapp.m.delivering_to_location_line1, str3, str4);
            } else {
                j6 = 324;
                string = null;
                str3 = null;
            }
            if ((j2 & 320) == 0 || iVar == null) {
                l2Var = null;
                l2Var2 = null;
            } else {
                l2Var2 = this.D;
                if (l2Var2 == null) {
                    l2Var2 = new l2(2);
                    this.D = l2Var2;
                }
                l2Var2.b = iVar;
                l2Var = this.E;
                if (l2Var == null) {
                    l2Var = new l2(1);
                    this.E = l2Var;
                }
                l2Var.b = iVar;
            }
        } else {
            j3 = 328;
            j6 = 324;
            j4 = 320;
            j5 = 368;
            string = null;
            drawableQ = null;
            str = null;
            l2Var = null;
            str2 = null;
            icon = null;
            l2Var2 = null;
            str3 = null;
        }
        long j8 = j2 & 384;
        if ((j2 & j5) != 0 && androidx.databinding.z.p >= 4) {
            this.w.setContentDescription(string);
        }
        if ((j2 & 352) != 0) {
            com.bumptech.glide.d.y0(this.w, str3);
        }
        if ((j2 & 321) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
            com.facebook.appevents.c.z0(this.x, z);
            com.facebook.appevents.c.z0(this.y, z);
            this.z.setBackground(drawableQ);
            com.facebook.appevents.c.z0(this.A, z);
        }
        if ((256 & j2) != 0) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.W(this.w);
            DlsTextView dlsTextView = this.w;
            com.facebook.appevents.c.W(dlsTextView, dlsTextView.getResources().getString(in.swiggy.android.menu.h.action_change_content_description), null, null, null, null);
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.W(this.y);
            ConstraintLayout constraintLayout = this.z;
            com.facebook.appevents.c.W(constraintLayout, constraintLayout.getResources().getString(in.swiggy.android.menu.h.action_change_content_description), null, null, null, null);
        }
        if ((j2 & 322) != 0) {
            com.bumptech.glide.d.y0(this.y, str);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.o0(this.z, l2Var);
            com.facebook.appevents.c.o0(this.A, l2Var2);
        }
        if (j8 != 0) {
            kotlin.jvm.internal.m.e(this.z, bool);
        }
        if ((j2 & j6) != 0 && androidx.databinding.z.p >= 4) {
            this.z.setContentDescription(str2);
        }
        if ((j2 & j3) != 0) {
            in.swiggy.android.mvvm.bindingadapters.d.d(this.A, icon);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 256L;
        }
        C();
    }
}
