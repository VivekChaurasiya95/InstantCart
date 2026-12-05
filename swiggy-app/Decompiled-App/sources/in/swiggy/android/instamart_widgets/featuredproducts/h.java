package in.swiggy.android.instamart_widgets.featuredproducts;

import androidx.concurrent.futures.q;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends l {
    public final in.swiggy.android.dynamicwidget.common.theme.b V;
    public final DynamicCreativeConfig W;
    public final ObservableBoolean X;
    public final ObservableBoolean Y;
    public q Z;
    public final d c0;
    public final Lazy p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public h(in.swiggy.android.dynamicwidget.common.theme.b bVar, in.swiggy.android.tejas.im.featuredproducts.d dVar, in.swiggy.android.imCart.listeners.j jVar, in.swiggy.address.v5.ui.common.b bVar2, LinkedHashMap linkedHashMap, AnalyticsData analyticsData, HashMap map, String str, int i2, String str2, in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar, Function0 function0, GridItemOrdering gridItemOrdering, HashMap map2, dagger.a aVar2, in.swiggy.android.gridsectionfactory.view.a aVar3, IFeatureFlags iFeatureFlags, DynamicCreativeConfig dynamicCreativeConfig) {
        super(dVar, jVar, bVar2, linkedHashMap, analyticsData, map, str, i2, str2, aVar, function0, gridItemOrdering, map2, aVar2, aVar3, iFeatureFlags);
        str.getClass();
        str2.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        iFeatureFlags.getClass();
        this.V = bVar;
        this.W = dynamicCreativeConfig;
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.X = observableBoolean;
        ObservableBoolean observableBoolean2 = new ObservableBoolean(false);
        this.Y = observableBoolean2;
        w1 w1VarD = kotlinx.coroutines.n.d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.Z = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.internal.m.f88127a.f87714d));
        this.c0 = new d(new g(this, 0), dynamicCreativeConfig != null ? 1 : 0, observableBoolean, observableBoolean2, new g(this, 1), new g(this, 2));
        this.p0 = LazyKt.lazy(new in.swiggy.android.commonapp.search.compose.result.k(this, aVar, str2, str, i2, linkedHashMap, function0, bVar2, 1));
    }

    @Override // in.swiggy.android.instamart_widgets.featuredproducts.l
    public final int i() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f54566j.b.b;
        if (cVar != null) {
            return com.google.android.play.core.appupdate.b.Q(153.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        }
        return 0;
    }

    @Override // in.swiggy.android.instamart_widgets.featuredproducts.l
    public final int k() {
        return in.swiggy.android.instamart_widgets.e.dw_left_wrapper;
    }

    @Override // in.swiggy.android.instamart_widgets.featuredproducts.l
    public final void p() {
        in.swiggy.android.mxn.feature.dynamicwidget.e eVarZ = z();
        if (eVarZ == null) {
            return;
        }
        eVarZ.U0().B.b();
    }

    @Override // in.swiggy.android.instamart_widgets.featuredproducts.l
    public final void q() {
        in.swiggy.android.mxn.feature.dynamicwidget.e eVarZ;
        if (!kotlinx.coroutines.n.u(this.Z)) {
            w1 w1VarD = kotlinx.coroutines.n.d();
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            this.Z = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.internal.m.f88127a.f87714d));
        }
        this.X.f(false);
        d dVar = this.c0;
        dVar.o = false;
        dVar.s = false;
        dVar.f54547l = 0;
        q0 q0Var = dVar.f54545j;
        ObservableBoolean observableBoolean = dVar.f54538c;
        com.airbnb.lottie.compose.a.B(observableBoolean.b, q0Var, null);
        q0 q0Var2 = dVar.f54544i;
        q0Var2.getClass();
        q0Var2.l(null, 0);
        dVar.p = null;
        dVar.f54539d.f(false);
        if (dVar.b && !dVar.f54548m) {
            dVar.f54548m = true;
            androidx.databinding.b bVar = new androidx.databinding.b(dVar, 26);
            dVar.f54546k = bVar;
            observableBoolean.z(bVar);
            u1 u1Var = dVar.n;
            if (u1Var != null) {
                u1Var.e(null);
            }
            dVar.n = kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.q(kotlinx.coroutines.flow.i.i(new kotlinx.coroutines.flow.o(2, new kotlinx.coroutines.flow.g[]{dVar.f54543h, dVar.f54542g, q0Var, q0Var2}, new DwVideoGateController$observeGate$1(5, null))), new DwVideoGateController$observeGate$2(dVar, null), 3), new DwVideoGateController$observeGate$3(3, null), 1), dVar.f54537a.b.Z);
        }
        if (!this.p0.isInitialized() || (eVarZ = z()) == null) {
            return;
        }
        dVar.d(eVarZ);
    }

    @Override // in.swiggy.android.instamart_widgets.featuredproducts.l
    public final void r() {
        AnalyticsData analytics;
        in.swiggy.android.mxn.feature.dynamicwidget.e eVarZ = z();
        if (eVarZ != null) {
            this.X.f(true);
            try {
                DynamicCreativeConfig dynamicCreativeConfig = this.W;
                eVarZ.m((dynamicCreativeConfig == null || (analytics = dynamicCreativeConfig.getAnalytics()) == null) ? null : analytics.getExtraData());
            } catch (Throwable th) {
                w.i("FPDwVideo", "DW impression send failed", th);
            }
        }
    }

    @Override // in.swiggy.android.instamart_widgets.featuredproducts.l
    public final void s(int i2, boolean z) {
        if (z) {
            return;
        }
        this.c0.f(i2);
    }

    @Override // in.swiggy.android.instamart_widgets.featuredproducts.l
    public final void t() {
        in.swiggy.android.mxn.feature.dynamicwidget.e eVarZ;
        d dVar = this.c0;
        q0 q0Var = dVar.f54543h;
        if (dVar.o) {
            try {
                eVarZ = dVar.f54540e.b.z();
            } catch (Throwable th) {
                w.i("FPDwVideo", "DW release provider failed", th);
                eVarZ = null;
            }
            if (eVarZ != null) {
                try {
                    dVar.e(eVarZ, 0);
                } catch (Throwable th2) {
                    w.i("FPDwVideo", "DW release parent visibility failed", th2);
                }
                if (((Boolean) q0Var.getValue()).booleanValue()) {
                    try {
                        eVarZ.C1(false);
                    } catch (Throwable th3) {
                        w.i("FPDwVideo", "DW release item visibility failed", th3);
                    }
                }
            }
        }
        dVar.g();
        u1 u1Var = dVar.n;
        if (u1Var != null) {
            u1Var.e(null);
        }
        dVar.n = null;
        androidx.databinding.b bVar = dVar.f54546k;
        if (bVar != null) {
            dVar.f54538c.y3(bVar);
        }
        dVar.f54546k = null;
        dVar.f54548m = false;
        dVar.f54547l = 0;
        Boolean bool = Boolean.FALSE;
        q0Var.getClass();
        q0Var.l(null, bool);
        q0 q0Var2 = dVar.f54542g;
        Boolean bool2 = Boolean.TRUE;
        q0Var2.getClass();
        q0Var2.l(null, bool2);
        q0 q0Var3 = dVar.f54544i;
        q0Var3.getClass();
        q0Var3.l(null, 0);
        q0 q0Var4 = dVar.f54545j;
        q0Var4.getClass();
        q0Var4.l(null, bool);
        dVar.p = null;
        dVar.f54539d.f(false);
        dVar.o = false;
        dVar.s = false;
        kotlinx.coroutines.n.h(this.Z, null);
        this.X.f(false);
    }

    @Override // in.swiggy.android.instamart_widgets.featuredproducts.l
    public final void u(int i2) {
        d dVar = this.c0;
        dVar.getClass();
        boolean z = i2 <= 20;
        q0 q0Var = dVar.f54542g;
        Boolean boolValueOf = Boolean.valueOf(z);
        q0Var.getClass();
        q0Var.l(null, boolValueOf);
        dVar.c();
    }

    @Override // in.swiggy.android.instamart_widgets.featuredproducts.l
    public final void v(int i2) {
        this.c0.f(i2);
    }

    @Override // in.swiggy.android.instamart_widgets.featuredproducts.l
    public final void w(boolean z) {
        d dVar = this.c0;
        q0 q0Var = dVar.f54543h;
        if (((Boolean) q0Var.getValue()).booleanValue() != z) {
            q0Var.l(null, Boolean.valueOf(z));
            if (dVar.o) {
                in.swiggy.android.mxn.feature.dynamicwidget.e eVarZ = dVar.f54540e.b.z();
                if (eVarZ != null) {
                    eVarZ.C1(z);
                }
                dVar.a(null);
            }
        }
    }

    public final in.swiggy.android.mxn.feature.dynamicwidget.e z() {
        return (in.swiggy.android.mxn.feature.dynamicwidget.e) this.p0.getF87262a();
    }
}
