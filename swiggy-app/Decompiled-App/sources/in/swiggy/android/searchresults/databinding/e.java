package in.swiggy.android.searchresults.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.searchresults.j;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends z {
    public static final SparseIntArray J;
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public in.swiggy.android.searchresults.shimmer.b F;
    public final ShimmerFrameLayout G;
    public final LinearLayout H;
    public long I;
    public final ShimmerFrameLayout w;
    public final ConstraintLayout x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(j.view1, 8);
        sparseIntArray.put(j.view2, 9);
        sparseIntArray.put(j.view3, 10);
        sparseIntArray.put(j.view4, 11);
        sparseIntArray.put(j.view5, 12);
        sparseIntArray.put(j.view5_2, 13);
        sparseIntArray.put(j.guideline_50, 14);
        sparseIntArray.put(j.view6, 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 16, null, J);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        View view2 = (View) objArrX[8];
        View view3 = (View) objArrX[9];
        View view4 = (View) objArrX[10];
        View view5 = (View) objArrX[11];
        View view6 = (View) objArrX[12];
        View view7 = (View) objArrX[13];
        View view8 = (View) objArrX[15];
        this.w = shimmerFrameLayout;
        this.x = constraintLayout;
        this.y = view2;
        this.z = view3;
        this.A = view4;
        this.B = view5;
        this.C = view6;
        this.D = view7;
        this.E = view8;
        this.I = -1L;
        shimmerFrameLayout.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        ShimmerFrameLayout shimmerFrameLayout2 = (ShimmerFrameLayout) objArrX[3];
        this.G = shimmerFrameLayout2;
        shimmerFrameLayout2.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[4];
        this.H = linearLayout;
        linearLayout.setTag(null);
        Object obj = objArrX[5];
        if (obj != null) {
            in.swiggy.android.clusterwidget.databinding.a.f((View) obj);
        }
        Object obj2 = objArrX[6];
        if (obj2 != null) {
            in.swiggy.android.clusterwidget.databinding.a.f((View) obj2);
        }
        Object obj3 = objArrX[7];
        if (obj3 != null) {
            in.swiggy.android.clusterwidget.databinding.a.f((View) obj3);
        }
        constraintLayout.setTag(null);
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
            this.I |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.F = (in.swiggy.android.searchresults.shimmer.b) obj;
        synchronized (this) {
            this.I |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean zG;
        int i2;
        float dimension;
        boolean zBooleanValue;
        boolean z;
        synchronized (this) {
            j2 = this.I;
            this.I = 0L;
        }
        in.swiggy.android.searchresults.shimmer.b bVar = this.F;
        boolean z2 = false;
        if ((j2 & 7) != 0) {
            long j3 = j2 & 6;
            if (j3 != 0) {
                if (bVar != null) {
                    zBooleanValue = ((Boolean) bVar.f64112e.getF87262a()).booleanValue();
                    i2 = bVar.b;
                    z = bVar.f64109a;
                } else {
                    zBooleanValue = false;
                    i2 = 0;
                    z = false;
                }
                if (j3 != 0) {
                    j2 |= z ? 16L : 8L;
                }
                dimension = this.H.getResources().getDimension(z ? in.swiggy.android.commonsui.ui.g.dimen_8dp : in.swiggy.android.commonsui.ui.g.dimen_12dp);
            } else {
                i2 = 0;
                z = false;
                dimension = 0.0f;
                zBooleanValue = false;
            }
            ObservableField observableField = bVar != null ? bVar.f64111d : null;
            R(0, observableField);
            zG = z.G(observableField != null ? (Boolean) observableField.e() : null);
            z2 = z;
        } else {
            zG = false;
            i2 = 0;
            dimension = 0.0f;
            zBooleanValue = false;
        }
        if ((6 & j2) != 0) {
            com.facebook.appevents.c.z0(this.w, z2);
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.w, zBooleanValue);
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.G, zBooleanValue);
            m.j0(this.H, dimension);
            in.swiggy.android.mvvm.bindingadapters.b.A0(this.x, i2);
        }
        if ((j2 & 7) != 0) {
            in.swiggy.android.instamart_widgets.di.b.e0(this.x, zG);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 4L;
        }
        C();
    }
}
