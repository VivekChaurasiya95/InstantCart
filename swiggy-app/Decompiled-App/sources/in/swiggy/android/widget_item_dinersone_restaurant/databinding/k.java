package in.swiggy.android.widget_item_dinersone_restaurant.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget_item_dinersone_restaurant.t;
import in.swiggy.android.widget_item_dinersone_restaurant.w;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends z {
    public static final SparseIntArray A;
    public final CardContainer w;
    public final DlsTextView x;
    public t y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(w.view_all, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, null, A);
        CardContainer cardContainer = (CardContainer) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = cardContainer;
        this.x = dlsTextView;
        this.z = -1L;
        cardContainer.setTag(null);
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
        Z((t) obj);
        return true;
    }

    public final void Z(t tVar) {
        this.y = tVar;
        synchronized (this) {
            this.z |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        t tVar = this.y;
        long j3 = j2 & 7;
        int i2 = 0;
        if (j3 != 0) {
            ObservableInt observableInt = tVar != null ? tVar.X : null;
            R(0, observableInt);
            if (observableInt != null) {
                i2 = observableInt.b;
            }
        }
        if (j3 != 0) {
            com.facebook.appevents.c.k0(this.w, i2);
            com.facebook.appevents.c.l0(this.w, i2);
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
