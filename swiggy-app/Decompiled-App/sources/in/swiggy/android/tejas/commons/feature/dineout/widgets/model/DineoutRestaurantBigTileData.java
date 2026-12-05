package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.activity.a;
import androidx.camera.camera2.internal.l;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003QRSBÝ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\b\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\n\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001f\u0010 J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00060\bHÆ\u0003J\t\u0010>\u001a\u00020\nHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\u0011\u0010A\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\bHÆ\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00100\bHÆ\u0003J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00120\bHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u001b0\bHÆ\u0003J\t\u0010I\u001a\u00020\nHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u001eHÆ\u0003Jß\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\b2\b\b\u0002\u0010\u001c\u001a\u00020\n2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÆ\u0001J\u0013\u0010L\u001a\u00020\n2\b\u0010M\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010N\u001a\u00020OHÖ\u0001J\t\u0010P\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\"R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010'R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010'R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\b¢\u0006\b\n\u0000\u001a\u0004\b/\u0010'R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\"R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\b¢\u0006\b\n\u0000\u001a\u0004\b7\u0010'R\u0011\u0010\u001c\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010)R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b8\u00109¨\u0006T"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantBigTileData;", "", "id", "", "widgetId", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "mediaFiles", "", "promoted", "", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "rating", "secondaryInfo", "offers", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantBigTileData$Offer;", "tags", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantBigTileData$Tag;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "adTrackingId", "slots", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantBigTileData$DescriptionRow;", "isFavourite", "mediaCardCornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;Ljava/util/List;ZLin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData;Ljava/util/List;ZLin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;)V", "getId", "()Ljava/lang/String;", "getWidgetId", "getImage", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "getMediaFiles", "()Ljava/util/List;", "getPromoted", "()Z", "getTitle", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getRating", "getSecondaryInfo", "getOffers", "getTags", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getAdTrackingId", "getSlots", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData;", "getDescription", "getMediaCardCornerRadius", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "hashCode", "", "toString", "Offer", "Tag", "DescriptionRow", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DineoutRestaurantBigTileData {

    @NotNull
    private final String adTrackingId;
    private final AnalyticsData analyticsData;
    private final CTA cta;

    @NotNull
    private final List<DescriptionRow> description;

    @NotNull
    private final String id;
    private final Media image;
    private final boolean isFavourite;
    private final CornerRadius mediaCardCornerRadius;

    @NotNull
    private final List<Media> mediaFiles;

    @NotNull
    private final List<Offer> offers;
    private final boolean promoted;

    @NotNull
    private final String rating;
    private final List<TextInfoV2> secondaryInfo;
    private final DineoutBookingSlotsData slots;

    @NotNull
    private final List<Tag> tags;
    private final TextInfoV2 title;

    @NotNull
    private final String widgetId;

    public DineoutRestaurantBigTileData(String str, String str2, Media media, List list, boolean z, TextInfoV2 textInfoV2, String str3, List list2, List list3, List list4, CTA cta, AnalyticsData analyticsData, String str4, DineoutBookingSlotsData dineoutBookingSlotsData, List list5, boolean z2, CornerRadius cornerRadius, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : media, (i2 & 8) != 0 ? EmptyList.f87280a : list, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? null : textInfoV2, (i2 & 64) != 0 ? "" : str3, (i2 & 128) != 0 ? null : list2, (i2 & 256) != 0 ? EmptyList.f87280a : list3, (i2 & 512) != 0 ? EmptyList.f87280a : list4, (i2 & 1024) != 0 ? null : cta, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : analyticsData, (i2 & 4096) == 0 ? str4 : "", (i2 & 8192) != 0 ? null : dineoutBookingSlotsData, (i2 & 16384) != 0 ? EmptyList.f87280a : list5, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? false : z2, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : cornerRadius);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DineoutRestaurantBigTileData copy$default(DineoutRestaurantBigTileData dineoutRestaurantBigTileData, String str, String str2, Media media, List list, boolean z, TextInfoV2 textInfoV2, String str3, List list2, List list3, List list4, CTA cta, AnalyticsData analyticsData, String str4, DineoutBookingSlotsData dineoutBookingSlotsData, List list5, boolean z2, CornerRadius cornerRadius, int i2, Object obj) {
        CornerRadius cornerRadius2;
        boolean z3;
        String str5 = (i2 & 1) != 0 ? dineoutRestaurantBigTileData.id : str;
        String str6 = (i2 & 2) != 0 ? dineoutRestaurantBigTileData.widgetId : str2;
        Media media2 = (i2 & 4) != 0 ? dineoutRestaurantBigTileData.image : media;
        List list6 = (i2 & 8) != 0 ? dineoutRestaurantBigTileData.mediaFiles : list;
        boolean z4 = (i2 & 16) != 0 ? dineoutRestaurantBigTileData.promoted : z;
        TextInfoV2 textInfoV3 = (i2 & 32) != 0 ? dineoutRestaurantBigTileData.title : textInfoV2;
        String str7 = (i2 & 64) != 0 ? dineoutRestaurantBigTileData.rating : str3;
        List list7 = (i2 & 128) != 0 ? dineoutRestaurantBigTileData.secondaryInfo : list2;
        List list8 = (i2 & 256) != 0 ? dineoutRestaurantBigTileData.offers : list3;
        List list9 = (i2 & 512) != 0 ? dineoutRestaurantBigTileData.tags : list4;
        CTA cta2 = (i2 & 1024) != 0 ? dineoutRestaurantBigTileData.cta : cta;
        AnalyticsData analyticsData2 = (i2 & Barcode.FORMAT_PDF417) != 0 ? dineoutRestaurantBigTileData.analyticsData : analyticsData;
        String str8 = (i2 & 4096) != 0 ? dineoutRestaurantBigTileData.adTrackingId : str4;
        DineoutBookingSlotsData dineoutBookingSlotsData2 = (i2 & 8192) != 0 ? dineoutRestaurantBigTileData.slots : dineoutBookingSlotsData;
        String str9 = str5;
        List list10 = (i2 & 16384) != 0 ? dineoutRestaurantBigTileData.description : list5;
        boolean z5 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? dineoutRestaurantBigTileData.isFavourite : z2;
        if ((i2 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
            z3 = z5;
            cornerRadius2 = dineoutRestaurantBigTileData.mediaCardCornerRadius;
        } else {
            cornerRadius2 = cornerRadius;
            z3 = z5;
        }
        return dineoutRestaurantBigTileData.copy(str9, str6, media2, list6, z4, textInfoV3, str7, list7, list8, list9, cta2, analyticsData2, str8, dineoutBookingSlotsData2, list10, z3, cornerRadius2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<Tag> component10() {
        return this.tags;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getAdTrackingId() {
        return this.adTrackingId;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final DineoutBookingSlotsData getSlots() {
        return this.slots;
    }

    @NotNull
    public final List<DescriptionRow> component15() {
        return this.description;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getIsFavourite() {
        return this.isFavourite;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final CornerRadius getMediaCardCornerRadius() {
        return this.mediaCardCornerRadius;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Media getImage() {
        return this.image;
    }

    @NotNull
    public final List<Media> component4() {
        return this.mediaFiles;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getPromoted() {
        return this.promoted;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextInfoV2 getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRating() {
        return this.rating;
    }

    public final List<TextInfoV2> component8() {
        return this.secondaryInfo;
    }

    @NotNull
    public final List<Offer> component9() {
        return this.offers;
    }

    @NotNull
    public final DineoutRestaurantBigTileData copy(@NotNull String id, @NotNull String widgetId, Media image, @NotNull List<Media> mediaFiles, boolean promoted, TextInfoV2 title, @NotNull String rating, List<TextInfoV2> secondaryInfo, @NotNull List<Offer> offers, @NotNull List<Tag> tags, CTA cta, AnalyticsData analyticsData, @NotNull String adTrackingId, DineoutBookingSlotsData slots, @NotNull List<DescriptionRow> description, boolean isFavourite, CornerRadius mediaCardCornerRadius) {
        id.getClass();
        widgetId.getClass();
        mediaFiles.getClass();
        rating.getClass();
        offers.getClass();
        tags.getClass();
        adTrackingId.getClass();
        description.getClass();
        return new DineoutRestaurantBigTileData(id, widgetId, image, mediaFiles, promoted, title, rating, secondaryInfo, offers, tags, cta, analyticsData, adTrackingId, slots, description, isFavourite, mediaCardCornerRadius);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineoutRestaurantBigTileData)) {
            return false;
        }
        DineoutRestaurantBigTileData dineoutRestaurantBigTileData = (DineoutRestaurantBigTileData) other;
        return Intrinsics.e(this.id, dineoutRestaurantBigTileData.id) && Intrinsics.e(this.widgetId, dineoutRestaurantBigTileData.widgetId) && Intrinsics.e(this.image, dineoutRestaurantBigTileData.image) && Intrinsics.e(this.mediaFiles, dineoutRestaurantBigTileData.mediaFiles) && this.promoted == dineoutRestaurantBigTileData.promoted && Intrinsics.e(this.title, dineoutRestaurantBigTileData.title) && Intrinsics.e(this.rating, dineoutRestaurantBigTileData.rating) && Intrinsics.e(this.secondaryInfo, dineoutRestaurantBigTileData.secondaryInfo) && Intrinsics.e(this.offers, dineoutRestaurantBigTileData.offers) && Intrinsics.e(this.tags, dineoutRestaurantBigTileData.tags) && Intrinsics.e(this.cta, dineoutRestaurantBigTileData.cta) && Intrinsics.e(this.analyticsData, dineoutRestaurantBigTileData.analyticsData) && Intrinsics.e(this.adTrackingId, dineoutRestaurantBigTileData.adTrackingId) && Intrinsics.e(this.slots, dineoutRestaurantBigTileData.slots) && Intrinsics.e(this.description, dineoutRestaurantBigTileData.description) && this.isFavourite == dineoutRestaurantBigTileData.isFavourite && Intrinsics.e(this.mediaCardCornerRadius, dineoutRestaurantBigTileData.mediaCardCornerRadius);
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
    public final List<DescriptionRow> getDescription() {
        return this.description;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final Media getImage() {
        return this.image;
    }

    public final CornerRadius getMediaCardCornerRadius() {
        return this.mediaCardCornerRadius;
    }

    @NotNull
    public final List<Media> getMediaFiles() {
        return this.mediaFiles;
    }

    @NotNull
    public final List<Offer> getOffers() {
        return this.offers;
    }

    public final boolean getPromoted() {
        return this.promoted;
    }

    @NotNull
    public final String getRating() {
        return this.rating;
    }

    public final List<TextInfoV2> getSecondaryInfo() {
        return this.secondaryInfo;
    }

    public final DineoutBookingSlotsData getSlots() {
        return this.slots;
    }

    @NotNull
    public final List<Tag> getTags() {
        return this.tags;
    }

    public final TextInfoV2 getTitle() {
        return this.title;
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    public int hashCode() {
        int iB = w.b(this.id.hashCode() * 31, 31, this.widgetId);
        Media media = this.image;
        int iC = w.c(l.d((iB + (media == null ? 0 : media.hashCode())) * 31, 31, this.mediaFiles), 31, this.promoted);
        TextInfoV2 textInfoV2 = this.title;
        int iB2 = w.b((iC + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31, 31, this.rating);
        List<TextInfoV2> list = this.secondaryInfo;
        int iD = l.d(l.d((iB2 + (list == null ? 0 : list.hashCode())) * 31, 31, this.offers), 31, this.tags);
        CTA cta = this.cta;
        int iHashCode = (iD + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        int iB3 = w.b((iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31, 31, this.adTrackingId);
        DineoutBookingSlotsData dineoutBookingSlotsData = this.slots;
        int iC2 = w.c(l.d((iB3 + (dineoutBookingSlotsData == null ? 0 : dineoutBookingSlotsData.hashCode())) * 31, 31, this.description), 31, this.isFavourite);
        CornerRadius cornerRadius = this.mediaCardCornerRadius;
        return iC2 + (cornerRadius != null ? cornerRadius.hashCode() : 0);
    }

    public final boolean isFavourite() {
        return this.isFavourite;
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.widgetId;
        Media media = this.image;
        List<Media> list = this.mediaFiles;
        boolean z = this.promoted;
        TextInfoV2 textInfoV2 = this.title;
        String str3 = this.rating;
        List<TextInfoV2> list2 = this.secondaryInfo;
        List<Offer> list3 = this.offers;
        List<Tag> list4 = this.tags;
        CTA cta = this.cta;
        AnalyticsData analyticsData = this.analyticsData;
        String str4 = this.adTrackingId;
        DineoutBookingSlotsData dineoutBookingSlotsData = this.slots;
        List<DescriptionRow> list5 = this.description;
        boolean z2 = this.isFavourite;
        CornerRadius cornerRadius = this.mediaCardCornerRadius;
        StringBuilder sbW = w.w("DineoutRestaurantBigTileData(id=", str, ", widgetId=", str2, ", image=");
        sbW.append(media);
        sbW.append(", mediaFiles=");
        sbW.append(list);
        sbW.append(", promoted=");
        sbW.append(z);
        sbW.append(", title=");
        sbW.append(textInfoV2);
        sbW.append(", rating=");
        a.A(sbW, str3, ", secondaryInfo=", list2, ", offers=");
        com.google.android.gms.internal.ads.a.y(sbW, list3, ", tags=", list4, ", cta=");
        sbW.append(cta);
        sbW.append(", analyticsData=");
        sbW.append(analyticsData);
        sbW.append(", adTrackingId=");
        sbW.append(str4);
        sbW.append(", slots=");
        sbW.append(dineoutBookingSlotsData);
        sbW.append(", description=");
        sbW.append(list5);
        sbW.append(", isFavourite=");
        sbW.append(z2);
        sbW.append(", mediaCardCornerRadius=");
        sbW.append(cornerRadius);
        sbW.append(")");
        return sbW.toString();
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantBigTileData$DescriptionRow;", "", "iconId", "", "iconWidth", "", "iconHeight", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "<init>", "(Ljava/lang/String;IILin/swiggy/android/tejas/commons/model/TextInfoV2;)V", "getIconId", "()Ljava/lang/String;", "getIconWidth", "()I", "getIconHeight", "getText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DescriptionRow {
        private final int iconHeight;

        @NotNull
        private final String iconId;
        private final int iconWidth;
        private final TextInfoV2 text;

        public /* synthetic */ DescriptionRow(String str, int i2, int i3, TextInfoV2 textInfoV2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? null : textInfoV2);
        }

        public static /* synthetic */ DescriptionRow copy$default(DescriptionRow descriptionRow, String str, int i2, int i3, TextInfoV2 textInfoV2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = descriptionRow.iconId;
            }
            if ((i4 & 2) != 0) {
                i2 = descriptionRow.iconWidth;
            }
            if ((i4 & 4) != 0) {
                i3 = descriptionRow.iconHeight;
            }
            if ((i4 & 8) != 0) {
                textInfoV2 = descriptionRow.text;
            }
            return descriptionRow.copy(str, i2, i3, textInfoV2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIconId() {
            return this.iconId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getIconWidth() {
            return this.iconWidth;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getIconHeight() {
            return this.iconHeight;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextInfoV2 getText() {
            return this.text;
        }

        @NotNull
        public final DescriptionRow copy(@NotNull String iconId, int iconWidth, int iconHeight, TextInfoV2 text) {
            iconId.getClass();
            return new DescriptionRow(iconId, iconWidth, iconHeight, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DescriptionRow)) {
                return false;
            }
            DescriptionRow descriptionRow = (DescriptionRow) other;
            return Intrinsics.e(this.iconId, descriptionRow.iconId) && this.iconWidth == descriptionRow.iconWidth && this.iconHeight == descriptionRow.iconHeight && Intrinsics.e(this.text, descriptionRow.text);
        }

        public final int getIconHeight() {
            return this.iconHeight;
        }

        @NotNull
        public final String getIconId() {
            return this.iconId;
        }

        public final int getIconWidth() {
            return this.iconWidth;
        }

        public final TextInfoV2 getText() {
            return this.text;
        }

        public int hashCode() {
            int iB = l.b(this.iconHeight, l.b(this.iconWidth, this.iconId.hashCode() * 31, 31), 31);
            TextInfoV2 textInfoV2 = this.text;
            return iB + (textInfoV2 == null ? 0 : textInfoV2.hashCode());
        }

        @NotNull
        public String toString() {
            String str = this.iconId;
            int i2 = this.iconWidth;
            int i3 = this.iconHeight;
            TextInfoV2 textInfoV2 = this.text;
            StringBuilder sbR = a.r(i2, "DescriptionRow(iconId=", str, ", iconWidth=", ", iconHeight=");
            sbR.append(i3);
            sbR.append(", text=");
            sbR.append(textInfoV2);
            sbR.append(")");
            return sbR.toString();
        }

        public DescriptionRow(@NotNull String str, int i2, int i3, TextInfoV2 textInfoV2) {
            str.getClass();
            this.iconId = str;
            this.iconWidth = i2;
            this.iconHeight = i3;
            this.text = textInfoV2;
        }

        public DescriptionRow() {
            this(null, 0, 0, null, 15, null);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003JI\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantBigTileData$Offer;", "", "logo", "", "showSeparator", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "icon", "backgroundColor", "cornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "<init>", "(Ljava/lang/String;ZLin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;)V", "getLogo", "()Ljava/lang/String;", "getShowSeparator", "()Z", "getText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getIcon", "getBackgroundColor", "getCornerRadius", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Offer {

        @NotNull
        private final String backgroundColor;
        private final CornerRadius cornerRadius;

        @NotNull
        private final String icon;

        @NotNull
        private final String logo;
        private final boolean showSeparator;
        private final TextInfoV2 text;

        public /* synthetic */ Offer(String str, boolean z, TextInfoV2 textInfoV2, String str2, String str3, CornerRadius cornerRadius, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? null : textInfoV2, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? null : cornerRadius);
        }

        public static /* synthetic */ Offer copy$default(Offer offer, String str, boolean z, TextInfoV2 textInfoV2, String str2, String str3, CornerRadius cornerRadius, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = offer.logo;
            }
            if ((i2 & 2) != 0) {
                z = offer.showSeparator;
            }
            if ((i2 & 4) != 0) {
                textInfoV2 = offer.text;
            }
            if ((i2 & 8) != 0) {
                str2 = offer.icon;
            }
            if ((i2 & 16) != 0) {
                str3 = offer.backgroundColor;
            }
            if ((i2 & 32) != 0) {
                cornerRadius = offer.cornerRadius;
            }
            String str4 = str3;
            CornerRadius cornerRadius2 = cornerRadius;
            return offer.copy(str, z, textInfoV2, str2, str4, cornerRadius2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLogo() {
            return this.logo;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getShowSeparator() {
            return this.showSeparator;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextInfoV2 getText() {
            return this.text;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBackgroundColor() {
            return this.backgroundColor;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final CornerRadius getCornerRadius() {
            return this.cornerRadius;
        }

        @NotNull
        public final Offer copy(@NotNull String logo, boolean showSeparator, TextInfoV2 text, @NotNull String icon, @NotNull String backgroundColor, CornerRadius cornerRadius) {
            logo.getClass();
            icon.getClass();
            backgroundColor.getClass();
            return new Offer(logo, showSeparator, text, icon, backgroundColor, cornerRadius);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Offer)) {
                return false;
            }
            Offer offer = (Offer) other;
            return Intrinsics.e(this.logo, offer.logo) && this.showSeparator == offer.showSeparator && Intrinsics.e(this.text, offer.text) && Intrinsics.e(this.icon, offer.icon) && Intrinsics.e(this.backgroundColor, offer.backgroundColor) && Intrinsics.e(this.cornerRadius, offer.cornerRadius);
        }

        @NotNull
        public final String getBackgroundColor() {
            return this.backgroundColor;
        }

        public final CornerRadius getCornerRadius() {
            return this.cornerRadius;
        }

        @NotNull
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        public final String getLogo() {
            return this.logo;
        }

        public final boolean getShowSeparator() {
            return this.showSeparator;
        }

        public final TextInfoV2 getText() {
            return this.text;
        }

        public int hashCode() {
            int iC = w.c(this.logo.hashCode() * 31, 31, this.showSeparator);
            TextInfoV2 textInfoV2 = this.text;
            int iB = w.b(w.b((iC + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31, 31, this.icon), 31, this.backgroundColor);
            CornerRadius cornerRadius = this.cornerRadius;
            return iB + (cornerRadius != null ? cornerRadius.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            String str = this.logo;
            boolean z = this.showSeparator;
            TextInfoV2 textInfoV2 = this.text;
            String str2 = this.icon;
            String str3 = this.backgroundColor;
            CornerRadius cornerRadius = this.cornerRadius;
            StringBuilder sbR = com.airbnb.lottie.compose.a.r("Offer(logo=", str, ", showSeparator=", z, ", text=");
            sbR.append(textInfoV2);
            sbR.append(", icon=");
            sbR.append(str2);
            sbR.append(", backgroundColor=");
            sbR.append(str3);
            sbR.append(", cornerRadius=");
            sbR.append(cornerRadius);
            sbR.append(")");
            return sbR.toString();
        }

        public Offer(@NotNull String str, boolean z, TextInfoV2 textInfoV2, @NotNull String str2, @NotNull String str3, CornerRadius cornerRadius) {
            androidx.compose.ui.unit.a.u(str, str2, str3);
            this.logo = str;
            this.showSeparator = z;
            this.text = textInfoV2;
            this.icon = str2;
            this.backgroundColor = str3;
            this.cornerRadius = cornerRadius;
        }

        public Offer() {
            this(null, false, null, null, null, null, 63, null);
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JI\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantBigTileData$Tag;", "", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "logo", "", "backgroundColor", "cornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "borderColor", "borderWidth", "", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;Ljava/lang/String;F)V", "getTitle", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getLogo", "()Ljava/lang/String;", "getBackgroundColor", "getCornerRadius", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "getBorderColor", "getBorderWidth", "()F", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Tag {

        @NotNull
        private final String backgroundColor;

        @NotNull
        private final String borderColor;
        private final float borderWidth;
        private final CornerRadius cornerRadius;

        @NotNull
        private final String logo;
        private final TextInfoV2 title;

        public /* synthetic */ Tag(TextInfoV2 textInfoV2, String str, String str2, CornerRadius cornerRadius, String str3, float f2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : textInfoV2, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? null : cornerRadius, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? b.DEFAULT_ASPECT_RATIO : f2);
        }

        public static /* synthetic */ Tag copy$default(Tag tag, TextInfoV2 textInfoV2, String str, String str2, CornerRadius cornerRadius, String str3, float f2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                textInfoV2 = tag.title;
            }
            if ((i2 & 2) != 0) {
                str = tag.logo;
            }
            if ((i2 & 4) != 0) {
                str2 = tag.backgroundColor;
            }
            if ((i2 & 8) != 0) {
                cornerRadius = tag.cornerRadius;
            }
            if ((i2 & 16) != 0) {
                str3 = tag.borderColor;
            }
            if ((i2 & 32) != 0) {
                f2 = tag.borderWidth;
            }
            String str4 = str3;
            float f3 = f2;
            return tag.copy(textInfoV2, str, str2, cornerRadius, str4, f3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextInfoV2 getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLogo() {
            return this.logo;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBackgroundColor() {
            return this.backgroundColor;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final CornerRadius getCornerRadius() {
            return this.cornerRadius;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBorderColor() {
            return this.borderColor;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final float getBorderWidth() {
            return this.borderWidth;
        }

        @NotNull
        public final Tag copy(TextInfoV2 title, @NotNull String logo, @NotNull String backgroundColor, CornerRadius cornerRadius, @NotNull String borderColor, float borderWidth) {
            logo.getClass();
            backgroundColor.getClass();
            borderColor.getClass();
            return new Tag(title, logo, backgroundColor, cornerRadius, borderColor, borderWidth);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Tag)) {
                return false;
            }
            Tag tag = (Tag) other;
            return Intrinsics.e(this.title, tag.title) && Intrinsics.e(this.logo, tag.logo) && Intrinsics.e(this.backgroundColor, tag.backgroundColor) && Intrinsics.e(this.cornerRadius, tag.cornerRadius) && Intrinsics.e(this.borderColor, tag.borderColor) && Float.compare(this.borderWidth, tag.borderWidth) == 0;
        }

        @NotNull
        public final String getBackgroundColor() {
            return this.backgroundColor;
        }

        @NotNull
        public final String getBorderColor() {
            return this.borderColor;
        }

        public final float getBorderWidth() {
            return this.borderWidth;
        }

        public final CornerRadius getCornerRadius() {
            return this.cornerRadius;
        }

        @NotNull
        public final String getLogo() {
            return this.logo;
        }

        public final TextInfoV2 getTitle() {
            return this.title;
        }

        public int hashCode() {
            TextInfoV2 textInfoV2 = this.title;
            int iB = w.b(w.b((textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31, 31, this.logo), 31, this.backgroundColor);
            CornerRadius cornerRadius = this.cornerRadius;
            return Float.hashCode(this.borderWidth) + w.b((iB + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 31, 31, this.borderColor);
        }

        @NotNull
        public String toString() {
            return "Tag(title=" + this.title + ", logo=" + this.logo + ", backgroundColor=" + this.backgroundColor + ", cornerRadius=" + this.cornerRadius + ", borderColor=" + this.borderColor + ", borderWidth=" + this.borderWidth + ")";
        }

        public Tag(TextInfoV2 textInfoV2, @NotNull String str, @NotNull String str2, CornerRadius cornerRadius, @NotNull String str3, float f2) {
            androidx.compose.ui.unit.a.u(str, str2, str3);
            this.title = textInfoV2;
            this.logo = str;
            this.backgroundColor = str2;
            this.cornerRadius = cornerRadius;
            this.borderColor = str3;
            this.borderWidth = f2;
        }

        public Tag() {
            this(null, null, null, null, null, b.DEFAULT_ASPECT_RATIO, 63, null);
        }
    }

    public DineoutRestaurantBigTileData(@NotNull String str, @NotNull String str2, Media media, @NotNull List<Media> list, boolean z, TextInfoV2 textInfoV2, @NotNull String str3, List<TextInfoV2> list2, @NotNull List<Offer> list3, @NotNull List<Tag> list4, CTA cta, AnalyticsData analyticsData, @NotNull String str4, DineoutBookingSlotsData dineoutBookingSlotsData, @NotNull List<DescriptionRow> list5, boolean z2, CornerRadius cornerRadius) {
        str.getClass();
        str2.getClass();
        list.getClass();
        str3.getClass();
        list3.getClass();
        list4.getClass();
        str4.getClass();
        list5.getClass();
        this.id = str;
        this.widgetId = str2;
        this.image = media;
        this.mediaFiles = list;
        this.promoted = z;
        this.title = textInfoV2;
        this.rating = str3;
        this.secondaryInfo = list2;
        this.offers = list3;
        this.tags = list4;
        this.cta = cta;
        this.analyticsData = analyticsData;
        this.adTrackingId = str4;
        this.slots = dineoutBookingSlotsData;
        this.description = list5;
        this.isFavourite = z2;
        this.mediaCardCornerRadius = cornerRadius;
    }

    public DineoutRestaurantBigTileData() {
        this(null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, 131071, null);
    }
}
