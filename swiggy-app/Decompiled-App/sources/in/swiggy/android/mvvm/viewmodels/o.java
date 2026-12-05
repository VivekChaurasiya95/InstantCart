package in.swiggy.android.mvvm.viewmodels;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.deeplinks.processor.RestaurantListLinkProcessor;
import in.swiggy.android.discovery.pageskeleton.request.SkeletonTrigger;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends in.swiggy.android.mvvm.aarch.a {
    public static final /* synthetic */ int p0 = 0;
    public final Lazy A;
    public final ObservableBoolean B;
    public final ObservableInt C;
    public final ObservableInt D;
    public final ObservableBoolean E;
    public final ObservableField F;
    public final ObservableField G;
    public final ObservableBoolean H;
    public final ObservableInt I;
    public final ObservableInt J;
    public final ObservableBoolean K;
    public final ObservableBoolean L;
    public final ObservableBoolean M;
    public final ObservableField N;
    public final ObservableInt O;
    public j P;
    public final MutableLiveData Q;
    public final MutableLiveData R;
    public boolean S;
    public boolean T;
    public in.swiggy.koordinates.core.e U;
    public Intent V;
    public u1 W;
    public final n X;
    public final n Y;
    public final n Z;
    public final g c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f58179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f58180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.a f58181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f58182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.discovery.utils.cache.f f58183h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f58184i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.koordinates.compass.core.b f58185j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f58186k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f58187l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public SharedPreferences f58188m;
    public in.swiggy.android.swiggylocation.reverseGeocode.a n;
    public Optional o;
    public Optional p;
    public in.swiggy.android.tejas.feature.menu.swiggydirect.usecase.a q;
    public dagger.a r;
    public in.swiggy.android.commons.ozone.a s;
    public in.swiggy.android.eventMigration.b t;
    public in.swiggy.android.tejas.feature.home.launchconfig.d u;
    public in.swiggy.android.feature.fingerprint.bureau.a v;
    public in.swiggy.android.swiggylocation.base.a w;
    public in.swiggy.android.commons.utils.a x;
    public in.swiggy.android.splashcommon.models.a y;
    public final Lazy z;

    public o(dagger.a aVar, dagger.a aVar2, dagger.a aVar3) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.f58179d = aVar;
        this.f58180e = aVar2;
        this.f58181f = aVar3;
        this.z = LazyKt.lazy(new n(this, 0));
        this.A = LazyKt.lazy(new n(this, 1));
        this.B = new ObservableBoolean(false);
        this.C = new ObservableInt();
        this.D = new ObservableInt(8);
        this.E = new ObservableBoolean(false);
        this.F = new ObservableField();
        this.G = new ObservableField();
        this.H = new ObservableBoolean(false);
        this.I = new ObservableInt(in.swiggy.android.splash_common.b.location_pin);
        this.J = new ObservableInt(8);
        this.K = new ObservableBoolean(false);
        this.L = new ObservableBoolean(false);
        this.M = new ObservableBoolean(false);
        this.N = new ObservableField("https://media-assets.swiggy.com/android/static-assets/others/delGuyDefaultPreloader.lottie");
        this.O = new ObservableInt(-1);
        MutableLiveData mutableLiveData = new MutableLiveData(Boolean.FALSE);
        this.Q = mutableLiveData;
        this.R = mutableLiveData;
        this.X = new n(this, 2);
        this.Y = new n(this, 3);
        this.Z = new n(this, 4);
        this.c0 = new g(this, 7);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new DeepLinkActivityViewModel$handleCustomFlowCart$1(this, null), 2);
    }

    public final void R3() {
        u1 u1Var = this.W;
        if (u1Var != null) {
            u1Var.e(null);
        }
    }

    public final void S3() {
        Intent intent = this.V;
        if (intent == null || !intent.hasExtra("brandId")) {
            return;
        }
        R3();
        in.swiggy.android.tejas.feature.menu.swiggydirect.usecase.a aVar = this.q;
        if (aVar == null) {
            Intrinsics.l("fetchRestaurantIDUseCase");
            throw null;
        }
        Intent intent2 = this.V;
        String stringExtra = intent2 != null ? intent2.getStringExtra("brandId") : null;
        Intent intent3 = this.V;
        this.W = kotlinx.coroutines.flow.i.o(aVar.e(new in.swiggy.android.tejas.feature.menu.swiggydirect.model.a(stringExtra, intent3 != null ? intent3.getStringExtra("sessionRef") : null)), kotlinx.coroutines.n.c());
    }

    public final void T3() {
        in.swiggy.android.commons.ozone.a aVar = this.s;
        if (aVar == null) {
            Intrinsics.l("ozoneTokenFetchAndRefreshManager");
            throw null;
        }
        if (((in.swiggy.android.feature.ozone.c) aVar).f49683a.e()) {
            in.swiggy.android.commons.ozone.a aVar2 = this.s;
            if (aVar2 != null) {
                ((in.swiggy.android.feature.ozone.c) aVar2).a("o");
            } else {
                Intrinsics.l("ozoneTokenFetchAndRefreshManager");
                throw null;
            }
        }
    }

    public final ObservableBoolean U3() {
        return this.L;
    }

    public final SharedPreferences V3() {
        SharedPreferences sharedPreferences = this.f58188m;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("mSharedPreferences");
        throw null;
    }

    public final void W3(in.swiggy.koordinates.core.c cVar) {
        String str;
        String str2;
        String str3;
        if (cVar != null) {
            str3 = cVar.f85048c;
            str2 = cVar.f85049d;
        } else {
            in.swiggy.koordinates.compass.core.b bVar = this.f58185j;
            if (bVar == null) {
                Intrinsics.l("mLocationContext");
                throw null;
            }
            in.swiggy.android.repositories.interfaces.a aVar = this.f58186k;
            if (aVar == null) {
                Intrinsics.l("mUser");
                throw null;
            }
            List listP = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).p();
            listP.getClass();
            in.swiggy.android.swiggylocation.base.a aVar2 = this.w;
            if (aVar2 == null) {
                Intrinsics.l("addressPresentation");
                throw null;
            }
            in.swiggy.android.swiggylocation.helpers.a aVarM = in.swiggy.android.utils.toolargetool.d.m(bVar, listP, aVar2);
            if (aVarM == null || (str = aVarM.f64732a) == null) {
                str = "";
            }
            if (aVarM == null || (str2 = aVarM.f64733c) == null) {
                str2 = "";
            }
            str3 = str;
        }
        this.F.f(str3);
        this.H.f(true);
        this.G.f(str2);
        this.J.f(0);
        this.T = true;
        if (this.S) {
            this.B.f(true);
        }
    }

    public final void X3(in.swiggy.koordinates.core.e eVar, SkeletonTrigger skeletonTrigger, Function0 function0) {
        eVar.getClass();
        skeletonTrigger.getClass();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new DeepLinkActivityViewModel$handleSkeleton$$inlined$ioScope$1(null, this, eVar, skeletonTrigger, function0), 2);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new DeepLinkActivityViewModel$handleSkeleton$$inlined$ioScope$2(null, this, eVar), 2);
    }

    public final boolean Y3(Intent intent) {
        intent.getClass();
        intent.getClass();
        Optional optional = this.p;
        if (optional == null) {
            Intrinsics.l("menuLinkProcessor");
            throw null;
        }
        in.swiggy.android.deeplinkactivity.e eVar = (in.swiggy.android.deeplinkactivity.e) in.swiggy.android.instamart_widgets.di.b.R(optional);
        if (eVar != null && eVar.matches(intent)) {
            Intent intentProcess = eVar.process(intent);
            if (intentProcess.getStringExtra("brandId") != null) {
                this.V = intentProcess;
                return true;
            }
        }
        Optional optional2 = this.o;
        if (optional2 == null) {
            Intrinsics.l("restLinkProcessor");
            throw null;
        }
        RestaurantListLinkProcessor restaurantListLinkProcessor = (RestaurantListLinkProcessor) in.swiggy.android.instamart_widgets.di.b.R(optional2);
        if (restaurantListLinkProcessor == null || !restaurantListLinkProcessor.matches(intent)) {
            return false;
        }
        Intent intentProcess2 = restaurantListLinkProcessor.process(intent);
        if (intentProcess2.getStringExtra("brandId") == null) {
            return false;
        }
        this.V = intentProcess2;
        return true;
    }

    public final void Z3(String str) {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new DeepLinkActivityViewModel$removeBadFoodOrderDataFromLocal$$inlined$ioScope$1(null, this, str), 2);
    }

    public final boolean a4() {
        return V3().getBoolean("nuxLocationSetupInProgress", false);
    }

    public final void b4() {
        this.K.f(true);
        in.swiggy.koordinates.compass.core.b bVar = this.f58185j;
        if (bVar == null) {
            Intrinsics.l("mLocationContext");
            throw null;
        }
        this.U = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a;
        if (Build.VERSION.SDK_INT >= 31) {
            com.facebook.internal.x.L(new Callable() { // from class: in.swiggy.android.mvvm.viewmodels.m
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    this.f58140a.X.invoke();
                    return Unit.f87273a;
                }
            }, 500L, TimeUnit.MILLISECONDS, io.reactivex.android.schedulers.b.a());
        }
        in.swiggy.android.mvvm.services.k kVar = this.f58187l;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        this.F.f(kVar.getString(in.swiggy.android.splash_common.d.locating_hint));
        this.E.f(true);
        in.swiggy.koordinates.core.e eVar = this.U;
        if (eVar != null) {
            in.swiggy.koordinates.compass.core.b bVar2 = this.f58185j;
            if (bVar2 == null) {
                Intrinsics.l("mLocationContext");
                throw null;
            }
            if (!(((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar2).f85010f.getValue()).b instanceof in.swiggy.koordinates.compass.core.dataModels.n)) {
                W3(null);
                return;
            }
            g gVar = this.c0;
            gVar.getClass();
            kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
            kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new DeepLinkActivityViewModel$getGpsLocationDetails$1(eVar, this, gVar, null), 2);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        j jVar = this.P;
        if (jVar != null) {
            this.K.y3(jVar);
            this.L.y3(jVar);
            this.P = null;
        }
        super.onCleared();
    }
}
