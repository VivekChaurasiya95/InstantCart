package in.swiggy.android.transformersPlugin.feature.events.grid.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Style;
import com.swiggy.presentation.dinersone.v1.EntityTile;
import com.swiggy.presentation.dinersone.v1.EntityTileList;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.feature.events.grid.model.GridEntityTile;
import in.swiggy.android.tejas.commons.feature.home.grid.transformers.favourites.WidgetV2StyleTransformer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.accounts.order.b f67922a;
    public final WidgetV2StyleTransformer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.transformers.c f67923c;

    public c(in.swiggy.android.accounts.order.b bVar, WidgetV2StyleTransformer widgetV2StyleTransformer, in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.f67922a = bVar;
        this.b = widgetV2StyleTransformer;
        this.f67923c = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        EntityTileList entityTileList = (EntityTileList) obj;
        entityTileList.getClass();
        if (entityTileList.equals(new EntityTileList(null, null, null, null, 15, null))) {
            return null;
        }
        List<EntityTile> entity_tiles = entityTileList.getEntity_tiles();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = entity_tiles.iterator();
        while (it.hasNext()) {
            EntityTileListingCardEntity entityTileListingCardEntity = (EntityTileListingCardEntity) this.f67922a.transform((EntityTile) it.next());
            if (entityTileListingCardEntity != null) {
                arrayList.add(entityTileListingCardEntity);
            }
        }
        Style style = entityTileList.getStyle();
        if (style == null) {
            style = new Style(null, null, null, null, null, 31, null);
        }
        FavouriteItemStyle favouriteItemStyle = (FavouriteItemStyle) this.b.transform((Object) style);
        if (favouriteItemStyle == null) {
            return null;
        }
        Analytics analytics_info = entityTileList.getAnalytics_info();
        if (analytics_info == null) {
            analytics_info = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new GridEntityTile(arrayList, favouriteItemStyle, (AnalyticsData) this.f67923c.transform(analytics_info));
    }
}
