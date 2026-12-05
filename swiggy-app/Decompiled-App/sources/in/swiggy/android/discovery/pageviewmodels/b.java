package in.swiggy.android.discovery.pageviewmodels;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.usecases.b2;
import in.swiggy.android.discovery.usecases.l1;
import in.swiggy.android.discovery.usecases.o0;
import in.swiggy.android.discovery.usecases.q0;
import in.swiggy.android.discovery.usecases.w1;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42188a;
    public final /* synthetic */ k b;

    public /* synthetic */ b(k kVar, int i2) {
        this.f42188a = i2;
        this.b = kVar;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d3  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iA;
        int i2;
        String simpleName;
        Exception exc;
        Object objB;
        Object failure;
        int i3 = 5;
        int i4 = 4;
        int i5 = 3;
        int i6 = 2;
        boolean z = false;
        zBooleanValue = false;
        boolean zBooleanValue = false;
        z = false;
        int i7 = 1;
        switch (this.f42188a) {
            case 0:
                k kVar = this.b;
                in.swiggy.android.commons.utils.contextservice.c cVarL4 = kVar.l4();
                in.swiggy.android.discovery.usecases.q qVar = kVar.f42242d;
                BusinessLine businessLineC = qVar.c();
                dagger.a aVar = kVar.t2;
                if (aVar == null) {
                    Intrinsics.l("lazyAppBarLayoutConfig");
                    throw null;
                }
                Object obj = kVar.S4().get();
                obj.getClass();
                in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) obj;
                ObservableArrayList observableArrayList = kVar.W1;
                DiscoveryViewModel$mastheadUseCase$2$1 discoveryViewModel$mastheadUseCase$2$1 = new DiscoveryViewModel$mastheadUseCase$2$1(1, kVar, k.class, "updateAccountIcon", "updateAccountIcon(Ljava/lang/String;)V", 0);
                Integer numValueOf = qVar.c() == BusinessLine.Dineout ? Integer.valueOf(((in.swiggy.android.mvvm.services.k) kVar.S4().get()).t(in.swiggy.android.dls.f.canvasPrimary, kVar.X4().b())) : null;
                Object obj2 = kVar.U4().get();
                obj2.getClass();
                SharedPreferences sharedPreferences = (SharedPreferences) obj2;
                in.swiggy.android.analytics.newrelic.b bVar = kVar.z2;
                if (bVar != null) {
                    return new in.swiggy.android.clusterwidget.masthead.i(cVarL4, businessLineC, kVar2, aVar, new d(kVar, z ? 1 : 0), observableArrayList, discoveryViewModel$mastheadUseCase$2$1, numValueOf, sharedPreferences, bVar, new d(kVar, i7), kVar.D4(), kVar.N4(), null, null, null, null, 122880);
                }
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            case 1:
                k kVar3 = this.b;
                if (in.swiggy.android.dish.dishviewmodels.s.H(kVar3.f42242d)) {
                    kVar3.t4().z5();
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(kVar3), null, null, new DiscoveryViewModel$welcomeLottieReleasedListener$1$1(kVar3, null), 3);
                    kVar3.H5();
                }
                return Unit.f87273a;
            case 2:
                k kVar4 = this.b;
                in.swiggy.android.discovery.usecases.q qVar2 = kVar4.f42242d;
                MediatorLiveData mediatorLiveData = kVar4.y3;
                MediatorLiveData mediatorLiveData2 = kVar4.z3;
                MutableLiveData mutableLiveData = kVar4.D3;
                o0 o0VarT4 = kVar4.t4();
                in.swiggy.android.discovery.overlay.a aVar2 = (in.swiggy.android.discovery.overlay.a) kVar4.b4.getF87262a();
                dagger.a aVar3 = kVar4.J;
                if (aVar3 == null) {
                    Intrinsics.l("landingOverlayUseCase");
                    throw null;
                }
                Object obj3 = aVar3.get();
                obj3.getClass();
                in.swiggy.android.overlay.handler.b bVar2 = (in.swiggy.android.overlay.handler.b) obj3;
                in.swiggy.android.instamart.repository.k kVar5 = kVar4.f42245g;
                Object obj4 = kVar4.f42246h.get();
                obj4.getClass();
                in.swiggy.android.instamart.repository.a aVar4 = (in.swiggy.android.instamart.repository.a) obj4;
                in.swiggy.android.clusterwidget.masthead.i iVarL4 = kVar4.L4();
                in.swiggy.android.cappingsdk.b bVar3 = kVar4.v2;
                if (bVar3 == null) {
                    Intrinsics.l("frequencyCappingHelper");
                    throw null;
                }
                in.swiggy.android.commons.utils.a aVarD4 = kVar4.d4();
                ObservableField observableField = kVar4.M2;
                in.swiggy.android.utils.w wVar = kVar4.p2;
                if (wVar == null) {
                    Intrinsics.l("ofoUtil");
                    throw null;
                }
                in.swiggy.android.discovery.usecases.y yVar = new in.swiggy.android.discovery.usecases.y(qVar2, mediatorLiveData, mediatorLiveData2, mutableLiveData, o0VarT4, aVar2, bVar2, kVar5, aVar4, iVarL4, bVar3, aVarD4, observableField, wVar, new e(kVar4, 4), new DiscoveryViewModel$discoveryLandingUseCase$2$useCase$2(0, kVar4, k.class, "showPopupIfRequiredAndSetFlags", "showPopupIfRequiredAndSetFlags()V", 0), kVar4.f42250l, kVar4.F3, kVar4.W1, kVar4.Y4(), kVar4.o4(), kVar4.z4(), kVar4.q);
                dagger.a aVar5 = kVar4.v;
                if (aVar5 == null) {
                    Intrinsics.l("discoveryLandingUseCaseMembersInjector");
                    throw null;
                }
                ((dagger.b) aVar5.get()).injectMembers(yVar);
                if (in.swiggy.android.dish.dishviewmodels.s.O(kVar4.f42242d)) {
                    ((in.swiggy.android.discovery.datamanager.c) yVar.Z3()).J = new in.swiggy.android.discovery.usecases.w(yVar, 5);
                }
                return yVar;
            case 3:
                Object obj5 = this.b.S4().get();
                obj5.getClass();
                in.swiggy.android.discovery.contextualtrigger.triggers.d dVar = new in.swiggy.android.discovery.contextualtrigger.triggers.d((in.swiggy.android.mvvm.services.k) obj5);
                dVar.f41717a.f85302a = dVar.b.s(in.swiggy.android.commonsui.ui.g.dimen_45dp);
                return dVar;
            case 4:
                k kVar6 = this.b;
                kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(kVar6);
                String str = kVar6.U1;
                dagger.a aVar6 = kVar6.N2;
                if (aVar6 == null) {
                    Intrinsics.l("matchHourStatePollingUseCase");
                    throw null;
                }
                dagger.a aVar7 = kVar6.O2;
                if (aVar7 == null) {
                    Intrinsics.l("matchStateManagerFactory");
                    throw null;
                }
                Object obj6 = aVar7.get();
                obj6.getClass();
                in.swiggy.matchhours.state.c cVar = (in.swiggy.matchhours.state.c) obj6;
                dagger.a aVar8 = kVar6.P2;
                if (aVar8 == null) {
                    Intrinsics.l("matchStateEventHandler");
                    throw null;
                }
                IFeatureFlags iFeatureFlagsW4 = kVar6.w4();
                Object obj7 = kVar6.j4().get();
                obj7.getClass();
                in.swiggy.android.listingkit.interfaces.k kVar7 = (in.swiggy.android.listingkit.interfaces.k) obj7;
                in.swiggy.android.commons.utils.contextservice.c cVarL5 = kVar6.l4();
                Object obj8 = kVar6.S4().get();
                obj8.getClass();
                in.swiggy.android.mvvm.services.k kVar8 = (in.swiggy.android.mvvm.services.k) obj8;
                dagger.a aVar9 = kVar6.Q2;
                if (aVar9 == null) {
                    Intrinsics.l("globalEventFloatyTracker");
                    throw null;
                }
                Object obj9 = aVar9.get();
                obj9.getClass();
                in.swiggy.matchhours.utils.c cVar2 = (in.swiggy.matchhours.utils.c) obj9;
                in.swiggy.android.cappingsdk.b bVar4 = kVar6.v2;
                if (bVar4 != null) {
                    return new in.swiggy.matchhours.viewmodel.b(viewModelScope, str, aVar6, cVar, aVar8, iFeatureFlagsW4, cVarL5, kVar8, kVar7, new in.swiggy.android.dagger.generated.c(27), new e(kVar6, 6), cVar2, bVar4, new in.swiggy.android.discovery.fragment.c(kVar6, 6), new e(kVar6, 7));
                }
                Intrinsics.l("frequencyCappingHelper");
                throw null;
            case 5:
                IFeatureFlags iFeatureFlagsW5 = this.b.w4();
                boolean zO = com.facebook.appevents.j.O(iFeatureFlagsW5.getValue("shopping_list_enabled"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                boolean zO2 = com.facebook.appevents.j.O(iFeatureFlagsW5.getValue("android_shopping_list_v2_enabled"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                if (zO && zO2) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 6:
                k kVar9 = this.b;
                boolean zO3 = in.swiggy.android.dish.dishviewmodels.s.O(kVar9.f42242d);
                MediatorLiveData mediatorLiveData3 = kVar9.y3;
                IFeatureFlags iFeatureFlagsW6 = kVar9.w4();
                Object obj10 = kVar9.K4().get();
                obj10.getClass();
                Object obj11 = kVar9.U4().get();
                obj11.getClass();
                return new b2(zO3, mediatorLiveData3, iFeatureFlagsW6, (in.swiggy.android.repositories.interfaces.a) obj10, (SharedPreferences) obj11, kVar9.J4(), ((Boolean) kVar9.Z2.getF87262a()).booleanValue());
            case 7:
                k kVar10 = this.b;
                return new in.swiggy.android.clusterwidget.themedCluster.b(kVar10.l4(), kVar10.f42242d.c());
            case 8:
                k kVar11 = this.b;
                in.swiggy.android.discovery.usecases.q qVar3 = kVar11.f42242d;
                in.swiggy.android.commons.utils.contextservice.c cVarL6 = kVar11.l4();
                IFeatureFlags iFeatureFlagsW7 = kVar11.w4();
                in.swiggy.android.discovery.backToTop.c cVarF4 = kVar11.f4();
                dagger.a aVar10 = kVar11.W;
                if (aVar10 == null) {
                    Intrinsics.l("couponLessNudgeWrapperUseCase");
                    throw null;
                }
                Object obj12 = aVar10.get();
                obj12.getClass();
                in.swiggy.android.couponlessoffers.usecases.a aVar11 = (in.swiggy.android.couponlessoffers.usecases.a) obj12;
                in.swiggy.android.clusterwidget.masthead.i iVarL5 = kVar11.L4();
                dagger.a aVar12 = kVar11.t2;
                if (aVar12 == null) {
                    Intrinsics.l("lazyAppBarLayoutConfig");
                    throw null;
                }
                ObservableArrayList observableArrayList2 = kVar11.W1;
                in.swiggy.android.clusterwidget.usecase.a aVar13 = (in.swiggy.android.clusterwidget.usecase.a) kVar11.L2.getF87262a();
                in.swiggy.android.clusterwidget.themedCluster.b bVar5 = (in.swiggy.android.clusterwidget.themedCluster.b) kVar11.c3.getF87262a();
                Object obj13 = kVar11.f42243e.get();
                obj13.getClass();
                in.swiggy.android.imCart.y yVar2 = (in.swiggy.android.imCart.y) obj13;
                kotlinx.coroutines.d0 d0Var = kVar11.d3;
                in.swiggy.android.discovery.helpers.c cVar3 = kVar11.g2;
                f0 f0Var = kVar11.f42250l;
                ThemeType themeTypeO4 = kVar11.O4();
                dagger.a aVar14 = kVar11.y;
                if (aVar14 != null) {
                    return new o0(qVar3, kVar11, cVarL6, iFeatureFlagsW7, cVarF4, aVar11, iVarL5, aVar12, observableArrayList2, aVar13, bVar5, yVar2, d0Var, cVar3, f0Var, themeTypeO4, aVar14, kVar11.p, kVar11.z4(), kVar11.D4(), kVar11.Y4(), new d(kVar11, i6));
                }
                Intrinsics.l("instamartSearchCacheManager");
                throw null;
            case 9:
                k kVar12 = this.b;
                l1 l1Var = new l1(kVar12.f42242d, kVar12.y3);
                dagger.b bVar6 = kVar12.K;
                if (bVar6 != null) {
                    bVar6.injectMembers(l1Var);
                    return l1Var;
                }
                Intrinsics.l("liteModeUseCaseMemberInjector");
                throw null;
            case 10:
                k kVar13 = this.b;
                in.swiggy.android.discovery.usecases.q qVar4 = kVar13.f42242d;
                kotlinx.coroutines.d0 d0Var2 = kVar13.d3;
                in.swiggy.android.mndutils.interfaces.p pVar = kVar13.I2;
                if (pVar == null) {
                    Intrinsics.l("clickActionNavigationService");
                    throw null;
                }
                in.swiggy.android.commons.utils.contextservice.c cVarL7 = kVar13.l4();
                in.swiggy.android.analytics.interfaces.a aVarJ4 = kVar13.J4();
                in.swiggy.android.feature.dineout.loyalty.e eVar = kVar13.o;
                f0 f0Var2 = kVar13.f42250l;
                IFeatureFlags iFeatureFlagsW8 = kVar13.w4();
                Object obj14 = kVar13.S4().get();
                obj14.getClass();
                return new in.swiggy.android.feature.dineout.loyalty.d(qVar4, d0Var2, pVar, cVarL7, aVarJ4, eVar, f0Var2, iFeatureFlagsW8, (in.swiggy.android.mvvm.services.k) obj14);
            case 11:
                k kVar14 = this.b;
                kotlinx.coroutines.d0 viewModelScope2 = ViewModelKt.getViewModelScope(kVar14);
                g gVar = new g(kVar14, z ? 1 : 0);
                Object obj15 = kVar14.f42243e.get();
                obj15.getClass();
                Object obj16 = kVar14.S4().get();
                obj16.getClass();
                return new in.swiggy.android.discovery.contextualtrigger.triggers.k(viewModelScope2, gVar, (in.swiggy.android.imCart.y) obj15, (in.swiggy.android.mvvm.services.k) obj16, kVar14.C1, 48);
            case 12:
                k kVar15 = this.b;
                in.swiggy.android.discovery.usecases.q qVar5 = kVar15.f42242d;
                in.swiggy.android.cappingsdk.b bVar7 = kVar15.v2;
                if (bVar7 == null) {
                    Intrinsics.l("frequencyCappingHelper");
                    throw null;
                }
                kotlinx.coroutines.d0 viewModelScope3 = ViewModelKt.getViewModelScope(kVar15);
                Context applicationContext = kVar15.f42249k.getApplicationContext();
                applicationContext.getClass();
                return new in.swiggy.android.feature.dineout.overlay.c(qVar5, bVar7, viewModelScope3, applicationContext, kVar15.J4(), kVar15.w4(), new b(kVar15, 29));
            case 13:
                return new q0(this.b.f42242d);
            case 14:
                return new in.swiggy.android.mndutils.theming.f(this.b.y3, null);
            case 15:
                k kVar16 = this.b;
                in.swiggy.android.discovery.usecases.q qVar6 = kVar16.f42242d;
                in.swiggy.android.commons.utils.contextservice.c cVarL8 = kVar16.l4();
                Object obj17 = kVar16.S4().get();
                obj17.getClass();
                in.swiggy.android.mvvm.services.k kVar17 = (in.swiggy.android.mvvm.services.k) obj17;
                dagger.a aVar15 = kVar16.D;
                if (aVar15 == null) {
                    Intrinsics.l("lottieLoaderFactory");
                    throw null;
                }
                Object obj18 = aVar15.get();
                obj18.getClass();
                in.swiggy.android.lottieloader.k kVar18 = (in.swiggy.android.lottieloader.k) obj18;
                Object obj19 = kVar16.j4().get();
                obj19.getClass();
                in.swiggy.android.listingkit.interfaces.k kVar19 = (in.swiggy.android.listingkit.interfaces.k) obj19;
                in.swiggy.android.analytics.interfaces.a aVarJ5 = kVar16.J4();
                in.swiggy.android.instamart.repository.k kVar20 = kVar16.f42245g;
                in.swiggy.android.services.f fVar = kVar16.C;
                if (fVar == null) {
                    Intrinsics.l("imageDownLoadOnlyService");
                    throw null;
                }
                in.swiggy.android.discovery.usecases.o oVar = new in.swiggy.android.discovery.usecases.o(qVar6, cVarL8, kVar17, kVar18, kVar19, aVarJ5, kVar20, fVar, kVar16.g2, kVar16.N4(), kVar16.d4(), kVar16.X4());
                dagger.a aVar16 = kVar16.w;
                if (aVar16 != null) {
                    ((dagger.b) aVar16.get()).injectMembers(oVar);
                    return oVar;
                }
                Intrinsics.l("collectionUseCaseMembersInjector");
                throw null;
            case 16:
                return new ObservableBoolean(this.b.f42250l.c());
            case 17:
                k kVar21 = this.b;
                if (kVar21.f42242d.c() == BusinessLine.Dineout) {
                    in.swiggy.android.mvvm.services.k kVar22 = (in.swiggy.android.mvvm.services.k) kVar21.S4().get();
                    int i8 = in.swiggy.android.dls.f.canvasPrimary;
                    ThemeType themeTypeO5 = kVar21.O4();
                    int i9 = themeTypeO5 == null ? -1 : in.swiggy.android.dlsutils.g.b[themeTypeO5.ordinal()];
                    if (i9 == 1) {
                        i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
                    } else if (i9 != 2) {
                        i2 = i9 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                    } else {
                        i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                    }
                    iA = kVar22.t(i8, i2);
                } else {
                    iA = ((in.swiggy.android.mvvm.services.k) kVar21.S4().get()).a(in.swiggy.android.commonsui.ui.f.white100);
                }
                return new ObservableField(Integer.valueOf(iA));
            case 18:
                return new in.swiggy.android.discovery.overlay.a(this.b.y3);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                k kVar23 = this.b;
                dagger.a aVar17 = kVar23.f42243e;
                Object obj20 = kVar23.S4().get();
                obj20.getClass();
                return new in.swiggy.android.discovery.splitpage.b(aVar17, (in.swiggy.android.mvvm.services.k) obj20, kVar23.V1, true);
            case 20:
                k kVar24 = this.b;
                dagger.a aVar18 = kVar24.i2;
                if (aVar18 != null) {
                    return new in.swiggy.android.feature.rating.sampling.usecase.a(aVar18, kVar24.W1, ViewModelKt.getViewModelScope(kVar24), new x(kVar24, i6), new d(kVar24, i5), new d(kVar24, i4), new d(kVar24, i3));
                }
                Intrinsics.l("updateClusterWidgetUseCase");
                throw null;
            case 21:
                k kVar25 = this.b;
                return new w1(kVar25.t4(), ViewModelKt.getViewModelScope(kVar25), kVar25.f42242d, ((Number) kVar25.j2.getF87262a()).longValue(), kVar25);
            case 22:
                String value = this.b.w4().getValue("staggered_refresh_time");
                if (value == null) {
                    value = "30";
                }
                return Long.valueOf(Long.parseLong(value));
            case 23:
                try {
                    Object obj21 = this.b.U4().get();
                    obj21.getClass();
                    String string = ((SharedPreferences) obj21).getString("enable_im_full_screen_animation", "\"{\\\"lottie_url\\\":\\\"\\\",\\\"start_time\\\":1733374073474,\\\"end_time\\\":1733374073474,\\\"max_count\\\":0}\"");
                    if (string != null && !StringsKt.T(string)) {
                        try {
                            kotlin.k kVar26 = Result.b;
                            failure = Boolean.valueOf(new JSONObject(string).length() > 0);
                        } catch (Throwable th) {
                            kotlin.k kVar27 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        zBooleanValue = ((Boolean) (Result.a(failure) == null ? failure : Boolean.FALSE)).booleanValue();
                        break;
                    }
                    if (!zBooleanValue) {
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        if (StringsKt.T("\"{\\\"lottie_url\\\":\\\"\\\",\\\"start_time\\\":1733374073474,\\\"end_time\\\":1733374073474,\\\"max_count\\\":0}\"")) {
                            objB = null;
                        } else {
                            try {
                                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar2.getClass();
                                objB = rVar2.b("\"{\\\"lottie_url\\\":\\\"\\\",\\\"start_time\\\":1733374073474,\\\"end_time\\\":1733374073474,\\\"max_count\\\":0}\"", in.swiggy.android.mndutils.model.e.Companion.serializer());
                            } catch (Throwable th2) {
                                simpleName = in.swiggy.android.commons.utils.t.class.getSimpleName();
                                exc = new Exception("Something wrong while decoding : " + th2.getMessage());
                                in.swiggy.android.commons.utils.w.l(simpleName, exc);
                                objB = null;
                            }
                        }
                        break;
                    } else {
                        kotlinx.serialization.json.r rVar3 = in.swiggy.android.commons.utils.t.f32023a;
                        if (string == null || StringsKt.T(string)) {
                            objB = null;
                        } else {
                            try {
                                kotlinx.serialization.json.r rVar4 = in.swiggy.android.commons.utils.t.f32023a;
                                rVar4.getClass();
                                objB = rVar4.b(string, in.swiggy.android.mndutils.model.e.Companion.serializer());
                            } catch (Throwable th3) {
                                simpleName = in.swiggy.android.commons.utils.t.class.getSimpleName();
                                exc = new Exception("Something wrong while decoding : " + th3.getMessage());
                                in.swiggy.android.commons.utils.w.l(simpleName, exc);
                                objB = null;
                            }
                        }
                        break;
                    }
                    return (in.swiggy.android.mndutils.model.e) objB;
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.g("Error in parsing FullscreenLottieData : " + e2);
                    return null;
                }
            case 24:
                return kotlinx.coroutines.flow.i.r(((in.swiggy.android.imCart.y) this.b.f42243e.get()).A());
            case 25:
                return kotlinx.coroutines.flow.i.r(((in.swiggy.android.imCart.y) this.b.f42243e.get()).O());
            case 26:
                return kotlinx.coroutines.flow.i.r(((in.swiggy.android.imCart.y) this.b.f42243e.get()).t());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Integer.valueOf((int) ((in.swiggy.android.mvvm.services.k) this.b.S4().get()).s(in.swiggy.android.commonsui.ui.g.dimen_45dp));
            case 28:
                this.b.b4();
                return Unit.f87273a;
            default:
                return Boolean.valueOf(this.b.X4().i());
        }
    }
}
