package in.swiggy.android.food.pageviewmodels;

import android.content.SharedPreferences;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.presentation.food.v2.PageType;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.pageviewmodels.f0;
import in.swiggy.android.discovery.usecases.v1;
import in.swiggy.android.discovery.usecases.w0;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.feature.search.j0;
import in.swiggy.android.mndutils.navigation.k0;
import in.swiggy.android.mndutils.navigation.r0;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class m implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50946a;
    public final /* synthetic */ y b;

    public /* synthetic */ m(y yVar, int i2) {
        this.f50946a = i2;
        this.b = yVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String strK;
        int iIntValue;
        int i2 = this.f50946a;
        int i3 = 1;
        int i4 = 0;
        y yVar = this.b;
        switch (i2) {
            case 0:
                return com.airbnb.lottie.compose.a.h(yVar.f50971j, "vertical_offset_kill_switch", true);
            case 1:
                HashMap map = ((in.swiggy.android.listingkit.widgets.c) yVar.v5().get()).f55492d;
                dagger.a aVar = yVar.d5;
                if (aVar != null) {
                    map.putAll((HashMap) ((j0) aVar.get()).f50435d.getF87262a());
                    return map;
                }
                Intrinsics.l("searchViewProvider");
                throw null;
            case 2:
                return Integer.valueOf(yVar.f50966e.m(in.swiggy.android.commonsui.ui.g.dimen_48dp));
            case 3:
                return new in.swiggy.android.mndutils.theming.f(yVar.S, new e(yVar, 5));
            case 4:
                in.swiggy.android.analytics.interfaces.a aVarQ4 = yVar.Q4();
                in.swiggy.android.mvvm.services.k kVar = yVar.f50966e;
                r1 r1Var = new r1(aVarQ4, false);
                boolean z = yVar.Y4;
                float f2 = z ? 1.2f : 0.875f;
                int iN = z ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_52dp) : 0;
                TextStyleV2 textStyleV2 = z ? TextStyleV2.OVERLINE_NEUTRAL_BLACK : TextStyleV2.OVERLINE_NEUTRAL_BOLD;
                int iN2 = z ? kVar.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp) : kVar.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_3dp);
                c0 c0Var = yVar.s3;
                if (c0Var != null) {
                    return new in.swiggy.android.pageconfigs.d(new d(yVar, i4), new d(yVar, i3), r1Var, new b(yVar, 8), null, f2, iN, iN2, textStyleV2, null, c0Var.c(), 4290);
                }
                Intrinsics.l("swiggyDataSourceHandler");
                throw null;
            case 5:
                return new in.swiggy.android.food.pmm.b(yVar.Q4());
            case 6:
                in.swiggy.android.discovery.renderer.a aVar2 = yVar.a5;
                if (aVar2 != null) {
                    return new v1(aVar2, yVar.t2, ViewModelKt.getViewModelScope(yVar), PageType.PAGE_TYPE_FOOD.INSTANCE, null);
                }
                Intrinsics.l("renderer");
                throw null;
            case 7:
                return new in.swiggy.android.discovery.overlay.a(yVar.S);
            case 8:
                y yVar2 = this.b;
                SharedPreferences sharedPreferences = yVar2.f50965d;
                ObservableArrayList observableArrayList = yVar2.t3;
                in.swiggy.android.listingkit.interfaces.k kVarI = yVar2.I();
                String str = yVar2.E;
                in.swiggy.android.widget.restaurant.commons.services.i iVar = yVar2.X2;
                if (iVar != null) {
                    return new in.swiggy.android.feature.explicitSignals.helpers.d(sharedPreferences, iVar, observableArrayList, kVarI, str, yVar2.f50966e, yVar2.t4(), yVar2.Q4(), ViewModelKt.getViewModelScope(yVar2), yVar2, null, yVar2.R4());
                }
                Intrinsics.l("saveRestaurantService");
                throw null;
            case 9:
                in.swiggy.android.repositories.interfaces.b bVar = yVar.H2;
                if (bVar != null) {
                    return Boolean.valueOf(com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("enable_gps_off_two_step_flow", "null"), false));
                }
                Intrinsics.l("xpExperimentContext");
                throw null;
            case 10:
                yVar.i6(false);
                yVar.S.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.b0(yVar.E)));
                return Unit.f87273a;
            case 11:
                int iS = com.facebook.appevents.j.S(1, "1");
                String value = yVar.f50971j.getValue("android_hp_revamp_frequency_count");
                return Integer.valueOf(com.facebook.appevents.j.S(iS, value != null ? value : "1"));
            case 12:
                String value2 = yVar.f50971j.getValue("android_home_revamp_ftue_config");
                return value2 == null ? "android_home_revamp_ftue_config" : value2;
            case 13:
                try {
                    return (in.swiggy.android.discovery.category.p) in.swiggy.android.tejas.commons.utils.a.a().a((String) yVar.u6.getF87262a(), in.swiggy.android.discovery.category.p.class);
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("FoodDiscoveryFragmentViewModel", e2);
                    return new in.swiggy.android.discovery.category.p(0);
                }
            case 14:
                String value3 = yVar.f50971j.getValue("android_food_eager_location");
                if (value3 == null) {
                    value3 = "true";
                }
                return Boolean.valueOf(Boolean.parseBoolean(value3));
            case 15:
                d0 viewModelScope = ViewModelKt.getViewModelScope(yVar);
                IFeatureFlags iFeatureFlags = yVar.f50971j;
                in.swiggy.android.repositories.interfaces.b bVar2 = yVar.H2;
                if (bVar2 != null) {
                    return new w0(viewModelScope, iFeatureFlags, bVar2, yVar.f50965d, new e(yVar, 4), new d(yVar, 23), new m(yVar, 29));
                }
                Intrinsics.l("xpExperimentContext");
                throw null;
            case 16:
                return Integer.valueOf(com.facebook.appevents.j.S(com.facebook.appevents.j.S(1, "1"), yVar.f50971j.getValue("android_hard_refresh_retry_count")));
            case 17:
                return new in.swiggy.android.discovery.helpers.c(yVar.f50972k, yVar.t3);
            case 18:
                MutableLiveData mutableLiveData = yVar.w;
                Unit unit = Unit.f87273a;
                mutableLiveData.postValue(unit);
                return unit;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                MutableLiveData mutableLiveData2 = yVar.x;
                Unit unit2 = Unit.f87273a;
                mutableLiveData2.postValue(unit2);
                return unit2;
            case 20:
                yVar.g4 = true;
                return Unit.f87273a;
            case 21:
                yVar.K5.f(false);
                MediatorLiveData mediatorLiveData = yVar.S;
                Map map2 = yVar.O5;
                if ((map2 != null ? (String) map2.get("ctaType") : null) == null || map2.get("orderId") == null) {
                    strK = defpackage.w.k("swiggy://", map2 != null ? (String) map2.get("ctaType") : null);
                } else {
                    strK = "swiggy://" + map2.get("ctaType") + "?ordId=" + map2.get("orderId");
                }
                mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new r0(strK, null, null)));
                return Unit.f87273a;
            case 22:
                yVar.K5.f(false);
                return Unit.f87273a;
            case 23:
                return Integer.valueOf(yVar.U4());
            case 24:
                yVar.r4.f(true);
                return Unit.f87273a;
            case 25:
                yVar.f50974m.u = false;
                yVar.o.f50776e = false;
                return Unit.f87273a;
            case 26:
                yVar.S.setValue(new in.swiggy.android.commons.utils.l(k0.f57310a));
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                yVar.f50974m.u = false;
                yVar.o.f50776e = false;
                return Unit.f87273a;
            case 28:
                f0 f0Var = yVar.f50974m;
                f0Var.u = false;
                yVar.o.f50776e = false;
                yVar.o5().r = false;
                Integer num = yVar.u;
                if (num != null && (iIntValue = num.intValue()) >= f0Var.o.b) {
                    f0Var.i(iIntValue, -1, new d(yVar, 12));
                }
                return Unit.f87273a;
            default:
                return Boolean.valueOf(!yVar.G3);
        }
    }
}
