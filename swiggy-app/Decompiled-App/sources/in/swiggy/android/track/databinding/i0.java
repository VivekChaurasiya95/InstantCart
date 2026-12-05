package in.swiggy.android.track.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class i0 extends androidx.databinding.z {
    public final AppCompatImageView w;
    public long x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        AppCompatImageView appCompatImageView = (AppCompatImageView) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = appCompatImageView;
        this.x = -1L;
        appCompatImageView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.x = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.x = 1L;
        }
        C();
    }
}
