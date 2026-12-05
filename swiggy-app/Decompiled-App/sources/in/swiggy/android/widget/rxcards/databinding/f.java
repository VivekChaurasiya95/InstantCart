package in.swiggy.android.widget.rxcards.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends z {
    public static final androidx.work.impl.model.z B;
    public long A;
    public final CardView w;
    public final RecyclerView x;
    public final in.swiggy.android.widget.restaurant.commons.databinding.i y;
    public in.swiggy.android.widget.rxcards.viewmodels.rdg.j z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(4);
        B = zVar;
        zVar.Q(1, new String[]{"layout_dish_v4_info_restaurant_view"}, new int[]{3}, new int[]{in.swiggy.android.widget.restaurant.commons.f.layout_dish_v4_info_restaurant_view});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, B, null);
        CardView cardView = (CardView) objArrX[0];
        RecyclerView recyclerView = (RecyclerView) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        in.swiggy.android.widget.restaurant.commons.databinding.i iVar = (in.swiggy.android.widget.restaurant.commons.databinding.i) objArrX[3];
        this.w = cardView;
        this.x = recyclerView;
        this.y = iVar;
        this.A = -1L;
        cardView.setTag(null);
        recyclerView.setTag(null);
        linearLayout.setTag(null);
        if (iVar != null) {
            iVar.f10148k = this;
        }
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
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.widget.rxcards.viewmodels.rdg.j) obj;
        synchronized (this) {
            this.A |= 8;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        int i3;
        ArrayList arrayList;
        in.swiggy.android.dash.tracking.m mVar;
        in.swiggy.android.widget.restaurant.commons.k kVar;
        int i4;
        synchronized (this) {
            j2 = this.A;
            j3 = 0;
            this.A = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.rdg.j jVar = this.z;
        long j6 = 29 & j2;
        int i5 = 0;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j6 != 0) {
            if ((j2 & 24) == 0 || jVar == null) {
                j5 = 28;
                i3 = 0;
                i4 = 0;
                arrayList = null;
                mVar = null;
                kVar = null;
            } else {
                kVar = jVar.D;
                if (kVar == null) {
                    Intrinsics.l("restaurantDetailsDataModel");
                    throw null;
                }
                arrayList = jVar.C;
                mVar = jVar.L;
                j5 = 28;
                i3 = jVar.F;
                i4 = jVar.E;
            }
            if ((j2 & 25) != j3) {
                j4 = 25;
                ObservableInt observableInt = jVar != null ? jVar.I : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i5 = observableInt.b;
                }
            } else {
                j4 = 25;
            }
            if ((j2 & j5) != j3) {
                ObservableFloat observableFloat = jVar != null ? jVar.G : null;
                R(2, observableFloat);
                if (observableFloat != null) {
                    f2 = observableFloat.b;
                }
            }
            i2 = i5;
            i5 = i4;
        } else {
            j3 = 0;
            j4 = 25;
            j5 = 28;
            i2 = 0;
            i3 = 0;
            arrayList = null;
            mVar = null;
            kVar = null;
        }
        long j7 = 16 & j2;
        HashMap mapA = j7 != j3 ? in.swiggy.android.widget.rxcards.mapper.a.a() : null;
        if ((j2 & j5) != j3) {
            this.w.setCardElevation(f2);
        }
        if ((j2 & 24) != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.a0(this.w, i5, i3);
            com.facebook.appevents.c.q0(this.x, mVar);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, arrayList);
            this.y.Z(kVar);
        }
        if ((j2 & j4) != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.L(this.x, i2);
        }
        if (j7 != j3) {
            coil3.svg.internal.a.M(this.x);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.x, mapA, false, false, null, null, 0, 0, null, false, null);
        }
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.A != 0) {
                    return true;
                }
                return this.y.p();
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
        this.y.t();
        C();
    }
}
