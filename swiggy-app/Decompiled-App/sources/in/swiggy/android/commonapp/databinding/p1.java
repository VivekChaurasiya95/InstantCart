package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;

/* JADX INFO: loaded from: classes4.dex */
public final class p1 extends androidx.databinding.z {
    public final ComposeView w;
    public kotlinx.coroutines.flow.c0 x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        ComposeView composeView = (ComposeView) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.w = composeView;
        this.y = -1L;
        composeView.setTag(null);
        frameLayout.setTag(null);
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
        if (37 != i2) {
            return false;
        }
        Z((kotlinx.coroutines.flow.c0) obj);
        return true;
    }

    public final void Z(kotlinx.coroutines.flow.c0 c0Var) {
        androidx.databinding.b0.a(this, 0, c0Var);
        this.x = c0Var;
        synchronized (this) {
            this.y |= 1;
        }
        c(37);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        kotlinx.coroutines.flow.c0 c0Var = this.x;
        long j3 = j2 & 3;
        if (j3 != 0 && c0Var != null) {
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
            this.y = 2L;
        }
        C();
    }
}
