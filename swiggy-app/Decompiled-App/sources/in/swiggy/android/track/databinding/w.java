package in.swiggy.android.track.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class w extends androidx.databinding.z {
    public static final androidx.work.impl.model.z B;
    public static final SparseIntArray C;
    public long A;
    public final SwiggyCommonRecyclerView w;
    public final b x;
    public in.swiggy.android.track.v4.viewmodels.widgetvm.c y;
    public final CardContainer z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(6);
        B = zVar;
        zVar.Q(1, new String[]{"callout_widget_header_layout"}, new int[]{3}, new int[]{in.swiggy.android.track.k.callout_widget_header_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.left_bottom_arc, 4);
        sparseIntArray.put(in.swiggy.android.track.j.right_bottom_arc, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, B, C);
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[2];
        b bVar = (b) objArrX[3];
        this.w = swiggyCommonRecyclerView;
        this.x = bVar;
        this.A = -1L;
        swiggyCommonRecyclerView.setTag(null);
        if (bVar != null) {
            bVar.f10148k = this;
        }
        ((ConstraintLayout) objArrX[0]).setTag(null);
        CardContainer cardContainer = (CardContainer) objArrX[1];
        this.z = cardContainer;
        cardContainer.setTag(null);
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
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (in.swiggy.android.track.v4.viewmodels.widgetvm.c) obj;
        synchronized (this) {
            this.A |= 4;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        in.swiggy.android.dls.cardcontainer.a aVar;
        int i2;
        int i3;
        int i4;
        long j3;
        in.swiggy.android.dls.cardcontainer.a aVar2;
        int i5;
        int i6;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.widgetvm.c cVar = this.y;
        long j4 = 8 & j2;
        ObservableArrayList observableArrayList = null;
        HashMap map = j4 != 0 ? (HashMap) in.swiggy.android.track.q.f66374d.getF87262a() : null;
        long j5 = 14 & j2;
        int i7 = 0;
        if (j5 != 0) {
            if ((j2 & 12) == 0 || cVar == null) {
                aVar = null;
                i2 = 0;
                i3 = 0;
                i4 = 0;
            } else {
                in.swiggy.android.dls.cardcontainer.a aVar3 = cVar.u;
                int i8 = cVar.n;
                i2 = cVar.o;
                i3 = cVar.p;
                i4 = cVar.q;
                aVar = aVar3;
                i7 = i8;
            }
            observableArrayList = cVar != null ? cVar.f67665k : null;
            T(1, observableArrayList);
        } else {
            aVar = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
        }
        if (j5 != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, observableArrayList);
        }
        if (j4 != 0) {
            aVar2 = aVar;
            i6 = i4;
            i5 = i3;
            j3 = 0;
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.w, map, true, false, null, null, 0, 0, null, false, null);
        } else {
            j3 = 0;
            aVar2 = aVar;
            i5 = i3;
            i6 = i4;
        }
        if ((j2 & 12) != j3) {
            this.x.Z(cVar);
            kotlin.jvm.internal.m.i0(this.z, i7);
            kotlin.jvm.internal.m.f0(this.z, i2);
            kotlin.jvm.internal.m.j0(this.z, i5);
            kotlin.jvm.internal.m.e0(this.z, i6);
            this.z.setDataModel(aVar2);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.A != 0) {
                    return true;
                }
                return this.x.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 8L;
        }
        this.x.t();
        C();
    }
}
