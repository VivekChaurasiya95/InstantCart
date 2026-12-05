package in.swiggy.android.instamartcommons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends z {
    public static final androidx.work.impl.model.z G;
    public static final SparseIntArray H;
    public final LinearLayoutCompat A;
    public final FrameLayout B;
    public final androidx.compose.runtime.internal.b C;
    public final androidx.compose.runtime.internal.b D;
    public in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h E;
    public long F;
    public final AppCompatImageView w;
    public final View x;
    public final in.swiggy.android.commonapp_kit.databinding.b y;
    public final View z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(8);
        G = zVar;
        zVar.Q(0, new String[]{"instamart_native_cart_crouton_layout"}, new int[]{3}, new int[]{in.swiggy.android.commonapp_kit.d.instamart_native_cart_crouton_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.split_page_default_overlay_container, 1);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.view_similar_listing_container, 2);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.dim_view, 4);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.parent_container, 5);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.close_icon, 6);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.nav_bar_scrim, 7);
    }

    public c(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 8, G, H);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[6];
        View view2 = (View) objArrX[4];
        in.swiggy.android.commonapp_kit.databinding.b bVar = (in.swiggy.android.commonapp_kit.databinding.b) objArrX[3];
        View view3 = (View) objArrX[7];
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX[5];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        super(1, view, gVar);
        this.w = appCompatImageView;
        this.x = view2;
        this.y = bVar;
        this.z = view3;
        this.A = linearLayoutCompat;
        this.B = frameLayout;
        this.C = bVar2;
        this.D = bVar3;
        this.F = -1L;
        if (bVar != null) {
            bVar.f10148k = this;
        }
        frameLayout.setTag(null);
        bVar2.f6555e = this;
        bVar3.f6555e = this;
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
            this.F |= 1;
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
        this.E = (in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h) obj;
        synchronized (this) {
            this.F |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        in.swiggy.android.imCart.crouton.f fVar;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h hVar = this.E;
        long j3 = j2 & 6;
        boolean zZ3 = false;
        in.swiggy.android.instamartcommons.fragments.splitPageOverlay.j jVar = null;
        if (j3 != 0) {
            if (hVar != null) {
                fVar = (in.swiggy.android.imCart.crouton.f) hVar.P.getF87262a();
                zZ3 = hVar.Z3();
            } else {
                fVar = null;
            }
            if (j3 != 0) {
                j2 = zZ3 ? j2 | 16 : j2 | 8;
            }
            z = !zZ3;
        } else {
            z = false;
            fVar = null;
        }
        in.swiggy.android.instamartcommons.fragments.splitPageOverlay.j jVar2 = ((16 & j2) == 0 || hVar == null) ? null : (in.swiggy.android.instamartcommons.fragments.splitPageOverlay.j) hVar.C0.getF87262a();
        long j4 = 6 & j2;
        if (j4 != 0 && zZ3) {
            jVar = jVar2;
        }
        if ((j2 & 4) != 0) {
            this.y.a0(Boolean.FALSE);
        }
        if (j4 != 0) {
            this.y.Z(fVar);
            if (!this.C.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.C.f6552a, z);
            }
            if (this.C.m()) {
                ((z) this.C.b).N(225, hVar);
            }
            if (!this.D.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, zZ3);
            }
            if (this.D.m()) {
                ((z) this.D.b).N(118, jVar);
            }
            if (this.D.m()) {
                ((z) this.D.b).N(225, hVar);
            }
        }
        this.y.h();
        z zVar = (z) this.C.b;
        if (zVar != null) {
            zVar.h();
        }
        z zVar2 = (z) this.D.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.F != 0) {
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
            this.F = 4L;
        }
        this.y.t();
        C();
    }
}
