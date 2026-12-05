package in.swiggy.android.tejas.feature.listing.presearchquery.transformer;

import com.swiggy.gandalf.widgets.v2.SearchQueryList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c transformer;

    public b(c cVar) {
        this.transformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SearchQueryList searchQueryList = (SearchQueryList) obj;
        searchQueryList.getClass();
        in.swiggy.android.tejas.feature.listing.presearchquery.model.a aVar = (in.swiggy.android.tejas.feature.listing.presearchquery.model.a) this.transformer.transform(searchQueryList);
        if (aVar != null) {
            return new in.swiggy.android.tejas.feature.listing.presearchquery.model.b(aVar, aVar.d());
        }
        return null;
    }
}
