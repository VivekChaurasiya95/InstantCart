package in.swiggy.android.widget.rxcards.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends z {
    public static final androidx.work.impl.model.z B;
    public long A;
    public final MaterialCardView w;
    public final SwiggyCommonRecyclerView x;
    public final in.swiggy.android.widget.restaurant.commons.databinding.k y;
    public in.swiggy.android.widget.rxcards.viewmodels.rdg.l z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(4);
        B = zVar;
        zVar.Q(1, new String[]{"layout_dish_v4_info_restaurant_view_optimised_toing"}, new int[]{3}, new int[]{in.swiggy.android.widget.restaurant.commons.f.layout_dish_v4_info_restaurant_view_optimised_toing});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, B, null);
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        in.swiggy.android.widget.restaurant.commons.databinding.k kVar = (in.swiggy.android.widget.restaurant.commons.databinding.k) objArrX[3];
        this.w = materialCardView;
        this.x = swiggyCommonRecyclerView;
        this.y = kVar;
        this.A = -1L;
        materialCardView.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        linearLayout.setTag(null);
        if (kVar != null) {
            kVar.f10148k = this;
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
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.widget.rxcards.viewmodels.rdg.l) obj;
        synchronized (this) {
            this.A |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        int i3;
        int i4;
        in.swiggy.android.dash.tracking.m mVar;
        in.swiggy.android.dash.timeline.list.viewModel.l lVar;
        in.swiggy.android.widget.restaurant.commons.k kVar;
        ArrayList arrayList;
        synchronized (this) {
            j2 = this.A;
            j3 = 0;
            this.A = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.rdg.l lVar2 = this.z;
        long j7 = 61 & j2;
        int iF = 0;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j7 != 0) {
            if ((j2 & 49) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt = lVar2 != null ? lVar2.I : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & 48) == 0 || lVar2 == null) {
                j5 = 56;
                j6 = 52;
                i2 = 0;
                i4 = 0;
                mVar = null;
                lVar = null;
                kVar = null;
                arrayList = null;
            } else {
                mVar = lVar2.L;
                i2 = lVar2.F;
                j5 = 56;
                lVar = lVar2.U;
                i4 = lVar2.E;
                j6 = 52;
                kVar = lVar2.D;
                if (kVar == null) {
                    Intrinsics.l("restaurantDetailsDataModel");
                    throw null;
                }
                arrayList = lVar2.C;
            }
            if ((j2 & j6) != j3) {
                j4 = 48;
                ObservableFloat observableFloat = lVar2 != null ? lVar2.G : null;
                R(2, observableFloat);
                if (observableFloat != null) {
                    f2 = observableFloat.b;
                }
            } else {
                j4 = 48;
            }
            if ((j2 & j5) != j3) {
                ObservableField observableField = lVar2 != null ? lVar2.S : null;
                R(3, observableField);
                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
            }
        } else {
            j3 = 0;
            j4 = 48;
            j5 = 56;
            j6 = 52;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            mVar = null;
            lVar = null;
            kVar = null;
            arrayList = null;
        }
        float f3 = f2;
        long j8 = 32 & j2;
        HashMap mapA = j8 != j3 ? in.swiggy.android.widget.rxcards.mapper.a.a() : null;
        if ((j2 & j6) != j3) {
            this.w.setCardElevation(f3);
        }
        if ((j2 & j5) != j3) {
            kotlin.jvm.internal.m.e0(this.w, iF);
        }
        if ((j2 & j4) != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.a0(this.w, i4, i2);
            com.facebook.appevents.c.q0(this.x, mVar);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, arrayList);
            in.swiggy.android.commonsui.bindingadapters.g.m0(this.x, lVar);
            this.y.Z(kVar);
        }
        if ((j2 & 49) != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.L(this.x, i3);
        }
        if (j8 != j3) {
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
            this.A = 32L;
        }
        this.y.t();
        C();
    }
}
