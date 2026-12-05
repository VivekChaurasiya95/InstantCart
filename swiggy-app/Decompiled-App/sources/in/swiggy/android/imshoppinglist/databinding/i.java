package in.swiggy.android.imshoppinglist.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.mxn.bindingadapters.w;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends z {
    public static final SparseIntArray E;
    public final FrameLayout A;
    public final ComposeView B;
    public in.swiggy.android.imshoppinglist.viewmodels.i C;
    public long D;
    public final SwiggyCommonRecyclerView w;
    public final View x;
    public final androidx.compose.runtime.internal.b y;
    public final ComposeView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.im_native_cart_layout, 2);
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.shoppingListLoader, 4);
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.shoppingListHeaderContainer, 5);
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.shoppingListHeader, 6);
    }

    public i(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 7, null, E);
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[1];
        View view2 = (View) objArrX[3];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        ComposeView composeView = (ComposeView) objArrX[6];
        FrameLayout frameLayout = (FrameLayout) objArrX[5];
        ComposeView composeView2 = (ComposeView) objArrX[4];
        super(2, view, gVar);
        this.w = swiggyCommonRecyclerView;
        this.x = view2;
        this.y = bVar;
        this.z = composeView;
        this.A = frameLayout;
        this.B = composeView2;
        this.D = -1L;
        swiggyCommonRecyclerView.setTag(null);
        view2.setTag(null);
        bVar.f6555e = this;
        ((ConstraintLayout) objArrX[0]).setTag(null);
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
        if (225 != i2) {
            return false;
        }
        this.C = (in.swiggy.android.imshoppinglist.viewmodels.i) obj;
        synchronized (this) {
            this.D |= 4;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        androidx.databinding.q qVar;
        in.swiggy.android.listingkit.f fVar;
        in.swiggy.android.listingkit.c cVar;
        in.swiggy.android.mxn.grid.helpers.f fVar2;
        in.swiggy.android.imshoppinglist.viewmodels.h hVar;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.D;
            j3 = 0;
            this.D = 0L;
        }
        in.swiggy.android.imshoppinglist.viewmodels.i iVar = this.C;
        boolean z = false;
        if ((15 & j2) != 0) {
            if ((j2 & 12) == 0 || iVar == null) {
                fVar = null;
                cVar = null;
                hVar = null;
            } else {
                cVar = iVar.P;
                hVar = iVar.S;
                fVar = (in.swiggy.android.listingkit.f) iVar.Q.getF87262a();
            }
            if ((j2 & 13) != j3) {
                if (iVar != null) {
                    observableBoolean = iVar.O;
                    j4 = 14;
                    fVar2 = iVar.R;
                } else {
                    j4 = 14;
                    observableBoolean = null;
                    fVar2 = null;
                }
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                }
            } else {
                j4 = 14;
                fVar2 = null;
            }
            if ((j2 & j4) != j3) {
                qVar = iVar != null ? iVar.B : null;
                T(1, qVar);
            } else {
                qVar = null;
            }
        } else {
            j3 = 0;
            j4 = 14;
            qVar = null;
            fVar = null;
            cVar = null;
            fVar2 = null;
            hVar = null;
        }
        if ((j2 & j4) != j3) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
        }
        if ((12 & j2) != j3) {
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.w, fVar);
            in.swiggy.android.mvvm.bindingadapters.b.x0(this.w, cVar);
            in.swiggy.android.mvvm.bindingadapters.b.C0(this.w, hVar);
        }
        if ((8 & j2) != j3) {
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.w, p0.e(new Pair(in.swiggy.android.imshoppinglist.viewmodels.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.imshoppinglist.e.shopping_list_result_section)), new Pair(in.swiggy.android.imshoppinglist.viewmodels.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.imshoppinglist.e.dls_loader_item_layout))), true, false, null, null, 0, 0, null, false, null);
            SwiggyCommonRecyclerView swiggyCommonRecyclerView = this.w;
            androidx.transition.o.J(swiggyCommonRecyclerView, null, Float.valueOf(swiggyCommonRecyclerView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_8dp)));
            com.bumptech.glide.d.v0(this.x);
            if (this.y.m()) {
                ((z) this.y.b).N(170, Boolean.FALSE);
            }
        }
        if ((j2 & 13) != j3) {
            w.u(this.w, fVar2, z);
        }
        z zVar = (z) this.y.b;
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
            this.D = 8L;
        }
        C();
    }
}
