package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.dls.utils.AsyncViewStub;

/* JADX INFO: loaded from: classes4.dex */
public final class s1 extends androidx.databinding.z {
    public static final SparseIntArray L;
    public final androidx.compose.runtime.internal.b A;
    public final androidx.compose.runtime.internal.b B;
    public final androidx.compose.runtime.internal.b C;
    public final AsyncViewStub D;
    public final androidx.compose.runtime.internal.b E;
    public final androidx.compose.runtime.internal.b F;
    public final androidx.compose.runtime.internal.b G;
    public final androidx.compose.runtime.internal.b H;
    public final FrameLayout I;
    public in.swiggy.android.discovery.pageviewmodels.m J;
    public long K;
    public final ConstraintLayout w;
    public final LinearLayout x;
    public final FrameLayout y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.homeOptimizationWebViewStub, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.discovery_fragment_container, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.bottom_bar_crouton_container, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.im_native_cart_layout, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.gifting_native_cart_layout, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.overlay_track_crouton, 7);
        sparseIntArray.put(in.swiggy.android.commonapp.h.rating_feedback_crouton, 8);
        sparseIntArray.put(in.swiggy.android.commonapp.h.includedLayout, 9);
        sparseIntArray.put(in.swiggy.android.commonapp.h.footer_cta_stub, 10);
        sparseIntArray.put(in.swiggy.android.commonapp.h.pathway_onboarding, 11);
        sparseIntArray.put(in.swiggy.android.commonapp.h.splitCardContainer, 12);
    }

    public s1(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 13, null, L);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[4];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[3];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[10]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[6]);
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        AsyncViewStub asyncViewStub = (AsyncViewStub) objArrX[5];
        androidx.compose.runtime.internal.b bVar4 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[9]);
        androidx.compose.runtime.internal.b bVar5 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[7]);
        androidx.compose.runtime.internal.b bVar6 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[11]);
        androidx.compose.runtime.internal.b bVar7 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[8]);
        FrameLayout frameLayout2 = (FrameLayout) objArrX[12];
        super(1, view, gVar);
        this.w = constraintLayout;
        this.x = linearLayout;
        this.y = frameLayout;
        this.z = constraintLayout2;
        this.A = bVar;
        this.B = bVar2;
        this.C = bVar3;
        this.D = asyncViewStub;
        this.E = bVar4;
        this.F = bVar5;
        this.G = bVar6;
        this.H = bVar7;
        this.I = frameLayout2;
        this.K = -1L;
        linearLayout.setTag(null);
        constraintLayout2.setTag(null);
        bVar.f6555e = this;
        bVar2.f6555e = this;
        bVar3.f6555e = this;
        bVar4.f6555e = this;
        bVar5.f6555e = this;
        bVar6.f6555e = this;
        bVar7.f6555e = this;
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
            this.K |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.J = (in.swiggy.android.discovery.pageviewmodels.m) obj;
        synchronized (this) {
            this.K |= 2;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        synchronized (this) {
            j2 = this.K;
            this.K = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.m mVar = this.J;
        long j3 = 7 & j2;
        if (j3 == 0) {
            z = false;
        } else {
            ObservableBoolean observableBoolean = mVar != null ? mVar.s : null;
            R(0, observableBoolean);
            if (observableBoolean != null) {
                z = observableBoolean.b;
            } else {
                z = false;
            }
        }
        if (j3 != 0) {
            kotlin.jvm.internal.u.f(this.x, false, z);
        }
        if ((j2 & 6) != 0 && this.C.m()) {
            ((androidx.databinding.z) this.C.b).N(225, mVar);
        }
        androidx.databinding.z zVar = (androidx.databinding.z) this.A.b;
        if (zVar != null) {
            zVar.h();
        }
        androidx.databinding.z zVar2 = (androidx.databinding.z) this.B.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        androidx.databinding.z zVar3 = (androidx.databinding.z) this.C.b;
        if (zVar3 != null) {
            zVar3.h();
        }
        androidx.databinding.z zVar4 = (androidx.databinding.z) this.E.b;
        if (zVar4 != null) {
            zVar4.h();
        }
        androidx.databinding.z zVar5 = (androidx.databinding.z) this.F.b;
        if (zVar5 != null) {
            zVar5.h();
        }
        androidx.databinding.z zVar6 = (androidx.databinding.z) this.G.b;
        if (zVar6 != null) {
            zVar6.h();
        }
        androidx.databinding.z zVar7 = (androidx.databinding.z) this.H.b;
        if (zVar7 != null) {
            zVar7.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.K = 4L;
        }
        C();
    }
}
