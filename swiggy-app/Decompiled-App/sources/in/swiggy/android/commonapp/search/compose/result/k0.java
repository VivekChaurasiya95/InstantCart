package in.swiggy.android.commonapp.search.compose.result;

import in.swiggy.android.compose.screen.host.eh;
import in.swiggy.android.compose.search.core.SearchSubmitSource;
import in.swiggy.android.compose.search.result.filters.SearchResultFacetType;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k0 {
    public static final LinkedHashMap a(String str) {
        SearchResultFacetType searchResultFacetType;
        try {
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            com.facebook.appevents.j.V(kotlin.jvm.internal.t.f87459a);
            Map map = (Map) aVar.b(str, com.facebook.appevents.j.d(z1.f88597a, com.facebook.appevents.j.c(Facet.INSTANCE.serializer())));
            if (map.isEmpty()) {
                map = null;
            }
            if (map != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.o0.a(map.size()));
                for (Object obj : map.entrySet()) {
                    Object key = ((Map.Entry) obj).getKey();
                    List<Facet> list = (List) ((Map.Entry) obj).getValue();
                    ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
                    for (Facet facet : list) {
                        String id = facet.getId();
                        String value = facet.getValue();
                        String title = facet.getTitle();
                        String operator = facet.getOperator();
                        String subtitle = facet.getSubtitle();
                        boolean selected = facet.getSelected();
                        boolean openFilter = facet.getOpenFilter();
                        int i2 = j0.b[facet.getFacetType().ordinal()];
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            try {
                                searchResultFacetType = SearchResultFacetType.Quick;
                            } catch (Exception unused) {
                                return null;
                            }
                            return null;
                        }
                        searchResultFacetType = SearchResultFacetType.Fixed;
                        arrayList.add(new in.swiggy.android.compose.search.result.filters.a0(id, value, title, operator, subtitle, selected, openFilter, searchResultFacetType, facet.getIcon(), facet.getSelectedIcon(), facet.getRanking()));
                    }
                    linkedHashMap.put(key, arrayList);
                }
                return linkedHashMap;
            }
        } catch (Exception unused2) {
        }
        return null;
    }

    public static final Map b(String str) {
        try {
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            com.facebook.appevents.j.V(kotlin.jvm.internal.t.f87459a);
            Map map = (Map) aVar.b(str, com.facebook.appevents.j.d(z1.f88597a, com.facebook.appevents.j.c(eh.Companion.serializer())));
            if (map.isEmpty()) {
                return null;
            }
            return map;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final String c(SearchSubmitSource searchSubmitSource) {
        switch (j0.f31574a[searchSubmitSource.ordinal()]) {
            case 1:
                return "SUGGESTION";
            case 2:
                return "ENTER";
            case 3:
                return "STORED_SEARCH";
            case 4:
                return "TRENDING_SEARCH";
            case 5:
                return "FREQUENT_SEARCH";
            case 6:
                return "VOICE_SEARCH";
            case 7:
                return "DEEPLINK";
            default:
                androidx.work.impl.model.p.j();
                return null;
        }
    }

    public static final in.swiggy.android.compose.search.result.z d(MarketPlaces marketPlaces) {
        return new in.swiggy.android.compose.search.result.z(marketPlaces.getMarketplace().getMarketplaceId(), marketPlaces.getMarketplace().getBusinessLineId());
    }
}
