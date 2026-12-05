package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.OverlayIcon;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JQ\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/MediaCardDetailsDataModel;", "", "primaryInfo", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "secondaryInfo", "media", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "overlayIcon", "Lin/swiggy/android/tejas/commons/listing/grid/model/OverlayIcon;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/grid/model/OverlayIcon;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getPrimaryInfo", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSecondaryInfo", "getMedia", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getOverlayIcon", "()Lin/swiggy/android/tejas/commons/listing/grid/model/OverlayIcon;", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MediaCardDetailsDataModel {
    private final AnalyticsData analyticsData;
    private final CTA cta;
    private final Media media;
    private final OverlayIcon overlayIcon;
    private final TextInfoV2 primaryInfo;
    private final TextInfoV2 secondaryInfo;

    public MediaCardDetailsDataModel(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, Media media, CTA cta, OverlayIcon overlayIcon, AnalyticsData analyticsData) {
        this.primaryInfo = textInfoV2;
        this.secondaryInfo = textInfoV3;
        this.media = media;
        this.cta = cta;
        this.overlayIcon = overlayIcon;
        this.analyticsData = analyticsData;
    }

    public static /* synthetic */ MediaCardDetailsDataModel copy$default(MediaCardDetailsDataModel mediaCardDetailsDataModel, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, Media media, CTA cta, OverlayIcon overlayIcon, AnalyticsData analyticsData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = mediaCardDetailsDataModel.primaryInfo;
        }
        if ((i2 & 2) != 0) {
            textInfoV3 = mediaCardDetailsDataModel.secondaryInfo;
        }
        if ((i2 & 4) != 0) {
            media = mediaCardDetailsDataModel.media;
        }
        if ((i2 & 8) != 0) {
            cta = mediaCardDetailsDataModel.cta;
        }
        if ((i2 & 16) != 0) {
            overlayIcon = mediaCardDetailsDataModel.overlayIcon;
        }
        if ((i2 & 32) != 0) {
            analyticsData = mediaCardDetailsDataModel.analyticsData;
        }
        OverlayIcon overlayIcon2 = overlayIcon;
        AnalyticsData analyticsData2 = analyticsData;
        return mediaCardDetailsDataModel.copy(textInfoV2, textInfoV3, media, cta, overlayIcon2, analyticsData2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getPrimaryInfo() {
        return this.primaryInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfoV2 getSecondaryInfo() {
        return this.secondaryInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Media getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OverlayIcon getOverlayIcon() {
        return this.overlayIcon;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    @NotNull
    public final MediaCardDetailsDataModel copy(TextInfoV2 primaryInfo, TextInfoV2 secondaryInfo, Media media, CTA cta, OverlayIcon overlayIcon, AnalyticsData analyticsData) {
        return new MediaCardDetailsDataModel(primaryInfo, secondaryInfo, media, cta, overlayIcon, analyticsData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaCardDetailsDataModel)) {
            return false;
        }
        MediaCardDetailsDataModel mediaCardDetailsDataModel = (MediaCardDetailsDataModel) other;
        return Intrinsics.e(this.primaryInfo, mediaCardDetailsDataModel.primaryInfo) && Intrinsics.e(this.secondaryInfo, mediaCardDetailsDataModel.secondaryInfo) && Intrinsics.e(this.media, mediaCardDetailsDataModel.media) && Intrinsics.e(this.cta, mediaCardDetailsDataModel.cta) && Intrinsics.e(this.overlayIcon, mediaCardDetailsDataModel.overlayIcon) && Intrinsics.e(this.analyticsData, mediaCardDetailsDataModel.analyticsData);
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final Media getMedia() {
        return this.media;
    }

    public final OverlayIcon getOverlayIcon() {
        return this.overlayIcon;
    }

    public final TextInfoV2 getPrimaryInfo() {
        return this.primaryInfo;
    }

    public final TextInfoV2 getSecondaryInfo() {
        return this.secondaryInfo;
    }

    public int hashCode() {
        TextInfoV2 textInfoV2 = this.primaryInfo;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        TextInfoV2 textInfoV3 = this.secondaryInfo;
        int iHashCode2 = (iHashCode + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        Media media = this.media;
        int iHashCode3 = (iHashCode2 + (media == null ? 0 : media.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode4 = (iHashCode3 + (cta == null ? 0 : cta.hashCode())) * 31;
        OverlayIcon overlayIcon = this.overlayIcon;
        int iHashCode5 = (iHashCode4 + (overlayIcon == null ? 0 : overlayIcon.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return iHashCode5 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MediaCardDetailsDataModel(primaryInfo=" + this.primaryInfo + ", secondaryInfo=" + this.secondaryInfo + ", media=" + this.media + ", cta=" + this.cta + ", overlayIcon=" + this.overlayIcon + ", analyticsData=" + this.analyticsData + ")";
    }

    public /* synthetic */ MediaCardDetailsDataModel(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, Media media, CTA cta, OverlayIcon overlayIcon, AnalyticsData analyticsData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(textInfoV2, textInfoV3, media, cta, (i2 & 16) != 0 ? null : overlayIcon, (i2 & 32) != 0 ? null : analyticsData);
    }
}
