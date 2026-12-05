package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.titleBar.DlsTitleBar;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends androidx.databinding.z {
    public static final SparseIntArray E;
    public final DlsTitleBar A;
    public in.swiggy.android.feature.userConsent.viewModel.c B;
    public Boolean C;
    public long D;
    public final AppCompatImageView w;
    public final ComposeView x;
    public final FrameLayout y;
    public final androidx.compose.runtime.internal.b z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.user_consent_error_layout, 3);
        sparseIntArray.put(in.swiggy.android.s.masthead, 6);
    }

    public j(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, E);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[5];
        ComposeView composeView = (ComposeView) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[2];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        DlsTitleBar dlsTitleBar = (DlsTitleBar) objArrX[4];
        super(2, view, gVar);
        this.w = appCompatImageView;
        this.x = composeView;
        this.y = frameLayout;
        this.z = bVar;
        this.A = dlsTitleBar;
        this.D = -1L;
        appCompatImageView.setTag(null);
        composeView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        frameLayout.setTag(null);
        bVar.f6555e = this;
        dlsTitleBar.setTag(null);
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
                this.D |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.D |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            this.B = (in.swiggy.android.feature.userConsent.viewModel.c) obj;
            synchronized (this) {
                this.D |= 4;
            }
            c(225);
            C();
            return true;
        }
        if (108 != i2) {
            return false;
        }
        this.C = (Boolean) obj;
        synchronized (this) {
            this.D |= 8;
        }
        c(PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        androidx.databinding.n nVar;
        boolean z;
        boolean z2;
        long j3;
        int i2;
        androidx.databinding.z zVar;
        boolean zG;
        int i3;
        long j4;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.feature.userConsent.viewModel.c cVar = this.B;
        Boolean bool = this.C;
        int i4 = 0;
        if ((23 & j2) != 0) {
            if ((j2 & 21) != 0) {
                nVar = cVar != null ? (in.swiggy.android.viewmodelfactoryutils.f) cVar.f50570k.getF87262a() : null;
                R(0, nVar);
            } else {
                nVar = null;
            }
            if ((j2 & 22) != 0) {
                ObservableBoolean observableBoolean = cVar != null ? cVar.f50569j : null;
                R(1, observableBoolean);
                z = observableBoolean != null ? observableBoolean.b : false;
                z2 = !z;
            }
            j3 = j2 & 24;
            if (j3 != 0) {
                zG = androidx.databinding.z.G(bool);
                if (j3 != 0) {
                    if (zG) {
                        j4 = 320;
                    } else {
                        j4 = 160;
                    }
                    j2 |= j4;
                }
                if (zG) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                i2 = zG ? 0 : 8;
                i4 = i3;
            } else {
                i2 = 0;
            }
            if ((24 & j2) != 0) {
                kotlin.jvm.internal.m.d(this.w, i4);
                kotlin.jvm.internal.m.d(this.A, i2);
            }
            if ((22 & j2) != 0) {
                com.facebook.appevents.c.z0(this.x, z2);
                com.facebook.appevents.c.z0(this.y, z);
                if (!this.z.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z);
                }
            }
            if ((j2 & 21) != 0 && this.z.m()) {
                ((androidx.databinding.z) this.z.b).N(225, nVar);
            }
            zVar = (androidx.databinding.z) this.z.b;
            if (zVar != null) {
                zVar.h();
            }
        }
        nVar = null;
        z = false;
        z2 = false;
        j3 = j2 & 24;
        if (j3 != 0) {
            zG = androidx.databinding.z.G(bool);
            if (j3 != 0) {
                if (zG) {
                    j4 = 320;
                } else {
                    j4 = 160;
                }
                j2 |= j4;
            }
            if (zG) {
                i3 = 8;
            } else {
                i3 = 0;
            }
            i2 = zG ? 0 : 8;
            i4 = i3;
        } else {
            i2 = 0;
        }
        if ((24 & j2) != 0) {
            kotlin.jvm.internal.m.d(this.w, i4);
            kotlin.jvm.internal.m.d(this.A, i2);
        }
        if ((22 & j2) != 0) {
            com.facebook.appevents.c.z0(this.x, z2);
            com.facebook.appevents.c.z0(this.y, z);
            if (!this.z.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z);
            }
        }
        if ((j2 & 21) != 0) {
            ((androidx.databinding.z) this.z.b).N(225, nVar);
        }
        zVar = (androidx.databinding.z) this.z.b;
        if (zVar != null) {
            zVar.h();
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
            this.D = 16L;
        }
        C();
    }
}
