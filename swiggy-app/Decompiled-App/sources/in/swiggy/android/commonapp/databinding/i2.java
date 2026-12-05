package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.compose.ui.platform.ComposeView;

/* JADX INFO: loaded from: classes4.dex */
public final class i2 extends androidx.databinding.z {
    public final ComposeView w;
    public int x;
    public int y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        ComposeView composeView = (ComposeView) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = composeView;
        this.z = -1L;
        composeView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (216 == i2) {
            this.x = ((Integer) obj).intValue();
            synchronized (this) {
                this.z |= 1;
            }
            c(216);
            C();
            return true;
        }
        if (223 != i2) {
            return false;
        }
        this.y = ((Integer) obj).intValue();
        synchronized (this) {
            this.z |= 2;
        }
        c(223);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        int i2 = this.x;
        int i3 = this.y;
        long j3 = 5 & j2;
        float f2 = j3 != 0 ? i2 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        long j4 = j2 & 6;
        if (j3 != 0 && androidx.databinding.z.p >= 11) {
            this.w.setTranslationY(f2);
        }
        if (j4 != 0) {
            kotlin.jvm.internal.m.d(this.w, i3);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 4L;
        }
        C();
    }
}
