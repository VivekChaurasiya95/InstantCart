package in.swiggy.android.widget.instamart.grid.factory;

import in.swiggy.android.tejas.commons.listing.grid.model.GridCategoryCollectionItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCategoryCollectionSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.widget.grid.dish.first.compose.e0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.builders.MapBuilder;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.android.gridsectionfactory.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f73616a;
    public final in.swiggy.android.widget.instamart.item.kit.dependencies.a b;

    public a(in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar2) {
        aVar.getClass();
        aVar2.getClass();
        this.f73616a = aVar;
        this.b = aVar2;
    }

    @Override // in.swiggy.android.gridsectionfactory.interfaces.a
    public final in.swiggy.android.widget.commons.grid.a a(GridWidgetItem gridWidgetItem, in.swiggy.android.gridsectionfactory.models.a aVar, MapBuilder mapBuilder) {
        gridWidgetItem.getClass();
        if (!(gridWidgetItem instanceof GridCategoryCollectionSection)) {
            return null;
        }
        Object obj = mapBuilder.get("INSTAMART_RECYCLER_ACTION_HANDLER");
        in.swiggy.android.listingkit.handlers.c cVar = obj instanceof in.swiggy.android.listingkit.handlers.c ? (in.swiggy.android.listingkit.handlers.c) obj : null;
        GridCategoryCollectionSection gridCategoryCollectionSection = (GridCategoryCollectionSection) gridWidgetItem;
        List<GridCategoryCollectionItem> info = gridCategoryCollectionSection.getInfo();
        in.swiggy.android.widget.instamart.grid.viewModel.section.a aVar2 = new in.swiggy.android.widget.instamart.grid.viewModel.section.a(info, cVar, aVar.f51718k, this.f73616a, aVar.f51713f, aVar.f51709a, aVar.f51712e, aVar.f51710c, aVar.f51711d, aVar.b.getItemOrdering(), aVar.f51719l, gridCategoryCollectionSection.getViewType(), this.b);
        List<GridCategoryCollectionItem> list = info;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        int i2 = 0;
        for (Object obj2 : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            GridCategoryCollectionItem gridCategoryCollectionItem = (GridCategoryCollectionItem) obj2;
            GridItemOrdering gridItemOrdering = aVar2.f73636j;
            if (gridItemOrdering == null) {
                gridItemOrdering = GridItemOrdering.COLUMN_WISE;
            }
            arrayList.add(new k(gridCategoryCollectionItem, aVar2.f73632f, new e0(13, aVar2, gridCategoryCollectionItem), aVar2.f73630d, aVar2.f73631e, aVar2.f73629c, new in.swiggy.android.widget.instamart.item.kit.b(aVar2.f73634h, aVar2.f73635i, i2, aVar2.f73633g, gridItemOrdering), aVar2.f73637k, aVar2.f73638l, aVar2.f73639m.b));
            i2 = i3;
        }
        aVar2.n.addAll(arrayList);
        return aVar2;
    }
}
