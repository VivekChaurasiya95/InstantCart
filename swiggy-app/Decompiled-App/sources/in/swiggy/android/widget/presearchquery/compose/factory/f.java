package in.swiggy.android.widget.presearchquery.compose.factory;

import android.content.SharedPreferences;
import androidx.work.impl.model.p;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.instamart.item.component.l0;
import in.swiggy.android.widget.menu.header.compose.a0;
import in.swiggy.android.widget.presearchquery.compose.PreSearchQueryPresentation;
import in.swiggy.android.widget.presearchquery.compose.PreSearchQueryWidgetKind;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {
    /* JADX WARN: Code duplicated, block: B:59:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:73:0x010e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0133  */
    /* JADX WARN: Code duplicated, block: B:79:0x0139  */
    /* JADX WARN: Code duplicated, block: B:81:0x0141  */
    /* JADX WARN: Code duplicated, block: B:82:0x0144  */
    /* JADX WARN: Code duplicated, block: B:83:0x0148  */
    /* JADX WARN: Code duplicated, block: B:85:0x0150  */
    /* JADX WARN: Code duplicated, block: B:88:0x0169 A[Catch: all -> 0x017f, TryCatch #0 {all -> 0x017f, blocks: (B:86:0x0152, B:88:0x0169, B:90:0x016d, B:93:0x0181, B:94:0x0188), top: B:113:0x0152 }] */
    public static c a(ListingCardEntity listingCardEntity, in.swiggy.android.widget.compose.kit.h hVar, k kVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.listingkit.interfaces.k kVar2, Boolean bool, in.swiggy.android.widget.menu.filter.badge.compose.b bVar, Function0 function0, Function0 function1, int i2) {
        PreSearchQueryWidgetKind preSearchQueryWidgetKind;
        PreSearchQueryWidgetKind preSearchQueryWidgetKind2;
        PreSearchQueryPresentation preSearchQueryPresentation;
        PreSearchQueryPresentation preSearchQueryPresentation2;
        boolean z;
        String value;
        String value2;
        Object failure;
        Integer intOrNull;
        Object obj;
        String str = hVar.f69878c;
        SharedPreferences sharedPreferences = kVar.f76206a;
        Boolean bool2 = (i2 & 32) != 0 ? null : bool;
        boolean z2 = (i2 & 64) == 0;
        Function0 hVar2 = (i2 & 128) != 0 ? new defpackage.h(23) : bVar;
        Function0 l0Var = (i2 & 256) != 0 ? new l0(21) : function0;
        Function0 function2 = (i2 & 512) != 0 ? null : function1;
        in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar2 = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.presearchquery.model.b ? (in.swiggy.android.tejas.feature.listing.presearchquery.model.b) listingCardEntity : null;
        if (bVar2 != null) {
            Map map = hVar.f69880e;
            boolean z3 = (StringsKt.T(str) || Intrinsics.e(str, "presearch")) ? false : true;
            if ((z2 || !z3) && (z2 || map.containsKey(q.a(in.swiggy.android.tejas.feature.listing.presearchquery.model.b.class)))) {
                IFeatureFlags iFeatureFlags = kVar.b;
                if (Intrinsics.e(sharedPreferences.getString("pre_search_new_ui_enabled", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "true") && !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) kVar.f76211g).a()) && !bVar2.a().e().isEmpty()) {
                    switch (e.f76194a[bVar2.a().l().ordinal()]) {
                        case 1:
                            preSearchQueryWidgetKind = PreSearchQueryWidgetKind.TRENDING;
                            preSearchQueryWidgetKind2 = preSearchQueryWidgetKind;
                            if (preSearchQueryWidgetKind2 != null) {
                                if (Intrinsics.e(map.get(q.a(in.swiggy.android.tejas.feature.listing.presearchquery.model.b.class)), "VARIANT_V2")) {
                                    preSearchQueryPresentation = PreSearchQueryPresentation.V2;
                                } else {
                                    preSearchQueryPresentation = PreSearchQueryPresentation.V1;
                                }
                                preSearchQueryPresentation2 = preSearchQueryPresentation;
                                if (preSearchQueryPresentation2 != PreSearchQueryPresentation.V2 && hVar.f69886k == BusinessLine.Food && preSearchQueryWidgetKind2 == PreSearchQueryWidgetKind.RECENT && com.facebook.appevents.j.O(iFeatureFlags.getValue("xp_food_ai_search"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                in.swiggy.android.commons.utils.contextservice.b bVar3 = (in.swiggy.android.commons.utils.contextservice.b) kVar.f76207c;
                                int iT = (int) ((bVar3.v().a().b / bVar3.t()) - 32.0f);
                                value = iFeatureFlags.getValue("search_is_recent_search_xp_enabled");
                                if (value == null) {
                                    value2 = iFeatureFlags.getValue("recent_searches_tab_config");
                                    if (value2 == null) {
                                        value2 = "{\"maximumNumberOfLines\": 2, \"maximumItems\": 5}";
                                    }
                                } else if (value.equalsIgnoreCase("true")) {
                                    value2 = iFeatureFlags.getValue("recent_search_config");
                                    if (value2 == null) {
                                        value2 = "{\"maximumNumberOfLines\": 3, \"maximumItems\": 6}";
                                    }
                                } else {
                                    value.equalsIgnoreCase(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                                    value2 = iFeatureFlags.getValue("recent_searches_tab_config");
                                    if (value2 == null) {
                                        value2 = "{\"maximumNumberOfLines\": 2, \"maximumItems\": 5}";
                                    }
                                }
                                try {
                                    kotlin.k kVar3 = Result.b;
                                    JSONObject jSONObject = new JSONObject(value2);
                                    obj = jSONObject.get("maximumNumberOfLines");
                                    Object obj2 = jSONObject.get("maximumItems");
                                    if ((obj instanceof Integer) || !(obj2 instanceof Integer)) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    failure = new i(((Number) obj).intValue(), ((Number) obj2).intValue());
                                    Object iVar = new i(2, 6);
                                    if (failure instanceof Result.Failure) {
                                        failure = iVar;
                                    }
                                    i iVar2 = (i) failure;
                                    String string = sharedPreferences.getString("pre_search_query_length", "15");
                                    return new c(bVar2, preSearchQueryPresentation2, preSearchQueryWidgetKind2, z, new g(iVar2.f76204a, (string == null || (intOrNull = StringsKt.toIntOrNull(string)) == null) ? 15 : intOrNull.intValue(), iT, iVar2.b, new h(kVar, 0), new PreSearchQueryRuntimeFactory$create$1(2, kVar, k.class, "measureQueryWidth", "measureQueryWidth(Ljava/lang/String;Lin/swiggy/android/widget/presearchquery/compose/PreSearchQueryPresentation;)I", 0), new h(kVar, 1), new a0(kVar, 2), bool2), aVar, kVar2, hVar.b == 1, hVar2, hVar.f69877a, function2, l0Var);
                                } catch (Throwable th) {
                                    kotlin.k kVar4 = Result.b;
                                    failure = new Result.Failure(th);
                                }
                            }
                            break;
                        case 2:
                            preSearchQueryWidgetKind = PreSearchQueryWidgetKind.RECENT;
                            preSearchQueryWidgetKind2 = preSearchQueryWidgetKind;
                            if (preSearchQueryWidgetKind2 != null) {
                                if (Intrinsics.e(map.get(q.a(in.swiggy.android.tejas.feature.listing.presearchquery.model.b.class)), "VARIANT_V2")) {
                                    preSearchQueryPresentation = PreSearchQueryPresentation.V2;
                                } else {
                                    preSearchQueryPresentation = PreSearchQueryPresentation.V1;
                                }
                                preSearchQueryPresentation2 = preSearchQueryPresentation;
                                if (preSearchQueryPresentation2 != PreSearchQueryPresentation.V2) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                                in.swiggy.android.commons.utils.contextservice.b bVar4 = (in.swiggy.android.commons.utils.contextservice.b) kVar.f76207c;
                                int iT2 = (int) ((bVar4.v().a().b / bVar4.t()) - 32.0f);
                                value = iFeatureFlags.getValue("search_is_recent_search_xp_enabled");
                                if (value == null) {
                                    value2 = iFeatureFlags.getValue("recent_searches_tab_config");
                                    if (value2 == null) {
                                        value2 = "{\"maximumNumberOfLines\": 2, \"maximumItems\": 5}";
                                    }
                                } else if (value.equalsIgnoreCase("true")) {
                                    value2 = iFeatureFlags.getValue("recent_search_config");
                                    if (value2 == null) {
                                        value2 = "{\"maximumNumberOfLines\": 3, \"maximumItems\": 6}";
                                    }
                                } else {
                                    value.equalsIgnoreCase(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                                    value2 = iFeatureFlags.getValue("recent_searches_tab_config");
                                    if (value2 == null) {
                                        value2 = "{\"maximumNumberOfLines\": 2, \"maximumItems\": 5}";
                                    }
                                }
                                kotlin.k kVar5 = Result.b;
                                JSONObject jSONObject2 = new JSONObject(value2);
                                obj = jSONObject2.get("maximumNumberOfLines");
                                Object obj3 = jSONObject2.get("maximumItems");
                                if (obj instanceof Integer) {
                                    break;
                                }
                                throw new IllegalStateException("Check failed.");
                            }
                            break;
                        case 3:
                            preSearchQueryWidgetKind = PreSearchQueryWidgetKind.FREQUENT;
                            preSearchQueryWidgetKind2 = preSearchQueryWidgetKind;
                            if (preSearchQueryWidgetKind2 != null) {
                                if (Intrinsics.e(map.get(q.a(in.swiggy.android.tejas.feature.listing.presearchquery.model.b.class)), "VARIANT_V2")) {
                                    preSearchQueryPresentation = PreSearchQueryPresentation.V2;
                                } else {
                                    preSearchQueryPresentation = PreSearchQueryPresentation.V1;
                                }
                                preSearchQueryPresentation2 = preSearchQueryPresentation;
                                if (preSearchQueryPresentation2 != PreSearchQueryPresentation.V2) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                                in.swiggy.android.commons.utils.contextservice.b bVar5 = (in.swiggy.android.commons.utils.contextservice.b) kVar.f76207c;
                                int iT3 = (int) ((bVar5.v().a().b / bVar5.t()) - 32.0f);
                                value = iFeatureFlags.getValue("search_is_recent_search_xp_enabled");
                                if (value == null) {
                                    value2 = iFeatureFlags.getValue("recent_searches_tab_config");
                                    if (value2 == null) {
                                        value2 = "{\"maximumNumberOfLines\": 2, \"maximumItems\": 5}";
                                    }
                                } else if (value.equalsIgnoreCase("true")) {
                                    value2 = iFeatureFlags.getValue("recent_search_config");
                                    if (value2 == null) {
                                        value2 = "{\"maximumNumberOfLines\": 3, \"maximumItems\": 6}";
                                    }
                                } else {
                                    value.equalsIgnoreCase(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                                    value2 = iFeatureFlags.getValue("recent_searches_tab_config");
                                    if (value2 == null) {
                                        value2 = "{\"maximumNumberOfLines\": 2, \"maximumItems\": 5}";
                                    }
                                }
                                kotlin.k kVar6 = Result.b;
                                JSONObject jSONObject3 = new JSONObject(value2);
                                obj = jSONObject3.get("maximumNumberOfLines");
                                Object obj4 = jSONObject3.get("maximumItems");
                                if (obj instanceof Integer) {
                                    break;
                                }
                                throw new IllegalStateException("Check failed.");
                            }
                            break;
                        case 4:
                        case 5:
                            preSearchQueryWidgetKind = PreSearchQueryWidgetKind.IDEAS_FOR_YOU;
                            preSearchQueryWidgetKind2 = preSearchQueryWidgetKind;
                            if (preSearchQueryWidgetKind2 != null) {
                                if (Intrinsics.e(map.get(q.a(in.swiggy.android.tejas.feature.listing.presearchquery.model.b.class)), "VARIANT_V2")) {
                                    preSearchQueryPresentation = PreSearchQueryPresentation.V2;
                                } else {
                                    preSearchQueryPresentation = PreSearchQueryPresentation.V1;
                                }
                                preSearchQueryPresentation2 = preSearchQueryPresentation;
                                if (preSearchQueryPresentation2 != PreSearchQueryPresentation.V2) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                                in.swiggy.android.commons.utils.contextservice.b bVar6 = (in.swiggy.android.commons.utils.contextservice.b) kVar.f76207c;
                                int iT4 = (int) ((bVar6.v().a().b / bVar6.t()) - 32.0f);
                                value = iFeatureFlags.getValue("search_is_recent_search_xp_enabled");
                                if (value == null) {
                                    value2 = iFeatureFlags.getValue("recent_searches_tab_config");
                                    if (value2 == null) {
                                        value2 = "{\"maximumNumberOfLines\": 2, \"maximumItems\": 5}";
                                    }
                                } else if (value.equalsIgnoreCase("true")) {
                                    value2 = iFeatureFlags.getValue("recent_search_config");
                                    if (value2 == null) {
                                        value2 = "{\"maximumNumberOfLines\": 3, \"maximumItems\": 6}";
                                    }
                                } else {
                                    value.equalsIgnoreCase(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                                    value2 = iFeatureFlags.getValue("recent_searches_tab_config");
                                    if (value2 == null) {
                                        value2 = "{\"maximumNumberOfLines\": 2, \"maximumItems\": 5}";
                                    }
                                }
                                kotlin.k kVar7 = Result.b;
                                JSONObject jSONObject4 = new JSONObject(value2);
                                obj = jSONObject4.get("maximumNumberOfLines");
                                Object obj5 = jSONObject4.get("maximumItems");
                                if (obj instanceof Integer) {
                                    break;
                                }
                                throw new IllegalStateException("Check failed.");
                            }
                            break;
                        case 6:
                        case 7:
                        case 8:
                            preSearchQueryWidgetKind2 = null;
                            if (preSearchQueryWidgetKind2 != null) {
                                if (Intrinsics.e(map.get(q.a(in.swiggy.android.tejas.feature.listing.presearchquery.model.b.class)), "VARIANT_V2")) {
                                    preSearchQueryPresentation = PreSearchQueryPresentation.V2;
                                } else {
                                    preSearchQueryPresentation = PreSearchQueryPresentation.V1;
                                }
                                preSearchQueryPresentation2 = preSearchQueryPresentation;
                                if (preSearchQueryPresentation2 != PreSearchQueryPresentation.V2) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                                in.swiggy.android.commons.utils.contextservice.b bVar7 = (in.swiggy.android.commons.utils.contextservice.b) kVar.f76207c;
                                int iT5 = (int) ((bVar7.v().a().b / bVar7.t()) - 32.0f);
                                value = iFeatureFlags.getValue("search_is_recent_search_xp_enabled");
                                if (value == null) {
                                    value2 = iFeatureFlags.getValue("recent_searches_tab_config");
                                    if (value2 == null) {
                                        value2 = "{\"maximumNumberOfLines\": 2, \"maximumItems\": 5}";
                                    }
                                } else if (value.equalsIgnoreCase("true")) {
                                    value2 = iFeatureFlags.getValue("recent_search_config");
                                    if (value2 == null) {
                                        value2 = "{\"maximumNumberOfLines\": 3, \"maximumItems\": 6}";
                                    }
                                } else {
                                    value.equalsIgnoreCase(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                                    value2 = iFeatureFlags.getValue("recent_searches_tab_config");
                                    if (value2 == null) {
                                        value2 = "{\"maximumNumberOfLines\": 2, \"maximumItems\": 5}";
                                    }
                                }
                                kotlin.k kVar8 = Result.b;
                                JSONObject jSONObject5 = new JSONObject(value2);
                                obj = jSONObject5.get("maximumNumberOfLines");
                                Object obj6 = jSONObject5.get("maximumItems");
                                if (obj instanceof Integer) {
                                    break;
                                }
                                throw new IllegalStateException("Check failed.");
                            }
                            break;
                        default:
                            p.j();
                            return null;
                    }
                }
            }
        }
        return null;
    }
}
