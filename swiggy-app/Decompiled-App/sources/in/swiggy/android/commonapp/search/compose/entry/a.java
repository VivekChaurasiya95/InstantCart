package in.swiggy.android.commonapp.search.compose.entry;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.search.query.compose.q;
import in.swiggy.android.tejas.feature.listing.searchbar.model.b;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.utils.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.slf4j.helpers.g;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f31383a;
    public final in.swiggy.android.commons.utils.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f31384c;

    public a(IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.a aVar, k kVar) {
        iFeatureFlags.getClass();
        aVar.getClass();
        kVar.getClass();
        this.f31383a = iFeatureFlags;
        this.b = aVar;
        this.f31384c = kVar;
    }

    public final String a(String str, String str2) {
        try {
            String value = this.f31383a.getValue(str);
            return value == null ? str2 : value;
        } catch (Exception e2) {
            w.l("SearchQueryHintPresentationSourceImpl", e2);
            return str2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v3, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final q b() {
        AppType appTypeA;
        b bVar;
        ?? arrayList;
        List tokens;
        String staticPlaceholder;
        String staticPlaceholder2;
        try {
            appTypeA = ((d) this.b).a();
        } catch (Exception e2) {
            w.l("SearchQueryHintPresentationSourceImpl", e2);
            appTypeA = AppType.Swiggy;
        }
        if (appTypeA == AppType.Toing || !Boolean.parseBoolean(a("xp_food_ai_search", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT))) {
            bVar = null;
        } else {
            try {
                bVar = (b) in.swiggy.android.tejas.commons.utils.a.a().a(a("android_food_ai_search_pre_search_placeholder", "{\"initialPlaceHolder\":\"Try\",\"tokens\":[\"'Burger in 20 minutes'\",\"'Eatright'\",\"'Something light to eat'\",\"'Pizza'\",\"'Something spicy'\",\"'Biryani'\",\"'Cake'\",\"'Sweets'\"],\"staticPlaceholder\":\"Try 'Sweets'\"}"), b.class);
                if (bVar == null) {
                    bVar = null;
                } else {
                    List tokens2 = bVar.getTokens();
                    if (tokens2 == null) {
                        tokens2 = EmptyList.f87280a;
                    }
                    if (tokens2.isEmpty() && ((staticPlaceholder2 = bVar.getStaticPlaceholder()) == null || !(!StringsKt.T(staticPlaceholder2)))) {
                        bVar = null;
                    }
                }
            } catch (Exception e3) {
                w.l("SearchQueryHintPresentationSourceImpl", e3);
            }
        }
        appTypeA.getClass();
        int[] iArr = p.f68083a;
        String strA = a(iArr[appTypeA.ordinal()] == 1 ? "search_bar_placeholder_toing" : "search_bar_placeholder_food", iArr[appTypeA.ordinal()] == 1 ? "Search, Order, Repeat" : "Search for dishes & restaurants");
        if (bVar != null && (staticPlaceholder = bVar.getStaticPlaceholder()) != null) {
            String str = StringsKt.T(staticPlaceholder) ? null : staticPlaceholder;
            if (str != null) {
                strA = str;
            }
        }
        try {
            if (bVar != null) {
                tokens = bVar.getTokens();
                if (tokens == null) {
                    tokens = EmptyList.f87280a;
                }
            } else {
                tokens = ((b) in.swiggy.android.tejas.commons.utils.a.a().a(a(iArr[appTypeA.ordinal()] == 1 ? "search_bar_config_toing_v2" : "search_bar_placeholder_food_v2", iArr[appTypeA.ordinal()] == 1 ? "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Burger'\",\"'Pizza'\",\"'Fries'\"]},\"height\":52,\"searchLink\":\"toing://explore?keyboard=true\"}" : "{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Pizza'\",\"'Biryani'\",\"'Cake'\"],\"staticPlaceholder\":\"Search for 'Pizza'\"}"), b.class)).getTokens();
                if (tokens == null) {
                    tokens = EmptyList.f87280a;
                }
            }
            List list = tokens;
            arrayList = new ArrayList(b0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(this.f31384c.d(in.swiggy.android.w.try_string, x.t((String) it.next(), "'", "", false)));
            }
        } catch (Exception e4) {
            w.l("SearchQueryHintPresentationSourceImpl", e4);
            arrayList = EmptyList.f87280a;
        }
        return new q(strA, g.j0((Iterable) arrayList), 28);
    }
}
