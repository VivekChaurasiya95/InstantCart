package in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JA\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarInfo;", "data", "widgetId", "", "layoutOrientation", "Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarItemsOrientation;", "bottomBarVariant", "Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarVariant;", "containerStyle", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarInfo;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarItemsOrientation;Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarVariant;Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarInfo;", "getWidgetId", "()Ljava/lang/String;", "getLayoutOrientation", "()Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarItemsOrientation;", "getBottomBarVariant", "()Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarVariant;", "getContainerStyle", "()Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BottomBarEntity extends ListingCardEntity<BottomBarInfo> {
    private final BottomBarVariant bottomBarVariant;
    private final ContainerStyleV2 containerStyle;

    @NotNull
    private final BottomBarInfo data;
    private final BottomBarItemsOrientation layoutOrientation;

    @NotNull
    private final String widgetId;

    public /* synthetic */ BottomBarEntity(BottomBarInfo bottomBarInfo, String str, BottomBarItemsOrientation bottomBarItemsOrientation, BottomBarVariant bottomBarVariant, ContainerStyleV2 containerStyleV2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bottomBarInfo, (i2 & 2) != 0 ? "null" : str, (i2 & 4) != 0 ? BottomBarItemsOrientation.INVALID : bottomBarItemsOrientation, (i2 & 8) != 0 ? BottomBarVariant.INVALID : bottomBarVariant, (i2 & 16) != 0 ? null : containerStyleV2);
    }

    public static /* synthetic */ BottomBarEntity copy$default(BottomBarEntity bottomBarEntity, BottomBarInfo bottomBarInfo, String str, BottomBarItemsOrientation bottomBarItemsOrientation, BottomBarVariant bottomBarVariant, ContainerStyleV2 containerStyleV2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bottomBarInfo = bottomBarEntity.data;
        }
        if ((i2 & 2) != 0) {
            str = bottomBarEntity.widgetId;
        }
        if ((i2 & 4) != 0) {
            bottomBarItemsOrientation = bottomBarEntity.layoutOrientation;
        }
        if ((i2 & 8) != 0) {
            bottomBarVariant = bottomBarEntity.bottomBarVariant;
        }
        if ((i2 & 16) != 0) {
            containerStyleV2 = bottomBarEntity.containerStyle;
        }
        ContainerStyleV2 containerStyleV3 = containerStyleV2;
        BottomBarItemsOrientation bottomBarItemsOrientation2 = bottomBarItemsOrientation;
        return bottomBarEntity.copy(bottomBarInfo, str, bottomBarItemsOrientation2, bottomBarVariant, containerStyleV3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BottomBarInfo getData() {
        return this.data;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BottomBarItemsOrientation getLayoutOrientation() {
        return this.layoutOrientation;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BottomBarVariant getBottomBarVariant() {
        return this.bottomBarVariant;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ContainerStyleV2 getContainerStyle() {
        return this.containerStyle;
    }

    @NotNull
    public final BottomBarEntity copy(@NotNull BottomBarInfo data, @NotNull String widgetId, BottomBarItemsOrientation layoutOrientation, BottomBarVariant bottomBarVariant, ContainerStyleV2 containerStyle) {
        data.getClass();
        widgetId.getClass();
        return new BottomBarEntity(data, widgetId, layoutOrientation, bottomBarVariant, containerStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomBarEntity)) {
            return false;
        }
        BottomBarEntity bottomBarEntity = (BottomBarEntity) other;
        return Intrinsics.e(this.data, bottomBarEntity.data) && Intrinsics.e(this.widgetId, bottomBarEntity.widgetId) && this.layoutOrientation == bottomBarEntity.layoutOrientation && this.bottomBarVariant == bottomBarEntity.bottomBarVariant && Intrinsics.e(this.containerStyle, bottomBarEntity.containerStyle);
    }

    public final BottomBarVariant getBottomBarVariant() {
        return this.bottomBarVariant;
    }

    public final ContainerStyleV2 getContainerStyle() {
        return this.containerStyle;
    }

    public final BottomBarItemsOrientation getLayoutOrientation() {
        return this.layoutOrientation;
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    public int hashCode() {
        int iB = w.b(this.data.hashCode() * 31, 31, this.widgetId);
        BottomBarItemsOrientation bottomBarItemsOrientation = this.layoutOrientation;
        int iHashCode = (iB + (bottomBarItemsOrientation == null ? 0 : bottomBarItemsOrientation.hashCode())) * 31;
        BottomBarVariant bottomBarVariant = this.bottomBarVariant;
        int iHashCode2 = (iHashCode + (bottomBarVariant == null ? 0 : bottomBarVariant.hashCode())) * 31;
        ContainerStyleV2 containerStyleV2 = this.containerStyle;
        return iHashCode2 + (containerStyleV2 != null ? containerStyleV2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BottomBarEntity(data=" + this.data + ", widgetId=" + this.widgetId + ", layoutOrientation=" + this.layoutOrientation + ", bottomBarVariant=" + this.bottomBarVariant + ", containerStyle=" + this.containerStyle + ")";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public BottomBarInfo getData() {
        return this.data;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomBarEntity(@NotNull BottomBarInfo bottomBarInfo, @NotNull String str, BottomBarItemsOrientation bottomBarItemsOrientation, BottomBarVariant bottomBarVariant, ContainerStyleV2 containerStyleV2) {
        super(null, null, false, null, 15, null);
        bottomBarInfo.getClass();
        str.getClass();
        this.data = bottomBarInfo;
        this.widgetId = str;
        this.layoutOrientation = bottomBarItemsOrientation;
        this.bottomBarVariant = bottomBarVariant;
        this.containerStyle = containerStyleV2;
    }
}
