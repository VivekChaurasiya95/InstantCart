package in.swiggy.android.widgets.primaryfilters.databinding;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.widget.commons.databinding.h;
import in.swiggy.android.widget.commons.g;
import in.swiggy.android.widget.commons.i;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends z {
    public static final androidx.work.impl.model.z D;
    public static final SparseIntArray E;
    public final LinearLayout A;
    public in.swiggy.android.widget.primaryfilters.b B;
    public long C;
    public final h w;
    public final androidx.compose.runtime.internal.b x;
    public final androidx.compose.runtime.internal.b y;
    public final h z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(6);
        D = zVar;
        int i2 = g.separator_config;
        zVar.Q(0, new String[]{"separator_config", "separator_config"}, new int[]{4, 5}, new int[]{i2, i2});
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widgets.primaryfilters.d.list_subcontainer, 2);
        sparseIntArray.put(in.swiggy.android.widgets.primaryfilters.d.shimmer_container, 3);
    }

    public d(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 6, D, E);
        h hVar = (h) objArrX[5];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        h hVar2 = (h) objArrX[4];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[1];
        super(3, view, gVar);
        this.w = hVar;
        this.x = bVar;
        this.y = bVar2;
        this.z = hVar2;
        this.A = linearLayout2;
        this.C = -1L;
        if (hVar != null) {
            hVar.f10148k = this;
        }
        bVar.f6555e = this;
        linearLayout.setTag(null);
        bVar2.f6555e = this;
        if (hVar2 != null) {
            hVar2.f10148k = this;
        }
        linearLayout2.setTag(null);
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
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.C |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.primaryfilters.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.primaryfilters.b bVar) {
        this.B = bVar;
        synchronized (this) {
            this.C |= 8;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        i iVar;
        String str;
        i iVar2;
        int i2;
        boolean z;
        int i3;
        int i4;
        synchronized (this) {
            j2 = this.C;
            j3 = 0;
            this.C = 0L;
        }
        in.swiggy.android.widget.primaryfilters.b bVar = this.B;
        long j4 = 25 & j2;
        boolean z2 = false;
        if (j4 != 0) {
            if ((j2 & 24) == 0 || bVar == null) {
                iVar = null;
                str = null;
                iVar2 = null;
                i2 = 0;
                i3 = 0;
                i4 = 0;
            } else {
                i3 = bVar.D;
                iVar = bVar.I;
                str = bVar.f76416j;
                iVar2 = bVar.K;
                i4 = bVar.E;
                i2 = bVar.f76417k;
            }
            ObservableBoolean observableBoolean = bVar != null ? bVar.J : null;
            R(0, observableBoolean);
            z2 = observableBoolean != null ? observableBoolean.b : false;
            boolean z3 = z2;
            z2 = !z2;
            z = z3;
        } else {
            j3 = 0;
            iVar = null;
            str = null;
            iVar2 = null;
            i2 = 0;
            z = false;
            i3 = 0;
            i4 = 0;
        }
        if ((j2 & 24) != j3) {
            this.w.Z(iVar2);
            if (this.x.m()) {
                ((z) this.x.b).N(225, bVar);
            }
            if (this.y.m()) {
                ((z) this.y.b).N(225, bVar);
            }
            this.z.Z(iVar);
            v.F(this.A, i3);
            v.A(this.A, i4);
            LinearLayout linearLayout = this.A;
            linearLayout.getClass();
            Context context = linearLayout.getContext();
            context.getClass();
            linearLayout.setBackgroundColor(in.swiggy.android.dlsutils.a.d(context, str, i2, null));
        }
        if (j4 != 0) {
            if (!this.x.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z2);
            }
            if (!this.y.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z);
            }
        }
        this.z.h();
        this.w.h();
        z zVar = (z) this.x.b;
        if (zVar != null) {
            zVar.h();
        }
        z zVar2 = (z) this.y.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.C != 0) {
                    return true;
                }
                return this.z.p() || this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 16L;
        }
        this.z.t();
        this.w.t();
        C();
    }
}
