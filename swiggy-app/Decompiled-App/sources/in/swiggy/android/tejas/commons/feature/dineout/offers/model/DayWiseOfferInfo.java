package in.swiggy.android.tejas.commons.feature.dineout.offers.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DayWiseOfferInfo;", "", "segment", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/SegmentInfo;", "tabsOfferInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/TabsOfferInfo;", "addOnOffer", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OffersInfo;", "dineCashInfo", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/SegmentInfo;Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/TabsOfferInfo;Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OffersInfo;Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OffersInfo;)V", "getSegment", "()Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/SegmentInfo;", "getTabsOfferInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/TabsOfferInfo;", "getAddOnOffer", "()Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OffersInfo;", "getDineCashInfo", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DayWiseOfferInfo {
    private final OffersInfo addOnOffer;
    private final OffersInfo dineCashInfo;

    @NotNull
    private final SegmentInfo segment;
    private final TabsOfferInfo tabsOfferInfo;

    public DayWiseOfferInfo(@NotNull SegmentInfo segmentInfo, TabsOfferInfo tabsOfferInfo, OffersInfo offersInfo, OffersInfo offersInfo2) {
        segmentInfo.getClass();
        this.segment = segmentInfo;
        this.tabsOfferInfo = tabsOfferInfo;
        this.addOnOffer = offersInfo;
        this.dineCashInfo = offersInfo2;
    }

    public static /* synthetic */ DayWiseOfferInfo copy$default(DayWiseOfferInfo dayWiseOfferInfo, SegmentInfo segmentInfo, TabsOfferInfo tabsOfferInfo, OffersInfo offersInfo, OffersInfo offersInfo2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            segmentInfo = dayWiseOfferInfo.segment;
        }
        if ((i2 & 2) != 0) {
            tabsOfferInfo = dayWiseOfferInfo.tabsOfferInfo;
        }
        if ((i2 & 4) != 0) {
            offersInfo = dayWiseOfferInfo.addOnOffer;
        }
        if ((i2 & 8) != 0) {
            offersInfo2 = dayWiseOfferInfo.dineCashInfo;
        }
        return dayWiseOfferInfo.copy(segmentInfo, tabsOfferInfo, offersInfo, offersInfo2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SegmentInfo getSegment() {
        return this.segment;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TabsOfferInfo getTabsOfferInfo() {
        return this.tabsOfferInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OffersInfo getAddOnOffer() {
        return this.addOnOffer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OffersInfo getDineCashInfo() {
        return this.dineCashInfo;
    }

    @NotNull
    public final DayWiseOfferInfo copy(@NotNull SegmentInfo segment, TabsOfferInfo tabsOfferInfo, OffersInfo addOnOffer, OffersInfo dineCashInfo) {
        segment.getClass();
        return new DayWiseOfferInfo(segment, tabsOfferInfo, addOnOffer, dineCashInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DayWiseOfferInfo)) {
            return false;
        }
        DayWiseOfferInfo dayWiseOfferInfo = (DayWiseOfferInfo) other;
        return Intrinsics.e(this.segment, dayWiseOfferInfo.segment) && Intrinsics.e(this.tabsOfferInfo, dayWiseOfferInfo.tabsOfferInfo) && Intrinsics.e(this.addOnOffer, dayWiseOfferInfo.addOnOffer) && Intrinsics.e(this.dineCashInfo, dayWiseOfferInfo.dineCashInfo);
    }

    public final OffersInfo getAddOnOffer() {
        return this.addOnOffer;
    }

    public final OffersInfo getDineCashInfo() {
        return this.dineCashInfo;
    }

    @NotNull
    public final SegmentInfo getSegment() {
        return this.segment;
    }

    public final TabsOfferInfo getTabsOfferInfo() {
        return this.tabsOfferInfo;
    }

    public int hashCode() {
        int iHashCode = this.segment.hashCode() * 31;
        TabsOfferInfo tabsOfferInfo = this.tabsOfferInfo;
        int iHashCode2 = (iHashCode + (tabsOfferInfo == null ? 0 : tabsOfferInfo.hashCode())) * 31;
        OffersInfo offersInfo = this.addOnOffer;
        int iHashCode3 = (iHashCode2 + (offersInfo == null ? 0 : offersInfo.hashCode())) * 31;
        OffersInfo offersInfo2 = this.dineCashInfo;
        return iHashCode3 + (offersInfo2 != null ? offersInfo2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DayWiseOfferInfo(segment=" + this.segment + ", tabsOfferInfo=" + this.tabsOfferInfo + ", addOnOffer=" + this.addOnOffer + ", dineCashInfo=" + this.dineCashInfo + ")";
    }
}
