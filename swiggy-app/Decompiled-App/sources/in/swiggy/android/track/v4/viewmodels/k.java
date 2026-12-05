package in.swiggy.android.track.v4.viewmodels;

import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67571a;
    public final /* synthetic */ p b;

    public /* synthetic */ k(p pVar, int i2) {
        this.f67571a = i2;
        this.b = pVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f67571a;
        String str = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        Object objB = null;
        p pVar = this.b;
        switch (i2) {
            case 0:
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(pVar), pVar.r.w2(), null, new TrackOrderFragmentV4ViewModel$init$2$1(pVar, null), 2);
                return Unit.f87273a;
            case 1:
                return new in.swiggy.android.track.v4.viewmodels.immersiveads.i(pVar.f67604i, pVar.p0);
            case 2:
                in.swiggy.android.mvvm.services.k kVar = pVar.f67605j;
                dagger.a aVar = pVar.O;
                if (aVar != null) {
                    ((in.swiggy.android.flavour.asset.a) aVar.get()).getClass();
                    return new MutableLiveData(kVar.f(in.swiggy.android.viewmodelfactoryutils.h.error_generic));
                }
                Intrinsics.l("flavourAssetProvider");
                throw null;
            case 3:
                p pVar2 = this.b;
                Object obj = pVar2.d4().get();
                obj.getClass();
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                dagger.a aVar2 = pVar2.C;
                if (aVar2 == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                dagger.a aVar3 = pVar2.D;
                if (aVar3 == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                m mVar = new m(pVar2, 1);
                dagger.a aVar4 = pVar2.E;
                if (aVar4 == null) {
                    Intrinsics.l("engagementUseCase");
                    throw null;
                }
                Object obj2 = aVar4.get();
                obj2.getClass();
                return new in.swiggy.android.crosspollination.feature.bottommediasheet.e(pVar2, sharedPreferences, aVar2, aVar3, mVar, (in.swiggy.android.tejas.feature.crosspollination.usecase.c) obj2, ViewModelKt.getViewModelScope(pVar2), new in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a(pVar2.j4(), 0));
            case 4:
                return new MutableLiveData(pVar.f67605j.getString(in.swiggy.android.commonsui.ui.n.checkout_error_title));
            case 5:
                return new MutableLiveData(pVar.f67605j.getString(in.swiggy.android.track.n.track_other_error_message_new));
            case 6:
                return new MutableLiveData(Integer.valueOf((int) pVar.f67605j.s(in.swiggy.android.commonsui.ui.g.dimen_360dp)));
            case 7:
                return new MutableLiveData(Integer.valueOf((int) pVar.f67605j.s(in.swiggy.android.commonsui.ui.g.dimen_360dp)));
            case 8:
                return new in.swiggy.android.track.v4.viewmodels.widgetvm.a(pVar.f67606k, pVar.j4(), pVar.f67607l, pVar.f67604i, pVar.f67605j);
            case 9:
                ObservableArrayList observableArrayList = pVar.g2;
                in.swiggy.android.repositories.interfaces.b bVar = pVar.f67601f;
                IFeatureFlags iFeatureFlags = pVar.f67602g;
                in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) pVar.f67604i;
                return new in.swiggy.android.listingkit.f((List) observableArrayList, bVar, iFeatureFlags, Integer.valueOf(bVar2.b.d()), Integer.valueOf(bVar2.b.c()), (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 448);
            case 10:
                d0 viewModelScope = ViewModelKt.getViewModelScope(pVar);
                Object obj3 = pVar.p.get();
                obj3.getClass();
                in.swiggy.android.track.v4.viewmodels.crosssell.c cVar = (in.swiggy.android.track.v4.viewmodels.crosssell.c) obj3;
                ObservableArrayList observableArrayList2 = pVar.g2;
                MutableLiveData mutableLiveData = pVar.b2;
                dagger.a aVar5 = pVar.D;
                if (aVar5 == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                Object obj4 = aVar5.get();
                obj4.getClass();
                in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c((in.swiggy.android.commonsui.utils.dls.i) obj4, 0, false, null, false, 31);
                dagger.a aVar6 = pVar.C;
                if (aVar6 == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                Object obj5 = aVar6.get();
                obj5.getClass();
                return new in.swiggy.android.track.v4.viewmodels.crosssell.a(viewModelScope, cVar, observableArrayList2, mutableLiveData, gVarC, in.swiggy.android.commonsui.utils.dls.j.a((in.swiggy.android.commonsui.utils.dls.j) obj5, BusinessLine.Instamart, null, null, false, false, 1022));
            case 11:
                pVar.S4(false);
                return Unit.f87273a;
            case 12:
                return ((in.swiggy.android.listingkit.f) pVar.k2.getF87262a()).f();
            case 13:
                dagger.a aVar7 = pVar.v;
                if (aVar7 == null) {
                    Intrinsics.l("widgetRegistry");
                    throw null;
                }
                HashMap map = ((in.swiggy.android.listingkit.widgets.c) aVar7.get()).f55492d;
                map.putAll((HashMap) in.swiggy.android.track.q.f66372a.getF87262a());
                return map;
            case 14:
                return Boolean.valueOf(com.facebook.appevents.iap.t.H(pVar.f67602g));
            case 15:
                pVar.a4();
                pVar.a4();
                String value = pVar.f67602g.getValue("in_app_review_track_delay");
                long jU = Long.parseLong(APIConstants.AUTH_OUTSIDE_PAYU);
                if (value != null) {
                    jU = com.facebook.appevents.j.U(jU, value);
                }
                return Long.valueOf(jU);
            case 16:
                IFeatureFlags iFeatureFlags2 = pVar.f67602g;
                pVar.a4();
                String value2 = iFeatureFlags2.getValue("im_rating_config");
                if (value2 == null) {
                    pVar.a4();
                    value2 = "{\"track_delay\":5,\"eligible_orders_interval\":5,\"title\":\"Like Instamart?\",\"subtitle\":\"Mind giving us some feedback!\"}";
                }
                kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                if (!StringsKt.T(value2)) {
                    try {
                        kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                        rVar2.getClass();
                        objB = rVar2.b(value2, in.swiggy.android.apputils.k.Companion.serializer());
                    } catch (Throwable th) {
                        w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                    }
                    break;
                }
                in.swiggy.android.apputils.k kVar2 = (in.swiggy.android.apputils.k) objB;
                return kVar2 == null ? new in.swiggy.android.apputils.k() : kVar2;
            case 17:
                IFeatureFlags iFeatureFlags3 = pVar.f67602g;
                iFeatureFlags3.getClass();
                return com.airbnb.lottie.compose.a.i(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, iFeatureFlags3.getValue("track_polling_v2_enabled"), false);
            case 18:
                String value3 = pVar.f67602g.getValue("enable_immersive_switch_reason_handling");
                if (value3 != null) {
                    str = value3;
                }
                return Boolean.valueOf(Boolean.parseBoolean(str));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return com.airbnb.lottie.compose.a.i("true", pVar.f67602g.getValue("enable_track_immersive_revamp_transition_fixes"), false);
            case 20:
                return pVar.f67600e.f66965c.f66968c;
            case 21:
                if (((Boolean) pVar.R2.getF87262a()).booleanValue()) {
                    return pVar.K2.f66483j;
                }
                return null;
            default:
                return pVar.H2;
        }
    }
}
