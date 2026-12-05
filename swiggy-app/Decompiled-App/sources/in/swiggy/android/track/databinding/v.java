package in.swiggy.android.track.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class v extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final DlsIcon w;
    public final DlsTextView x;
    public final SwiggyCommonRecyclerView y;
    public in.swiggy.android.track.v4.viewmodels.a z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.order_item_summary_half_card_container, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, B);
        DlsIcon dlsIcon = (DlsIcon) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[3];
        this.w = dlsIcon;
        this.x = dlsTextView;
        this.y = swiggyCommonRecyclerView;
        this.A = -1L;
        dlsIcon.setTag(null);
        dlsTextView.setTag(null);
        ((CoordinatorLayout) objArrX[0]).setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.track.v4.viewmodels.a) obj;
        synchronized (this) {
            this.A |= 8;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        androidx.databinding.q qVar;
        String str;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.a aVar = this.z;
        int iF = 0;
        if ((31 & j2) != 0) {
            if ((j2 & 25) == 0) {
                str = null;
            } else {
                MutableLiveData mutableLiveData = aVar != null ? aVar.f67457l : null;
                O(0, mutableLiveData);
                if (mutableLiveData != null) {
                    str = (String) mutableLiveData.getValue();
                } else {
                    str = null;
                }
            }
            if ((j2 & 26) != 0) {
                ObservableField observableField = aVar != null ? aVar.f67455j : null;
                R(1, observableField);
                iF = androidx.databinding.z.F(observableField != null ? (Integer) observableField.e() : null);
            }
            if ((j2 & 28) != 0) {
                qVar = aVar != null ? aVar.f67456k : null;
                T(2, qVar);
            } else {
                qVar = null;
            }
        } else {
            qVar = null;
            str = null;
        }
        long j3 = 16 & j2;
        HashMap map = j3 != 0 ? (HashMap) in.swiggy.android.track.q.f66373c.getF87262a() : null;
        if ((26 & j2) != 0) {
            kotlin.jvm.internal.m.d(this.w, iF);
        }
        if ((j2 & 25) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & 28) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, qVar);
        }
        if (j3 != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, map, true, false, null, null, 0, 0, null, false, null);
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
