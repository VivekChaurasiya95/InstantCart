package in.swiggy.android.tejas.feature.listing.mastheadsearch.transformer;

import com.swiggy.gandalf.widgets.v2.GridWidget;
import com.swiggy.gandalf.widgets.v2.MastheadSearch;
import com.swiggy.gandalf.widgets.v2.NavBarConfig;
import com.swiggy.gandalf.widgets.v2.SearchBar;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.e0;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gridEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c searchBarEntityTransformer;

    public a(e0 e0Var, in.swiggy.android.tejas.feature.listing.searchbar.transformer.a aVar) {
        this.gridEntityTransformer = e0Var;
        this.searchBarEntityTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        List list;
        MastheadSearch mastheadSearch = (MastheadSearch) obj;
        mastheadSearch.getClass();
        GridWidget widget = mastheadSearch.getWidget();
        GridEntity gridEntity = (widget == null || (list = (List) this.gridEntityTransformer.transform(widget)) == null) ? null : (GridEntity) CollectionsKt.firstOrNull(list);
        in.swiggy.android.tejas.commons.transformers.c cVar = this.searchBarEntityTransformer;
        SearchBar search_bar = mastheadSearch.getSearch_bar();
        if (search_bar == null) {
            search_bar = new SearchBar(null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 127, null);
        }
        SearchBarEntity searchBarEntity = (SearchBarEntity) cVar.transform(search_bar);
        if (gridEntity == null) {
            return null;
        }
        NavBarConfig nav_bar_config = mastheadSearch.getNav_bar_config();
        if (nav_bar_config == null) {
            nav_bar_config = new NavBarConfig(null, null, 3, null);
        }
        return new in.swiggy.android.tejas.feature.listing.mastheadsearch.model.b(new in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c(gridEntity, searchBarEntity, nav_bar_config), gridEntity.getWidgetId());
    }
}
