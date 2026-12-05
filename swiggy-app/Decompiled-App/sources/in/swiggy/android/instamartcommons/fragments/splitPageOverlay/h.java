package in.swiggy.android.instamartcommons.fragments.splitPageOverlay;

import android.net.Uri;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelKt;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.discovery.usecases.k1;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mndutils.navigation.f4;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a, in.swiggy.android.listingkit.handlers.c, in.swiggy.android.listingkit.handlers.a {
    public static final /* synthetic */ k[] e1;
    public dagger.a A;
    public final Lazy A0;
    public dagger.a B;
    public dagger.a C;
    public final Lazy C0;
    public dagger.a D;
    public in.swiggy.android.analytics.interfaces.a E;
    public dagger.b F;
    public dagger.a G;
    public dagger.a H;
    public dagger.a I;
    public dagger.b J;
    public io.reactivex.disposables.a K;
    public in.swiggy.android.mxn.instamart.pdp.a L;
    public final Lazy M;
    public final Lazy N;
    public final Lazy O;
    public final Lazy P;
    public final Lazy Q;
    public final int R;
    public final ObservableBoolean S;
    public final ObservableBoolean T;
    public final Lazy U;
    public final ObservableField V;
    public final ObservableField W;
    public final HashMap X;
    public boolean Y;
    public u1 Z;
    public final Lazy c0;
    public in.swiggy.android.discovery.interfaces.g c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f55103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f55104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.a f55105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final FilterUiType f55106g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f55107h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.e f55108i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MediatorLiveData f55109j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MediatorLiveData f55110k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f55111l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f55112m;
    public final com.google.android.gms.dynamic.d n;
    public final ObservableBoolean o;
    public final Lazy p;
    public final Lazy p0;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public dagger.a v;
    public in.swiggy.android.instamart.repository.k w;
    public in.swiggy.android.repositories.listing.d x;
    public dagger.b y;
    public dagger.a z;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(h.class, "bundle", "getBundle()Lin/swiggy/android/instamartcommons/fragments/splitPageOverlay/SplitPageOverlayBundle;", 0);
        q.f87457a.getClass();
        e1 = new k[]{mutablePropertyReference1Impl};
    }

    public h(in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, dagger.a aVar, dagger.a aVar2, FilterUiType filterUiType, IFeatureFlags iFeatureFlags) {
        jVar.getClass();
        iVar.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        this.f55103d = cVar;
        this.f55104e = aVar;
        this.f55105f = aVar2;
        this.f55106g = filterUiType;
        this.f55107h = iFeatureFlags;
        this.f55108i = new in.swiggy.android.commonapp.navigator.e(28);
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        this.f55109j = mediatorLiveData;
        this.f55110k = mediatorLiveData;
        this.f55111l = new ObservableBoolean(false);
        this.f55112m = new ObservableField();
        this.n = new com.google.android.gms.dynamic.d((byte) 0, 17);
        this.o = new ObservableBoolean(false);
        this.p = LazyKt.lazy(new d(this, 0));
        this.q = LazyKt.lazy(new d(this, 15));
        this.r = LazyKt.lazy(new d(this, 16));
        this.s = LazyKt.lazy(new d(this, 17));
        this.t = LazyKt.lazy(new d(this, 1));
        this.u = LazyKt.lazy(new d(this, 2));
        this.M = LazyKt.lazy(new d(this, 3));
        this.N = LazyKt.lazy(new d(this, 4));
        this.O = LazyKt.lazy(new d(this, 5));
        this.P = LazyKt.lazy(new d(this, 6));
        this.Q = LazyKt.lazy(new d(this, 9));
        this.R = -1;
        this.S = new ObservableBoolean(false);
        this.T = new ObservableBoolean(true);
        this.U = LazyKt.lazy(new d(this, 10));
        this.V = new ObservableField();
        this.W = new ObservableField();
        this.X = new HashMap();
        this.c0 = LazyKt.lazy(new d(this, 11));
        this.p0 = LazyKt.lazy(new d(this, 12));
        this.A0 = LazyKt.lazy(new d(this, 13));
        this.C0 = LazyKt.lazy(new d(this, 14));
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void D3(String str, String str2, String str3, String str4, ArrayList arrayList) {
        str2.getClass();
        this.f55109j.setValue(new l(new f4(str, str2, null, null, null, str3, str4, arrayList)));
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final ObservableField H3() {
        return this.f55112m;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void I2(in.swiggy.android.listingkit.actions.c cVar, in.swiggy.android.mvvm.base.a aVar) {
        cVar.getClass();
        aVar.getClass();
        if ((aVar instanceof in.swiggy.android.mxn.feature.stackedwidget.g) && (cVar instanceof in.swiggy.android.mxn.feature.stackedwidget.lazyload.a)) {
            n.w(ViewModelKt.getViewModelScope(this), null, null, new SplitPageOverlayViewModel$onItemAction$1(this, cVar, aVar, null), 3);
        }
    }

    @Override // in.swiggy.android.listingkit.handlers.a
    public final void Q0(ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
            U3().U3((in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity);
        }
    }

    public final void R1() {
        LambdaSubscriber lambdaSubscriber = U3().P;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        in.swiggy.android.discovery.interfaces.g gVar = this.c1;
        if (gVar != null) {
            gVar.R1();
        }
        this.c1 = null;
        this.V.f(null);
        this.W.f(null);
        ((in.swiggy.android.viewmodelfactoryutils.error.j) this.O.getF87262a()).a();
    }

    public final SplitPageOverlayBundle R3() {
        return (SplitPageOverlayBundle) this.f55108i.getValue(this, e1[0]);
    }

    public final LiveData S3() {
        return this.f55110k;
    }

    public final String T3() {
        String queryParameter;
        Lazy lazy = this.r;
        Uri uri = Uri.parse(StringsKt.K((String) lazy.getF87262a(), "/api/v1", false) ? (String) lazy.getF87262a() : w.k("/api/v1", (String) lazy.getF87262a()));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        String strF = W3().f(StoreType.PRIMARY);
        String strF2 = W3().f(StoreType.SECONDARY);
        String queryParameter2 = uri.getQueryParameter("customerPage");
        builderBuildUpon.getClass();
        Lazy lazy2 = this.c0;
        in.swiggy.android.feature.home.bookinghud.f.k(builderBuildUpon, uri, "lat", String.valueOf(((in.swiggy.koordinates.core.e) lazy2.getF87262a()).f85061a));
        in.swiggy.android.feature.home.bookinghud.f.k(builderBuildUpon, uri, "lng", String.valueOf(((in.swiggy.koordinates.core.e) lazy2.getF87262a()).b));
        Uri uriBuild = builderBuildUpon.build();
        builderBuildUpon.clearQuery();
        Set<String> queryParameterNames = uriBuild.getQueryParameterNames();
        queryParameterNames.getClass();
        for (String str : queryParameterNames) {
            if (!Intrinsics.e(str, "collection.id") && (queryParameter = uriBuild.getQueryParameter(str)) != null) {
                builderBuildUpon.appendQueryParameter(str, queryParameter);
            }
        }
        if (queryParameter2 != null) {
            in.swiggy.android.feature.home.bookinghud.f.k(builderBuildUpon, uri, "page_name", queryParameter2);
        }
        if (strF != null) {
            in.swiggy.android.feature.home.bookinghud.f.k(builderBuildUpon, uri, "pod_id", strF);
        }
        if (strF2 != null) {
            in.swiggy.android.feature.home.bookinghud.f.k(builderBuildUpon, uri, "sec_pod_id", strF2);
        }
        String string = builderBuildUpon.build().toString();
        string.getClass();
        return string;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void U1(List list, boolean z, int i2, int i3, ObservableInt observableInt, int[] iArr, ObservableInt observableInt2, boolean z2) {
        list.getClass();
        observableInt.getClass();
        if (i2 >= list.size() || i2 < 0) {
            return;
        }
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) list.get(i2);
        in.swiggy.android.mxn.instamart.pdp.a aVar2 = this.L;
        if (aVar2 != null) {
            aVar2.j();
        }
        if (z) {
            in.swiggy.android.mxn.instamart.pdp.a aVar3 = new in.swiggy.android.mxn.instamart.pdp.a(list);
            dagger.a aVar4 = this.G;
            if (aVar4 == null) {
                Intrinsics.l("imPdpRendererMembersInjector");
                throw null;
            }
            ((dagger.b) aVar4.get()).injectMembers(aVar3);
            aVar3.h(observableInt, new ObservableInt(), iArr, i2, aVar, observableInt2, z2);
            this.L = aVar3;
            return;
        }
        in.swiggy.android.discovery.interfaces.g gVar = this.c1;
        if (gVar == null) {
            return;
        }
        in.swiggy.android.mxn.instamart.pdp.a aVar5 = new in.swiggy.android.mxn.instamart.pdp.a(gVar.c3());
        dagger.a aVar6 = this.G;
        if (aVar6 == null) {
            Intrinsics.l("imPdpRendererMembersInjector");
            throw null;
        }
        ((dagger.b) aVar6.get()).injectMembers(aVar5);
        in.swiggy.android.mxn.instamart.pdp.a.i(aVar5, gVar.p1(), gVar.g(), iArr, i2, aVar, gVar.w3(), 128);
        this.L = aVar5;
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final ObservableBoolean U2() {
        return this.f55111l;
    }

    public final k1 U3() {
        return (k1) this.p0.getF87262a();
    }

    public final String V3() {
        return (String) this.s.getF87262a();
    }

    public final in.swiggy.android.instamart.repository.k W3() {
        in.swiggy.android.instamart.repository.k kVar = this.w;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("storeIdRepository");
        throw null;
    }

    public final HashMap X3() {
        HashMap map;
        if (!Intrinsics.e(V3(), "contextual_discovery") && !Intrinsics.e(V3(), "contextual_discovery_half_card") && !Intrinsics.e(V3(), "view_similar_item_half_card")) {
            return null;
        }
        String strV3 = V3();
        if (strV3 == null) {
            strV3 = "";
        }
        HashMap mapE = p0.e(new Pair("page_type", strV3), new Pair("source", (String) this.t.getF87262a()));
        SplitPageOverlayBundle splitPageOverlayBundleR3 = R3();
        if (splitPageOverlayBundleR3 != null && (map = splitPageOverlayBundleR3.f55073j) != null) {
            mapE.putAll(map);
        }
        return mapE;
    }

    public final void Y3(s sVar, Integer num) {
        n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new SplitPageOverlayViewModel$handleFailureResponse$$inlined$uiScope$1(null, this, sVar, num), 2);
    }

    public final boolean Z3() {
        return ((Boolean) this.A0.getF87262a()).booleanValue();
    }

    public final void a4() {
        dagger.a aVar = this.C;
        if (aVar == null) {
            Intrinsics.l("instamartWrapperUseCase");
            throw null;
        }
        ((h1) aVar.get()).f(ViewModelKt.getViewModelScope(this));
        n.w(ViewModelKt.getViewModelScope(this), null, null, new SplitPageOverlayViewModel$listenCartUpdates$1(this, null), 3);
        n.w(ViewModelKt.getViewModelScope(this), null, null, new SplitPageOverlayViewModel$listenCartUpdates$2(this, null), 3);
        n.w(ViewModelKt.getViewModelScope(this), null, null, new SplitPageOverlayViewModel$listenCartUpdates$3(this, null), 3);
    }

    public final void b4() {
        in.swiggy.android.analytics.interfaces.a aVar = this.E;
        if (aVar != null) {
            aVar.h("store-menu-items-instamart-hc");
        } else {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
    }

    public final void c4(ApiSource apiSource) {
        apiSource.getClass();
        if (apiSource != ApiSource.Filters) {
            u1 u1Var = this.Z;
            if (u1Var != null) {
                p.c(u1Var);
            }
            this.Z = n.w(ViewModelKt.getViewModelScope(this), null, null, new SplitPageOverlayViewModel$makeApiCall$1(this, null), 3);
            return;
        }
        in.swiggy.android.discovery.splitpage.s sVar = (in.swiggy.android.discovery.splitpage.s) this.V.b;
        if (sVar == null) {
            return;
        }
        HashMap map = U3().D;
        String str = U3().O;
        Pair pair = U3().E;
        sVar.r2 = map;
        sVar.u2 = str;
        sVar.s2 = pair;
        sVar.S3(apiSource);
    }

    public final void d4() {
        this.Y = true;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.utils.toolargetool.d.h(U3().B, this.f55109j);
        this.o.f(!Intrinsics.e(V3(), "contextual_discovery"));
        c4(ApiSource.Others);
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final com.google.android.gms.dynamic.d o3() {
        return this.n;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        R1();
        in.swiggy.android.mxn.instamart.pdp.a aVar = this.L;
        if (aVar != null) {
            aVar.j();
        }
        this.L = null;
        io.reactivex.disposables.a aVar2 = this.K;
        if (aVar2 != null) {
            aVar2.dispose();
        }
    }
}
