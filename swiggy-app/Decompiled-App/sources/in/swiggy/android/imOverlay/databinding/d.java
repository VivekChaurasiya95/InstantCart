package in.swiggy.android.imOverlay.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.imOverlay.multivariant.viewmodel.s;
import in.swiggy.android.imOverlay.multivariant.viewmodel.u;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends z {
    public static final SparseIntArray E;
    public boolean A;
    public in.swiggy.android.imOverlay.multivariant.viewmodel.e B;
    public final FrameLayout C;
    public long D;
    public final FrameLayout w;
    public final androidx.compose.runtime.internal.b x;
    public final DlsTextView y;
    public final androidx.compose.runtime.internal.b z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imOverlay.e.singe_item_price_stub, 1);
        sparseIntArray.put(in.swiggy.android.imOverlay.e.total_items_price_stub, 2);
    }

    public d(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 5, null, E);
        FrameLayout frameLayout = (FrameLayout) objArrX[3];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        super(2, view, gVar);
        this.w = frameLayout;
        this.x = bVar;
        this.y = dlsTextView;
        this.z = bVar2;
        this.D = -1L;
        frameLayout.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArrX[0];
        this.C = frameLayout2;
        frameLayout2.setTag(null);
        bVar.f6555e = this;
        dlsTextView.setTag(null);
        bVar2.f6555e = this;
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
        if (96 == i2) {
            this.A = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.D |= 4;
            }
            c(96);
            C();
            return true;
        }
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.imOverlay.multivariant.viewmodel.e) obj;
        synchronized (this) {
            this.D |= 8;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0076  */
    /* JADX WARN: Code duplicated, block: B:30:0x0079  */
    /* JADX WARN: Code duplicated, block: B:33:0x0081  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        boolean z2;
        s sVar;
        u uVar;
        String str;
        boolean z3;
        s sVar2;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.D;
            j3 = 0;
            this.D = 0L;
        }
        boolean z4 = this.A;
        in.swiggy.android.imOverlay.multivariant.viewmodel.e eVar = this.B;
        long j5 = 20 & j2;
        boolean z5 = false;
        if ((27 & j2) != 0) {
            if ((j2 & 24) != 0) {
                if (eVar != null) {
                    uVar = (u) eVar.t.getF87262a();
                    sVar2 = (s) eVar.u.getF87262a();
                    z2 = eVar.f52597g;
                } else {
                    z2 = false;
                    sVar2 = null;
                    uVar = null;
                }
                z3 = !z2;
            } else {
                j3 = 0;
                z2 = false;
                z3 = false;
                sVar2 = null;
                uVar = null;
            }
            if ((j2 & 25) != j3) {
                j4 = 26;
                ObservableField observableField = eVar != null ? eVar.s : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                }
                if ((j2 & j4) != j3) {
                    if (eVar != null) {
                        observableBoolean = eVar.r;
                    } else {
                        observableBoolean = null;
                    }
                    R(1, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    }
                }
                sVar = sVar2;
                z = z3;
            } else {
                j4 = 26;
            }
            str = null;
            if ((j2 & j4) != j3) {
                if (eVar != null) {
                    observableBoolean = eVar.r;
                } else {
                    observableBoolean = null;
                }
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z5 = observableBoolean.b;
                }
            }
            sVar = sVar2;
            z = z3;
        } else {
            j3 = 0;
            j4 = 26;
            z = false;
            z2 = false;
            sVar = null;
            uVar = null;
            str = null;
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.z0(this.w, z5);
        }
        if (j5 != 0) {
            com.facebook.appevents.c.z0(this.C, z4);
        }
        if ((24 & j2) != j3) {
            if (!this.x.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z);
            }
            if (this.x.m()) {
                ((z) this.x.b).N(225, sVar);
            }
            if (!this.z.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z2);
            }
            if (this.z.m()) {
                ((z) this.z.b).N(225, uVar);
            }
        }
        if ((j2 & 25) != j3) {
            com.bumptech.glide.d.y0(this.y, str);
        }
        z zVar = (z) this.x.b;
        if (zVar != null) {
            zVar.h();
        }
        z zVar2 = (z) this.z.b;
        if (zVar2 != null) {
            zVar2.h();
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
