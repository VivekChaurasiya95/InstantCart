package in.swiggy.android.mxn.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class k0 extends androidx.databinding.z {
    public static final SparseIntArray A;
    public final DlsTextView w;
    public in.swiggy.android.mxn.instamart.grid.viewModel.marker.e x;
    public final ConstraintLayout y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.dotText, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, A);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = dlsTextView;
        this.z = -1L;
        dlsTextView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.y = constraintLayout;
        constraintLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.x = (in.swiggy.android.mxn.instamart.grid.viewModel.marker.e) obj;
        synchronized (this) {
            this.z |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        float dimension;
        Resources resources;
        int i2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.mxn.instamart.grid.viewModel.marker.e eVar = this.x;
        long j3 = j2 & 7;
        in.swiggy.android.dls.span.e eVar2 = null;
        if (j3 != 0) {
            in.swiggy.android.dls.span.e eVar3 = ((j2 & 6) == 0 || eVar == null) ? null : eVar.f59854d;
            ObservableBoolean observableBoolean = eVar != null ? eVar.f59855e : null;
            R(0, observableBoolean);
            boolean z = observableBoolean != null ? observableBoolean.b : false;
            if (j3 != 0) {
                j2 |= z ? 16L : 8L;
            }
            ConstraintLayout constraintLayout = this.y;
            if (z) {
                resources = constraintLayout.getResources();
                i2 = in.swiggy.android.mxn.i.dimen_32dp;
            } else {
                resources = constraintLayout.getResources();
                i2 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
            }
            dimension = resources.getDimension(i2);
            eVar2 = eVar3;
        } else {
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if ((j2 & 6) != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.w, eVar2);
        }
        if ((j2 & 7) != 0) {
            in.swiggy.android.network.interceptors.v.A(this.y, dimension);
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
            this.z = 4L;
        }
        C();
    }
}
