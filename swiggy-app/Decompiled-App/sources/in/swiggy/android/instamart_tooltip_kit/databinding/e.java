package in.swiggy.android.instamart_tooltip_kit.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends z {
    public static final /* synthetic */ int z = 0;
    public final ImageView w;
    public String x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, null, null);
        ImageView imageView = (ImageView) objArrX[1];
        this.w = imageView;
        this.y = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        this.w.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (211 != i2) {
            return false;
        }
        Z((String) obj);
        return true;
    }

    public final void Z(String str) {
        this.x = str;
        synchronized (this) {
            this.y |= 1;
        }
        c(211);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        String str = this.x;
        if ((j2 & 3) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.w, str);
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
