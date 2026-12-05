package in.swiggy.android.commonapp_kit.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends z {
    public final DlsTextView w;
    public String x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, null, null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = dlsTextView;
        this.y = -1L;
        ((FrameLayout) objArrX[0]).setTag(null);
        dlsTextView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (183 != i2) {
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
        c(183);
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
            com.bumptech.glide.d.y0(this.w, str);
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
