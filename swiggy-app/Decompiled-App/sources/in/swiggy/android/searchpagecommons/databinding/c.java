package in.swiggy.android.searchpagecommons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.view.SwiggyImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends z {
    public static final SparseIntArray A;
    public final SwiggyImageView w;
    public in.swiggy.android.searchpagecommons.filterpopup.c x;
    public b y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.searchpagecommons.d.one_filter_tooltip_layout, 2);
        sparseIntArray.put(in.swiggy.android.searchpagecommons.d.tvToolTipText, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, A);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[1];
        this.w = swiggyImageView;
        this.z = -1L;
        frameLayout.setTag(null);
        swiggyImageView.setTag(null);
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
        this.x = (in.swiggy.android.searchpagecommons.filterpopup.c) obj;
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
        b bVar;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.searchpagecommons.filterpopup.c cVar = this.x;
        long j3 = j2 & 3;
        if (j3 == 0 || cVar == null) {
            bVar = null;
        } else {
            bVar = this.y;
            if (bVar == null) {
                bVar = new b(0);
                this.y = bVar;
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
