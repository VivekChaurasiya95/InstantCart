package in.swiggy.dls.dodigitalmenu.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends z {
    public static final androidx.work.impl.model.z I;
    public static final SparseIntArray J;
    public final ShimmerFrameLayout A;
    public final k B;
    public final k C;
    public final k D;
    public final i E;
    public final i F;
    public final i G;
    public long H;
    public final o w;
    public final LinearLayout x;
    public final LinearLayout y;
    public final LinearLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(12);
        I = zVar;
        zVar.Q(1, new String[]{"layout_dm_favorites_shimmer"}, new int[]{10}, new int[]{in.swiggy.dls.dodigitalmenu.d.layout_dm_favorites_shimmer});
        int i2 = in.swiggy.dls.dodigitalmenu.d.item_single_dm_menu_shimmer;
        zVar.Q(2, new String[]{"item_single_dm_menu_shimmer", "item_single_dm_menu_shimmer", "item_single_dm_menu_shimmer"}, new int[]{4, 5, 6}, new int[]{i2, i2, i2});
        int i3 = in.swiggy.dls.dodigitalmenu.d.item_grid_dm_menu_shimmer;
        zVar.Q(3, new String[]{"item_grid_dm_menu_shimmer", "item_grid_dm_menu_shimmer", "item_grid_dm_menu_shimmer"}, new int[]{7, 8, 9}, new int[]{i3, i3, i3});
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.header_block, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 12, I, J);
        o oVar = (o) objArrX[10];
        LinearLayout linearLayout = (LinearLayout) objArrX[11];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[2];
        LinearLayout linearLayout3 = (LinearLayout) objArrX[3];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
        this.w = oVar;
        this.x = linearLayout;
        this.y = linearLayout2;
        this.z = linearLayout3;
        this.A = shimmerFrameLayout;
        this.H = -1L;
        if (oVar != null) {
            oVar.f10148k = this;
        }
        linearLayout2.setTag(null);
        linearLayout3.setTag(null);
        ((ConstraintLayout) objArrX[1]).setTag(null);
        k kVar = (k) objArrX[4];
        this.B = kVar;
        if (kVar != null) {
            kVar.f10148k = this;
        }
        k kVar2 = (k) objArrX[5];
        this.C = kVar2;
        if (kVar2 != null) {
            kVar2.f10148k = this;
        }
        k kVar3 = (k) objArrX[6];
        this.D = kVar3;
        if (kVar3 != null) {
            kVar3.f10148k = this;
        }
        i iVar = (i) objArrX[7];
        this.E = iVar;
        if (iVar != null) {
            iVar.f10148k = this;
        }
        i iVar2 = (i) objArrX[8];
        this.F = iVar2;
        if (iVar2 != null) {
            iVar2.f10148k = this;
        }
        i iVar3 = (i) objArrX[9];
        this.G = iVar3;
        if (iVar3 != null) {
            iVar3.f10148k = this;
        }
        shimmerFrameLayout.setTag(null);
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
            this.H |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
        this.C.J(lifecycleOwner);
        this.D.J(lifecycleOwner);
        this.E.J(lifecycleOwner);
        this.F.J(lifecycleOwner);
        this.G.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        if ((j2 & 2) != 0) {
            in.swiggy.android.discovery.b.S(this.A, true);
        }
        this.B.h();
        this.C.h();
        this.D.h();
        this.E.h();
        this.F.h();
        this.G.h();
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.H != 0) {
                    return true;
                }
                return this.B.p() || this.C.p() || this.D.p() || this.E.p() || this.F.p() || this.G.p() || this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = 2L;
        }
        this.B.t();
        this.C.t();
        this.D.t();
        this.E.t();
        this.F.t();
        this.G.t();
        this.w.t();
        C();
    }
}
