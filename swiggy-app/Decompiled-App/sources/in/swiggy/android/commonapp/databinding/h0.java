package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class h0 extends androidx.databinding.z {
    public static final SparseIntArray H;
    public final View A;
    public in.swiggy.android.feature.collection.viewmodel.c B;
    public final View C;
    public final View D;
    public final View E;
    public final View F;
    public long G;
    public final LinearLayout w;
    public final ConstraintLayout x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.view5, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view6, 7);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view7, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, null, H);
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view2 = (View) objArrX[6];
        View view3 = (View) objArrX[7];
        View view4 = (View) objArrX[8];
        this.w = linearLayout;
        this.x = constraintLayout;
        this.y = view2;
        this.z = view3;
        this.A = view4;
        this.G = -1L;
        linearLayout.setTag(null);
        View view5 = (View) objArrX[2];
        this.C = view5;
        view5.setTag(null);
        View view6 = (View) objArrX[3];
        this.D = view6;
        view6.setTag(null);
        View view7 = (View) objArrX[4];
        this.E = view7;
        view7.setTag(null);
        View view8 = (View) objArrX[5];
        this.F = view8;
        view8.setTag(null);
        constraintLayout.setTag(null);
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
        Z((in.swiggy.android.feature.collection.viewmodel.c) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.collection.viewmodel.c cVar) {
        this.B = cVar;
        synchronized (this) {
            this.G |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        float f2;
        boolean z;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.feature.collection.viewmodel.c cVar = this.B;
        long j3 = 3 & j2;
        if (j3 == 0 || cVar == null) {
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z = false;
        } else {
            f2 = cVar.f48264h;
            z = cVar.f48263g;
        }
        long j4 = j2 & 2;
        int i2 = j4 != 0 ? in.swiggy.android.dls.f.colorBackgroundSecondary : 0;
        if (j3 != 0) {
            com.facebook.appevents.c.z0(this.w, z);
            kotlin.jvm.internal.m.j0(this.x, f2);
        }
        if (j4 != 0) {
            com.facebook.appevents.c.c0(this.C, i2);
            com.facebook.appevents.c.c0(this.D, i2);
            com.facebook.appevents.c.c0(this.E, i2);
            com.facebook.appevents.c.c0(this.F, i2);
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
            this.G = 2L;
        }
        C();
    }
}
