package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.shimmer.ShimmerFrameLayout;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class v2 extends androidx.databinding.z {
    public static final SparseIntArray H;
    public final View A;
    public final View B;
    public final View C;
    public final ShimmerFrameLayout D;
    public Boolean E;
    public in.swiggy.android.feature.home.viewmodel.a F;
    public long G;
    public final LinearLayout w;
    public final View x;
    public final RecyclerView y;
    public final RecyclerView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.linear_shimmer_container, 8);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_card_container, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, null, H);
        LinearLayout linearLayout = (LinearLayout) objArrX[4];
        View view2 = (View) objArrX[5];
        RecyclerView recyclerView = (RecyclerView) objArrX[7];
        RecyclerView recyclerView2 = (RecyclerView) objArrX[6];
        View view3 = (View) objArrX[1];
        View view4 = (View) objArrX[2];
        View view5 = (View) objArrX[3];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
        this.w = linearLayout;
        this.x = view2;
        this.y = recyclerView;
        this.z = recyclerView2;
        this.A = view3;
        this.B = view4;
        this.C = view5;
        this.D = shimmerFrameLayout;
        this.G = -1L;
        linearLayout.setTag(null);
        view2.setTag(null);
        recyclerView.setTag(null);
        recyclerView2.setTag(null);
        view3.setTag(null);
        view4.setTag(null);
        view5.setTag(null);
        shimmerFrameLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.feature.home.viewmodel.a) obj);
            return true;
        }
        if (223 != i2) {
            return false;
        }
        Z((Boolean) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.E = bool;
        synchronized (this) {
            this.G |= 2;
        }
        c(223);
        C();
    }

    public final void a0(in.swiggy.android.feature.home.viewmodel.a aVar) {
        this.F = aVar;
        synchronized (this) {
            this.G |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z2;
        in.swiggy.android.feature.listing.decorations.a aVar;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.feature.home.viewmodel.a aVar2 = this.F;
        Boolean bool = this.E;
        long j3 = 4 & j2;
        HashMap map = j3 != 0 ? (HashMap) in.swiggy.android.feature.listing.a.f49481a.getF87262a() : null;
        long j4 = 5 & j2;
        if (j4 == 0 || aVar2 == null) {
            z = false;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            arrayList = null;
            arrayList2 = null;
            z2 = false;
            aVar = null;
        } else {
            z2 = aVar2.f49092e;
            arrayList = aVar2.n;
            i3 = aVar2.f49096i;
            arrayList2 = aVar2.o;
            i4 = aVar2.f49099l;
            i5 = aVar2.b;
            z = aVar2.f49094g;
            i2 = aVar2.f49090c;
            aVar = aVar2.f49100m;
        }
        long j5 = j2 & 6;
        if (j4 != 0) {
            com.facebook.appevents.c.z0(this.w, z2);
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.x, i4);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, arrayList2);
            kotlin.jvm.internal.m.c0(i3, this.y);
            com.facebook.appevents.c.z0(this.y, z);
            _COROUTINE.a.E(this.y, aVar);
            _COROUTINE.a.E(this.z, aVar);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, arrayList);
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.A, i5);
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.A, i2);
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.B, i5);
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.B, i2);
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.C, i5);
        }
        if (j3 != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, map, false, false, null, null, 0, 0, null, false, null);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.z, map, false, false, null, null, 0, 0, null, false, null);
        }
        if (j5 != 0) {
            kotlin.jvm.internal.m.e(this.D, bool);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 4L;
        }
        C();
    }
}
