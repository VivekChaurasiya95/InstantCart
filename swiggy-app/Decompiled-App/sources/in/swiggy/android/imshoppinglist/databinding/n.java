package in.swiggy.android.imshoppinglist.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import in.swiggy.android.dls.icon.DlsIcon;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends z {
    public static final SparseIntArray B;
    public long A;
    public final DlsIcon w;
    public final CardView x;
    public in.swiggy.android.imshoppinglist.shoppingListV2.search.j y;
    public a z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.info, 2);
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.tv, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, B);
        DlsIcon dlsIcon = (DlsIcon) objArrX[1];
        CardView cardView = (CardView) objArrX[0];
        this.w = dlsIcon;
        this.x = cardView;
        this.A = -1L;
        dlsIcon.setTag(null);
        cardView.setTag(null);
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
            this.A |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (in.swiggy.android.imshoppinglist.shoppingListV2.search.j) obj;
        synchronized (this) {
            this.A |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        a aVar;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.imshoppinglist.shoppingListV2.search.j jVar = this.y;
        long j3 = 7 & j2;
        a aVar2 = null;
        boolean z = false;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || jVar == null) {
                aVar = null;
            } else {
                aVar = this.z;
                if (aVar == null) {
                    aVar = new a(2);
                    this.z = aVar;
                }
                aVar.b = jVar;
            }
            ObservableBoolean observableBoolean = jVar != null ? jVar.q : null;
            R(0, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            aVar2 = aVar;
        }
        if ((j2 & 6) != 0) {
            com.facebook.appevents.c.o0(this.w, aVar2);
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0(this.x, z);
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
            this.A = 4L;
        }
        C();
    }
}
