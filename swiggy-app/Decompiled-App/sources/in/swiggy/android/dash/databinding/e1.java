package in.swiggy.android.dash.databinding;

import android.text.SpannableString;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class e1 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z A;
    public final h0 w;
    public final DlsTextView x;
    public in.swiggy.android.dash.timeline.list.viewModel.component.q y;
    public long z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(3);
        A = zVar;
        zVar.Q(0, new String[]{"layout_delivery_image_phone"}, new int[]{2}, new int[]{in.swiggy.android.dash.i.layout_delivery_image_phone});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, A, null);
        h0 h0Var = (h0) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = h0Var;
        this.x = dlsTextView;
        this.z = -1L;
        if (h0Var != null) {
            h0Var.f10148k = this;
        }
        ((ConstraintLayout) objArrX[0]).setTag(null);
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
                this.z |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 4;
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
            this.z |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (in.swiggy.android.dash.timeline.list.viewModel.component.q) obj;
        synchronized (this) {
            this.z |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    /* JADX WARN: Code duplicated, block: B:35:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x007c  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        Function0 function0;
        String str;
        SpannableString spannableString;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.z;
            j3 = 0;
            this.z = 0L;
        }
        in.swiggy.android.dash.timeline.list.viewModel.component.q qVar = this.y;
        int iF = 0;
        if ((55 & j2) != 0) {
            if ((j2 & 49) == 0) {
                spannableString = null;
            } else {
                ObservableField observableField2 = qVar != null ? qVar.f41098e : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    spannableString = (SpannableString) observableField2.e();
                } else {
                    spannableString = null;
                }
            }
            function0 = ((j2 & 48) == 0 || qVar == null) ? null : qVar.f41100g;
            if ((j2 & 50) != j3) {
                ObservableField observableField3 = qVar != null ? qVar.f41101h : null;
                j4 = 52;
                R(1, observableField3);
                if (observableField3 != null) {
                    str = (String) observableField3.e();
                }
                if ((j2 & j4) != j3) {
                    if (qVar != null) {
                        observableField = qVar.f41099f;
                    } else {
                        observableField = null;
                    }
                    R(2, observableField);
                    iF = androidx.databinding.z.F(observableField != null ? (Integer) observableField.e() : null);
                }
            } else {
                j4 = 52;
            }
            str = null;
            if ((j2 & j4) != j3) {
                if (qVar != null) {
                    observableField = qVar.f41099f;
                } else {
                    observableField = null;
                }
                R(2, observableField);
                iF = androidx.databinding.z.F(observableField != null ? (Integer) observableField.e() : null);
            }
        } else {
            j3 = 0;
            j4 = 52;
            function0 = null;
            str = null;
            spannableString = null;
        }
        if ((j2 & 48) != j3) {
            this.w.Z(function0);
        }
        if ((j2 & 50) != j3) {
            this.w.a0(str);
        }
        if ((j2 & j4) != j3) {
            kotlin.jvm.internal.m.d(this.w.f10142e, iF);
        }
        if ((j2 & 49) != j3) {
            com.bumptech.glide.d.y0(this.x, spannableString);
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.z != 0) {
                    return true;
                }
                return this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 32L;
        }
        this.w.t();
        C();
    }
}
