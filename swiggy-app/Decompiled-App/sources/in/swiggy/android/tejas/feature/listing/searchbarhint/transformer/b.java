package in.swiggy.android.tejas.feature.listing.searchbarhint.transformer;

import com.swiggy.gandalf.widgets.v2.SearchBarSuggestions;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c searchBarHintDataTransformer;

    public b(a aVar) {
        this.searchBarHintDataTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SearchBarSuggestions searchBarSuggestions = (SearchBarSuggestions) obj;
        searchBarSuggestions.getClass();
        in.swiggy.android.tejas.feature.listing.searchbarhint.model.b bVar = (in.swiggy.android.tejas.feature.listing.searchbarhint.model.b) this.searchBarHintDataTransformer.transform(searchBarSuggestions);
        if (bVar != null) {
            return new in.swiggy.android.tejas.feature.listing.searchbarhint.model.c(bVar);
        }
        return null;
    }
}
