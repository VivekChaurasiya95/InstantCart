package in.swiggy.android.searchpagecommons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends z {
    public static final SparseIntArray B;
    public long A;
    public final AppCompatImageView w;
    public final DlsTextView x;
    public in.swiggy.android.searchpagecommons.filterpopup.c y;
    public b z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.searchpagecommons.d.one_filter_tooltip_layout, 2);
        sparseIntArray.put(in.swiggy.android.searchpagecommons.d.tvToolTipText, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, B);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        this.w = appCompatImageView;
        this.x = dlsTextView;
        this.A = -1L;
        frameLayout.setTag(null);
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
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.searchpagecommons.filterpopup.c) obj);
        return true;
    }

    public final void Z(in.swiggy.android.searchpagecommons.filterpopup.c cVar) {
        this.y = cVar;
        synchronized (this) {
            this.A |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        b bVar;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.searchpagecommons.filterpopup.c cVar = this.y;
        long j3 = j2 & 3;
        if (j3 == 0 || cVar == null) {
            bVar = null;
        } else {
            bVar = this.z;
            if (bVar == null) {
                bVar = new b(1);
                this.z = bVar;
            }
            bVar.b = cVar;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.o0(this.w, bVar);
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
            this.A = 2L;
        }
        C();
    }
}
