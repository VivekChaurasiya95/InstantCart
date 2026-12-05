package in.swiggy.android.commonapp.databinding;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;

/* JADX INFO: loaded from: classes4.dex */
public final class s7 extends androidx.databinding.z {
    public long A;
    public final ConstraintLayout w;
    public final AppCompatImageView x;
    public in.swiggy.android.discovery.usecases.b2 y;
    public com.example.widget_inline_filters.databinding.b z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        this.w = constraintLayout;
        this.x = appCompatImageView;
        this.A = -1L;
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
                this.A |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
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
            this.A |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.discovery.usecases.b2) obj);
        return true;
    }

    public final void Z(in.swiggy.android.discovery.usecases.b2 b2Var) {
        this.y = b2Var;
        synchronized (this) {
            this.A |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        int i2;
        int i3;
        Integer num;
        com.example.widget_inline_filters.databinding.b bVar;
        GradientDrawable gradientDrawableD;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.discovery.usecases.b2 b2Var = this.y;
        if ((31 & j2) != 0) {
            if ((j2 & 25) == 0) {
                num = null;
            } else {
                ObservableField observableField = b2Var != null ? b2Var.o : null;
                R(0, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
            }
            if ((j2 & 30) != 0) {
                j3 = 0;
                if (b2Var != null) {
                    observableInt = b2Var.f42792m;
                    observableInt2 = b2Var.n;
                } else {
                    observableInt = null;
                    observableInt2 = null;
                }
                j4 = 24;
                R(1, observableInt);
                R(2, observableInt2);
                i2 = observableInt != null ? observableInt.b : 0;
                i3 = observableInt2 != null ? observableInt2.b : 0;
            } else {
                j3 = 0;
                j4 = 24;
                i2 = 0;
                i3 = 0;
            }
            if ((j2 & j4) == j3 || b2Var == null) {
                bVar = null;
            } else {
                bVar = this.z;
                if (bVar == null) {
                    bVar = new com.example.widget_inline_filters.databinding.b(20);
                    this.z = bVar;
                }
                bVar.b = b2Var;
            }
        } else {
            j3 = 0;
            j4 = 24;
            i2 = 0;
            i3 = 0;
            num = null;
            bVar = null;
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.o0(this.w, bVar);
        }
        if ((j2 & 30) != j3) {
            ConstraintLayout constraintLayout = this.w;
            int i4 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
            constraintLayout.getClass();
            Drawable background = constraintLayout.getBackground();
            if (background instanceof GradientDrawable) {
                gradientDrawableD = (GradientDrawable) background;
            } else {
                gradientDrawableD = com.swiggy.assure.v1.x0.d(0);
                gradientDrawableD.setCornerRadius(in.swiggy.android.menupage.fragment.g.j(12.0f, constraintLayout.getContext()));
            }
            gradientDrawableD.setStroke(2, i3);
            gradientDrawableD.setColor(i2);
            constraintLayout.setBackground(gradientDrawableD);
        }
        if ((j2 & 25) != j3) {
            AppCompatImageView appCompatImageView = this.x;
            int i5 = in.swiggy.android.mxn.bindingadapters.w.f58362a;
            appCompatImageView.getClass();
            try {
                if (num != null) {
                    appCompatImageView.setImageTintList(ColorStateList.valueOf(num.intValue()));
                } else {
                    appCompatImageView.setImageTintList(null);
                }
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.h("ImageTint", "Error setting image tint: " + e2.getMessage());
            }
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 16L;
        }
        C();
    }
}
