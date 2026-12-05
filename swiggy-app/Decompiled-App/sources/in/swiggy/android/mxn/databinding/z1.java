package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class z1 extends androidx.databinding.z {
    public static final SparseIntArray z;
    public in.swiggy.android.mxn.grid.viewmodels.oos.d w;
    public final CardContainer x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.viewLess, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, z);
        this.y = -1L;
        CardContainer cardContainer = (CardContainer) objArrX[0];
        this.x = cardContainer;
        cardContainer.setTag(null);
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
        Z((in.swiggy.android.mxn.grid.viewmodels.oos.d) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.grid.viewmodels.oos.d dVar) {
        this.w = dVar;
        synchronized (this) {
            this.y |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        Function0 function0;
        in.swiggy.android.dls.cardcontainer.a aVar;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.mxn.grid.viewmodels.oos.d dVar = this.w;
        long j3 = j2 & 3;
        if (j3 == 0 || dVar == null) {
            function0 = null;
            aVar = null;
        } else {
            function0 = (Function0) dVar.q.getF87262a();
            aVar = new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.n.b, in.swiggy.android.dls.cardcontainer.f.n, in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56);
        }
        if (j3 != 0) {
            com.facebook.appevents.c.o0(this.x, function0);
            this.x.setDataModel(aVar);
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
