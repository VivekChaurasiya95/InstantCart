package in.swiggy.android.compose.screen.host;

import android.content.SharedPreferences;
import androidx.lifecycle.ViewModelKt;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class la implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35210a;
    public final /* synthetic */ pb b;

    public /* synthetic */ la(pb pbVar, int i2) {
        this.f35210a = i2;
        this.b = pbVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar;
        Integer disableFilterTriggerCount;
        Integer enableFilterTriggerCount;
        Object objB;
        Object failure;
        int i2 = this.f35210a;
        boolean zBooleanValue = false;
        pb pbVar = this.b;
        switch (i2) {
            case 0:
                pbVar.x4(false);
                return Unit.f87273a;
            case 1:
                pbVar.T3();
                return Unit.f87273a;
            case 2:
                pbVar.l4(MenuToolbarSearchOrigin.MenuHeaderNormal);
                return Unit.f87273a;
            case 3:
                pbVar.l4(MenuToolbarSearchOrigin.MenuHeaderScrolled);
                return Unit.f87273a;
            case 4:
                pbVar.l4(MenuToolbarSearchOrigin.LandingSearchScrolled);
                return Unit.f87273a;
            case 5:
                pbVar.i4(MenuMicrophoneOrigin.Toolbar);
                return Unit.f87273a;
            case 6:
                pbVar.f4(EmptySet.f87282a);
                return Unit.f87273a;
            case 7:
                pbVar.x4(false);
                return Unit.f87273a;
            case 8:
                boolean z = true;
                kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(pbVar);
                boolean zBooleanValue2 = ((Boolean) pbVar.z3.getF87262a()).booleanValue();
                SharedPreferences sharedPreferences = pbVar.F;
                sharedPreferences.getClass();
                try {
                    String string = sharedPreferences.getString("progressive_banner_config", "{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}");
                    if (string != null && !StringsKt.T(string)) {
                        try {
                            kotlin.k kVar = Result.b;
                            if (new JSONObject(string).length() <= 0) {
                                z = false;
                            }
                            failure = Boolean.valueOf(z);
                        } catch (Throwable th) {
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        if (Result.a(failure) != null) {
                            failure = Boolean.FALSE;
                        }
                        zBooleanValue = ((Boolean) failure).booleanValue();
                    }
                    if (zBooleanValue) {
                        in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
                        cVarT.getClass();
                        objB = cVarT.b(string, new MenuProgressiveProfilingTriggerConfig$Companion$from$$inlined$getWpJsonConfig$2().getType());
                    } else {
                        in.swiggy.android.commons.utils.gson.c cVarT2 = kotlin.jvm.internal.m.t();
                        cVarT2.getClass();
                        objB = cVarT2.b("{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}", new MenuProgressiveProfilingTriggerConfig$Companion$from$$inlined$getWpJsonConfig$1().getType());
                    }
                    dVar = (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) objB;
                    break;
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("MenuProgressiveProfiling", e2);
                    dVar = null;
                }
                int iIntValue = 2;
                int iIntValue2 = (dVar == null || (enableFilterTriggerCount = dVar.getEnableFilterTriggerCount()) == null) ? 2 : enableFilterTriggerCount.intValue();
                if (dVar != null && (disableFilterTriggerCount = dVar.getDisableFilterTriggerCount()) != null) {
                    iIntValue = disableFilterTriggerCount.intValue();
                }
                return new ef(viewModelScope, zBooleanValue2, new gf(iIntValue2, iIntValue), pbVar.t, pbVar.K);
            case 9:
                return Integer.valueOf(com.facebook.appevents.j.S(com.facebook.appevents.j.S(-1, APIConstants.AUTH_OUTSIDE_PAYU), pbVar.f35378j.getValue("search_menu_min_query_length")));
            case 10:
                IFeatureFlags iFeatureFlags = pbVar.f35378j;
                return Boolean.valueOf(com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_menuex_client_search"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && com.facebook.appevents.j.O(iFeatureFlags.getValue("menuex_client_search"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
            case 11:
                return pbVar.f35378j.getValue("cart_page_preheat");
            case 12:
                long jU = com.facebook.appevents.j.U(-1L, "75000");
                long jU2 = com.facebook.appevents.j.U(jU, pbVar.f35378j.getValue("cart_page_preheat_url_polling_gap_in_ms"));
                Long lValueOf = jU2 > 0 ? Long.valueOf(jU2) : null;
                if (lValueOf != null) {
                    jU = lValueOf.longValue();
                }
                return Long.valueOf(jU);
            case 13:
                return Boolean.valueOf(com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) pbVar.f35380l).b("menu_pre_search", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) pbVar.f35379k).a()));
            case 14:
                return Boolean.valueOf(com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) pbVar.f35380l).b("pp_auto_veg_enable", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
            case 15:
                return Boolean.valueOf(((pc) pbVar.z.n.f87960a.getValue()).f35383c);
            case 16:
                pbVar.c4();
                return Unit.f87273a;
            case 17:
                pbVar.j4();
                return Unit.f87273a;
            default:
                pbVar.i4(MenuMicrophoneOrigin.SearchPage);
                return Unit.f87273a;
        }
    }
}
