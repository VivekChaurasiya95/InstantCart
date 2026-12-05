package in.swiggy.android.tejas.commons.feature.dineout.offers.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OffersTab;", "", "tabInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/SegmentInfo;", "tabOffers", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OffersInfo;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/SegmentInfo;Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OffersInfo;)V", "getTabInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/SegmentInfo;", "getTabOffers", "()Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OffersInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OffersTab {

    @NotNull
    private final SegmentInfo tabInfo;

    @NotNull
    private final OffersInfo tabOffers;

    public OffersTab(@NotNull SegmentInfo segmentInfo, @NotNull OffersInfo offersInfo) {
        segmentInfo.getClass();
        offersInfo.getClass();
        this.tabInfo = segmentInfo;
        this.tabOffers = offersInfo;
    }

    public static /* synthetic */ OffersTab copy$default(OffersTab offersTab, SegmentInfo segmentInfo, OffersInfo offersInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            segmentInfo = offersTab.tabInfo;
        }
        if ((i2 & 2) != 0) {
            offersInfo = offersTab.tabOffers;
        }
        return offersTab.copy(segmentInfo, offersInfo);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SegmentInfo getTabInfo() {
        return this.tabInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OffersInfo getTabOffers() {
        return this.tabOffers;
    }

    @NotNull
    public final OffersTab copy(@NotNull SegmentInfo tabInfo, @NotNull OffersInfo tabOffers) {
        tabInfo.getClass();
        tabOffers.getClass();
        return new OffersTab(tabInfo, tabOffers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OffersTab)) {
            return false;
        }
        OffersTab offersTab = (OffersTab) other;
        return Intrinsics.e(this.tabInfo, offersTab.tabInfo) && Intrinsics.e(this.tabOffers, offersTab.tabOffers);
    }

    @NotNull
    public final SegmentInfo getTabInfo() {
        return this.tabInfo;
    }

    @NotNull
    public final OffersInfo getTabOffers() {
        return this.tabOffers;
    }

    public int hashCode() {
        return this.tabOffers.hashCode() + (this.tabInfo.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "OffersTab(tabInfo=" + this.tabInfo + ", tabOffers=" + this.tabOffers + ")";
    }
}
