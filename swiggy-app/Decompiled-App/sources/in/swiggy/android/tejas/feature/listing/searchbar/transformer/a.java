package in.swiggy.android.tejas.feature.listing.searchbar.transformer;

import com.swiggy.gandalf.widgets.v2.SearchBar;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarEntity;
import in.swiggy.android.tejas.commons.transformers.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final b searchBarItemTransformer;

    public a(b bVar) {
        this.searchBarItemTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final SearchBarEntity transform(SearchBar searchBar) {
        searchBar.getClass();
        return new SearchBarEntity(this.searchBarItemTransformer.transform(searchBar), null, 2, null);
    }
}
