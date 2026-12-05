package in.swiggy.android.track.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.tabs.TabsComponent;

/* JADX INFO: loaded from: classes7.dex */
public final class k0 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public in.swiggy.android.track.v4.viewmodels.p A;
    public long B;
    public final TabsComponent w;
    public final DlsTextView x;
    public final ConstraintLayout y;
    public final LinearLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.tab_component, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, C);
        TabsComponent tabsComponent = (TabsComponent) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        this.w = tabsComponent;
        this.x = dlsTextView;
        this.y = constraintLayout;
        this.z = linearLayout;
        this.B = -1L;
        dlsTextView.setTag(null);
        constraintLayout.setTag(null);
        linearLayout.setTag(null);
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
                this.B |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.track.v4.viewmodels.p) obj);
        return true;
    }

    public final void Z(in.swiggy.android.track.v4.viewmodels.p pVar) {
        this.A = pVar;
        synchronized (this) {
            this.B |= 4;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.p pVar = this.A;
        int i2 = 0;
        String str2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                str = null;
            } else {
                MutableLiveData mutableLiveData = pVar != null ? pVar.U : null;
                O(0, mutableLiveData);
                if (mutableLiveData != null) {
                    str = (String) mutableLiveData.getValue();
                } else {
                    str = null;
                }
            }
            long j3 = j2 & 14;
            if (j3 != 0) {
                MutableLiveData mutableLiveData2 = pVar != null ? pVar.Y : null;
                O(1, mutableLiveData2);
                i2 = (mutableLiveData2 != null ? (String) mutableLiveData2.getValue() : null) != null ? 1 : 0;
                if (j3 != 0) {
                    j2 |= i2 != 0 ? 32L : 16L;
                }
                i2 = i2 != 0 ? 8 : 4;
            }
            str2 = str;
        }
        if ((j2 & 13) != 0) {
            com.bumptech.glide.d.y0(this.x, str2);
        }
        if ((j2 & 14) != 0) {
            kotlin.jvm.internal.m.d(this.z, i2);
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
            this.B = 8L;
        }
        C();
    }
}
