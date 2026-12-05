package in.swiggy.android.discovery.usecases;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.discovery.DiscoveryType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q0 extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f42947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.b f42948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData f42949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f42950g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f42951h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.feature.landing.viewmodel.k0 f42952i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d0 f42953j;

    public q0(q qVar) {
        qVar.getClass();
        this.f42947d = qVar;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f42949f = mutableLiveData;
        this.f42950g = mutableLiveData;
        this.f42951h = LazyKt.lazy(new r(this, 1));
        this.f42953j = new d0(this, 1);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.feature.landing.viewmodel.k0 k0Var = new in.swiggy.android.feature.landing.viewmodel.k0(false, (String) this.f42951h.getF87262a(), false, this.f42953j, new DiscoveryOverlayUseCase$init$1(0, this, q0.class, "startTnsWorker", "startTnsWorker()V", 0), null, 480);
        dagger.b bVar = this.f42948e;
        if (bVar == null) {
            Intrinsics.l("landingViewCartViewModelMembersinjector");
            throw null;
        }
        bVar.injectMembers(k0Var);
        this.f42952i = k0Var;
        q qVar = this.f42947d;
        qVar.getClass();
        k0Var.b0((kotlin.collections.z.c(DiscoveryType.INVALID).contains(qVar.k()) || qVar.F()) ? false : true, false);
        in.swiggy.android.feature.landing.viewmodel.k0 k0Var2 = this.f42952i;
        if (k0Var2 != null) {
            k0Var2.L();
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        in.swiggy.android.feature.landing.viewmodel.k0 k0Var = this.f42952i;
        if (k0Var != null) {
            k0Var.e0();
        }
    }
}
