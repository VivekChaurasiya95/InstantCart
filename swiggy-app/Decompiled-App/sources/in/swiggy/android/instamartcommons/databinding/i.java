package in.swiggy.android.instamartcommons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends h {
    public static final SparseIntArray C;
    public long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.appCompatImageView2, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 10, null, C);
        super(gVar, view, (AppCompatImageView) objArrX[9], (ShimmerFrameLayout) objArrX[2], (DlsTextView) objArrX[1]);
        this.B = -1L;
        this.x.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        ((LinearLayoutCompat) objArrX[3]).setTag(null);
        Object obj = objArrX[4];
        if (obj != null) {
            in.swiggy.android.clusterwidget.databinding.a.h((View) obj);
        }
        Object obj2 = objArrX[5];
        if (obj2 != null) {
            in.swiggy.android.clusterwidget.databinding.a.h((View) obj2);
        }
        Object obj3 = objArrX[6];
        if (obj3 != null) {
            in.swiggy.android.clusterwidget.databinding.a.h((View) obj3);
        }
        Object obj4 = objArrX[7];
        if (obj4 != null) {
            in.swiggy.android.clusterwidget.databinding.a.h((View) obj4);
        }
        Object obj5 = objArrX[8];
        if (obj5 != null) {
            in.swiggy.android.clusterwidget.databinding.a.h((View) obj5);
        }
        this.y.setTag(null);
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
        Z((in.swiggy.android.instamartcommons.imReels.fragment.k) obj);
        return true;
    }

    @Override // in.swiggy.android.instamartcommons.databinding.h
    public final void Z(in.swiggy.android.instamartcommons.imReels.fragment.k kVar) {
        this.z = kVar;
        synchronized (this) {
            this.B |= 1;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean zBooleanValue;
        String str;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.instamartcommons.imReels.fragment.k kVar = this.z;
        long j3 = 3 & j2;
        String str2 = null;
        if (j3 == 0 || kVar == null) {
            zBooleanValue = false;
        } else {
            zBooleanValue = ((Boolean) kVar.r.getF87262a()).booleanValue();
            in.swiggy.android.instamart.config.h hVar = (in.swiggy.android.instamart.config.h) kVar.T.getF87262a();
            if (hVar == null || (str = hVar.f53415a) == null) {
                str2 = "Upgrading your choices";
            } else {
                str2 = StringsKt.T(str) ? null : str;
                if (str2 == null) {
                    str2 = "Upgrading your choices";
                }
            }
        }
        if (j3 != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.x, zBooleanValue);
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if ((j2 & 2) != 0) {
            u.h(this.x, false, true, false);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 2L;
        }
        C();
    }
}
