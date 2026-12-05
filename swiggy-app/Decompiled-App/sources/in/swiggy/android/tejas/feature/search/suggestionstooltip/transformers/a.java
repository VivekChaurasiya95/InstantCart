package in.swiggy.android.tejas.feature.search.suggestionstooltip.transformers;

import com.swiggy.gandalf.widgets.v2.SearchSuggestionTooltip;
import in.swiggy.android.tejas.commons.transformers.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c searchSuggestionTransformer;

    public a(b bVar) {
        this.searchSuggestionTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SearchSuggestionTooltip searchSuggestionTooltip = (SearchSuggestionTooltip) obj;
        searchSuggestionTooltip.getClass();
        in.swiggy.android.tejas.feature.search.suggestionstooltip.model.a aVar = (in.swiggy.android.tejas.feature.search.suggestionstooltip.model.a) this.searchSuggestionTransformer.transform(searchSuggestionTooltip);
        if (aVar != null) {
            return new in.swiggy.android.tejas.feature.search.suggestionstooltip.model.b(aVar);
        }
        return null;
    }
}
