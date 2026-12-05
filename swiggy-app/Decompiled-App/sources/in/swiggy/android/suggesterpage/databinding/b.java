package in.swiggy.android.suggesterpage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.feature.search.j0;
import in.swiggy.android.listingkit.f;
import in.swiggy.android.searchcommons.databinding.d;
import in.swiggy.android.searchcommons.k;
import in.swiggy.android.searchcommons.tabs.n;
import in.swiggy.android.searchpagecommons.o;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends z {
    public static final androidx.work.impl.model.z J;
    public static final SparseIntArray K;
    public final DLSLottieAnimationView A;
    public final RecyclerView B;
    public final LinearLayout C;
    public final c D;
    public final d E;
    public final ConstraintLayout F;
    public in.swiggy.android.suggesterpage.viewmodel.d G;
    public in.swiggy.android.splash_revamped.databinding.c H;
    public long I;
    public final ComposeView w;
    public final View x;
    public final View y;
    public final ImageView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(11);
        J = zVar;
        zVar.Q(1, new String[]{"item_search_query_v2", "search_tab_bar"}, new int[]{4, 5}, new int[]{in.swiggy.android.suggesterpage.c.item_search_query_v2, k.search_tab_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.suggesterpage.b.cart_lynx_overlay, 3);
        sparseIntArray.put(in.swiggy.android.suggesterpage.b.partial_cart_first_item_media, 6);
        sparseIntArray.put(in.swiggy.android.suggesterpage.b.partial_cart_first_item_lottie, 7);
        sparseIntArray.put(in.swiggy.android.suggesterpage.b.partial_cart_first_item_fallback, 8);
        sparseIntArray.put(in.swiggy.android.suggesterpage.b.cart_lynx_overlay_shadow, 9);
        sparseIntArray.put(in.swiggy.android.suggesterpage.b.aip_restaurant_closing_pill, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = z.x(gVar, view, 11, J, K);
        ComposeView composeView = (ComposeView) objArrX[10];
        View view2 = (View) objArrX[3];
        View view3 = (View) objArrX[9];
        ImageView imageView = (ImageView) objArrX[8];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[7];
        RecyclerView recyclerView = (RecyclerView) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        c cVar = (c) objArrX[4];
        d dVar = (d) objArrX[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = composeView;
        this.x = view2;
        this.y = view3;
        this.z = imageView;
        this.A = dLSLottieAnimationView;
        this.B = recyclerView;
        this.C = linearLayout;
        this.D = cVar;
        this.E = dVar;
        this.F = constraintLayout;
        this.I = -1L;
        recyclerView.setTag(null);
        linearLayout.setTag(null);
        if (cVar != null) {
            cVar.f10148k = this;
        }
        if (dVar != null) {
            dVar.f10148k = this;
        }
        constraintLayout.setTag(null);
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
                this.I |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 2;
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
            this.I |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.D.J(lifecycleOwner);
        this.E.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.G = (in.swiggy.android.suggesterpage.viewmodel.d) obj;
        synchronized (this) {
            this.I |= 8;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        o oVar;
        n nVar;
        in.swiggy.android.listingkit.c cVar;
        in.swiggy.android.splash_revamped.databinding.c cVar2;
        f fVar;
        HashMap map;
        HashMap mapB;
        dagger.a aVar;
        synchronized (this) {
            j2 = this.I;
            j3 = 0;
            this.I = 0L;
        }
        in.swiggy.android.suggesterpage.viewmodel.d dVar = this.G;
        long j4 = 25 & j2;
        int i2 = 1;
        ObservableArrayList observableArrayList = null;
        if (j4 != 0) {
            if ((j2 & 24) != 0) {
                if (dVar != null) {
                    cVar = dVar.G;
                    cVar2 = this.H;
                    if (cVar2 == null) {
                        cVar2 = new in.swiggy.android.splash_revamped.databinding.c(i2);
                        this.H = cVar2;
                    }
                    cVar2.b = dVar;
                    fVar = dVar.H;
                    aVar = dVar.p;
                    if (aVar == null) {
                        Intrinsics.l("searchViewProvider");
                        throw null;
                    }
                    oVar = dVar.L;
                    nVar = dVar.O;
                } else {
                    oVar = null;
                    nVar = null;
                    cVar = null;
                    cVar2 = null;
                    fVar = null;
                    aVar = null;
                }
                j0 j0Var = aVar != null ? (j0) aVar.get() : null;
                mapB = j0Var != null ? j0Var.b() : null;
            } else {
                j3 = 0;
                oVar = null;
                nVar = null;
                cVar = null;
                cVar2 = null;
                fVar = null;
                mapB = null;
            }
            observableArrayList = dVar != null ? dVar.D : null;
            T(0, observableArrayList);
            z = !(observableArrayList != null ? observableArrayList.isEmpty() : false);
            map = mapB;
        } else {
            j3 = 0;
            z = false;
            oVar = null;
            nVar = null;
            cVar = null;
            cVar2 = null;
            fVar = null;
            map = null;
        }
        if (j4 != 0) {
            com.facebook.appevents.c.z0(this.B, z);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, observableArrayList);
        }
        if ((24 & j2) != j3) {
            m.a0(this.B, cVar);
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.B, fVar);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, null, false, null);
            this.D.Z(oVar);
            this.E.Z(nVar);
            com.facebook.appevents.c.o0(this.F, cVar2);
        }
        if ((j2 & 16) != j3) {
            com.facebook.appevents.c.n0(this.B, false);
            u.h(this.B, false, true, false);
            u.h(this.C, true, false, false);
        }
        this.D.h();
        this.E.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.I != 0) {
                    return true;
                }
                return this.D.p() || this.E.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 16L;
        }
        this.D.t();
        this.E.t();
        C();
    }
}
