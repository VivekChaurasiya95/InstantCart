package in.swiggy.android.tejas.commons.feature.dineout.offers.model;

import in.swiggy.android.tejas.commons.listing.cta.model.ToolTipInfoEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JC\u0010\u001c\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006$"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/TabsOfferInfo;", "", "offersTab", "", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OffersTab;", "tabEntity", "Lin/swiggy/android/tejas/commons/listing/navigation/model/TabEntity;", "tooltip", "Lin/swiggy/android/tejas/commons/listing/cta/model/ToolTipInfoEntity;", "cornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "tabsCornerRadius", "<init>", "(Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/navigation/model/TabEntity;Lin/swiggy/android/tejas/commons/listing/cta/model/ToolTipInfoEntity;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;)V", "getOffersTab", "()Ljava/util/List;", "getTabEntity", "()Lin/swiggy/android/tejas/commons/listing/navigation/model/TabEntity;", "getTooltip", "()Lin/swiggy/android/tejas/commons/listing/cta/model/ToolTipInfoEntity;", "getCornerRadius", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "getTabsCornerRadius", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TabsOfferInfo {

    @NotNull
    private final CornerRadius cornerRadius;

    @NotNull
    private final List<OffersTab> offersTab;

    @NotNull
    private final TabEntity tabEntity;

    @NotNull
    private final CornerRadius tabsCornerRadius;
    private final ToolTipInfoEntity tooltip;

    public TabsOfferInfo(@NotNull List<OffersTab> list, @NotNull TabEntity tabEntity, ToolTipInfoEntity toolTipInfoEntity, @NotNull CornerRadius cornerRadius, @NotNull CornerRadius cornerRadius2) {
        list.getClass();
        tabEntity.getClass();
        cornerRadius.getClass();
        cornerRadius2.getClass();
        this.offersTab = list;
        this.tabEntity = tabEntity;
        this.tooltip = toolTipInfoEntity;
        this.cornerRadius = cornerRadius;
        this.tabsCornerRadius = cornerRadius2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TabsOfferInfo copy$default(TabsOfferInfo tabsOfferInfo, List list, TabEntity tabEntity, ToolTipInfoEntity toolTipInfoEntity, CornerRadius cornerRadius, CornerRadius cornerRadius2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = tabsOfferInfo.offersTab;
        }
        if ((i2 & 2) != 0) {
            tabEntity = tabsOfferInfo.tabEntity;
        }
        if ((i2 & 4) != 0) {
            toolTipInfoEntity = tabsOfferInfo.tooltip;
        }
        if ((i2 & 8) != 0) {
            cornerRadius = tabsOfferInfo.cornerRadius;
        }
        if ((i2 & 16) != 0) {
            cornerRadius2 = tabsOfferInfo.tabsCornerRadius;
        }
        CornerRadius cornerRadius3 = cornerRadius2;
        ToolTipInfoEntity toolTipInfoEntity2 = toolTipInfoEntity;
        return tabsOfferInfo.copy(list, tabEntity, toolTipInfoEntity2, cornerRadius, cornerRadius3);
    }

    @NotNull
    public final List<OffersTab> component1() {
        return this.offersTab;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TabEntity getTabEntity() {
        return this.tabEntity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ToolTipInfoEntity getTooltip() {
        return this.tooltip;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CornerRadius getTabsCornerRadius() {
        return this.tabsCornerRadius;
    }

    @NotNull
    public final TabsOfferInfo copy(@NotNull List<OffersTab> offersTab, @NotNull TabEntity tabEntity, ToolTipInfoEntity tooltip, @NotNull CornerRadius cornerRadius, @NotNull CornerRadius tabsCornerRadius) {
        offersTab.getClass();
        tabEntity.getClass();
        cornerRadius.getClass();
        tabsCornerRadius.getClass();
        return new TabsOfferInfo(offersTab, tabEntity, tooltip, cornerRadius, tabsCornerRadius);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TabsOfferInfo)) {
            return false;
        }
        TabsOfferInfo tabsOfferInfo = (TabsOfferInfo) other;
        return Intrinsics.e(this.offersTab, tabsOfferInfo.offersTab) && Intrinsics.e(this.tabEntity, tabsOfferInfo.tabEntity) && Intrinsics.e(this.tooltip, tabsOfferInfo.tooltip) && Intrinsics.e(this.cornerRadius, tabsOfferInfo.cornerRadius) && Intrinsics.e(this.tabsCornerRadius, tabsOfferInfo.tabsCornerRadius);
    }

    @NotNull
    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    @NotNull
    public final List<OffersTab> getOffersTab() {
        return this.offersTab;
    }

    @NotNull
    public final TabEntity getTabEntity() {
        return this.tabEntity;
    }

    @NotNull
    public final CornerRadius getTabsCornerRadius() {
        return this.tabsCornerRadius;
    }

    public final ToolTipInfoEntity getTooltip() {
        return this.tooltip;
    }

    public int hashCode() {
        int iHashCode = (this.tabEntity.hashCode() + (this.offersTab.hashCode() * 31)) * 31;
        ToolTipInfoEntity toolTipInfoEntity = this.tooltip;
        return this.tabsCornerRadius.hashCode() + ((this.cornerRadius.hashCode() + ((iHashCode + (toolTipInfoEntity == null ? 0 : toolTipInfoEntity.hashCode())) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "TabsOfferInfo(offersTab=" + this.offersTab + ", tabEntity=" + this.tabEntity + ", tooltip=" + this.tooltip + ", cornerRadius=" + this.cornerRadius + ", tabsCornerRadius=" + this.tabsCornerRadius + ")";
    }
}
