package in.swiggy.android.searchsuggestion.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.searchsuggestion.j;
import in.swiggy.android.searchsuggestion.l;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends z {
    public static final SparseIntArray A;
    public final FrameLayout w;
    public final View x;
    public final DlsTextView y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(j.rotate_view, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, A);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        View view2 = (View) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = frameLayout;
        this.x = view2;
        this.y = dlsTextView;
        this.z = -1L;
        frameLayout.setTag(null);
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
        if (225 != i2) {
            return false;
        }
        if (obj != null) {
            defpackage.e.c();
            return false;
        }
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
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
        if ((3 & j2) != 0) {
            com.facebook.appevents.c.o0(this.w, null);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.y, null);
            if (z.p >= 4) {
                this.y.setContentDescription(null);
            }
        }
        if ((j2 & 2) != 0) {
            DlsTextView dlsTextView = this.y;
            com.facebook.appevents.c.W(dlsTextView, dlsTextView.getResources().getString(l.action_search), null, null, null, null);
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
            this.z = 2L;
        }
        C();
    }
}
