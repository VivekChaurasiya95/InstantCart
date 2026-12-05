package in.swiggy.android.tejas.feature.listing.recentsearch.transformer;

import com.swiggy.gandalf.widgets.v2.RecentSearches;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c recentSearchesTransformer;

    public b(c cVar) {
        this.recentSearchesTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RecentSearches recentSearches = (RecentSearches) obj;
        recentSearches.getClass();
        in.swiggy.android.tejas.feature.listing.recentsearch.model.a aVar = (in.swiggy.android.tejas.feature.listing.recentsearch.model.a) this.recentSearchesTransformer.transform(recentSearches);
        if (aVar != null) {
            return new in.swiggy.android.tejas.feature.listing.recentsearch.model.c(aVar, aVar.a());
        }
        return null;
    }
}
