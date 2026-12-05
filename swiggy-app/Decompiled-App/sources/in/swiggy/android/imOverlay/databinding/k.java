package in.swiggy.android.imOverlay.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends z {
    public static final SparseIntArray E;
    public boolean A;
    public in.swiggy.android.imOverlay.multivariant.viewmodel.i B;
    public final ShimmerFrameLayout C;
    public long D;
    public final LinearLayout w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imOverlay.e.view1, 2);
        sparseIntArray.put(in.swiggy.android.imOverlay.e.view2, 3);
        sparseIntArray.put(in.swiggy.android.imOverlay.e.view3, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, E);
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        View view2 = (View) objArrX[2];
        View view3 = (View) objArrX[3];
        View view4 = (View) objArrX[4];
        this.w = linearLayout;
        this.x = view2;
        this.y = view3;
        this.z = view4;
        this.D = -1L;
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
        this.C = shimmerFrameLayout;
        shimmerFrameLayout.setTag(null);
        linearLayout.setTag(null);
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
            this.D |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            this.B = (in.swiggy.android.imOverlay.multivariant.viewmodel.i) obj;
            synchronized (this) {
                this.D |= 2;
            }
            c(225);
            C();
            return true;
        }
        if (96 != i2) {
            return false;
        }
        this.A = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.D |= 4;
        }
        c(96);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        Map map;
        in.swiggy.android.commonsui.view.decorations.d dVarA;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.imOverlay.multivariant.viewmodel.i iVar = this.B;
        boolean z = this.A;
        long j3 = 11 & j2;
        ObservableArrayList observableArrayList = null;
        if (j3 != 0) {
            if (iVar != null) {
                observableArrayList = iVar.b;
                dVarA = iVar.a();
                map = iVar.f52621a;
            } else {
                map = null;
                dVarA = null;
            }
            T(0, observableArrayList);
        } else {
            map = null;
            dVarA = null;
        }
        if ((j2 & 12) != 0) {
            com.facebook.appevents.c.z0(this.C, z);
        }
        if (j3 != 0) {
            in.swiggy.android.listingkit.e.o(this.w, observableArrayList, map, dVarA);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 8L;
        }
        C();
    }
}
