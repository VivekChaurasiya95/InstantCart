package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class d1 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public in.swiggy.android.discovery.usecases.y A;
    public int B;
    public long C;
    public final androidx.compose.runtime.internal.b w;
    public final FrameLayout x;
    public final LinearLayout y;
    public final androidx.compose.runtime.internal.b z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.search_bar, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.swiggy_one_lottie_stub, 3);
    }

    public d1(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, D);
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        super(4, view, gVar);
        this.w = bVar;
        this.x = frameLayout;
        this.y = linearLayout;
        this.z = bVar2;
        this.C = -1L;
        bVar.f6555e = this;
        frameLayout.setTag(null);
        linearLayout.setTag(null);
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
                this.C |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.C |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.discovery.usecases.y) obj);
            return true;
        }
        if (224 != i2) {
            return false;
        }
        Z(((Integer) obj).intValue());
        return true;
    }

    public final void Z(int i2) {
        this.B = i2;
        synchronized (this) {
            this.C |= 32;
        }
        c(224);
        C();
    }

    public final void a0(in.swiggy.android.discovery.usecases.y yVar) {
        this.A = yVar;
        synchronized (this) {
            this.C |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00d6  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        in.swiggy.android.discovery.viewmodels.n nVarU3;
        boolean z;
        int iF;
        boolean z2;
        boolean z3;
        boolean z4;
        in.swiggy.android.discovery.viewmodels.i iVar;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.discovery.usecases.y yVar = this.A;
        int i2 = this.B;
        if ((127 & j2) != 0) {
            if ((j2 & 88) != 0) {
                nVarU3 = yVar != null ? yVar.U3() : null;
                ObservableField observableField = nVarU3 != null ? nVarU3.I : null;
                j4 = 512;
                R(3, observableField);
                iF = androidx.databinding.z.F(observableField != null ? (Integer) observableField.e() : null);
            } else {
                j4 = 512;
                iF = 0;
                nVarU3 = null;
            }
            long j5 = j2 & 115;
            if (j5 != 0) {
                ObservableBoolean observableBoolean2 = yVar != null ? yVar.y1 : null;
                R(0, observableBoolean2);
                z2 = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j5 != 0) {
                    j2 = z2 ? j2 | 4096 : j2 | 2048;
                }
            } else {
                z2 = false;
            }
            long j6 = j2 & 84;
            if (j6 != 0) {
                in.swiggy.android.discovery.usecases.b2 b2Var = yVar != null ? yVar.u : null;
                ObservableBoolean observableBoolean3 = b2Var != null ? b2Var.f42790k : null;
                j3 = 4096;
                R(2, observableBoolean3);
                z = observableBoolean3 != null ? observableBoolean3.b : false;
                if (j6 != 0) {
                    j2 = z ? j2 | FileUtils.ONE_KB : j2 | j4;
                }
            } else {
                j3 = 4096;
                z = false;
            }
        } else {
            j3 = 4096;
            j4 = 512;
            nVarU3 = null;
            z = false;
            iF = 0;
            z2 = false;
        }
        if ((j2 & j3) == 0) {
            z3 = false;
        } else {
            ObservableField observableField2 = yVar != null ? yVar.x1 : null;
            R(1, observableField2);
            String str = observableField2 != null ? (String) observableField2.e() : null;
            if ((str != null ? str.length() : 0) > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        boolean z5 = ((j2 & j4) == 0 || yVar == null || (iVar = (in.swiggy.android.discovery.viewmodels.i) yVar.o.e()) == null || (observableBoolean = iVar.g0) == null) ? false : observableBoolean.b;
        long j7 = j2 & 84;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j7 != 0) {
            if (z) {
                z5 = true;
            }
            if (j7 != 0) {
                j2 |= z5 ? 16384L : 8192L;
            }
            if (!z5) {
                dimension = this.x.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_8dp);
            }
        }
        float f2 = dimension;
        long j8 = j2 & 115;
        if (j8 != 0) {
            if (!z2) {
                z3 = false;
            }
            if (j8 != 0) {
                j2 = z3 ? j2 | 256 : j2 | 128;
            }
        } else {
            z3 = false;
        }
        boolean z6 = (j2 & 256) != 0 && i2 == 0;
        long j9 = j2 & 115;
        if (j9 != 0) {
            z4 = z3 ? z6 : false;
        } else {
            z4 = false;
        }
        if ((83 & j2) != 0) {
            if (!this.w.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z3);
            }
            com.facebook.appevents.c.z0(this.x, z3);
        }
        if ((80 & j2) != 0 && this.w.m()) {
            ((androidx.databinding.z) this.w.b).N(225, nVarU3);
        }
        if ((j2 & 88) != 0) {
            kotlin.jvm.internal.m.e0(this.x, iF);
        }
        if ((j2 & 84) != 0) {
            kotlin.jvm.internal.m.f0(this.x, f2);
        }
        if (j9 != 0) {
            com.facebook.appevents.c.z0(this.y, z4);
        }
        androidx.databinding.z zVar = (androidx.databinding.z) this.w.b;
        if (zVar != null) {
            zVar.h();
        }
        androidx.databinding.z zVar2 = (androidx.databinding.z) this.z.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 64L;
        }
        C();
    }
}
