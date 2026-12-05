package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class q7 extends androidx.databinding.z {
    public long w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        FrameLayout frameLayout = (FrameLayout) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = -1L;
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
            this.w |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.w = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.w != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.w = 2L;
        }
        C();
    }
}
