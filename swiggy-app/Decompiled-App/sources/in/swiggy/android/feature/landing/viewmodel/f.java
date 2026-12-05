package in.swiggy.android.feature.landing.viewmodel;

import android.content.Intent;
import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.lottieloader.ScreenName;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f extends in.swiggy.android.base.h {
    public dagger.b A;
    public u1 A0;
    public final ObservableInt A1;
    public dagger.b B;
    public in.swiggy.android.discovery.pageskeleton.datamanager.b C;
    public boolean C0;
    public final ObservableBoolean C1;
    public dagger.b D;
    public dagger.b E;
    public IFeatureFlags F;
    public boolean G;
    public final ObservableBoolean H;
    public boolean I;
    public boolean J;
    public final ObservableBoolean K;
    public final ObservableBoolean L;
    public final ObservableBoolean M;
    public final ObservableBoolean N;
    public final ObservableBoolean O;
    public final MutableLiveData P;
    public final ObservableBoolean Q;
    public in.swiggy.android.feature.header.location.e R;
    public in.swiggy.android.feature.home.viewmodel.a S;
    public in.swiggy.android.lottieloader.l T;
    public final ObservableBoolean T1;
    public in.swiggy.koordinates.core.e U;
    public final ObservableInt U1;
    public boolean V;
    public final ObservableInt V1;
    public final in.swiggy.android.viewmodelfactoryutils.f W;
    public boolean W1;
    public in.swiggy.android.viewmodelfactoryutils.error.e X;
    public final c X1;
    public final Lazy Y;
    public String Y1;
    public final ObservableArrayList Z;
    public String Z1;
    public final io.reactivex.disposables.a a2;
    public long b2;
    public final in.swiggy.android.pagination.d c0;
    public int c1;
    public final MutableLiveData c2;
    public final MutableLiveData d2;
    public boolean e1;
    public final ObservableBoolean e2;
    public boolean g1;
    public final in.swiggy.android.web.intentChooser.b p0;
    public boolean p1;
    public FilterUiType v;
    public in.swiggy.android.commons.utils.a w;
    public dagger.b x;
    public final io.reactivex.android.schedulers.e x1;
    public in.swiggy.android.ratingkit.a y;
    public final io.reactivex.s y1;
    public in.swiggy.android.lottieloader.k z;

    public f(SharedPreferences sharedPreferences, in.swiggy.android.discovery.models.d dVar) {
        sharedPreferences.getClass();
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.H = observableBoolean;
        this.K = new ObservableBoolean(false);
        ObservableBoolean observableBoolean2 = new ObservableBoolean(false);
        this.L = observableBoolean2;
        this.M = new ObservableBoolean(false);
        this.N = new ObservableBoolean(false);
        this.O = new ObservableBoolean(false);
        this.P = new MutableLiveData(Boolean.FALSE);
        this.Q = new ObservableBoolean(false);
        in.swiggy.android.viewutils.b bVar = new in.swiggy.android.viewutils.b(observableBoolean, observableBoolean2);
        this.W = new in.swiggy.android.viewmodelfactoryutils.f(in.swiggy.android.commonsui.ui.h.connection_error, null);
        this.Y = LazyKt.lazy(new in.swiggy.android.feature.home.b(4, dVar, this));
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.Z = observableArrayList;
        in.swiggy.android.pagination.d dVar2 = new in.swiggy.android.pagination.d(observableArrayList, BusinessLine.Food, new BaseCollectionViewModel$paginationDelegate$1(0, this, f.class, "loadMore", "loadMore()V", 0), new BaseCollectionViewModel$paginationDelegate$2(0, this, f.class, "makeAPICall", "makeAPICall(Lin/swiggy/android/discovery/models/ApiSource;Ljava/lang/String;)V", 0), null);
        this.c0 = dVar2;
        this.p0 = new in.swiggy.android.web.intentChooser.b(observableArrayList, new BaseCollectionViewModel$homeListViewModel$1(0, this, f.class, "refresh", "refresh(Lin/swiggy/android/discovery/models/ApiSource;Ljava/lang/String;)V", 0), dVar2, new in.swiggy.android.viewutils.j(bVar), sharedPreferences);
        this.C0 = true;
        this.c1 = -1;
        this.x1 = io.reactivex.android.schedulers.b.a();
        io.reactivex.s sVar = io.reactivex.schedulers.f.f86927c;
        sVar.getClass();
        this.y1 = sVar;
        this.A1 = new ObservableInt(-1);
        this.C1 = new ObservableBoolean(false);
        this.T1 = new ObservableBoolean(false);
        this.U1 = new ObservableInt(0);
        this.V1 = new ObservableInt(0);
        this.X1 = new c(this, 0);
        this.Y1 = "";
        this.Z1 = "";
        this.a2 = new io.reactivex.disposables.a();
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.c2 = mutableLiveData;
        this.d2 = mutableLiveData;
        this.e2 = new ObservableBoolean(false);
    }

    public static /* synthetic */ void A4(f fVar, ApiSource apiSource, int i2) {
        if ((i2 & 1) != 0) {
            apiSource = ApiSource.Others;
        }
        fVar.z4(apiSource, null);
    }

    public static /* synthetic */ void w4(f fVar, in.swiggy.koordinates.core.e eVar, ApiSource apiSource, int i2) {
        if ((i2 & 2) != 0) {
            apiSource = ApiSource.Others;
        }
        fVar.v4(eVar, apiSource, null);
    }

    public final void B4() {
        ObservableBoolean observableBoolean = this.e2;
        observableBoolean.f(false);
        observableBoolean.b();
        ObservableBoolean observableBoolean2 = this.T1;
        observableBoolean2.f(false);
        observableBoolean2.b();
    }

    public androidx.swiperefreshlayout.widget.l C4() {
        return new b((u) this);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public void K3(int i2, int i3, Intent intent) {
        String stringExtra;
        if (i3 == -1) {
            if (i2 == 22) {
                if (intent != null) {
                    in.swiggy.android.ratingkit.a aVar = this.y;
                    if (aVar == null) {
                        Intrinsics.l("rateLessThanFourUtility");
                        throw null;
                    }
                    aVar.a(intent);
                }
                if (intent == null || (stringExtra = intent.getStringExtra("rating")) == null) {
                    return;
                }
                h4(new in.swiggy.android.feature.landing.navigation.d(stringExtra));
                return;
            }
            if (i2 != 149) {
                return;
            }
            in.swiggy.koordinates.compass.core.b bVarX3 = X3();
            if (intent == null || !intent.hasExtra("addressJson")) {
                return;
            }
            Object objA = kotlin.jvm.internal.m.t().a(intent.getStringExtra("addressJson"), Address.class);
            objA.getClass();
            Address address = (Address) objA;
            String id = address.getId();
            if (id != null) {
                ((in.swiggy.koordinates.compass.impl.c) bVarX3).g(new in.swiggy.koordinates.core.e(address.getLatitude(), address.getLongitude()), id);
            }
        }
    }

    public final void h4(in.swiggy.android.feature.landing.navigation.u uVar) {
        uVar.getClass();
        this.c2.setValue(new in.swiggy.android.commons.utils.l(uVar));
    }

    public final void i4(String str, Map map) {
        str.getClass();
        if (this.G) {
            return;
        }
        e4().c(f4().d(in.swiggy.android.analytics.b.firebase_page_load_trace, str), (HashMap) map);
        this.G = true;
    }

    public final String j() {
        return this.Y1;
    }

    public final void j4() {
        if (this.J) {
            in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.C;
            if (bVar == null) {
                Intrinsics.l("pageSkeletonDataManager");
                throw null;
            }
            if (((in.swiggy.android.discovery.datamanager.c) bVar).y) {
                this.c2.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.feature.landing.navigation.q(((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) X3()).f85010f.getValue()).f84864a)));
            }
        }
        ApiSource apiSource = ApiSource.Others;
        apiSource.getClass();
        z4(apiSource, null);
    }

    public final ObservableBoolean k4() {
        return this.K;
    }

    public abstract in.swiggy.android.logging.listing.a l4();

    public final IFeatureFlags m4() {
        IFeatureFlags iFeatureFlags = this.F;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final MutableLiveData n4() {
        return this.d2;
    }

    public final MutableLiveData o4() {
        return this.P;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        ObservableArrayList observableArrayList = this.Z;
        Iterator<T> it = observableArrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mvvm.base.a) it.next()).onRelease();
        }
        observableArrayList.clear();
        in.swiggy.android.lottieloader.l lVar = this.T;
        if (lVar != null) {
            lVar.onCleared();
        }
        u1 u1Var = this.A0;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.a2.dispose();
        super.onCleared();
    }

    public final in.swiggy.android.discovery.helpers.c p4() {
        return (in.swiggy.android.discovery.helpers.c) this.Y.getF87262a();
    }

    public final void q4() {
        this.M.f(false);
        ObservableBoolean observableBoolean = this.N;
        observableBoolean.f(false);
        ObservableBoolean observableBoolean2 = this.O;
        observableBoolean2.f(false);
        observableBoolean2.b();
        observableBoolean.b();
    }

    public void r4(ScreenName screenName) {
        screenName.getClass();
        this.S = new in.swiggy.android.feature.home.viewmodel.a(V3(), f4());
        this.T = new in.swiggy.android.lottieloader.l();
        this.P.setValue(Boolean.TRUE);
        boolean zA = in.swiggy.android.perfmetrics.utils.b.f62146a.a(m4());
        ObservableBoolean observableBoolean = this.O;
        ObservableBoolean observableBoolean2 = this.N;
        ObservableBoolean observableBoolean3 = this.M;
        int i2 = 1;
        if (zA) {
            observableBoolean3.f(false);
            observableBoolean2.f(false);
            observableBoolean.f(true);
            this.W1 = false;
            return;
        }
        in.swiggy.android.lottieloader.k kVar = this.z;
        if (kVar == null) {
            Intrinsics.l("lottieLoaderFactory");
            throw null;
        }
        in.swiggy.android.mvvm.base.a aVarA = kVar.a(screenName, -1, new a(this, i2));
        if (aVarA instanceof in.swiggy.android.feature.home.viewmodel.a) {
            this.S = (in.swiggy.android.feature.home.viewmodel.a) aVarA;
            observableBoolean3.f(true);
            observableBoolean2.f(false);
            observableBoolean.f(false);
            this.W1 = false;
            return;
        }
        if (!(aVarA instanceof in.swiggy.android.lottieloader.l)) {
            this.S = new in.swiggy.android.feature.home.viewmodel.a(V3(), f4());
            observableBoolean3.f(true);
            observableBoolean2.f(false);
            observableBoolean.f(false);
            this.W1 = false;
            return;
        }
        in.swiggy.android.lottieloader.l lVar = (in.swiggy.android.lottieloader.l) aVarA;
        this.T = lVar;
        lVar.init();
        observableBoolean2.f(true);
        observableBoolean3.f(false);
        observableBoolean.f(false);
        this.W1 = true;
    }

    public final void s4(in.swiggy.android.searchresults.f fVar) {
        f fVar2;
        Function0 baseCollectionViewModel$isInternetConnected$1;
        fVar.getClass();
        if (this.I && this.Q.b) {
            a aVar = new a((in.swiggy.android.feature.collection.k0) this, 0);
            if (this.g1) {
                fVar2 = this;
                baseCollectionViewModel$isInternetConnected$1 = aVar;
            } else {
                fVar2 = this;
                baseCollectionViewModel$isInternetConnected$1 = new BaseCollectionViewModel$isInternetConnected$1(0, fVar2, f.class, "forceRefreshFromError", "forceRefreshFromError()V", 0);
            }
            fVar.a(baseCollectionViewModel$isInternetConnected$1, fVar2.b4(), "menu", ViewModelKt.getViewModelScope(fVar2), false);
            fVar2.I = false;
        }
    }

    public final boolean t4() {
        return this.J;
    }

    public final boolean u4() {
        FilterUiType filterUiType = this.v;
        if (filterUiType != null) {
            return filterUiType == FilterUiType.New;
        }
        Intrinsics.l("filterUiType");
        throw null;
    }

    public abstract void v4(in.swiggy.koordinates.core.e eVar, ApiSource apiSource, String str);

    public void x4(in.swiggy.android.tejas.commons.error.s sVar, ApiSource apiSource) {
        in.swiggy.android.tejas.commons.error.s sVar2;
        sVar.getClass();
        apiSource.getClass();
        if (this.C0) {
            y4(apiSource);
            in.swiggy.android.viewmodelfactoryutils.error.e eVar = this.X;
            if (eVar != null) {
                sVar2 = sVar;
                in.swiggy.android.viewmodelfactoryutils.error.e.f(eVar, sVar2, new in.swiggy.android.logging.error.a(this.Y1, this.Z1, ((u) this).t3), null, false, 12);
            } else {
                sVar2 = sVar;
            }
        } else {
            sVar2 = sVar;
            this.c0.c();
        }
        l4().b(!this.C0, sVar2, p0.c());
    }

    public void y4(ApiSource apiSource) {
        apiSource.getClass();
        this.H.f(false);
        this.K.f(true);
        this.Q.f(true);
        this.L.f(false);
        this.P.setValue(Boolean.FALSE);
        q4();
        this.I = true;
        in.swiggy.android.discovery.helpers.c cVarP4 = p4();
        cVarP4.getClass();
        if (cVarP4.g(apiSource)) {
            B4();
        }
    }

    public abstract void z4(ApiSource apiSource, String str);
}
