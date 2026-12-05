package in.swiggy.android.widget.rxcards.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends z {
    public static final androidx.work.impl.model.z C;
    public in.swiggy.android.widget.rxcards.viewmodels.rig.r A;
    public long B;
    public final MaterialCardView w;
    public final in.swiggy.android.widget.restaurant.commons.databinding.b x;
    public final in.swiggy.android.widget.restaurant.commons.databinding.i y;
    public final RecyclerView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(5);
        C = zVar;
        zVar.Q(1, new String[]{"layout_dish_markers", "layout_dish_v4_info_restaurant_view"}, new int[]{3, 4}, new int[]{in.swiggy.android.widget.restaurant.commons.f.layout_dish_markers, in.swiggy.android.widget.restaurant.commons.f.layout_dish_v4_info_restaurant_view});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, C, null);
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        in.swiggy.android.widget.restaurant.commons.databinding.b bVar = (in.swiggy.android.widget.restaurant.commons.databinding.b) objArrX[3];
        in.swiggy.android.widget.restaurant.commons.databinding.i iVar = (in.swiggy.android.widget.restaurant.commons.databinding.i) objArrX[4];
        RecyclerView recyclerView = (RecyclerView) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        this.w = materialCardView;
        this.x = bVar;
        this.y = iVar;
        this.z = recyclerView;
        this.B = -1L;
        materialCardView.setTag(null);
        if (bVar != null) {
            bVar.f10148k = this;
        }
        if (iVar != null) {
            iVar.f10148k = this;
        }
        recyclerView.setTag(null);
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
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 2;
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
            this.B |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.widget.rxcards.viewmodels.rig.r) obj;
        synchronized (this) {
            this.B |= 8;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        int i2;
        boolean z;
        int i3;
        in.swiggy.android.widget.restaurant.commons.k kVarI;
        ArrayList arrayList;
        in.swiggy.android.dash.tracking.m mVar;
        BusinessLine businessLine;
        int i4;
        BusinessLine businessLine2;
        synchronized (this) {
            j2 = this.B;
            j3 = 0;
            this.B = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.rig.r rVar = this.A;
        long j4 = 25 & j2;
        int i5 = 0;
        if (j4 != 0) {
            if ((j2 & 24) != 0) {
                if (rVar != null) {
                    kVarI = rVar.i();
                    arrayList = rVar.E;
                    businessLine2 = rVar.f78110k;
                    mVar = rVar.V;
                    i3 = rVar.H;
                    i4 = rVar.G;
                } else {
                    i4 = 0;
                    i3 = 0;
                    kVarI = null;
                    arrayList = null;
                    businessLine2 = null;
                    mVar = null;
                }
                z = kVarI != null ? kVarI.g0 : false;
            } else {
                j3 = 0;
                i4 = 0;
                z = false;
                i3 = 0;
                kVarI = null;
                arrayList = null;
                businessLine2 = null;
                mVar = null;
            }
            ObservableInt observableInt = rVar != null ? rVar.O : null;
            R(0, observableInt);
            i2 = observableInt != null ? observableInt.b : 0;
            businessLine = businessLine2;
            i5 = i4;
        } else {
            j3 = 0;
            i2 = 0;
            z = false;
            i3 = 0;
            kVarI = null;
            arrayList = null;
            mVar = null;
            businessLine = null;
        }
        long j5 = 24 & j2;
        HashMap mapA = j5 != j3 ? in.swiggy.android.widget.rxcards.mapper.a.a() : null;
        if (j5 != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.a0(this.w, i5, i3);
            com.facebook.appevents.c.z0(this.x.f10142e, z);
            this.x.Z(kVarI);
            this.y.Z(kVarI);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, arrayList);
            com.facebook.appevents.c.q0(this.z, mVar);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.z, mapA, false, false, null, null, 0, 0, businessLine, false, null);
        }
        if ((j2 & 16) != j3) {
            coil3.svg.internal.a.M(this.z);
        }
        if (j4 != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.L(this.z, i2);
        }
        this.x.h();
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.B != 0) {
                    return true;
                }
                return this.x.p() || this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 16L;
        }
        this.x.t();
        this.y.t();
        C();
    }
}
