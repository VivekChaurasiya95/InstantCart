package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class w0 extends androidx.databinding.z {
    public static final SparseIntArray z;
    public final ComposeView w;
    public in.swiggy.android.mxn.feature.stackedwidget.placeholder.e x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.tv_title, 2);
        sparseIntArray.put(in.swiggy.android.mxn.k.tv_description, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, z);
        ComposeView composeView = (ComposeView) objArrX[1];
        this.w = composeView;
        this.y = -1L;
        composeView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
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
            this.y |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.x = (in.swiggy.android.mxn.feature.stackedwidget.placeholder.e) obj;
        synchronized (this) {
            this.y |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.mxn.feature.stackedwidget.placeholder.e eVar = this.x;
        long j3 = j2 & 7;
        kotlinx.coroutines.flow.c0 c0Var = null;
        if (j3 != 0) {
            c0Var = eVar != null ? (kotlinx.coroutines.flow.c0) eVar.f59215f.getF87262a() : null;
            androidx.databinding.b0.a(this, 0, c0Var);
            if (c0Var != null) {
            }
        }
        if (j3 != 0) {
            in.swiggy.android.widget.multisizemxn.item.n.J(this.w, c0Var);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 4L;
        }
        C();
    }
}
