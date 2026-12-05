package in.swiggy.android.feature.collection.titleBar.controller;

import androidx.concurrent.futures.q;
import androidx.work.impl.model.p;
import in.swiggy.android.dls.titleBar.delegate.ReverseScrollSignal;
import in.swiggy.android.feature.collection.titleBar.models.CollectionTitleBarUiState$Ready$Variant;
import in.swiggy.android.feature.collection.v;
import in.swiggy.android.mvvm.services.k;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.internal.j;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f48214a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f48215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f48216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f48217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.airbnb.lottie.network.f f48218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f48219g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.camera.view.c f48220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j f48221i;

    public b(v vVar, in.swiggy.android.feature.landing.viewmodel.q qVar, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar) {
        qVar.getClass();
        this.f48214a = vVar;
        this.b = qVar;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        q qVarA = n.a(m.f88127a.f87714d.plus(n.d()));
        this.f48215c = qVarA;
        String string = kVar.getString(in.swiggy.android.commonapp.m.collection_title_bar_navigate_back);
        this.f48216d = string;
        String string2 = kVar.getString(in.swiggy.android.commonapp.m.collection_title_bar_search);
        this.f48217e = string2;
        com.airbnb.lottie.network.f fVar = new com.airbnb.lottie.network.f(19);
        this.f48218f = fVar;
        q0 q0VarA = i.a(new in.swiggy.android.feature.collection.titleBar.models.c(new in.swiggy.android.feature.collection.titleBar.models.a()));
        this.f48219g = q0VarA;
        e0 e0VarU = i.u(new com.bureau.base.extensions.b(q0VarA, this, 2), qVarA, new kotlinx.coroutines.flow.o0(5000L, Long.MAX_VALUE), fVar.n(new in.swiggy.android.feature.collection.titleBar.models.c(new in.swiggy.android.feature.collection.titleBar.models.a()), vVar, qVar, string, string2, new in.swiggy.android.dls.titleBar.state.m()));
        androidx.camera.view.c cVar2 = new androidx.camera.view.c(((in.swiggy.android.commons.utils.contextservice.b) cVar).t() * 8.0f, new CollectionTitleBarController$scrollHandler$1(1, this, b.class, "updateScrollVariant", "updateScrollVariant(Z)V", 0));
        this.f48220h = cVar2;
        this.f48221i = i.q(new f0(new CollectionTitleBarController$special$$inlined$transform$1(e0VarU, null, this)), new coil.compose.h((q0) cVar2.f1977c, 10), (j0) cVar2.f1978d);
    }

    @Override // in.swiggy.android.feature.collection.titleBar.controller.g
    public final void a() {
        androidx.camera.view.c cVar = this.f48220h;
        q0 q0Var = (q0) cVar.f1977c;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        q0Var.getClass();
        q0Var.l(null, fValueOf);
        ((CollectionTitleBarController$scrollHandler$1) ((Function1) cVar.b)).invoke(Boolean.FALSE);
    }

    @Override // in.swiggy.android.feature.collection.titleBar.controller.g
    public final void b() {
        androidx.camera.view.c cVar = this.f48220h;
        cVar.f1979e = null;
        ((androidx.compose.material.pullrefresh.a) cVar.f1980f).b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        cVar.f1976a = false;
        ((j0) cVar.f1978d).a(new d(ReverseScrollSignal.TOP));
    }

    @Override // in.swiggy.android.feature.collection.titleBar.controller.g
    public final void c(in.swiggy.android.feature.collection.titleBar.models.a aVar) {
        q0 q0Var;
        Object value;
        Object bVar;
        do {
            q0Var = this.f48219g;
            value = q0Var.getValue();
            in.swiggy.android.feature.collection.titleBar.models.e eVar = (in.swiggy.android.feature.collection.titleBar.models.e) value;
            eVar.getClass();
            if (eVar instanceof in.swiggy.android.feature.collection.titleBar.models.c) {
                bVar = new in.swiggy.android.feature.collection.titleBar.models.c(aVar);
            } else if (eVar instanceof in.swiggy.android.feature.collection.titleBar.models.d) {
                bVar = in.swiggy.android.feature.collection.titleBar.models.d.b((in.swiggy.android.feature.collection.titleBar.models.d) eVar, aVar, null, false, 6);
            } else {
                if (!(eVar instanceof in.swiggy.android.feature.collection.titleBar.models.b)) {
                    p.j();
                    return;
                }
                bVar = new in.swiggy.android.feature.collection.titleBar.models.b(aVar);
            }
        } while (!q0Var.j(value, bVar));
    }

    @Override // in.swiggy.android.feature.collection.titleBar.controller.g
    public final void cancel() {
        n.h(this.f48215c, null);
    }

    @Override // in.swiggy.android.feature.collection.titleBar.controller.g
    public final void d(int i2, boolean z) {
        ReverseScrollSignal reverseScrollSignal;
        if (((in.swiggy.android.feature.collection.titleBar.models.e) this.f48219g.getValue()).a().f48230g) {
            androidx.camera.view.c cVar = this.f48220h;
            androidx.compose.material.pullrefresh.a aVar = (androidx.compose.material.pullrefresh.a) cVar.f1980f;
            if (z) {
                aVar.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                reverseScrollSignal = ReverseScrollSignal.TOP;
            } else {
                float f2 = aVar.b;
                if (f2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    if ((i2 < 0) != (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                        aVar.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                }
                float f3 = aVar.b + i2;
                aVar.b = f3;
                if (Math.abs(f3) >= aVar.f5831a) {
                    reverseScrollSignal = aVar.b < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? ReverseScrollSignal.UP : ReverseScrollSignal.DOWN;
                    aVar.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    reverseScrollSignal = null;
                }
            }
            if (reverseScrollSignal == null || reverseScrollSignal == ((ReverseScrollSignal) cVar.f1979e)) {
                return;
            }
            cVar.f1979e = reverseScrollSignal;
            boolean z2 = reverseScrollSignal != ReverseScrollSignal.TOP;
            cVar.f1976a = z2;
            ((CollectionTitleBarController$scrollHandler$1) ((Function1) cVar.b)).invoke(Boolean.valueOf(z2));
            ((j0) cVar.f1978d).a(new d(reverseScrollSignal));
        }
    }

    @Override // in.swiggy.android.feature.collection.titleBar.controller.g
    public final void e(boolean z) {
        q0 q0Var;
        Object value;
        Object objB;
        do {
            q0Var = this.f48219g;
            value = q0Var.getValue();
            objB = (in.swiggy.android.feature.collection.titleBar.models.e) value;
            if (objB instanceof in.swiggy.android.feature.collection.titleBar.models.d) {
                objB = in.swiggy.android.feature.collection.titleBar.models.d.b((in.swiggy.android.feature.collection.titleBar.models.d) objB, null, null, z, 3);
            }
        } while (!q0Var.j(value, objB));
    }

    @Override // in.swiggy.android.feature.collection.titleBar.controller.g
    public final void f() {
        q0 q0Var;
        Object value;
        do {
            q0Var = this.f48219g;
            value = q0Var.getValue();
        } while (!q0Var.j(value, new in.swiggy.android.feature.collection.titleBar.models.b(((in.swiggy.android.feature.collection.titleBar.models.e) value).a())));
    }

    @Override // in.swiggy.android.feature.collection.titleBar.controller.g
    public final void g() {
        q0 q0Var;
        Object value;
        if (this.f48220h.f1976a) {
            return;
        }
        do {
            q0Var = this.f48219g;
            value = q0Var.getValue();
        } while (!q0Var.j(value, new in.swiggy.android.feature.collection.titleBar.models.d(((in.swiggy.android.feature.collection.titleBar.models.e) value).a(), CollectionTitleBarUiState$Ready$Variant.MASTHEAD, false)));
    }

    @Override // in.swiggy.android.feature.collection.titleBar.controller.g
    public final kotlinx.coroutines.flow.g h() {
        return this.f48221i;
    }

    @Override // in.swiggy.android.feature.collection.titleBar.controller.g
    public final void i(float f2) {
        if (((in.swiggy.android.feature.collection.titleBar.models.e) this.f48219g.getValue()).a().f48230g) {
            return;
        }
        androidx.camera.view.c cVar = this.f48220h;
        q0 q0Var = (q0) cVar.f1977c;
        Float fValueOf = Float.valueOf(f2);
        q0Var.getClass();
        q0Var.l(null, fValueOf);
        boolean z = f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        cVar.f1976a = z;
        ((CollectionTitleBarController$scrollHandler$1) ((Function1) cVar.b)).invoke(Boolean.valueOf(z));
    }

    @Override // in.swiggy.android.feature.collection.titleBar.controller.g
    public final boolean j() {
        return this.f48220h.f1976a;
    }
}
