package in.swiggy.android.dochatbot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.dls.button.NormalButton;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends z {
    public static final SparseIntArray z;
    public final NormalButton w;
    public in.swiggy.android.dochatbot.viewmodels.c x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dochatbot.d.info_icon, 2);
        sparseIntArray.put(in.swiggy.android.dochatbot.d.error_title, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, z);
        NormalButton normalButton = (NormalButton) objArrX[1];
        this.w = normalButton;
        this.y = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        normalButton.setTag(null);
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
        this.x = (in.swiggy.android.dochatbot.viewmodels.c) obj;
        synchronized (this) {
            this.y |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.dochatbot.viewmodels.c cVar = this.x;
        long j3 = j2 & 3;
        in.swiggy.android.dochatbot.viewmodels.b bVar = (j3 == 0 || cVar == null) ? null : new in.swiggy.android.dochatbot.viewmodels.b(cVar, 0);
        if (j3 != 0) {
            com.facebook.appevents.c.o0(this.w, bVar);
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
