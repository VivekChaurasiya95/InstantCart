package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.OutletTimingData;

/* JADX INFO: loaded from: classes6.dex */
public final class m0 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public in.swiggy.android.fragments.outletTiming.b A;
    public long B;
    public final AppCompatImageView w;
    public final DlsTextView x;
    public final ConstraintLayout y;
    public final RecyclerView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.timingRecyclerView, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, C);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        RecyclerView recyclerView = (RecyclerView) objArrX[3];
        this.w = appCompatImageView;
        this.x = dlsTextView;
        this.y = constraintLayout;
        this.z = recyclerView;
        this.B = -1L;
        appCompatImageView.setTag(null);
        dlsTextView.setTag(null);
        constraintLayout.setTag(null);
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
        this.A = (in.swiggy.android.fragments.outletTiming.b) obj;
        synchronized (this) {
            this.B |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        OutletTimingData outletTimingData;
        in.swiggy.android.feature.landing.service.a aVar;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.fragments.outletTiming.b bVar = this.A;
        long j3 = j2 & 3;
        in.swiggy.android.feature.landing.service.a aVar2 = null;
        if (j3 != 0) {
            if (bVar != null) {
                outletTimingData = (OutletTimingData) bVar.f51436d.getValue(bVar, in.swiggy.android.fragments.outletTiming.b.f51435g[0]);
                aVar = new in.swiggy.android.feature.landing.service.a(bVar, 29);
            } else {
                outletTimingData = null;
                aVar = null;
            }
            str = outletTimingData != null ? outletTimingData.f81603a : null;
            aVar2 = aVar;
        } else {
            str = null;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.o0(this.w, aVar2);
            com.bumptech.glide.d.y0(this.x, str);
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
