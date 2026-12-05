package in.swiggy.android.discovery.usecases;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.contextualtrigger.triggers.FloatyOffsetBlockReason;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h1 {
    public boolean A;
    public boolean B;
    public boolean C;
    public in.swiggy.android.instamart.models.h D;
    public in.swiggy.android.feature.search.n E;
    public in.swiggy.koordinates.core.e F;
    public boolean G;
    public final MutableLiveData H;
    public final MutableLiveData I;
    public final Lazy J;
    public dagger.a K;
    public final Lazy L;
    public kotlinx.coroutines.u1 M;
    public kotlinx.coroutines.u1 N;
    public boolean O;
    public in.swiggy.android.imPdp.viewmodels.h P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.imCart.y f42830a;
    public final in.swiggy.android.commonsui.utils.dls.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f42831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f42832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f42833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.a f42834f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f42835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f42836h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.i f42837i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.couponlessoffers.usecases.a f42838j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.a f42839k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.commonsui.view.fonts.d f42840l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f42841m;
    public final in.swiggy.android.analytics.newrelic.b n;
    public final IFeatureFlags o;
    public final dagger.a p;
    public boolean q;
    public boolean r;
    public final kotlinx.coroutines.flow.q0 s;
    public final kotlinx.coroutines.flow.e0 t;
    public dagger.a u;
    public in.swiggy.android.widget.instamart.item.kit.helpers.k v;
    public final MutableLiveData w;
    public final MutableLiveData x;
    public final MutableLiveData y;
    public final MutableLiveData z;

    public h1(in.swiggy.android.imCart.y yVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.listingkit.interfaces.k kVar2, dagger.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.instamart.repository.k kVar3, in.swiggy.android.instamart.repository.i iVar2, in.swiggy.android.couponlessoffers.usecases.a aVar3, in.swiggy.android.instamart.repository.a aVar4, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.analytics.newrelic.b bVar2, IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.a aVar5, dagger.a aVar6) {
        yVar.getClass();
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        kVar2.getClass();
        aVar.getClass();
        aVar2.getClass();
        kVar3.getClass();
        iVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        dVar.getClass();
        bVar.getClass();
        bVar2.getClass();
        iFeatureFlags.getClass();
        aVar5.getClass();
        aVar6.getClass();
        this.f42830a = yVar;
        this.b = jVar;
        this.f42831c = iVar;
        this.f42832d = kVar;
        this.f42833e = kVar2;
        this.f42834f = aVar;
        this.f42835g = aVar2;
        this.f42836h = kVar3;
        this.f42837i = iVar2;
        this.f42838j = aVar3;
        this.f42839k = aVar4;
        this.f42840l = dVar;
        this.f42841m = bVar;
        this.n = bVar2;
        this.o = iFeatureFlags;
        this.p = aVar6;
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(FloatyOffsetBlockReason.None);
        this.s = q0VarA;
        this.t = kotlinx.coroutines.flow.i.d(q0VarA);
        MutableLiveData mutableLiveData = new MutableLiveData(Boolean.FALSE);
        this.w = mutableLiveData;
        this.x = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData(null);
        this.y = mutableLiveData2;
        this.z = mutableLiveData2;
        this.C = true;
        this.F = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a;
        MutableLiveData mutableLiveData3 = new MutableLiveData(Boolean.TRUE);
        this.H = mutableLiveData3;
        this.I = mutableLiveData3;
        this.J = LazyKt.lazy(new d1(this, 1));
        this.L = LazyKt.lazy(new d1(this, 0));
    }

    public final in.swiggy.android.imCart.crouton.f a() {
        return (in.swiggy.android.imCart.crouton.f) this.J.getF87262a();
    }

    public final MutableLiveData b() {
        return this.z;
    }

    public final MutableLiveData c() {
        return this.x;
    }

    public final in.swiggy.android.overlays.trackCrouton.e d() {
        return (in.swiggy.android.overlays.trackCrouton.e) this.L.getF87262a();
    }

    public final void e(kotlinx.coroutines.d0 d0Var) {
        kotlinx.coroutines.u1 u1Var = this.N;
        if (u1Var != null) {
            u1Var.e(null);
        }
        kotlinx.coroutines.u1 u1VarW = kotlinx.coroutines.n.w(d0Var, null, null, new InstamartWrapperUseCase$listenForCarFailures$1(this, null), 3);
        this.N = u1VarW;
        u1VarW.E(new e1(this, 0));
    }

    public final void f(kotlinx.coroutines.d0 d0Var) {
        d0Var.getClass();
        kotlinx.coroutines.n.w(d0Var, null, null, new InstamartWrapperUseCase$listenForCartUpdates$1(this, null), 3);
        kotlinx.coroutines.n.w(d0Var, null, null, new InstamartWrapperUseCase$listenForCartUpdates$2(this, null), 3);
        kotlinx.coroutines.n.w(d0Var, null, null, new InstamartWrapperUseCase$listenForCartUpdates$3(this, null), 3);
        kotlinx.coroutines.n.w(d0Var, null, null, new InstamartWrapperUseCase$listenForCartUpdates$4(this, null), 3);
        kotlinx.coroutines.n.w(d0Var, null, null, new InstamartWrapperUseCase$listenForCartUpdates$5(this, d0Var, null), 3);
        kotlinx.coroutines.n.w(d0Var, null, null, new InstamartWrapperUseCase$listenForCartUpdates$6(this, null), 3);
        kotlinx.coroutines.n.w(d0Var, null, null, new InstamartWrapperUseCase$listenForCartUpdates$7(this, null), 3);
        kotlinx.coroutines.n.w(d0Var, null, null, new InstamartWrapperUseCase$listenForCartUpdates$8(this, d0Var, null), 3);
        kotlinx.coroutines.n.w(d0Var, null, null, new InstamartWrapperUseCase$listenForCartUpdates$9(this, null), 3);
        e(d0Var);
        this.f42838j.a(d0Var);
    }

    public final void g(androidx.concurrent.futures.q qVar, in.swiggy.android.launchApi.consumers.b bVar) {
        qVar.getClass();
        kotlinx.coroutines.n.w(qVar, null, null, new InstamartWrapperUseCase$listenForRating$1(bVar, null), 3);
        kotlinx.coroutines.n.w(qVar, null, null, new InstamartWrapperUseCase$listenForRating$2(bVar, this, null), 3);
    }

    public final void h() {
        this.G = true;
        this.F = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f42841m).f85010f.getValue()).f84864a;
        kotlinx.coroutines.u1 u1Var = this.M;
        if (u1Var != null) {
            u1Var.e(null);
        }
        d().b().d();
        kotlinx.coroutines.u1 u1Var2 = this.N;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        kotlinx.coroutines.u1 u1Var3 = this.f42838j.f39112f;
        if (u1Var3 != null) {
            u1Var3.e(null);
        }
        this.w.setValue(Boolean.FALSE);
    }

    public final void i(kotlinx.coroutines.d0 d0Var) {
        d0Var.getClass();
        this.G = false;
        if (!this.B) {
            j(d0Var);
        }
        d().b().f();
        in.swiggy.koordinates.compass.impl.c cVar = (in.swiggy.koordinates.compass.impl.c) this.f42841m;
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) cVar.f85010f.getValue()).f84864a;
        if (Intrinsics.e(this.F, eVar)) {
            in.swiggy.android.imCart.y yVar = this.f42830a;
            if (yVar.N()) {
                yVar.P((in.swiggy.koordinates.compass.core.dataModels.j) cVar.f85010f.getValue());
            }
        }
        this.F = eVar;
        kotlinx.coroutines.n.w(d0Var, null, null, new InstamartWrapperUseCase$onResume$2(this, null), 3);
        e(d0Var);
        this.f42838j.a(d0Var);
        in.swiggy.android.widget.instamart.item.kit.helpers.k kVar = this.v;
        if (kVar == null) {
            Intrinsics.l("instamartFavoriteService");
            throw null;
        }
        in.swiggy.android.repositories.interfaces.a aVar = kVar.b;
        kVar.f74421h.onNext(Boolean.TRUE);
        io.reactivex.subjects.b bVar = kVar.f74420g;
        if (bVar.a() == null || Intrinsics.e(bVar.a(), Boolean.valueOf(!((in.swiggy.android.repositories.saveablecontexts.f) aVar).T()))) {
            bVar.onNext(Boolean.valueOf(((in.swiggy.android.repositories.saveablecontexts.f) aVar).T()));
        }
    }

    public final void j(kotlinx.coroutines.d0 d0Var) {
        kotlinx.coroutines.u1 u1Var = this.M;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.M = kotlinx.coroutines.n.w(d0Var, in.swiggy.android.commons.utils.f.b().R0(), null, new InstamartWrapperUseCase$restartTrackCroutonPolling$1(this, null), 2);
    }

    public final void k(boolean z) {
        boolean z2 = false;
        boolean z3 = z && this.C;
        boolean z4 = this.B;
        d().n(new in.swiggy.android.overlays.trackCrouton.f(z3, z3, z3, "instamart_native", true, true, z4, false, z4, false));
        if (z3 && d().g()) {
            z2 = true;
        }
        this.q = z2;
        l();
    }

    public final void l() {
        FloatyOffsetBlockReason floatyOffsetBlockReason;
        if (this.q) {
            floatyOffsetBlockReason = FloatyOffsetBlockReason.TrackCrouton;
        } else {
            floatyOffsetBlockReason = this.r ? FloatyOffsetBlockReason.RatingFeedbackCrouton : FloatyOffsetBlockReason.None;
        }
        this.s.k(floatyOffsetBlockReason);
    }
}
