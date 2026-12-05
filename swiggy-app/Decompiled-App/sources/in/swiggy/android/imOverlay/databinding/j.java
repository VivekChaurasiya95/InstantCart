package in.swiggy.android.imOverlay.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends z {
    public static final SparseIntArray C;
    public final ShimmerFrameLayout A;
    public long B;
    public final LinearLayout w;
    public final View x;
    public boolean y;
    public in.swiggy.android.imOverlay.multivariant.viewmodel.k z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imOverlay.e.view1, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, C);
        LinearLayout linearLayout = (LinearLayout) objArrX[2];
        View view2 = (View) objArrX[4];
        this.w = linearLayout;
        this.x = view2;
        this.B = -1L;
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
        this.A = shimmerFrameLayout;
        shimmerFrameLayout.setTag(null);
        ((ConstraintLayout) objArrX[1]).setTag(null);
        Object obj = objArrX[3];
        if (obj != null) {
            View view3 = (View) obj;
            int i2 = in.swiggy.android.imOverlay.e.view1;
            if (com.facebook.appevents.c.u(view3, i2) != null) {
                i2 = in.swiggy.android.imOverlay.e.view2;
                if (com.facebook.appevents.c.u(view3, i2) != null) {
                    i2 = in.swiggy.android.imOverlay.e.view3;
                    if (com.facebook.appevents.c.u(view3, i2) != null) {
                        i2 = in.swiggy.android.imOverlay.e.view4;
                        if (com.facebook.appevents.c.u(view3, i2) != null) {
                            i2 = in.swiggy.android.imOverlay.e.view5;
                            if (com.facebook.appevents.c.u(view3, i2) != null) {
                                i2 = in.swiggy.android.imOverlay.e.view6;
                                if (com.facebook.appevents.c.u(view3, i2) != null) {
                                }
                            }
                        }
                    }
                }
            }
            com.google.gson.internal.c.s("Missing required view with ID: ".concat(view3.getResources().getResourceName(i2)));
            throw null;
        }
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
            this.B |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            this.z = (in.swiggy.android.imOverlay.multivariant.viewmodel.k) obj;
            synchronized (this) {
                this.B |= 2;
            }
            c(225);
            C();
            return true;
        }
        if (96 != i2) {
            return false;
        }
        this.y = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.B |= 4;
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
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.imOverlay.multivariant.viewmodel.k kVar = this.z;
        boolean z = this.y;
        long j3 = 11 & j2;
        ObservableArrayList observableArrayList = null;
        if (j3 != 0) {
            if (kVar != null) {
                observableArrayList = kVar.b;
                dVarA = kVar.a();
                map = kVar.f52621a;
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
            com.facebook.appevents.c.z0(this.A, z);
        }
        if (j3 != 0) {
            in.swiggy.android.listingkit.e.o(this.w, observableArrayList, map, dVarA);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 8L;
        }
        C();
    }
}
