package in.swiggy.android.tejas.commons.feature.events.grid.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J/\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0012HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/events/grid/model/GridEntityTile;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridWidgetItem;", "entityTiles", "", "Lin/swiggy/android/tejas/commons/events/grid/model/EntityTileListingCardEntity;", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getEntityTiles", "()Ljava/util/List;", "getStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getItemsCount", "", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridEntityTile extends GridWidgetItem {
    private final AnalyticsData analyticsData;

    @NotNull
    private final List<EntityTileListingCardEntity> entityTiles;

    @NotNull
    private final FavouriteItemStyle style;

    public GridEntityTile(@NotNull List<EntityTileListingCardEntity> list, @NotNull FavouriteItemStyle favouriteItemStyle, AnalyticsData analyticsData) {
        list.getClass();
        favouriteItemStyle.getClass();
        this.entityTiles = list;
        this.style = favouriteItemStyle;
        this.analyticsData = analyticsData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GridEntityTile copy$default(GridEntityTile gridEntityTile, List list, FavouriteItemStyle favouriteItemStyle, AnalyticsData analyticsData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = gridEntityTile.entityTiles;
        }
        if ((i2 & 2) != 0) {
            favouriteItemStyle = gridEntityTile.style;
        }
        if ((i2 & 4) != 0) {
            analyticsData = gridEntityTile.analyticsData;
        }
        return gridEntityTile.copy(list, favouriteItemStyle, analyticsData);
    }

    @NotNull
    public final List<EntityTileListingCardEntity> component1() {
        return this.entityTiles;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FavouriteItemStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    @NotNull
    public final GridEntityTile copy(@NotNull List<EntityTileListingCardEntity> entityTiles, @NotNull FavouriteItemStyle style, AnalyticsData analyticsData) {
        entityTiles.getClass();
        style.getClass();
        return new GridEntityTile(entityTiles, style, analyticsData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridEntityTile)) {
            return false;
        }
        GridEntityTile gridEntityTile = (GridEntityTile) other;
        return Intrinsics.e(this.entityTiles, gridEntityTile.entityTiles) && Intrinsics.e(this.style, gridEntityTile.style) && Intrinsics.e(this.analyticsData, gridEntityTile.analyticsData);
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    @NotNull
    public final List<EntityTileListingCardEntity> getEntityTiles() {
        return this.entityTiles;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public int getItemsCount() {
        return this.entityTiles.size();
    }

    @NotNull
    public final FavouriteItemStyle getStyle() {
        return this.style;
    }

    public int hashCode() {
        int iHashCode = (this.style.hashCode() + (this.entityTiles.hashCode() * 31)) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode());
    }

    @NotNull
    public String toString() {
        List<EntityTileListingCardEntity> list = this.entityTiles;
        FavouriteItemStyle favouriteItemStyle = this.style;
        AnalyticsData analyticsData = this.analyticsData;
        StringBuilder sb = new StringBuilder("GridEntityTile(entityTiles=");
        sb.append(list);
        sb.append(", style=");
        sb.append(favouriteItemStyle);
        sb.append(", analyticsData=");
        return x0.m(sb, analyticsData, ")");
    }
}
