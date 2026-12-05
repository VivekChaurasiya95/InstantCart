package in.swiggy.android.discovery.pageviewmodels;

import android.net.Uri;
import android.os.Bundle;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.usecases.b1;
import in.swiggy.android.discovery.usecases.c1;
import in.swiggy.android.discovery.usecases.h1;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f42254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f42255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.a f42256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f42257g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.concurrent.futures.q f42258h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u1 f42260j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public u1 f42261k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.apputils.bottombar.d f42262l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.discovery.utils.cache.f f42263m;
    public in.swiggy.android.deeplink.interfaces.b n;
    public in.swiggy.android.launchApi.consumers.b o;
    public in.swiggy.android.repositories.interfaces.a p;
    public Timer v;
    public IFeatureFlags z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f42259i = true;
    public final MediatorLiveData q = new MediatorLiveData();
    public final Lazy r = LazyKt.lazy(new in.swiggy.android.discovery.fragment.c(7));
    public final ObservableBoolean s = new ObservableBoolean(false);
    public final Lazy t = LazyKt.lazy(new l(this, 0));
    public final String u = "https://stores.swiggy.com/health-check";
    public final ObservableInt w = new ObservableInt(0);
    public final ObservableBoolean x = new ObservableBoolean(false);
    public final ObservableBoolean y = new ObservableBoolean(true);
    public final Lazy A = LazyKt.lazy(new l(this, 1));
    public final Lazy B = LazyKt.lazy(new l(this, 2));
    public final MediatorLiveData C = new MediatorLiveData();

    public m(b1 b1Var, c1 c1Var) {
        this.f42254d = new g(b1Var, 1);
        this.f42255e = new g(c1Var, 2);
    }

    public static final void R3(m mVar, in.swiggy.android.overlays.l lVar) {
        if (lVar instanceof in.swiggy.android.overlays.k) {
            mVar.T3().b.f(false);
        } else if (lVar instanceof in.swiggy.android.overlays.j) {
            mVar.T3().b.f(true);
        } else {
            androidx.work.impl.model.p.j();
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        dagger.a aVar;
        in.swiggy.android.discovery.gifting.f fVar;
        h1 h1Var;
        if (this.f42258h == null) {
            return;
        }
        if (g4()) {
            dagger.a aVar2 = this.f42256f;
            if (aVar2 != null && (h1Var = (h1) aVar2.get()) != null) {
                h1Var.h();
            }
            if (Intrinsics.e((String) this.B.getF87262a(), "true")) {
                this.w.f(0);
                Timer timer = this.v;
                if (timer != null) {
                    timer.cancel();
                }
                this.v = null;
            }
        }
        if (!f4() || (aVar = this.f42257g) == null || (fVar = (in.swiggy.android.discovery.gifting.f) aVar.get()) == null) {
            return;
        }
        u1 u1Var = fVar.s;
        if (u1Var != null) {
            u1Var.e(null);
        }
        fVar.c().b().d();
        u1 u1Var2 = fVar.q;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        dagger.a aVar;
        in.swiggy.android.discovery.gifting.f fVar;
        h1 h1Var;
        androidx.concurrent.futures.q qVar = this.f42258h;
        if (qVar == null) {
            return;
        }
        if (g4()) {
            dagger.a aVar2 = this.f42256f;
            if (aVar2 == null || (h1Var = (h1) aVar2.get()) == null) {
                return;
            }
            h1Var.i(qVar);
            if (Intrinsics.e((String) this.B.getF87262a(), "true")) {
                String str = (String) this.A.getF87262a();
                boolean zE = Intrinsics.e(str, "preheat_once");
                int i2 = 2;
                ObservableBoolean observableBoolean = this.y;
                if (zE) {
                    observableBoolean.f(true);
                    kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
                    kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                    kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new DiscoveryWrapperFragmentViewModel$periodicCartPreheatUrlOnce$1(this, null), 2);
                } else if (Intrinsics.e(str, "enabled")) {
                    observableBoolean.f(true);
                    IFeatureFlags iFeatureFlags = this.z;
                    if (iFeatureFlags == null) {
                        Intrinsics.l("featureFlags");
                        throw null;
                    }
                    long jU = com.facebook.appevents.j.U(-1L, iFeatureFlags.getValue("im_pdp_preheat_url_polling_gap_in_ms"));
                    Timer timer = this.v;
                    if (timer != null) {
                        timer.cancel();
                    }
                    Timer timer2 = new Timer();
                    this.v = timer2;
                    timer2.schedule(new com.facebook.appevents.codeless.j(this, i2), 500L, jU);
                } else {
                    observableBoolean.f(false);
                }
            }
            X3().e("IM_HOMEPAGE", "store-menu-instamart");
        }
        if (!f4() || (aVar = this.f42257g) == null || (fVar = (in.swiggy.android.discovery.gifting.f) aVar.get()) == null) {
            return;
        }
        fVar.f(qVar);
        in.swiggy.android.giftingCart.crouton.b bVarA = fVar.a();
        bVarA.getClass();
        bVarA.a();
    }

    public final void S3(dagger.a aVar, dagger.a aVar2) {
        aVar.getClass();
        aVar2.getClass();
        h4();
        this.f42256f = aVar;
        this.f42257g = aVar2;
        this.f42258h = kotlinx.coroutines.n.a(ViewModelKt.getViewModelScope(this).getCoroutineContext().plus(new w1((g1) ViewModelKt.getViewModelScope(this).getCoroutineContext().get(kotlinx.coroutines.a0.b))));
    }

    public final in.swiggy.android.feature.bottombar.a T3() {
        return (in.swiggy.android.feature.bottombar.a) this.r.getF87262a();
    }

    public final kotlinx.coroutines.flow.e0 U3() {
        h1 h1Var;
        dagger.a aVar = this.f42256f;
        if (aVar == null || (h1Var = (h1) aVar.get()) == null) {
            return null;
        }
        return h1Var.t;
    }

    public final BusinessLine V3() {
        return (BusinessLine) this.t.getF87262a();
    }

    public final MediatorLiveData W3() {
        return this.q;
    }

    public final in.swiggy.android.launchApi.consumers.b X3() {
        in.swiggy.android.launchApi.consumers.b bVar = this.o;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("feedbackViewmodel");
        throw null;
    }

    public final dagger.a Y3() {
        return this.f42257g;
    }

    public final g Z3() {
        return this.f42254d;
    }

    public final dagger.a a4() {
        return this.f42256f;
    }

    public final String b4() {
        String string;
        Bundle bundle = this.f57508a;
        return (bundle == null || (string = bundle.getString("deeplink")) == null) ? "" : string;
    }

    public final MediatorLiveData c4() {
        return this.C;
    }

    public final boolean d4() {
        return this.f42259i;
    }

    public final boolean e4() {
        Object failure;
        Bundle bundle = this.f57508a;
        String string = bundle != null ? bundle.getString("deeplink") : null;
        if (string == null) {
            string = "";
        }
        if (StringsKt.T(string)) {
            return false;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = Boolean.valueOf(Intrinsics.e(Uri.parse(string).getQueryParameter("layout_type"), LayoutType.DINEOUT.getValue()));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = obj;
        }
        return ((Boolean) failure).booleanValue();
    }

    public final boolean f4() {
        String string;
        Object failure;
        Bundle bundle = this.f57508a;
        if (bundle == null || (string = bundle.getString("deeplink")) == null) {
            string = "";
        }
        if (StringsKt.T(string)) {
            return false;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = Boolean.valueOf(Intrinsics.e(Uri.parse(string).getQueryParameter("layout_type"), LayoutType.GIFTING.getValue()));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = obj;
        }
        return ((Boolean) failure).booleanValue();
    }

    public final boolean g4() {
        String string;
        Bundle bundle = this.f57508a;
        if (bundle == null || (string = bundle.getString("deeplink")) == null) {
            string = "";
        }
        if (StringsKt.T(string)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(string);
            uri.getClass();
            return Intrinsics.e(uri.getQueryParameter("layout_type"), LayoutType.INSTAMART.getValue());
        } catch (Exception unused) {
            return false;
        }
    }

    public final void h4() {
        androidx.concurrent.futures.q qVar = this.f42258h;
        if (qVar != null) {
            kotlinx.coroutines.n.h(qVar, null);
        }
        this.f42258h = null;
        this.f42260j = null;
        this.f42261k = null;
        this.f42256f = null;
        this.f42257g = null;
    }

    public final void i4(boolean z) {
        this.f42259i = z;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c7  */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        dagger.a aVar;
        in.swiggy.android.discovery.gifting.f fVar;
        dagger.a aVar2;
        in.swiggy.android.discovery.gifting.f fVar2;
        u1 u1Var;
        h1 h1Var;
        h1 h1Var2;
        androidx.concurrent.futures.q qVar = this.f42258h;
        if (qVar == null) {
            return;
        }
        HashMap map = new HashMap();
        if (this.f42263m == null) {
            Intrinsics.l("foodDiscoveryCacheUtils");
            throw null;
        }
        Boolean bool = Boolean.FALSE;
        map.put("is_from_splash", bool);
        if (this.f42263m == null) {
            Intrinsics.l("foodDiscoveryCacheUtils");
            throw null;
        }
        map.put("is_cached_from_splash", bool);
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f("food-page-v2", (Map) map, true));
        Bundle bundle = this.f57508a;
        this.s.f(!(bundle != null ? bundle.getBoolean("IS_LAUNCHED_FROM_HOME") : false));
        if (g4()) {
            ((c1) this.f42255e.b).a(ViewModelKt.getViewModelScope(this));
            dagger.a aVar3 = this.f42256f;
            if (aVar3 == null || (h1Var2 = (h1) aVar3.get()) == null) {
                return;
            }
            h1Var2.f(qVar);
            h1Var2.g(qVar, X3());
            g gVar = this.f42254d;
            if (((b1) gVar.b).f42774e.d()) {
                ((b1) gVar.b).c(ViewModelKt.getViewModelScope(this));
            }
        }
        androidx.concurrent.futures.q qVar2 = this.f42258h;
        if (qVar2 != null) {
            if (g4()) {
                dagger.a aVar4 = this.f42256f;
                if (aVar4 != null && (h1Var = (h1) aVar4.get()) != null) {
                    u1 u1Var2 = this.f42260j;
                    if (u1Var2 != null) {
                        u1Var2.e(null);
                    }
                    this.f42260j = kotlinx.coroutines.n.w(qVar2, null, null, new DiscoveryWrapperFragmentViewModel$listenForTrackCroutonVisibilityAndToggleBottomBarShadow$1(h1Var, this, null), 3);
                    if (f4()) {
                        u1Var = this.f42261k;
                        if (u1Var != null) {
                            u1Var.e(null);
                        }
                        this.f42261k = kotlinx.coroutines.n.w(qVar2, null, null, new DiscoveryWrapperFragmentViewModel$listenForTrackCroutonVisibilityAndToggleBottomBarShadow$2(fVar2, this, null), 3);
                    }
                }
            } else if (f4() && (aVar2 = this.f42257g) != null && (fVar2 = (in.swiggy.android.discovery.gifting.f) aVar2.get()) != null) {
                u1Var = this.f42261k;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                this.f42261k = kotlinx.coroutines.n.w(qVar2, null, null, new DiscoveryWrapperFragmentViewModel$listenForTrackCroutonVisibilityAndToggleBottomBarShadow$2(fVar2, this, null), 3);
            }
        }
        if (!f4() || (aVar = this.f42257g) == null || (fVar = (in.swiggy.android.discovery.gifting.f) aVar.get()) == null) {
            return;
        }
        fVar.e(qVar);
    }

    public final void j4() {
        in.swiggy.android.instamart.imapplauncher.d dVarB = ((b1) this.f42254d.b).b();
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        dVarB.getClass();
        viewModelScope.getClass();
        dVarB.p = viewModelScope;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        h4();
        super.onCleared();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        h4();
    }
}
