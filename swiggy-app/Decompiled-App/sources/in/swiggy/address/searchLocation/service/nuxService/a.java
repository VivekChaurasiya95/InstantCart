package in.swiggy.address.searchLocation.service.nuxService;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.moengage.richnotification.internal.builder.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compass.defaulting.d;
import in.swiggy.android.discovery.pageskeleton.request.SkeletonTrigger;
import in.swiggy.android.discovery.pageskeleton.request.c;
import in.swiggy.android.discovery.pageskeleton.request.f;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import in.swiggy.koordinates.compass.core.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f28536a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f28537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f28538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.feature.location.a f28539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f28540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.a f28541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u1 f28542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u1 f28543i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j0 f28544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d0 f28545k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q0 f28546l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e0 f28547m;
    public final Lazy n;

    public a(dagger.a aVar, dagger.a aVar2, b bVar, d dVar, in.swiggy.android.feature.location.a aVar3, IFeatureFlags iFeatureFlags, dagger.a aVar4) {
        aVar.getClass();
        aVar2.getClass();
        bVar.getClass();
        dVar.getClass();
        iFeatureFlags.getClass();
        aVar4.getClass();
        this.f28536a = aVar;
        this.b = aVar2;
        this.f28537c = bVar;
        this.f28538d = dVar;
        this.f28539e = aVar3;
        this.f28540f = iFeatureFlags;
        this.f28541g = aVar4;
        j0 j0VarB = k.b(0, 0, null, 7);
        this.f28544j = j0VarB;
        this.f28545k = i.c(j0VarB);
        q0 q0VarA = i.a(Boolean.FALSE);
        this.f28546l = q0VarA;
        this.f28547m = i.d(q0VarA);
        this.n = LazyKt.lazy(new e(this, 22));
    }

    public final void a(in.swiggy.koordinates.core.e eVar, kotlinx.coroutines.d0 d0Var) {
        eVar.getClass();
        d0Var.getClass();
        u1 u1Var = this.f28542h;
        if (u1Var != null) {
            u1Var.e(null);
        }
        Object obj = this.b.get();
        obj.getClass();
        this.f28542h = i.o(new q(((f) ((in.swiggy.android.discovery.pageskeleton.request.b) obj)).c(new c(eVar, SkeletonTrigger.NUX_LOCATION, "nux_location_screen", null), new in.swiggy.android.discovery.fragment.c(3)), new NuxService$callPageSkeleton$1(this, null), 3), d0Var);
        in.swiggy.android.mvvm.viewmodels.location.v3.a aVar = (in.swiggy.android.mvvm.viewmodels.location.v3.a) this.f28536a.get();
        in.swiggy.koordinates.compass.core.dataModels.a aVar2 = (in.swiggy.koordinates.compass.core.dataModels.a) ((in.swiggy.koordinates.compass.impl.c) this.f28537c).f85012h.getValue();
        in.swiggy.android.tejas.feature.home.launchconfig.model.b bVar = new in.swiggy.android.tejas.feature.home.launchconfig.model.b(o.c0(aVar2 != null ? aVar2.f84847a : new in.swiggy.koordinates.core.e(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)), o.c0(eVar));
        aVar.getClass();
        in.swiggy.android.logincommon.feature.fingerprint.a.a(bVar, aVar.f58129a, aVar.f58130c, aVar.f58131d, aVar.b, aVar.f58132e, aVar.f58133f, aVar.f58138k);
    }

    public final void b(kotlinx.coroutines.d0 d0Var, z zVar, z zVar2) {
        d0Var.getClass();
        zVar.getClass();
        zVar2.getClass();
        u1 u1Var = this.f28543i;
        if (u1Var != null) {
            u1Var.e(null);
        }
        u1 u1VarW = n.w(d0Var, zVar, null, new NuxService$fetchCurrentGps$1(this, zVar2, null), 2);
        u1VarW.E(new coil3.disk.a(this, 11));
        this.f28543i = u1VarW;
    }
}
