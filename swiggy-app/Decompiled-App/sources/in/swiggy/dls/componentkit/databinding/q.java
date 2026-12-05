package in.swiggy.dls.componentkit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyle;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends androidx.databinding.z {
    public static final SparseIntArray E;
    public final AppCompatImageView A;
    public final AppCompatImageView B;
    public in.swiggy.dls.componentkit.overflow.viewholders.b C;
    public long D;
    public final DlsTextView w;
    public final ConstraintLayout x;
    public final View y;
    public final FrameLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.componentkit.g.lhs_action_icon, 3);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.fl_rhs_data, 4);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.rhs_icon, 5);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.rhs_text, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, E);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view2 = (View) objArrX[2];
        FrameLayout frameLayout = (FrameLayout) objArrX[4];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[5];
        this.w = dlsTextView;
        this.x = constraintLayout;
        this.y = view2;
        this.z = frameLayout;
        this.A = appCompatImageView;
        this.B = appCompatImageView2;
        this.D = -1L;
        dlsTextView.setTag(null);
        constraintLayout.setTag(null);
        view2.setTag(null);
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
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.D |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.dls.componentkit.overflow.viewholders.b) obj);
        return true;
    }

    public final void Z(in.swiggy.dls.componentkit.overflow.viewholders.b bVar) {
        this.C = bVar;
        synchronized (this) {
            this.D |= 4;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        TextStyle textStyle;
        String str;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.dls.componentkit.overflow.viewholders.b bVar = this.C;
        int i2 = 0;
        String str2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                str = null;
            } else {
                ObservableField observableField = bVar != null ? bVar.z : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            textStyle = ((j2 & 12) == 0 || bVar == null) ? null : bVar.A;
            long j3 = j2 & 14;
            if (j3 != 0) {
                ObservableBoolean observableBoolean = bVar != null ? bVar.y : null;
                R(1, observableBoolean);
                boolean z = observableBoolean != null ? observableBoolean.b : false;
                if (j3 != 0) {
                    j2 |= z ? 32L : 16L;
                }
                if (!z) {
                    i2 = 8;
                }
            }
            str2 = str;
        } else {
            textStyle = null;
        }
        if ((13 & j2) != 0) {
            com.bumptech.glide.d.y0(this.w, str2);
        }
        if ((12 & j2) != 0) {
            this.w.setTextStyle(textStyle);
        }
        if ((j2 & 14) != 0) {
            this.y.setVisibility(i2);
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
