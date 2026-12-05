package in.swiggy.android.discovery.usecases;

import android.content.SharedPreferences;
import android.util.Base64;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.presentation.food.v2.PageType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mndutils.navigation.a4;
import in.swiggy.android.tejas.commons.cache.CacheEvaluateResponseInfo;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.im.cache.CacheEvaluatePageConfig;
import in.swiggy.android.tejas.im.cache.CacheEvaluatePageWPConfig;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42814a;
    public final /* synthetic */ o0 b;

    public /* synthetic */ e0(o0 o0Var, int i2) {
        this.f42814a = i2;
        this.b = o0Var;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0302 A[PHI: r6
  0x0302: PHI (r6v6 boolean) = (r6v5 boolean), (r6v0 boolean), (r6v0 boolean), (r6v9 boolean), (r6v0 boolean) binds: [B:131:0x030e, B:118:0x02d3, B:119:0x02d5, B:127:0x0300, B:122:0x02dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CacheEvaluatePageWPConfig cacheEvaluatePageWPConfig;
        byte[] bArrDecode;
        in.swiggy.android.discovery.viewmodels.i iVar;
        in.swiggy.android.discovery.viewmodels.i iVar2;
        in.swiggy.android.discovery.viewmodels.i iVar3;
        int i2 = this.f42814a;
        int i3 = 6;
        a4 a4Var = a4.f57229a;
        int i4 = 0;
        z = false;
        z = false;
        boolean z = false;
        i4 = 0;
        i4 = 0;
        i4 = 0;
        boolean z2 = true;
        o0 o0Var = this.b;
        switch (i2) {
            case 0:
                o0 o0Var2 = this.b;
                ObservableArrayList observableArrayList = o0Var2.f42916l;
                String strZ4 = o0Var2.z4();
                String strJ = o0Var2.f42908d.j();
                in.swiggy.android.mvvm.services.k kVarY4 = o0Var2.y4();
                in.swiggy.android.commons.utils.contextservice.c cVar = o0Var2.f42910f;
                d0 d0Var = o0Var2.H4;
                in.swiggy.android.pagination.d dVar = o0Var2.p4;
                DiscoveryListingUseCase$listingFacetUseCase$2$1 discoveryListingUseCase$listingFacetUseCase$2$1 = new DiscoveryListingUseCase$listingFacetUseCase$2$1(0, o0Var2, o0.class, "reset", "reset()V", 0);
                a0 a0Var = new a0(o0Var2, i3);
                in.swiggy.android.analytics.interfaces.a aVarS4 = o0Var2.s4();
                in.swiggy.android.repositories.listing.d dVarE4 = o0Var2.E4();
                q qVar = o0Var2.f42908d;
                in.swiggy.android.clusterwidget.masthead.i iVar4 = o0Var2.f42914j;
                j0 j0Var = new j0(o0Var2, i4);
                in.swiggy.android.discovery.pageviewmodels.f0 f0Var = o0Var2.r;
                ObservableBoolean observableBoolean = o0Var2.q3;
                FilterUiType filterUiType = o0Var2.L;
                if (filterUiType != null) {
                    return new k1(observableArrayList, strZ4, strJ, kVarY4, cVar, d0Var, dVar, discoveryListingUseCase$listingFacetUseCase$2$1, a0Var, aVarS4, dVarE4, qVar, iVar4, j0Var, f0Var, observableBoolean, filterUiType, o0Var2.f42911g, o0Var2.s);
                }
                Intrinsics.l("filterUiType");
                throw null;
            case 1:
                return new u1(new DiscoveryListingUseCase$primaryFilterUsecase$2$1(4, this.b, o0.class, "onPrimaryFiltersChanged", "onPrimaryFiltersChanged(Ljava/util/HashMap;Lin/swiggy/android/tejas/feature/home/model/primaryfilter/FacetProperties;Lin/swiggy/android/tejas/feature/home/model/primaryfilter/PrimaryFilterItem;Lin/swiggy/android/tejas/feature/restaurant/model/PrimaryFilterMetaDetails;)V", 0));
            case 2:
                if (o0Var.z) {
                    o0.u5(o0Var);
                }
                return Unit.f87273a;
            case 3:
                return new ObservableField(Integer.valueOf(o0Var.C5()));
            case 4:
                return Boolean.valueOf(in.swiggy.android.network.interceptors.v.t(o0Var.C4(), "vertical_offset_kill_switch", "true"));
            case 5:
                q qVar2 = o0Var.f42908d;
                if (in.swiggy.android.dish.dishviewmodels.s.N(qVar2)) {
                    String value = o0Var.f42911g.getValue("android_im_category_tab_caching");
                    if (value == null) {
                        value = "{\"ttl_in_seconds\":604800,\"is_enabled\":false}";
                    }
                    String str = qVar2.m().b;
                    if (str == null) {
                        str = "";
                    }
                    SharedPreferences sharedPreferencesC4 = o0Var.C4();
                    in.swiggy.android.instamart.repository.k kVarI4 = o0Var.I4();
                    try {
                        Object objA = in.swiggy.android.tejas.commons.utils.a.a().a(value, CacheEvaluatePageWPConfig.class);
                        objA.getClass();
                        cacheEvaluatePageWPConfig = (CacheEvaluatePageWPConfig) objA;
                    } catch (Exception unused) {
                        cacheEvaluatePageWPConfig = new CacheEvaluatePageWPConfig();
                    }
                    if (cacheEvaluatePageWPConfig.getIs_enabled()) {
                        String string = sharedPreferencesC4.getString("im_category_caching", "");
                        String string2 = sharedPreferencesC4.getString(string, "");
                        String strF = kVarI4.f(StoreType.PRIMARY);
                        String strF2 = kVarI4.f(StoreType.SECONDARY);
                        if (strF2 == null) {
                            strF2 = "";
                        }
                        try {
                            if (!Intrinsics.e(string, defpackage.w.D("im_category_caching", strF, strF2)) || string2 == null || string2.length() == 0) {
                                bArrDecode = null;
                            } else {
                                CacheEvaluatePageConfig cacheEvaluatePageConfig = (CacheEvaluatePageConfig) in.swiggy.android.tejas.commons.utils.a.a().a(string2, CacheEvaluatePageConfig.class);
                                if (System.currentTimeMillis() - cacheEvaluatePageConfig.getLastSaveTime() < cacheEvaluatePageWPConfig.getTtl_in_seconds() * 1000) {
                                    z2 = false;
                                }
                                if (!z2) {
                                    bArrDecode = Base64.decode(cacheEvaluatePageConfig.getResponse(), 0);
                                } else {
                                    bArrDecode = null;
                                }
                            }
                            break;
                        } catch (Exception unused2) {
                            com.facebook.appevents.internal.e.P(sharedPreferencesC4, "im_category_caching", "");
                        }
                        return new CacheEvaluateResponseInfo(str, z2, bArrDecode);
                    }
                    break;
                }
                return null;
            case 6:
                return new ObservableBoolean(o0Var.r.c());
            case 7:
                return Integer.valueOf(o0Var.y4().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_80dp));
            case 8:
                HashMap map = ((in.swiggy.android.listingkit.widgets.c) o0Var.N4().get()).f55492d;
                dagger.a aVar = o0Var.i2;
                if (aVar != null) {
                    map.putAll(((in.swiggy.android.feature.search.j0) aVar.get()).b());
                    return map;
                }
                Intrinsics.l("searchViewProvider");
                throw null;
            case 9:
                o0.n5(o0Var);
                return Unit.f87273a;
            case 10:
                boolean zR = in.swiggy.android.dish.dishviewmodels.s.R(o0Var.f42908d);
                IFeatureFlags iFeatureFlags = o0Var.f42911g;
                in.swiggy.android.apputils.network.d dVar2 = (in.swiggy.android.apputils.network.d) in.swiggy.android.apputils.network.f.f30376d.getValue();
                iFeatureFlags.getClass();
                dVar2.getClass();
                if (zR && com.facebook.appevents.j.O(iFeatureFlags.getValue("android_im_network_guard_enabled"), false)) {
                    AtomicBoolean atomicBoolean = in.swiggy.android.apputils.network.f.f30374a;
                    if (in.swiggy.android.apputils.network.f.d(iFeatureFlags) && !(dVar2 instanceof in.swiggy.android.apputils.network.a)) {
                        i4 = 1;
                    }
                }
                return Boolean.valueOf(i4 ^ 1);
            case 11:
                return new in.swiggy.android.discovery.pageviewmodels.i0(new a0(o0Var, 7), new a0(o0Var, 8), o0Var.f42914j, o0Var.P3, o0Var.y4(), o0Var.f42910f, new a0(o0Var, 9), o0Var.f42911g);
            case 12:
                return new m1(o0Var.f42910f, new f0(o0Var, i3));
            case 13:
                ObservableArrayList observableArrayList2 = o0Var.f42916l;
                ObservableInt observableInt = o0Var.D4;
                Object obj = o0Var.M4().get();
                obj.getClass();
                return new in.swiggy.android.mxn.renderer.b(observableArrayList2, observableInt, (in.swiggy.android.viewmodelfactoryutils.l) obj, o0Var.H4, o0Var.f42910f, new in.swiggy.android.discovery.fragment.c(25), null, null, null, null, 960);
            case 14:
                q qVar3 = o0Var.f42908d;
                if (in.swiggy.android.dish.dishviewmodels.s.R(qVar3) && qVar3.j().equals("im_collection") && qVar3.u().equals("instamart/wishlist-collection-subpage")) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 15:
                in.swiggy.android.apputils.relevance.interfaces.b bVar = (in.swiggy.android.apputils.relevance.interfaces.b) o0Var.N4.getF87262a();
                dagger.b bVar2 = o0Var.M4;
                if (bVar2 != null) {
                    return new v1(bVar, bVar2, ViewModelKt.getViewModelScope(o0Var), PageType.PAGE_TYPE_COLLECTION.INSTANCE, null);
                }
                Intrinsics.l("orchestratorProviderMembersInjector");
                throw null;
            case 16:
                return o0Var.f42908d.s();
            case 17:
                return new in.swiggy.android.discovery.viewmodels.o(o0Var.s4(), o0Var.y4(), o0Var.f42910f, false);
            case 18:
                return new n0(o0Var);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.mvvm.services.k kVarY5 = o0Var.y4();
                q qVar4 = o0Var.f42908d;
                ObservableArrayList observableArrayList3 = o0Var.f42916l;
                in.swiggy.android.pagination.d dVar3 = o0Var.p4;
                in.swiggy.android.clusterwidget.usecase.a aVar2 = o0Var.f42917m;
                in.swiggy.android.clusterwidget.masthead.i iVar5 = o0Var.f42914j;
                in.swiggy.android.repositories.interfaces.a aVarL4 = o0Var.L4();
                IFeatureFlags iFeatureFlags2 = o0Var.f42911g;
                SharedPreferences sharedPreferencesC5 = o0Var.C4();
                d0 d0Var2 = o0Var.H4;
                MediatorLiveData mediatorLiveData = o0Var.A;
                in.swiggy.android.discovery.pageviewmodels.f0 f0Var2 = o0Var.r;
                dagger.a aVar3 = o0Var.c2;
                if (aVar3 == null) {
                    Intrinsics.l("userDetailsUseCase");
                    throw null;
                }
                in.swiggy.android.mxn.grid.viewmodels.utils.a aVar4 = o0Var.x1;
                if (aVar4 != null) {
                    return new t1(kVarY5, qVar4, observableArrayList3, dVar3, aVar2, iVar5, aVarL4, iFeatureFlags2, sharedPreferencesC5, d0Var2, mediatorLiveData, f0Var2, aVar3, aVar4, o0Var.f42909e, o0Var.W2, o0Var.s3, o0Var.w, new a0(o0Var, 5));
                }
                Intrinsics.l("pathwayLoggingUtil");
                throw null;
            case 20:
                in.swiggy.android.mndutils.theming.f fVar = o0Var.w;
                b2 b2Var = o0Var.x;
                BottomBarItemThemeConfig bottomBarItemThemeConfig = in.swiggy.android.widget.clustercard.kit.a.f69459a;
                return new f(fVar, b2Var, in.swiggy.android.widget.clustercard.kit.a.a(o0Var.f42910f, com.facebook.appevents.j.O(o0Var.f42911g.getValue("android_im_large_screen_revamp"), true)));
            case 21:
                y0 y0Var = o0Var.f42909e;
                if (y0Var != null && (iVar = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.discovery.pageviewmodels.k) y0Var).M2.b) != null) {
                    iVar.a();
                }
                return Unit.f87273a;
            case 22:
                o0Var.A.setValue(new in.swiggy.android.commons.utils.l(a4Var));
                o0Var.A3.f(true);
                o0.u5(o0Var);
                return Unit.f87273a;
            case 23:
                y0 y0Var2 = o0Var.f42909e;
                if (y0Var2 != null && (iVar2 = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.discovery.pageviewmodels.k) y0Var2).M2.b) != null) {
                    iVar2.a();
                }
                return Unit.f87273a;
            case 24:
                o0Var.A.setValue(new in.swiggy.android.commons.utils.l(a4Var));
                o0Var.A3.f(true);
                o0.u5(o0Var);
                return Unit.f87273a;
            case 25:
                o0Var.A.setValue(new in.swiggy.android.commons.utils.l(a4Var));
                o0Var.A3.f(true);
                o0.u5(o0Var);
                return Unit.f87273a;
            case 26:
                y0 y0Var3 = o0Var.f42909e;
                if (y0Var3 != null && (iVar3 = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.discovery.pageviewmodels.k) y0Var3).M2.b) != null) {
                    iVar3.a();
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                o0Var.A.setValue(new in.swiggy.android.commons.utils.l(a4Var));
                o0Var.A3.f(true);
                o0.u5(o0Var);
                return Unit.f87273a;
            case 28:
                return o0Var.f42908d.q();
            default:
                ObservableInt observableInt2 = o0Var.D4;
                observableInt2.f(0);
                observableInt2.b();
                return Unit.f87273a;
        }
    }
}
