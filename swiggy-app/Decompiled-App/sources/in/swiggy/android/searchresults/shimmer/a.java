package in.swiggy.android.searchresults.shimmer;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.q;
import androidx.work.multiprocess.p;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.facebook.appevents.iap.t;
import com.facebook.appevents.j;
import com.google.android.gms.internal.location.zzbp;
import com.google.mlkit.genai.common.GenAiException;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.imageutil.g;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.dagger.b6;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.feature.home.bookinghud.f;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.services.ChatBubbleServiceV2;
import in.swiggy.android.splashold.fragment.SplashLocationFragment;
import in.swiggy.android.swiggylynx.plugin.decx_chat.OrderType;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.addressUpdate.l;
import in.swiggy.android.track.deliveryInstructions.DeliveryInstructionsFragment;
import in.swiggy.android.track.v4.data.trackactions.n;
import in.swiggy.android.track.v4.navigation.i1;
import in.swiggy.android.track.v4.repository.local.crosssell.e;
import in.swiggy.android.view.DineoutToolbar;
import in.swiggy.android.view.appbar.CustomAppBarLayout;
import java.util.Arrays;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64108a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f64108a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object failure;
        String strConcat;
        DLSLottieAnimationView dLSLottieAnimationView;
        int i2 = this.f64108a;
        boolean zO = false;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(!f.q(((b) obj).f64110c).f69592a);
            case 1:
                return Boolean.valueOf(!f.q(((c) obj).b).f69592a);
            case 2:
                int i3 = ChatBubbleServiceV2.w;
                return ((ChatBubbleServiceV2) obj).n;
            case 3:
                return (in.swiggy.android.services.perfprofiling.a) ((Retrofit) obj).create(in.swiggy.android.services.perfprofiling.a.class);
            case 4:
                in.swiggy.android.mvvm.services.f fVar = (in.swiggy.android.mvvm.services.f) obj;
                Context applicationContext = ((Context) fVar.f57922a).getApplicationContext();
                applicationContext.getClass();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) fVar.f57924d;
                iFeatureFlags.getClass();
                String value = iFeatureFlags.getValue("use_remote_work");
                boolean zO2 = j.O("true", true);
                if (value == null) {
                    zO = zO2;
                } else if (!StringsKt.T(value)) {
                    zO = j.O(value, zO2);
                }
                if (zO) {
                    return p.c(applicationContext);
                }
                q qVarE = q.e(applicationContext);
                qVarE.getClass();
                return qVarE;
            case 5:
                in.swiggy.android.smart_filters.j jVar = (in.swiggy.android.smart_filters.j) obj;
                jVar.f64473j.f(false);
                Function1 function1 = jVar.p;
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
                return Unit.f87273a;
            case 6:
                SplashLocationFragment splashLocationFragment = (SplashLocationFragment) obj;
                int i4 = SplashLocationFragment.c1;
                FragmentActivity activity = splashLocationFragment.getActivity();
                AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
                in.swiggy.android.splashcommon.b bVar = splashLocationFragment.p0;
                if (bVar != null) {
                    return new in.swiggy.android.splashcommon.service.a(splashLocationFragment, appCompatActivity, bVar);
                }
                Intrinsics.l("splashRevampUseCase");
                throw null;
            case 7:
                String value2 = ((IFeatureFlags) ((in.swiggy.android.splashrevamped.b) obj).b.get()).getValue("enable_splash_instrumentation");
                return Boolean.valueOf(j.O(value2 != null ? value2 : "true", false));
            case 8:
                in.swiggy.android.splashrevamped.viewmodel.a aVar = (in.swiggy.android.splashrevamped.viewmodel.a) obj;
                in.swiggy.android.discovery.factory.a aVar2 = (in.swiggy.android.discovery.factory.a) aVar.I.get();
                d0 viewModelScope = ViewModelKt.getViewModelScope(aVar);
                in.swiggy.android.splashcommon.b bVarG4 = aVar.g4();
                aVar2.getClass();
                viewModelScope.getClass();
                k kVar = aVar2.f41850a;
                Object obj2 = aVar2.b.get();
                obj2.getClass();
                in.swiggy.koordinates.compass.core.b bVar2 = (in.swiggy.koordinates.compass.core.b) obj2;
                Object obj3 = aVar2.f41851c.get();
                obj3.getClass();
                SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                in.swiggy.android.repositories.interfaces.a aVar3 = aVar2.f41852d;
                Object obj4 = aVar2.f41853e.get();
                obj4.getClass();
                in.swiggy.android.swiggylocation.reverseGeocode.a aVar4 = (in.swiggy.android.swiggylocation.reverseGeocode.a) obj4;
                io.reactivex.disposables.a aVar5 = new io.reactivex.disposables.a();
                i iVar = aVar2.f41854f;
                in.swiggy.android.commonsui.utils.dls.j jVar2 = aVar2.f41855g;
                Object obj5 = aVar2.f41856h.get();
                obj5.getClass();
                in.swiggy.android.feature.address.dormantNudges.a aVar6 = (in.swiggy.android.feature.address.dormantNudges.a) obj5;
                Object obj6 = aVar2.f41857i.get();
                obj6.getClass();
                in.swiggy.android.nudgeFramework.d dVar = (in.swiggy.android.nudgeFramework.d) obj6;
                Object obj7 = aVar2.f41858j.get();
                obj7.getClass();
                in.swiggy.android.compass.defaulting.d dVar2 = (in.swiggy.android.compass.defaulting.d) obj7;
                AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar2.f41860l.get())).a();
                Object obj8 = aVar2.f41861m.get();
                obj8.getClass();
                in.swiggy.android.discovery.viewmodels.i iVar2 = new in.swiggy.android.discovery.viewmodels.i(kVar, bVar2, sharedPreferences, aVar3, aVar4, aVar5, null, null, iVar, jVar2, aVar6, dVar, dVar2, null, viewModelScope, false, 0, null, (in.swiggy.android.swiggylocation.base.a) obj8, appTypeA, bVarG4, 966848);
                aVar2.f41859k.injectMembers(iVar2);
                return iVar2;
            case 9:
                return (in.swiggy.android.suggesterpage.databinding.b) ((in.swiggy.android.suggesterpage.services.a) obj).f64682a.t1();
            case 10:
                AppCompatActivity appCompatActivity2 = ((in.swiggy.android.swiggylocation.location.b) obj).f64762a;
                int i5 = com.google.android.gms.location.d.f21146a;
                return new zzbp((Activity) appCompatActivity2);
            case 11:
                IFeatureFlags iFeatureFlags2 = ((in.swiggy.android.swiggylynx.network.b) obj).b;
                return Boolean.valueOf(j.O(iFeatureFlags2.getValue("web_native_networking_wp_enabled"), false) && j.O(iFeatureFlags2.getValue("web_native_networking_enabled"), false));
            case 12:
                return Boolean.valueOf(v.a((v) obj));
            case 13:
                return in.swiggy.android.tejas.feature.menu.fixture.f.a((in.swiggy.android.tejas.feature.menu.fixture.f) obj);
            case 14:
                ((Call) obj).cancel();
                return Unit.f87273a;
            case 15:
                return in.swiggy.android.tejas.oldapi.network.responses.p.a((in.swiggy.android.tejas.oldapi.network.responses.p) obj);
            case 16:
                int i6 = TrackOrderActivity.N;
                dagger.a aVar7 = ((TrackOrderActivity) obj).D;
                if (aVar7 == null) {
                    Intrinsics.l("featureFlag");
                    throw null;
                }
                Object obj9 = aVar7.get();
                obj9.getClass();
                return Boolean.valueOf(t.H((IFeatureFlags) obj9));
            case 17:
                l lVar = (l) obj;
                if (lVar.B != OrderType.Toing) {
                    in.swiggy.android.commons.utils.a aVar8 = lVar.n;
                    if (aVar8 == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar8).a())) {
                        g gVar = g.f31990a;
                        return g.l(BusinessLine.Food, "android/static-assets/others/track_screen/tickmark.lottie");
                    }
                }
                g gVar2 = g.f31990a;
                return g.l(BusinessLine.Food, "android/static-assets/others/track_screen/tickmark_toing.lottie");
            case 18:
                b6 b6Var = ((DeliveryInstructionsFragment) obj).O;
                if (b6Var != null) {
                    return new in.swiggy.android.mvvm.utils.i(b6Var);
                }
                Intrinsics.l("activityViewModelProvider");
                throw null;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Object obj10 = ((in.swiggy.android.track.v4.performance.d) obj).f66930a.get();
                obj10.getClass();
                String value3 = ((IFeatureFlags) obj10).getValue("track_initial_load_optimisation_config");
                if (value3 == null) {
                    value3 = "{\"enabled\":false,\"early_api_enabled\":false,\"reuse_order_state_enabled\":false,\"single_entity_decode_enabled\":false}";
                }
                try {
                    kotlin.k kVar2 = Result.b;
                    JSONObject jSONObject = new JSONObject(value3);
                    failure = new in.swiggy.android.track.v4.performance.c(jSONObject.optBoolean("enabled", false), jSONObject.optBoolean("early_api_enabled", false), jSONObject.optBoolean("reuse_order_state_enabled", false), jSONObject.optBoolean("single_entity_decode_enabled", false));
                    break;
                } catch (Throwable th) {
                    kotlin.k kVar3 = Result.b;
                    failure = new Result.Failure(th);
                }
                Object cVar = new in.swiggy.android.track.v4.performance.c(false, false, false, false);
                if (failure instanceof Result.Failure) {
                    failure = cVar;
                }
                return (in.swiggy.android.track.v4.performance.c) failure;
            case 20:
                return ViewModelKt.getViewModelScope(((e) obj).f66996a.u1());
            case 21:
                ((in.swiggy.android.track.v4.data.trackactions.a) obj).f66699g.invoke();
                return Unit.f87273a;
            case 22:
                ((in.swiggy.android.track.v4.data.trackactions.g) obj).f66729d.invoke();
                return Unit.f87273a;
            case 23:
                ((n) obj).f66783e.invoke();
                return Unit.f87273a;
            case 24:
                in.swiggy.android.track.v4.viewmodels.crosssell.a aVar9 = (in.swiggy.android.track.v4.viewmodels.crosssell.a) obj;
                in.swiggy.android.track.v4.repository.local.crosssell.a aVar10 = aVar9.f67484e;
                in.swiggy.android.track.v4.viewmodels.crosssell.c cVar2 = aVar9.b;
                in.swiggy.koordinates.compass.core.dataModels.j jVar3 = aVar10 != null ? aVar10.b : null;
                in.swiggy.koordinates.compass.core.dataModels.q qVar = jVar3 != null ? jVar3.b : null;
                in.swiggy.koordinates.compass.core.dataModels.l lVar2 = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? (in.swiggy.koordinates.compass.core.dataModels.l) qVar : null;
                String str = lVar2 != null ? lVar2.f84868a : null;
                if (jVar3 != null) {
                    in.swiggy.koordinates.core.e eVar = jVar3.f84864a;
                    String strM = String.format("lat=%f&lng=%f", Arrays.copyOf(new Object[]{Double.valueOf(eVar.f85061a), Double.valueOf(eVar.b)}, 2));
                    if (str != null) {
                        strM = w.m(strM, "&addressId=", str);
                    }
                    strConcat = "?".concat(strM);
                } else {
                    strConcat = "";
                }
                in.swiggy.android.analytics.interfaces.a aVar11 = cVar2.f67494d;
                aVar11.d(aVar11.f(9999, "track_v4", "impression-im-cross-sell-cart", "", aVar9.b()));
                aVar9.f67483d.setValue(new in.swiggy.android.commons.utils.l(new i1(in.swiggy.android.instamart.deeplink.b.a(cVar2.f67496f).concat(strConcat), null, null)));
                return Unit.f87273a;
            case 25:
                in.swiggy.android.track.v4.viewmodels.openboxdelivery.c cVar3 = (in.swiggy.android.track.v4.viewmodels.openboxdelivery.c) obj;
                return new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b(cVar3.f67583h, false, null, null, false, false, 511), i.b(cVar3.f67582g, BucketKey$BucketKeyValue.PASSIVE, null, 2));
            case 26:
                in.swiggy.android.track.viewmodels.b bVar3 = (in.swiggy.android.track.viewmodels.b) obj;
                in.swiggy.android.track.v4.performance.b bVar4 = (in.swiggy.android.track.v4.performance.b) bVar3.f67844e.get();
                d0 viewModelScope2 = ViewModelKt.getViewModelScope(bVar3);
                bVar4.getClass();
                viewModelScope2.getClass();
                bVar4.b = viewModelScope2;
                return bVar4;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.doutils.databinding.a aVar12 = ((DineoutToolbar) obj).U;
                if (aVar12 == null || (dLSLottieAnimationView = aVar12.F) == null) {
                    return null;
                }
                in.swiggy.dls.componentkit.util.b bVar5 = new in.swiggy.dls.componentkit.util.b(dLSLottieAnimationView);
                int i7 = in.swiggy.android.doutils.l.dineout_fav_v2_webp;
                int i8 = in.swiggy.android.doutils.l.dineout_fav_v2_reverse_webp;
                bVar5.b = i7;
                bVar5.f82234c = i8;
                return bVar5;
            case 28:
                return CustomAppBarLayout.m((CustomAppBarLayout) obj);
            default:
                ((in.swiggy.android.feature.search.facets.k) obj).b();
                return Unit.f87273a;
        }
    }
}
