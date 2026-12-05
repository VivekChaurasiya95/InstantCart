package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.GlobalAutoSuggestion;
import com.swiggy.gandalf.widgets.v2.GlobalAutoSuggestionList;
import com.swiggy.gandalf.widgets.v2.Style;
import in.swiggy.android.tejas.commons.feature.home.grid.transformers.favourites.WidgetV2StyleTransformer;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class n implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c globalSearchSuggestionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c styleTransformer;

    public n(in.swiggy.android.tejas.feature.search.suggestions.transformers.c cVar, WidgetV2StyleTransformer widgetV2StyleTransformer) {
        this.globalSearchSuggestionTransformer = cVar;
        this.styleTransformer = widgetV2StyleTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.feature.listing.grid.a transform(GlobalAutoSuggestionList globalAutoSuggestionList) {
        globalAutoSuggestionList.getClass();
        if (!globalAutoSuggestionList.equals(new GlobalAutoSuggestionList(null, null, null, 7, null))) {
            List<GlobalAutoSuggestion> suggestion_list = globalAutoSuggestionList.getSuggestion_list();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = suggestion_list.iterator();
            while (it.hasNext()) {
                in.swiggy.android.tejas.feature.search.suggestions.model.b bVar = (in.swiggy.android.tejas.feature.search.suggestions.model.b) this.globalSearchSuggestionTransformer.transform((GlobalAutoSuggestion) it.next());
                if (bVar != null) {
                    arrayList.add(bVar);
                }
            }
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new in.swiggy.android.tejas.feature.search.suggestions.model.f(in.swiggy.android.tejas.feature.search.suggestions.model.b.a((in.swiggy.android.tejas.feature.search.suggestions.model.b) it2.next()), null, 6));
            }
            if (!arrayList2.isEmpty()) {
                in.swiggy.android.tejas.commons.transformers.c cVar = this.styleTransformer;
                Style style = globalAutoSuggestionList.getStyle();
                if (style == null) {
                    style = new Style(null, null, null, null, null, 31, null);
                }
                FavouriteItemStyle favouriteItemStyle = (FavouriteItemStyle) cVar.transform(style);
                if (favouriteItemStyle != null) {
                    return new in.swiggy.android.tejas.feature.listing.grid.a(arrayList2, favouriteItemStyle);
                }
            }
        }
        return null;
    }
}
