package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.compose.ui.unit.a;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003Jy\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001J\u0013\u00101\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016¨\u00066"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantSmallFlatTileData;", "", "id", "", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "promoted", "", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "rating", "secondaryInfo", "offer", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Offer;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "adTrackingId", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;ZLin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Offer;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getImage", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "getPromoted", "()Z", "getTitle", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getRating", "getSecondaryInfo", "getOffer", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Offer;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getAdTrackingId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DineoutRestaurantSmallFlatTileData {

    @NotNull
    private final String adTrackingId;
    private final AnalyticsData analyticsData;
    private final CTA cta;

    @NotNull
    private final String id;
    private final Media image;
    private final Offer offer;
    private final boolean promoted;

    @NotNull
    private final String rating;
    private final TextInfoV2 secondaryInfo;
    private final TextInfoV2 title;

    public /* synthetic */ DineoutRestaurantSmallFlatTileData(String str, Media media, boolean z, TextInfoV2 textInfoV2, String str2, TextInfoV2 textInfoV3, Offer offer, CTA cta, AnalyticsData analyticsData, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : media, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : textInfoV2, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? null : textInfoV3, (i2 & 64) != 0 ? null : offer, (i2 & 128) != 0 ? null : cta, (i2 & 256) != 0 ? null : analyticsData, (i2 & 512) != 0 ? "" : str3);
    }

    public static /* synthetic */ DineoutRestaurantSmallFlatTileData copy$default(DineoutRestaurantSmallFlatTileData dineoutRestaurantSmallFlatTileData, String str, Media media, boolean z, TextInfoV2 textInfoV2, String str2, TextInfoV2 textInfoV3, Offer offer, CTA cta, AnalyticsData analyticsData, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dineoutRestaurantSmallFlatTileData.id;
        }
        if ((i2 & 2) != 0) {
            media = dineoutRestaurantSmallFlatTileData.image;
        }
        if ((i2 & 4) != 0) {
            z = dineoutRestaurantSmallFlatTileData.promoted;
        }
        if ((i2 & 8) != 0) {
            textInfoV2 = dineoutRestaurantSmallFlatTileData.title;
        }
        if ((i2 & 16) != 0) {
            str2 = dineoutRestaurantSmallFlatTileData.rating;
        }
        if ((i2 & 32) != 0) {
            textInfoV3 = dineoutRestaurantSmallFlatTileData.secondaryInfo;
        }
        if ((i2 & 64) != 0) {
            offer = dineoutRestaurantSmallFlatTileData.offer;
        }
        if ((i2 & 128) != 0) {
            cta = dineoutRestaurantSmallFlatTileData.cta;
        }
        if ((i2 & 256) != 0) {
            analyticsData = dineoutRestaurantSmallFlatTileData.analyticsData;
        }
        if ((i2 & 512) != 0) {
            str3 = dineoutRestaurantSmallFlatTileData.adTrackingId;
        }
        AnalyticsData analyticsData2 = analyticsData;
        String str4 = str3;
        Offer offer2 = offer;
        CTA cta2 = cta;
        String str5 = str2;
        TextInfoV2 textInfoV4 = textInfoV3;
        return dineoutRestaurantSmallFlatTileData.copy(str, media, z, textInfoV2, str5, textInfoV4, offer2, cta2, analyticsData2, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAdTrackingId() {
        return this.adTrackingId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Media getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getPromoted() {
        return this.promoted;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextInfoV2 getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRating() {
        return this.rating;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextInfoV2 getSecondaryInfo() {
        return this.secondaryInfo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Offer getOffer() {
        return this.offer;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    @NotNull
    public final DineoutRestaurantSmallFlatTileData copy(@NotNull String id, Media image, boolean promoted, TextInfoV2 title, @NotNull String rating, TextInfoV2 secondaryInfo, Offer offer, CTA cta, AnalyticsData analyticsData, @NotNull String adTrackingId) {
        id.getClass();
        rating.getClass();
        adTrackingId.getClass();
        return new DineoutRestaurantSmallFlatTileData(id, image, promoted, title, rating, secondaryInfo, offer, cta, analyticsData, adTrackingId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineoutRestaurantSmallFlatTileData)) {
            return false;
        }
        DineoutRestaurantSmallFlatTileData dineoutRestaurantSmallFlatTileData = (DineoutRestaurantSmallFlatTileData) other;
        return Intrinsics.e(this.id, dineoutRestaurantSmallFlatTileData.id) && Intrinsics.e(this.image, dineoutRestaurantSmallFlatTileData.image) && this.promoted == dineoutRestaurantSmallFlatTileData.promoted && Intrinsics.e(this.title, dineoutRestaurantSmallFlatTileData.title) && Intrinsics.e(this.rating, dineoutRestaurantSmallFlatTileData.rating) && Intrinsics.e(this.secondaryInfo, dineoutRestaurantSmallFlatTileData.secondaryInfo) && Intrinsics.e(this.offer, dineoutRestaurantSmallFlatTileData.offer) && Intrinsics.e(this.cta, dineoutRestaurantSmallFlatTileData.cta) && Intrinsics.e(this.analyticsData, dineoutRestaurantSmallFlatTileData.analyticsData) && Intrinsics.e(this.adTrackingId, dineoutRestaurantSmallFlatTileData.adTrackingId);
    }

    @NotNull
    public final String getAdTrackingId() {
        return this.adTrackingId;
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final Media getImage() {
        return this.image;
    }

    public final Offer getOffer() {
        return this.offer;
    }

    public final boolean getPromoted() {
        return this.promoted;
    }

    @NotNull
    public final String getRating() {
        return this.rating;
    }

    public final TextInfoV2 getSecondaryInfo() {
        return this.secondaryInfo;
    }

    public final TextInfoV2 getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        Media media = this.image;
        int iC = w.c((iHashCode + (media == null ? 0 : media.hashCode())) * 31, 31, this.promoted);
        TextInfoV2 textInfoV2 = this.title;
        int iB = w.b((iC + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31, 31, this.rating);
        TextInfoV2 textInfoV3 = this.secondaryInfo;
        int iHashCode2 = (iB + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        Offer offer = this.offer;
        int iHashCode3 = (iHashCode2 + (offer == null ? 0 : offer.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode4 = (iHashCode3 + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return this.adTrackingId.hashCode() + ((iHashCode4 + (analyticsData != null ? analyticsData.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        return "DineoutRestaurantSmallFlatTileData(id=" + this.id + ", image=" + this.image + ", promoted=" + this.promoted + ", title=" + this.title + ", rating=" + this.rating + ", secondaryInfo=" + this.secondaryInfo + ", offer=" + this.offer + ", cta=" + this.cta + ", analyticsData=" + this.analyticsData + ", adTrackingId=" + this.adTrackingId + ")";
    }

    public DineoutRestaurantSmallFlatTileData(@NotNull String str, Media media, boolean z, TextInfoV2 textInfoV2, @NotNull String str2, TextInfoV2 textInfoV3, Offer offer, CTA cta, AnalyticsData analyticsData, @NotNull String str3) {
        a.u(str, str2, str3);
        this.id = str;
        this.image = media;
        this.promoted = z;
        this.title = textInfoV2;
        this.rating = str2;
        this.secondaryInfo = textInfoV3;
        this.offer = offer;
        this.cta = cta;
        this.analyticsData = analyticsData;
        this.adTrackingId = str3;
    }

    public DineoutRestaurantSmallFlatTileData() {
        this(null, null, false, null, null, null, null, null, null, null, 1023, null);
    }
}
