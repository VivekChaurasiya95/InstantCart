package in.swiggy.dls.componentkit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class x1 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z B;
    public static final SparseIntArray C;
    public long A;
    public final AppCompatImageView w;
    public final View x;
    public final w1 y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(5);
        B = zVar;
        zVar.Q(0, new String[]{"dls_ck_rating_items_images"}, new int[]{1}, new int[]{in.swiggy.dls.componentkit.i.dls_ck_rating_items_images});
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.componentkit.g.divider, 2);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.title, 3);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.arrow_icon, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, B, C);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[4];
        View view2 = (View) objArrX[2];
        w1 w1Var = (w1) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        this.w = appCompatImageView;
        this.x = view2;
        this.y = w1Var;
        this.z = dlsTextView;
        this.A = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        if (w1Var != null) {
            w1Var.f10148k = this;
        }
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
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.A = 0L;
        }
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.A != 0) {
                    return true;
                }
                return this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 2L;
        }
        this.y.t();
        C();
    }
}
