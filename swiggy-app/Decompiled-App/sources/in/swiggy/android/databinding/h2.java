package in.swiggy.android.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class h2 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z F;
    public final LinearLayoutCompat A;
    public in.swiggy.android.food.pageviewmodels.y B;
    public int C;
    public boolean D;
    public long E;
    public final in.swiggy.android.commonapp.databinding.w w;
    public final in.swiggy.android.commonapp.databinding.x0 x;
    public final FrameLayout y;
    public final View z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(5);
        F = zVar;
        zVar.Q(1, new String[]{"discovery_facet_bar", "collection_activity_toolbar_shimmer_layout"}, new int[]{3, 4}, new int[]{in.swiggy.android.commonapp.i.discovery_facet_bar, in.swiggy.android.commonapp.i.collection_activity_toolbar_shimmer_layout});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, F, null);
        in.swiggy.android.commonapp.databinding.w wVar = (in.swiggy.android.commonapp.databinding.w) objArrX[4];
        in.swiggy.android.commonapp.databinding.x0 x0Var = (in.swiggy.android.commonapp.databinding.x0) objArrX[3];
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        View view2 = (View) objArrX[2];
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX[0];
        this.w = wVar;
        this.x = x0Var;
        this.y = frameLayout;
        this.z = view2;
        this.A = linearLayoutCompat;
        this.E = -1L;
        if (wVar != null) {
            wVar.f10148k = this;
        }
        if (x0Var != null) {
            x0Var.f10148k = this;
        }
        frameLayout.setTag(null);
        view2.setTag(null);
        linearLayoutCompat.setTag(null);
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
                this.E |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.E |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            this.B = (in.swiggy.android.food.pageviewmodels.y) obj;
            synchronized (this) {
                this.E |= 64;
            }
            c(225);
            C();
            return true;
        }
        if (34 == i2) {
            this.D = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.E |= 128;
            }
            c(34);
            C();
            return true;
        }
        if (79 != i2) {
            return false;
        }
        this.C = ((Integer) obj).intValue();
        synchronized (this) {
            this.E |= 256;
        }
        c(79);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:43:0x008d  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        Integer num;
        in.swiggy.android.discovery.viewmodels.e eVar;
        in.swiggy.android.feature.search.facets.u uVar;
        boolean z;
        boolean z2;
        boolean z3;
        in.swiggy.android.discovery.viewmodels.e eVar2;
        in.swiggy.android.feature.search.facets.u uVar2;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.food.pageviewmodels.y yVar = this.B;
        boolean z4 = this.D;
        int i2 = this.C;
        ObservableField observableField = null;
        observableField = null;
        if ((889 & j2) != 0) {
            if ((j2 & 577) == 0) {
                eVar2 = null;
            } else {
                ObservableField observableField2 = yVar != null ? yVar.N4 : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField2.e();
                } else {
                    eVar2 = null;
                }
            }
            long j4 = j2 & 616;
            if (j4 != 0) {
                ObservableInt observableInt = yVar != null ? yVar.Q4 : null;
                j3 = FileUtils.ONE_KB;
                R(3, observableInt);
                z = (observableInt != null ? observableInt.b : 0) == 0;
                if (j4 != 0) {
                    j2 = z ? j2 | 8192 : j2 | 4096;
                }
            } else {
                j3 = FileUtils.ONE_KB;
                z = false;
            }
            if ((j2 & 592) == 0) {
                uVar2 = null;
            } else {
                ObservableField observableField3 = yVar != null ? yVar.O4 : null;
                R(4, observableField3);
                if (observableField3 != null) {
                    uVar2 = (in.swiggy.android.feature.search.facets.u) observableField3.e();
                } else {
                    uVar2 = null;
                }
            }
            long j5 = j2 & 864;
            if (j5 != 0) {
                ObservableField observableField4 = yVar != null ? yVar.P4 : null;
                R(5, observableField4);
                Integer num2 = observableField4 != null ? (Integer) observableField4.e() : null;
                z2 = androidx.databinding.z.F(num2) == 0;
                if (j5 != 0) {
                    j2 = z2 ? j2 | 2048 : j2 | j3;
                }
                uVar = uVar2;
                eVar = eVar2;
                num = num2;
                observableField = observableField4;
            } else {
                uVar = uVar2;
                z2 = false;
                eVar = eVar2;
                num = null;
            }
        } else {
            j3 = FileUtils.ONE_KB;
            num = null;
            eVar = null;
            uVar = null;
            z = false;
            z2 = false;
        }
        if ((8192 & j2) != 0) {
            ObservableField observableField5 = yVar != null ? yVar.P4 : observableField;
            R(5, observableField5);
            if (observableField5 != null) {
                num = (Integer) observableField5.e();
            }
            z2 = androidx.databinding.z.F(num) == 0;
            if ((j2 & 864) != 0) {
                j2 = z2 ? j2 | 2048 : j2 | j3;
            }
        }
        boolean z5 = z2;
        long j6 = j2 & 616;
        boolean z6 = (j6 == 0 || !z) ? false : z5;
        boolean z7 = (j2 & 2048) != 0 && i2 == 0;
        long j7 = j2 & 864;
        if (j7 != 0) {
            if (!z5) {
                z7 = false;
            }
            z3 = z7;
        } else {
            z3 = false;
        }
        if (j6 != 0) {
            com.facebook.appevents.c.z0(this.w.f10142e, z6);
        }
        if ((j2 & 592) != 0) {
            this.w.Z(uVar);
        }
        if ((j2 & 577) != 0) {
            this.x.Z(eVar);
        }
        if ((608 & j2) != 0) {
            com.facebook.appevents.c.z0(this.y, z5);
        }
        if (j7 != 0) {
            com.facebook.appevents.c.z0(this.z, z3);
        }
        if ((j2 & 640) != 0) {
            com.facebook.appevents.c.z0(this.A, z4);
        }
        this.x.h();
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.E != 0) {
                    return true;
                }
                return this.x.p() || this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 512L;
        }
        this.x.t();
        this.w.t();
        C();
    }
}
