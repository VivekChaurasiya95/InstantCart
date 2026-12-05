package in.swiggy.android.discovery.gifting;

import android.content.SharedPreferences;
import androidx.concurrent.futures.q;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.instamart_base.store.l;
import in.swiggy.android.instamart_base.store.m;
import in.swiggy.android.listingkit.interfaces.k;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.giftingCart.d f41973a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f41974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f41975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f41976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.activities.activitywrapper.a f41977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SharedPreferences f41978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f41979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f41980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f41981j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.commoninterfaces.d f41982k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.analytics.newrelic.b f41983l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.a f41984m;
    public dagger.a n;
    public final MutableLiveData o;
    public final MutableLiveData p;
    public u1 q;
    public boolean r;
    public u1 s;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;

    public f(in.swiggy.android.giftingCart.d dVar, j jVar, i iVar, k kVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.activities.activitywrapper.a aVar2, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags) {
        dVar.getClass();
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        aVar.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        this.f41973a = dVar;
        this.b = jVar;
        this.f41974c = iVar;
        this.f41975d = kVar;
        this.f41976e = aVar;
        this.f41977f = aVar2;
        this.f41978g = sharedPreferences;
        this.f41979h = iFeatureFlags;
        MutableLiveData mutableLiveData = new MutableLiveData(null);
        this.o = mutableLiveData;
        this.p = mutableLiveData;
        Lazy lazy = LazyKt.lazy(new e(this, 1));
        this.t = lazy;
        this.u = LazyKt.lazy(new e(this, 2));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new l("", 200, 38000.0d, 80000.0d, new in.swiggy.android.instamart_base.store.c(200, 15000.0d), null, 480));
        dVar.f51641a.J(new m(arrayList), (in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue(), (String) lazy.getF87262a());
        this.v = LazyKt.lazy(new e(this, 0));
    }

    public static void g(f fVar) {
        fVar.getClass();
        fVar.c().n(new in.swiggy.android.overlays.trackCrouton.f(true, true, true, "gifting", true, true, false, false, false, false));
    }

    public final in.swiggy.android.giftingCart.crouton.b a() {
        return (in.swiggy.android.giftingCart.crouton.b) this.u.getF87262a();
    }

    public final MutableLiveData b() {
        return this.p;
    }

    public final in.swiggy.android.overlays.trackCrouton.e c() {
        return (in.swiggy.android.overlays.trackCrouton.e) this.v.getF87262a();
    }

    public final void d(d0 d0Var) {
        u1 u1Var = this.q;
        if (u1Var != null) {
            u1Var.e(null);
        }
        u1 u1VarW = n.w(d0Var, null, null, new GiftingWrapperUseCase$listenForCarFailures$1(this, null), 3);
        this.q = u1VarW;
        u1VarW.E(new c(this, 2));
    }

    public final void e(d0 d0Var) {
        d0Var.getClass();
        n.w(d0Var, null, null, new GiftingWrapperUseCase$listenForCartUpdates$1$1(this, this.f41973a, null), 3);
        n.w(d0Var, null, null, new GiftingWrapperUseCase$listenForCartUpdates$1$2(this, d0Var, null), 3);
        n.w(d0Var, null, null, new GiftingWrapperUseCase$listenForCartUpdates$2(this, null), 3);
        n.w(d0Var, null, null, new GiftingWrapperUseCase$listenForCartUpdates$3(this, d0Var, null), 3);
    }

    public final void f(q qVar) {
        qVar.getClass();
        u1 u1Var = this.s;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.s = n.w(qVar, null, null, new GiftingWrapperUseCase$startTrackCroutonPolling$1(this, null), 3);
        c().b().f();
        d(qVar);
    }
}
