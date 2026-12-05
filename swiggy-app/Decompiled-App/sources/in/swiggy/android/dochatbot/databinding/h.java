package in.swiggy.android.dochatbot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.z;
import in.swiggy.android.dochatbot.viewmodels.x;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends z {
    public static final SparseIntArray A;
    public final AppCompatImageView w;
    public x x;
    public c y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dochatbot.d.layout_fav_toast, 2);
        sparseIntArray.put(in.swiggy.android.dochatbot.d.tick_icon, 3);
        sparseIntArray.put(in.swiggy.android.dochatbot.d.tv_added_fav, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, A);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        this.w = appCompatImageView;
        this.z = -1L;
        appCompatImageView.setTag(null);
        ((FrameLayout) objArrX[0]).setTag(null);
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
        Z((x) obj);
        return true;
    }

    public final void Z(x xVar) {
        this.x = xVar;
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        c cVar;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        x xVar = this.x;
        long j3 = j2 & 3;
        if (j3 == 0 || xVar == null) {
            cVar = null;
        } else {
            cVar = this.y;
            if (cVar == null) {
                cVar = new c(1);
                this.y = cVar;
            }
            cVar.b = xVar;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.o0(this.w, cVar);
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
