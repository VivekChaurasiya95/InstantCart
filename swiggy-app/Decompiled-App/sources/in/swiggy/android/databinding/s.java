package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final AppCompatImageView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public in.swiggy.android.viewmodelfactoryutils.f z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.message_vertical_start_guideline, 4);
        sparseIntArray.put(in.swiggy.android.s.message_vertical_end_guideline, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, B);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        this.w = appCompatImageView;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.A = -1L;
        constraintLayout.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 == 0) {
            synchronized (this) {
                this.A |= 1;
            }
            return true;
        }
        if (i3 == 49) {
            synchronized (this) {
                this.A |= 2;
            }
            return true;
        }
        if (i3 == 204) {
            synchronized (this) {
                this.A |= 4;
            }
            return true;
        }
        if (i3 != 45) {
            return false;
        }
        synchronized (this) {
            this.A |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.viewmodelfactoryutils.f fVar = (in.swiggy.android.viewmodelfactoryutils.f) obj;
        R(0, fVar);
        this.z = fVar;
        synchronized (this) {
            this.A |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.viewmodelfactoryutils.f fVar = this.z;
        String str2 = null;
        int i2 = 0;
        if ((31 & j2) != 0) {
            str = ((j2 & 21) == 0 || fVar == null) ? null : fVar.f68432g;
            if ((j2 & 25) != 0 && fVar != null) {
                str2 = fVar.f68433h;
            }
            if ((j2 & 19) != 0 && fVar != null) {
                i2 = fVar.f68431f;
            }
        } else {
            str = null;
        }
        if ((19 & j2) != 0) {
            this.w.setImageResource(i2);
        }
        if ((j2 & 25) != 0) {
            com.bumptech.glide.d.y0(this.x, str2);
        }
        if ((j2 & 21) != 0) {
            com.bumptech.glide.d.y0(this.y, str);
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
            this.A = 16L;
        }
        C();
    }
}
