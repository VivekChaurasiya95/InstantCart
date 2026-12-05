package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.DLSLottieAnimationView;

/* JADX INFO: loaded from: classes4.dex */
public final class b1 extends androidx.databinding.z {
    public static final /* synthetic */ int C = 0;
    public final FrameLayout A;
    public long B;
    public final DLSLottieAnimationView w;
    public in.swiggy.android.feature.dineout.overlay.c x;
    public boolean y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[1];
        this.w = dLSLottieAnimationView;
        this.B = -1L;
        this.w.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.A = frameLayout;
        frameLayout.setTag(null);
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
            c0((in.swiggy.android.feature.dineout.overlay.c) obj);
            return true;
        }
        if (96 == i2) {
            Z(((Boolean) obj).booleanValue());
            return true;
        }
        if (213 != i2) {
            return false;
        }
        a0(((Integer) obj).intValue());
        return true;
    }

    public final void Z(boolean z) {
        this.y = z;
        synchronized (this) {
            this.B |= 4;
        }
        c(96);
        C();
    }

    public final void a0(int i2) {
        this.z = i2;
        synchronized (this) {
            this.B |= 8;
        }
        c(213);
        C();
    }

    public final void c0(in.swiggy.android.feature.dineout.overlay.c cVar) {
        this.x = cVar;
        synchronized (this) {
            this.B |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        in.swiggy.android.dls.compose.filterchip.c cVar;
        ObservableField observableField;
        in.swiggy.android.dls.compose.filterchip.c cVar2;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.feature.dineout.overlay.c cVar3 = this.x;
        boolean z = this.y;
        int i2 = this.z;
        long j3 = 19 & j2;
        androidx.camera.view.n nVar = null;
        if (j3 != 0) {
            if (cVar3 != null) {
                observableField = cVar3.f48578j;
                cVar2 = cVar3.D;
            } else {
                observableField = null;
                cVar2 = null;
            }
            R(0, observableField);
            String str2 = observableField != null ? (String) observableField.e() : null;
            if ((j2 & 18) != 0 && cVar3 != null) {
                nVar = cVar3.E;
            }
            cVar = cVar2;
            str = str2;
        } else {
            str = null;
            cVar = null;
        }
        long j4 = 20 & j2;
        if ((24 & j2) != 0) {
            kotlin.jvm.internal.m.j0(this.w, i2);
        }
        if ((j2 & 18) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.u(this.w, nVar);
        }
        if (j3 != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.v(this.w, str, 0, 0, null, null, cVar, null, null, null, null, null);
        }
        if (j4 != 0) {
            com.facebook.appevents.c.z0(this.A, z);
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
            this.B = 16L;
        }
        C();
    }
}
