package in.swiggy.android.track.databinding;

import android.view.View;
import android.widget.RatingBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class x extends androidx.databinding.z {
    public long A;
    public final RatingBar w;
    public final DlsTextView x;
    public final DlsTextView y;
    public in.swiggy.android.track.v4.viewmodels.b z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, null);
        RatingBar ratingBar = (RatingBar) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        this.w = ratingBar;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.A = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        ratingBar.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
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
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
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
        this.z = (in.swiggy.android.track.v4.viewmodels.b) obj;
        synchronized (this) {
            this.A |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        int i2;
        in.swiggy.android.dls.span.e eVar;
        in.swiggy.android.dls.span.e eVar2;
        int iF;
        synchronized (this) {
            j2 = this.A;
            j3 = 0;
            this.A = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.b bVar = this.z;
        int i3 = 0;
        in.swiggy.android.dls.span.e eVar3 = null;
        if ((63 & j2) != 0) {
            if ((j2 & 49) == 0) {
                eVar2 = null;
            } else {
                MutableLiveData mutableLiveData = bVar != null ? bVar.f67463i : null;
                O(0, mutableLiveData);
                if (mutableLiveData != null) {
                    eVar2 = (in.swiggy.android.dls.span.e) mutableLiveData.getValue();
                } else {
                    eVar2 = null;
                }
            }
            if ((j2 & 50) != 0) {
                MutableLiveData mutableLiveData2 = bVar != null ? bVar.f67465k : null;
                O(1, mutableLiveData2);
                iF = androidx.databinding.z.F(mutableLiveData2 != null ? (Integer) mutableLiveData2.getValue() : null);
            } else {
                iF = 0;
            }
            long j5 = j2 & 52;
            j4 = 56;
            if (j5 != j3) {
                MutableLiveData mutableLiveData3 = bVar != null ? bVar.f67466l : null;
                O(2, mutableLiveData3);
                boolean zG = androidx.databinding.z.G(mutableLiveData3 != null ? (Boolean) mutableLiveData3.getValue() : null);
                if (j5 != j3) {
                    j2 |= zG ? 128L : 64L;
                }
                if (!zG) {
                    i3 = 8;
                }
            }
            if ((j2 & 56) != j3) {
                MutableLiveData mutableLiveData4 = bVar != null ? bVar.f67464j : null;
                O(3, mutableLiveData4);
                if (mutableLiveData4 != null) {
                    eVar3 = (in.swiggy.android.dls.span.e) mutableLiveData4.getValue();
                }
            }
            i2 = i3;
            i3 = iF;
            eVar = eVar3;
        } else {
            j3 = 0;
            j4 = 56;
            i2 = 0;
            eVar = null;
            eVar2 = null;
        }
        if ((j2 & 50) != j3) {
            this.w.setNumStars(i3);
        }
        if ((j2 & j4) != j3) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.x, eVar);
        }
        if ((j2 & 52) != j3) {
            kotlin.jvm.internal.m.d(this.x, i2);
        }
        if ((j2 & 49) != j3) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.y, eVar2);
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
            this.A = 32L;
        }
        C();
    }
}
