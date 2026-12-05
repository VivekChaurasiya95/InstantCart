package in.swiggy.android.widgetitem.menufooter.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.menucommons.viewmodel.e;
import in.swiggy.android.widgetitem.menufooter.d;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends z {
    public static final SparseIntArray B;
    public long A;
    public final DlsTextView w;
    public final DlsTextView x;
    public e y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(d.point, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, B);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.A = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.z = constraintLayout;
        constraintLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (e) obj;
        synchronized (this) {
            this.A |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        e eVar = this.y;
        long j3 = 7 & j2;
        boolean z = false;
        String str = null;
        if (j3 != 0) {
            String str2 = ((j2 & 6) == 0 || eVar == null) ? null : eVar.f56181a;
            ObservableBoolean observableBoolean = eVar != null ? eVar.f56184e : null;
            R(0, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            str = str2;
        }
        if ((j2 & 6) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
            com.bumptech.glide.d.y0(this.x, str);
        }
        if (j3 != 0) {
            m.e(this.z, Boolean.valueOf(z));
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
            this.A = 4L;
        }
        C();
    }
}
