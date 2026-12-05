package in.swiggy.android.tejas.commons.feature.dineout.offers.model;

import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.gradient.GradientStyle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0012HÆ\u0003Jk\u0010-\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u000204HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00065"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DealAndOfferInfo;", "", "dayWiseOfferInfo", "", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DayWiseOfferInfo;", "gradientStyle", "Lin/swiggy/android/tejas/commons/gradient/GradientStyle;", "padding", "Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "headerStyling", "Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderStyling;", "borderStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorder;", "offerType", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OfferType;", "footer", "Lin/swiggy/android/tejas/commons/feature/home/grid/model/footer/FooterEntity;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Ljava/util/List;Lin/swiggy/android/tejas/commons/gradient/GradientStyle;Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderStyling;Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorder;Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OfferType;Lin/swiggy/android/tejas/commons/feature/home/grid/model/footer/FooterEntity;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getDayWiseOfferInfo", "()Ljava/util/List;", "getGradientStyle", "()Lin/swiggy/android/tejas/commons/gradient/GradientStyle;", "getPadding", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "getHeaderStyling", "()Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderStyling;", "getBorderStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetBorder;", "getOfferType", "()Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OfferType;", "getFooter", "()Lin/swiggy/android/tejas/commons/feature/home/grid/model/footer/FooterEntity;", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DealAndOfferInfo {
    private final AnalyticsData analyticsData;
    private final WidgetBorder borderStyle;

    @NotNull
    private final List<DayWiseOfferInfo> dayWiseOfferInfo;
    private final FooterEntity footer;
    private final GradientStyle gradientStyle;
    private final HeaderStyling headerStyling;

    @NotNull
    private final OfferType offerType;
    private final Padding padding;

    public DealAndOfferInfo(@NotNull List<DayWiseOfferInfo> list, GradientStyle gradientStyle, Padding padding, HeaderStyling headerStyling, WidgetBorder widgetBorder, @NotNull OfferType offerType, FooterEntity footerEntity, AnalyticsData analyticsData) {
        list.getClass();
        offerType.getClass();
        this.dayWiseOfferInfo = list;
        this.gradientStyle = gradientStyle;
        this.padding = padding;
        this.headerStyling = headerStyling;
        this.borderStyle = widgetBorder;
        this.offerType = offerType;
        this.footer = footerEntity;
        this.analyticsData = analyticsData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DealAndOfferInfo copy$default(DealAndOfferInfo dealAndOfferInfo, List list, GradientStyle gradientStyle, Padding padding, HeaderStyling headerStyling, WidgetBorder widgetBorder, OfferType offerType, FooterEntity footerEntity, AnalyticsData analyticsData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = dealAndOfferInfo.dayWiseOfferInfo;
        }
        if ((i2 & 2) != 0) {
            gradientStyle = dealAndOfferInfo.gradientStyle;
        }
        if ((i2 & 4) != 0) {
            padding = dealAndOfferInfo.padding;
        }
        if ((i2 & 8) != 0) {
            headerStyling = dealAndOfferInfo.headerStyling;
        }
        if ((i2 & 16) != 0) {
            widgetBorder = dealAndOfferInfo.borderStyle;
        }
        if ((i2 & 32) != 0) {
            offerType = dealAndOfferInfo.offerType;
        }
        if ((i2 & 64) != 0) {
            footerEntity = dealAndOfferInfo.footer;
        }
        if ((i2 & 128) != 0) {
            analyticsData = dealAndOfferInfo.analyticsData;
        }
        FooterEntity footerEntity2 = footerEntity;
        AnalyticsData analyticsData2 = analyticsData;
        WidgetBorder widgetBorder2 = widgetBorder;
        OfferType offerType2 = offerType;
        return dealAndOfferInfo.copy(list, gradientStyle, padding, headerStyling, widgetBorder2, offerType2, footerEntity2, analyticsData2);
    }

    @NotNull
    public final List<DayWiseOfferInfo> component1() {
        return this.dayWiseOfferInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GradientStyle getGradientStyle() {
        return this.gradientStyle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Padding getPadding() {
        return this.padding;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final HeaderStyling getHeaderStyling() {
        return this.headerStyling;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final WidgetBorder getBorderStyle() {
        return this.borderStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OfferType getOfferType() {
        return this.offerType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final FooterEntity getFooter() {
        return this.footer;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    @NotNull
    public final DealAndOfferInfo copy(@NotNull List<DayWiseOfferInfo> dayWiseOfferInfo, GradientStyle gradientStyle, Padding padding, HeaderStyling headerStyling, WidgetBorder borderStyle, @NotNull OfferType offerType, FooterEntity footer, AnalyticsData analyticsData) {
        dayWiseOfferInfo.getClass();
        offerType.getClass();
        return new DealAndOfferInfo(dayWiseOfferInfo, gradientStyle, padding, headerStyling, borderStyle, offerType, footer, analyticsData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealAndOfferInfo)) {
            return false;
        }
        DealAndOfferInfo dealAndOfferInfo = (DealAndOfferInfo) other;
        return Intrinsics.e(this.dayWiseOfferInfo, dealAndOfferInfo.dayWiseOfferInfo) && Intrinsics.e(this.gradientStyle, dealAndOfferInfo.gradientStyle) && Intrinsics.e(this.padding, dealAndOfferInfo.padding) && Intrinsics.e(this.headerStyling, dealAndOfferInfo.headerStyling) && Intrinsics.e(this.borderStyle, dealAndOfferInfo.borderStyle) && this.offerType == dealAndOfferInfo.offerType && Intrinsics.e(this.footer, dealAndOfferInfo.footer) && Intrinsics.e(this.analyticsData, dealAndOfferInfo.analyticsData);
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    public final WidgetBorder getBorderStyle() {
        return this.borderStyle;
    }

    @NotNull
    public final List<DayWiseOfferInfo> getDayWiseOfferInfo() {
        return this.dayWiseOfferInfo;
    }

    public final FooterEntity getFooter() {
        return this.footer;
    }

    public final GradientStyle getGradientStyle() {
        return this.gradientStyle;
    }

    public final HeaderStyling getHeaderStyling() {
        return this.headerStyling;
    }

    @NotNull
    public final OfferType getOfferType() {
        return this.offerType;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    public int hashCode() {
        int iHashCode = this.dayWiseOfferInfo.hashCode() * 31;
        GradientStyle gradientStyle = this.gradientStyle;
        int iHashCode2 = (iHashCode + (gradientStyle == null ? 0 : gradientStyle.hashCode())) * 31;
        Padding padding = this.padding;
        int iHashCode3 = (iHashCode2 + (padding == null ? 0 : padding.hashCode())) * 31;
        HeaderStyling headerStyling = this.headerStyling;
        int iHashCode4 = (iHashCode3 + (headerStyling == null ? 0 : headerStyling.hashCode())) * 31;
        WidgetBorder widgetBorder = this.borderStyle;
        int iHashCode5 = (this.offerType.hashCode() + ((iHashCode4 + (widgetBorder == null ? 0 : widgetBorder.hashCode())) * 31)) * 31;
        FooterEntity footerEntity = this.footer;
        int iHashCode6 = (iHashCode5 + (footerEntity == null ? 0 : footerEntity.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return iHashCode6 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DealAndOfferInfo(dayWiseOfferInfo=" + this.dayWiseOfferInfo + ", gradientStyle=" + this.gradientStyle + ", padding=" + this.padding + ", headerStyling=" + this.headerStyling + ", borderStyle=" + this.borderStyle + ", offerType=" + this.offerType + ", footer=" + this.footer + ", analyticsData=" + this.analyticsData + ")";
    }

    public /* synthetic */ DealAndOfferInfo(List list, GradientStyle gradientStyle, Padding padding, HeaderStyling headerStyling, WidgetBorder widgetBorder, OfferType offerType, FooterEntity footerEntity, AnalyticsData analyticsData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, gradientStyle, padding, headerStyling, widgetBorder, offerType, (i2 & 64) != 0 ? null : footerEntity, (i2 & 128) != 0 ? null : analyticsData);
    }
}
