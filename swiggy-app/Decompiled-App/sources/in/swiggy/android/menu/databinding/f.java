package in.swiggy.android.menu.databinding;

import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends androidx.databinding.z {
    public in.swiggy.android.menu.footer.b A;
    public long B;
    public final ConstraintLayout w;
    public final ComposeView x;
    public final DlsTextView y;
    public final DlsTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ComposeView composeView = (ComposeView) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        this.w = constraintLayout;
        this.x = composeView;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.B = -1L;
        constraintLayout.setTag(null);
        composeView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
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
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.menu.footer.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.footer.b bVar) {
        this.A = bVar;
        synchronized (this) {
            this.B |= 4;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String str;
        String str2;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.menu.footer.b bVar = this.A;
        in.swiggy.android.composer.dls.superbutton.a aVar = null;
        str = null;
        String str3 = null;
        if ((15 & j2) != 0) {
            in.swiggy.android.composer.dls.superbutton.a aVar2 = ((j2 & 12) == 0 || bVar == null) ? null : bVar.H;
            if ((j2 & 13) != 0) {
                j3 = 0;
                ObservableField observableField2 = bVar != null ? bVar.z : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                }
                if ((j2 & 14) != j3) {
                    if (bVar != null) {
                        observableField = bVar.A;
                    } else {
                        observableField = null;
                    }
                    R(1, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.e();
                    }
                }
                str = str3;
                aVar = aVar2;
            } else {
                j3 = 0;
            }
            str2 = null;
            if ((j2 & 14) != j3) {
                if (bVar != null) {
                    observableField = bVar.A;
                } else {
                    observableField = null;
                }
                R(1, observableField);
                if (observableField != null) {
                    str3 = (String) observableField.e();
                }
            }
            str = str3;
            aVar = aVar2;
        } else {
            j3 = 0;
            str = null;
            str2 = null;
        }
        if ((8 & j2) != j3) {
            kotlin.jvm.internal.u.h(this.w, false, true, false);
        }
        if ((j2 & 12) != j3) {
            ComposeView composeView = this.x;
            composeView.getClass();
            if (aVar != null) {
                composeView.setViewCompositionStrategy(n2.f8101a);
                composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.composer.dls.superbutton.b(aVar), true, 3435571));
            }
        }
        if ((j2 & 13) != j3) {
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if ((j2 & 14) != j3) {
            com.bumptech.glide.d.y0(this.z, str);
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
            this.B = 8L;
        }
        C();
    }
}
