package in.swiggy.android.tejas.commons.feature.events.grid.model;

import in.swiggy.android.tejas.commons.container.model.ContainerBackground;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000fHÆ\u0003J]\u0010$\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/events/grid/model/ContainerWithElementsV2;", "", "entityTile", "Ljava/util/ArrayList;", "Lin/swiggy/android/tejas/commons/events/grid/model/EntityTileListingCardEntity;", "Lkotlin/collections/ArrayList;", "layout", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", "overlay", "Lin/swiggy/android/tejas/commons/container/model/ContainerBackground;", "columnConfig", "Lin/swiggy/android/tejas/commons/feature/events/grid/model/ColumnConfigV2;", "gestureConfig", "Lin/swiggy/android/tejas/commons/feature/events/grid/model/GestureConfigV2;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Ljava/util/ArrayList;Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;Lin/swiggy/android/tejas/commons/container/model/ContainerBackground;Lin/swiggy/android/tejas/commons/feature/events/grid/model/ColumnConfigV2;Lin/swiggy/android/tejas/commons/feature/events/grid/model/GestureConfigV2;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getEntityTile", "()Ljava/util/ArrayList;", "getLayout", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", "getOverlay", "()Lin/swiggy/android/tejas/commons/container/model/ContainerBackground;", "getColumnConfig", "()Lin/swiggy/android/tejas/commons/feature/events/grid/model/ColumnConfigV2;", "getGestureConfig", "()Lin/swiggy/android/tejas/commons/feature/events/grid/model/GestureConfigV2;", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ContainerWithElementsV2 {
    private final AnalyticsData analyticsData;
    private final ColumnConfigV2 columnConfig;

    @NotNull
    private final ArrayList<EntityTileListingCardEntity> entityTile;
    private final GestureConfigV2 gestureConfig;

    @NotNull
    private final GridLayout layout;
    private final ContainerBackground overlay;

    public ContainerWithElementsV2(@NotNull ArrayList<EntityTileListingCardEntity> arrayList, @NotNull GridLayout gridLayout, ContainerBackground containerBackground, ColumnConfigV2 columnConfigV2, GestureConfigV2 gestureConfigV2, AnalyticsData analyticsData) {
        arrayList.getClass();
        gridLayout.getClass();
        this.entityTile = arrayList;
        this.layout = gridLayout;
        this.overlay = containerBackground;
        this.columnConfig = columnConfigV2;
        this.gestureConfig = gestureConfigV2;
        this.analyticsData = analyticsData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContainerWithElementsV2 copy$default(ContainerWithElementsV2 containerWithElementsV2, ArrayList arrayList, GridLayout gridLayout, ContainerBackground containerBackground, ColumnConfigV2 columnConfigV2, GestureConfigV2 gestureConfigV2, AnalyticsData analyticsData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            arrayList = containerWithElementsV2.entityTile;
        }
        if ((i2 & 2) != 0) {
            gridLayout = containerWithElementsV2.layout;
        }
        if ((i2 & 4) != 0) {
            containerBackground = containerWithElementsV2.overlay;
        }
        if ((i2 & 8) != 0) {
            columnConfigV2 = containerWithElementsV2.columnConfig;
        }
        if ((i2 & 16) != 0) {
            gestureConfigV2 = containerWithElementsV2.gestureConfig;
        }
        if ((i2 & 32) != 0) {
            analyticsData = containerWithElementsV2.analyticsData;
        }
        GestureConfigV2 gestureConfigV3 = gestureConfigV2;
        AnalyticsData analyticsData2 = analyticsData;
        return containerWithElementsV2.copy(arrayList, gridLayout, containerBackground, columnConfigV2, gestureConfigV3, analyticsData2);
    }

    @NotNull
    public final ArrayList<EntityTileListingCardEntity> component1() {
        return this.entityTile;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GridLayout getLayout() {
        return this.layout;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContainerBackground getOverlay() {
        return this.overlay;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ColumnConfigV2 getColumnConfig() {
        return this.columnConfig;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GestureConfigV2 getGestureConfig() {
        return this.gestureConfig;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    @NotNull
    public final ContainerWithElementsV2 copy(@NotNull ArrayList<EntityTileListingCardEntity> entityTile, @NotNull GridLayout layout, ContainerBackground overlay, ColumnConfigV2 columnConfig, GestureConfigV2 gestureConfig, AnalyticsData analyticsData) {
        entityTile.getClass();
        layout.getClass();
        return new ContainerWithElementsV2(entityTile, layout, overlay, columnConfig, gestureConfig, analyticsData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContainerWithElementsV2)) {
            return false;
        }
        ContainerWithElementsV2 containerWithElementsV2 = (ContainerWithElementsV2) other;
        return Intrinsics.e(this.entityTile, containerWithElementsV2.entityTile) && Intrinsics.e(this.layout, containerWithElementsV2.layout) && Intrinsics.e(this.overlay, containerWithElementsV2.overlay) && Intrinsics.e(this.columnConfig, containerWithElementsV2.columnConfig) && Intrinsics.e(this.gestureConfig, containerWithElementsV2.gestureConfig) && Intrinsics.e(this.analyticsData, containerWithElementsV2.analyticsData);
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    public final ColumnConfigV2 getColumnConfig() {
        return this.columnConfig;
    }

    @NotNull
    public final ArrayList<EntityTileListingCardEntity> getEntityTile() {
        return this.entityTile;
    }

    public final GestureConfigV2 getGestureConfig() {
        return this.gestureConfig;
    }

    @NotNull
    public final GridLayout getLayout() {
        return this.layout;
    }

    public final ContainerBackground getOverlay() {
        return this.overlay;
    }

    public int hashCode() {
        int iHashCode = (this.layout.hashCode() + (this.entityTile.hashCode() * 31)) * 31;
        ContainerBackground containerBackground = this.overlay;
        int iHashCode2 = (iHashCode + (containerBackground == null ? 0 : containerBackground.hashCode())) * 31;
        ColumnConfigV2 columnConfigV2 = this.columnConfig;
        int iHashCode3 = (iHashCode2 + (columnConfigV2 == null ? 0 : columnConfigV2.hashCode())) * 31;
        GestureConfigV2 gestureConfigV2 = this.gestureConfig;
        int iHashCode4 = (iHashCode3 + (gestureConfigV2 == null ? 0 : gestureConfigV2.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return iHashCode4 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ContainerWithElementsV2(entityTile=" + this.entityTile + ", layout=" + this.layout + ", overlay=" + this.overlay + ", columnConfig=" + this.columnConfig + ", gestureConfig=" + this.gestureConfig + ", analyticsData=" + this.analyticsData + ")";
    }
}
