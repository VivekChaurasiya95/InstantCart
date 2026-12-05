package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.progresswheel.DlsCkProgressWheel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends androidx.databinding.z {
    public static final androidx.work.impl.model.z F;
    public static final SparseIntArray G;
    public final View A;
    public in.swiggy.android.feature.diagnostics.filestorage.a B;
    public c C;
    public c D;
    public long E;
    public final RecyclerView w;
    public final DlsCkProgressWheel x;
    public final DlsTextView y;
    public final in.swiggy.android.commonsui.ui.databinding.o z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(6);
        F = zVar;
        zVar.Q(0, new String[]{"toolbar"}, new int[]{4}, new int[]{in.swiggy.android.commonsui.ui.l.toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.toolbar_separator, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, F, G);
        RecyclerView recyclerView = (RecyclerView) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        DlsCkProgressWheel dlsCkProgressWheel = (DlsCkProgressWheel) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        in.swiggy.android.commonsui.ui.databinding.o oVar = (in.swiggy.android.commonsui.ui.databinding.o) objArrX[4];
        View view2 = (View) objArrX[5];
        this.w = recyclerView;
        this.x = dlsCkProgressWheel;
        this.y = dlsTextView;
        this.z = oVar;
        this.A = view2;
        this.E = -1L;
        recyclerView.setTag(null);
        linearLayout.setTag(null);
        dlsCkProgressWheel.setTag(null);
        dlsTextView.setTag(null);
        if (oVar != null) {
            oVar.f10148k = this;
        }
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
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.E |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.feature.diagnostics.filestorage.a aVar = (in.swiggy.android.feature.diagnostics.filestorage.a) obj;
        R(2, aVar);
        this.B = aVar;
        synchronized (this) {
            this.E |= 4;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        c cVar;
        c cVar2;
        boolean z;
        boolean z2;
        synchronized (this) {
            j2 = this.E;
            j3 = 0;
            this.E = 0L;
        }
        in.swiggy.android.feature.diagnostics.filestorage.a aVar = this.B;
        long j4 = 16 & j2;
        androidx.databinding.q qVar = null;
        HashMap map = j4 != 0 ? (HashMap) in.swiggy.android.feature.diagnostics.filestorage.d.f48518a.getF87262a() : null;
        boolean z3 = false;
        if ((29 & j2) != 0) {
            if ((j2 & 21) != 0) {
                ObservableBoolean observableBoolean = aVar != null ? aVar.H : null;
                R(0, observableBoolean);
                z = observableBoolean != null ? observableBoolean.b : false;
                z2 = !z;
            } else {
                z = false;
                z2 = false;
            }
            if ((j2 & 20) == 0 || aVar == null) {
                cVar = null;
                cVar2 = null;
            } else {
                cVar = this.C;
                if (cVar == null) {
                    cVar = new c(1);
                    this.C = cVar;
                }
                cVar.b = aVar;
                cVar2 = this.D;
                if (cVar2 == null) {
                    cVar2 = new c(0);
                    this.D = cVar2;
                }
                cVar2.b = aVar;
            }
            if ((j2 & 28) != j3) {
                qVar = aVar != null ? aVar.G : null;
                T(3, qVar);
            }
            z3 = z2;
        } else {
            j3 = 0;
            cVar = null;
            cVar2 = null;
            z = false;
        }
        if ((21 & j2) != j3) {
            com.facebook.appevents.c.z0(this.w, z3);
            com.facebook.appevents.c.z0(this.x, z);
            com.facebook.appevents.c.z0(this.y, z3);
        }
        if ((j2 & 28) != j3) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
        }
        if (j4 != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.w, map, true, false, null, null, 0, 0, null, false, null);
            this.z.a0(com.bumptech.glide.e.q(this.f10142e.getContext(), in.swiggy.android.commonsui.ui.h.toolbar_background_white));
            this.z.c0(Integer.valueOf(androidx.databinding.z.n(this.f10142e, in.swiggy.android.commonsui.ui.f.blackGrape100)));
            this.z.d0(11);
            this.z.e0(Integer.valueOf(androidx.databinding.z.n(this.f10142e, in.swiggy.android.commonsui.ui.f.blackGrape100)));
            this.z.f0(Float.valueOf(this.f10142e.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp)));
            this.z.i0(this.f10142e.getResources().getString(in.swiggy.android.w.user_data_title));
        }
        if ((j2 & 20) != j3) {
            com.facebook.appevents.c.o0(this.y, cVar2);
            this.z.Z(cVar);
        }
        this.z.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.E != 0) {
                    return true;
                }
                return this.z.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 16L;
        }
        this.z.t();
        C();
    }
}
