package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.camera.camera2.internal.l;
import com.airbnb.lottie.compose.a;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.gandalf.widgets.v2.Tag;
import com.swiggy.presentation.food.v2.DineoutRestaurantInfo;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001OBÓ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\b\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001f\u0010 J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bHÆ\u0003J\u000f\u0010=\u001a\b\u0012\u0004\u0012\u00020\n0\bHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010?\u001a\u00020\u000eHÆ\u0003J\t\u0010@\u001a\u00020\u000eHÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00120\bHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00160\bHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001c0\bHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u001eHÆ\u0003JÕ\u0001\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÆ\u0001J\u0013\u0010J\u001a\u00020\u000e2\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010L\u001a\u00020MHÖ\u0001J\t\u0010N\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010+R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\"R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010'R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010'R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\b¢\u0006\b\n\u0000\u001a\u0004\b6\u0010'R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b7\u00108¨\u0006P"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantSmallTileData;", "", "id", "", "rating", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "secondaryInfo", "", "offers", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Offer;", "brandLogo", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BrandLogo;", "isFavourite", "", "promoted", "adTrackingId", "tags", "Lcom/swiggy/gandalf/widgets/v2/Tag;", "primaryButton", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutButton;", "mediaFiles", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "contentAlignment", "Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$ContentAlignment;", "slots", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantSmallTileData$DescriptionRow;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BrandLogo;ZZLjava/lang/String;Ljava/util/List;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutButton;Ljava/util/List;Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$ContentAlignment;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData;Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", "getId", "()Ljava/lang/String;", "getRating", "getTitle", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSecondaryInfo", "()Ljava/util/List;", "getOffers", "getBrandLogo", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BrandLogo;", "()Z", "getPromoted", "getAdTrackingId", "getTags", "getPrimaryButton", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutButton;", "getMediaFiles", "getContentAlignment", "()Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$ContentAlignment;", "getSlots", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData;", "getDescription", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "other", "hashCode", "", "toString", "DescriptionRow", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DineoutRestaurantSmallTileData {

    @NotNull
    private final String adTrackingId;
    private final BrandLogo brandLogo;
    private final DineoutRestaurantInfo.ContentAlignment contentAlignment;
    private final CTA cta;

    @NotNull
    private final List<DescriptionRow> description;

    @NotNull
    private final String id;
    private final boolean isFavourite;

    @NotNull
    private final List<Media> mediaFiles;

    @NotNull
    private final List<Offer> offers;
    private final DineoutButton primaryButton;
    private final boolean promoted;

    @NotNull
    private final String rating;
    private final List<TextInfoV2> secondaryInfo;
    private final DineoutBookingSlotsData slots;

    @NotNull
    private final List<Tag> tags;
    private final TextInfoV2 title;

    public DineoutRestaurantSmallTileData(String str, String str2, TextInfoV2 textInfoV2, List list, List list2, BrandLogo brandLogo, boolean z, boolean z2, String str3, List list3, DineoutButton dineoutButton, List list4, DineoutRestaurantInfo.ContentAlignment contentAlignment, DineoutBookingSlotsData dineoutBookingSlotsData, List list5, CTA cta, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : textInfoV2, (i2 & 8) != 0 ? null : list, (i2 & 16) != 0 ? EmptyList.f87280a : list2, (i2 & 32) != 0 ? null : brandLogo, (i2 & 64) != 0 ? false : z, (i2 & 128) == 0 ? z2 : false, (i2 & 256) == 0 ? str3 : "", (i2 & 512) != 0 ? EmptyList.f87280a : list3, (i2 & 1024) != 0 ? null : dineoutButton, (i2 & Barcode.FORMAT_PDF417) != 0 ? EmptyList.f87280a : list4, (i2 & 4096) != 0 ? null : contentAlignment, (i2 & 8192) != 0 ? null : dineoutBookingSlotsData, (i2 & 16384) != 0 ? EmptyList.f87280a : list5, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : cta);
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
    public final DineoutButton getPrimaryButton() {
        return this.primaryButton;
    }

    @NotNull
    public final List<Media> component12() {
        return this.mediaFiles;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final DineoutRestaurantInfo.ContentAlignment getContentAlignment() {
        return this.contentAlignment;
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
    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRating() {
        return this.rating;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextInfoV2 getTitle() {
        return this.title;
    }

    public final List<TextInfoV2> component4() {
        return this.secondaryInfo;
    }

    @NotNull
    public final List<Offer> component5() {
        return this.offers;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final BrandLogo getBrandLogo() {
        return this.brandLogo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsFavourite() {
        return this.isFavourite;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getPromoted() {
        return this.promoted;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAdTrackingId() {
        return this.adTrackingId;
    }

    @NotNull
    public final DineoutRestaurantSmallTileData copy(@NotNull String id, @NotNull String rating, TextInfoV2 title, List<TextInfoV2> secondaryInfo, @NotNull List<Offer> offers, BrandLogo brandLogo, boolean isFavourite, boolean promoted, @NotNull String adTrackingId, @NotNull List<Tag> tags, DineoutButton primaryButton, @NotNull List<Media> mediaFiles, DineoutRestaurantInfo.ContentAlignment contentAlignment, DineoutBookingSlotsData slots, @NotNull List<DescriptionRow> description, CTA cta) {
        id.getClass();
        rating.getClass();
        offers.getClass();
        adTrackingId.getClass();
        tags.getClass();
        mediaFiles.getClass();
        description.getClass();
        return new DineoutRestaurantSmallTileData(id, rating, title, secondaryInfo, offers, brandLogo, isFavourite, promoted, adTrackingId, tags, primaryButton, mediaFiles, contentAlignment, slots, description, cta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineoutRestaurantSmallTileData)) {
            return false;
        }
        DineoutRestaurantSmallTileData dineoutRestaurantSmallTileData = (DineoutRestaurantSmallTileData) other;
        return Intrinsics.e(this.id, dineoutRestaurantSmallTileData.id) && Intrinsics.e(this.rating, dineoutRestaurantSmallTileData.rating) && Intrinsics.e(this.title, dineoutRestaurantSmallTileData.title) && Intrinsics.e(this.secondaryInfo, dineoutRestaurantSmallTileData.secondaryInfo) && Intrinsics.e(this.offers, dineoutRestaurantSmallTileData.offers) && Intrinsics.e(this.brandLogo, dineoutRestaurantSmallTileData.brandLogo) && this.isFavourite == dineoutRestaurantSmallTileData.isFavourite && this.promoted == dineoutRestaurantSmallTileData.promoted && Intrinsics.e(this.adTrackingId, dineoutRestaurantSmallTileData.adTrackingId) && Intrinsics.e(this.tags, dineoutRestaurantSmallTileData.tags) && Intrinsics.e(this.primaryButton, dineoutRestaurantSmallTileData.primaryButton) && Intrinsics.e(this.mediaFiles, dineoutRestaurantSmallTileData.mediaFiles) && Intrinsics.e(this.contentAlignment, dineoutRestaurantSmallTileData.contentAlignment) && Intrinsics.e(this.slots, dineoutRestaurantSmallTileData.slots) && Intrinsics.e(this.description, dineoutRestaurantSmallTileData.description) && Intrinsics.e(this.cta, dineoutRestaurantSmallTileData.cta);
    }

    @NotNull
    public final String getAdTrackingId() {
        return this.adTrackingId;
    }

    public final BrandLogo getBrandLogo() {
        return this.brandLogo;
    }

    public final DineoutRestaurantInfo.ContentAlignment getContentAlignment() {
        return this.contentAlignment;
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

    @NotNull
    public final List<Media> getMediaFiles() {
        return this.mediaFiles;
    }

    @NotNull
    public final List<Offer> getOffers() {
        return this.offers;
    }

    public final DineoutButton getPrimaryButton() {
        return this.primaryButton;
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

    public int hashCode() {
        int iB = w.b(this.id.hashCode() * 31, 31, this.rating);
        TextInfoV2 textInfoV2 = this.title;
        int iHashCode = (iB + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        List<TextInfoV2> list = this.secondaryInfo;
        int iD = l.d((iHashCode + (list == null ? 0 : list.hashCode())) * 31, 31, this.offers);
        BrandLogo brandLogo = this.brandLogo;
        int iD2 = l.d(w.b(w.c(w.c((iD + (brandLogo == null ? 0 : brandLogo.hashCode())) * 31, 31, this.isFavourite), 31, this.promoted), 31, this.adTrackingId), 31, this.tags);
        DineoutButton dineoutButton = this.primaryButton;
        int iD3 = l.d((iD2 + (dineoutButton == null ? 0 : dineoutButton.hashCode())) * 31, 31, this.mediaFiles);
        DineoutRestaurantInfo.ContentAlignment contentAlignment = this.contentAlignment;
        int iHashCode2 = (iD3 + (contentAlignment == null ? 0 : contentAlignment.hashCode())) * 31;
        DineoutBookingSlotsData dineoutBookingSlotsData = this.slots;
        int iD4 = l.d((iHashCode2 + (dineoutBookingSlotsData == null ? 0 : dineoutBookingSlotsData.hashCode())) * 31, 31, this.description);
        CTA cta = this.cta;
        return iD4 + (cta != null ? cta.hashCode() : 0);
    }

    public final boolean isFavourite() {
        return this.isFavourite;
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.rating;
        TextInfoV2 textInfoV2 = this.title;
        List<TextInfoV2> list = this.secondaryInfo;
        List<Offer> list2 = this.offers;
        BrandLogo brandLogo = this.brandLogo;
        boolean z = this.isFavourite;
        boolean z2 = this.promoted;
        String str3 = this.adTrackingId;
        List<Tag> list3 = this.tags;
        DineoutButton dineoutButton = this.primaryButton;
        List<Media> list4 = this.mediaFiles;
        DineoutRestaurantInfo.ContentAlignment contentAlignment = this.contentAlignment;
        DineoutBookingSlotsData dineoutBookingSlotsData = this.slots;
        List<DescriptionRow> list5 = this.description;
        CTA cta = this.cta;
        StringBuilder sbW = w.w("DineoutRestaurantSmallTileData(id=", str, ", rating=", str2, ", title=");
        sbW.append(textInfoV2);
        sbW.append(", secondaryInfo=");
        sbW.append(list);
        sbW.append(", offers=");
        sbW.append(list2);
        sbW.append(", brandLogo=");
        sbW.append(brandLogo);
        sbW.append(", isFavourite=");
        a.A(sbW, z, ", promoted=", z2, ", adTrackingId=");
        androidx.activity.a.A(sbW, str3, ", tags=", list3, ", primaryButton=");
        sbW.append(dineoutButton);
        sbW.append(", mediaFiles=");
        sbW.append(list4);
        sbW.append(", contentAlignment=");
        sbW.append(contentAlignment);
        sbW.append(", slots=");
        sbW.append(dineoutBookingSlotsData);
        sbW.append(", description=");
        sbW.append(list5);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(")");
        return sbW.toString();
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantSmallTileData$DescriptionRow;", "", "iconId", "", "iconWidth", "", "iconHeight", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "<init>", "(Ljava/lang/String;IILin/swiggy/android/tejas/commons/model/TextInfoV2;)V", "getIconId", "()Ljava/lang/String;", "getIconWidth", "()I", "getIconHeight", "getText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
            StringBuilder sbR = androidx.activity.a.r(i2, "DescriptionRow(iconId=", str, ", iconWidth=", ", iconHeight=");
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

    public DineoutRestaurantSmallTileData(@NotNull String str, @NotNull String str2, TextInfoV2 textInfoV2, List<TextInfoV2> list, @NotNull List<Offer> list2, BrandLogo brandLogo, boolean z, boolean z2, @NotNull String str3, @NotNull List<Tag> list3, DineoutButton dineoutButton, @NotNull List<Media> list4, DineoutRestaurantInfo.ContentAlignment contentAlignment, DineoutBookingSlotsData dineoutBookingSlotsData, @NotNull List<DescriptionRow> list5, CTA cta) {
        str.getClass();
        str2.getClass();
        list2.getClass();
        str3.getClass();
        list3.getClass();
        list4.getClass();
        list5.getClass();
        this.id = str;
        this.rating = str2;
        this.title = textInfoV2;
        this.secondaryInfo = list;
        this.offers = list2;
        this.brandLogo = brandLogo;
        this.isFavourite = z;
        this.promoted = z2;
        this.adTrackingId = str3;
        this.tags = list3;
        this.primaryButton = dineoutButton;
        this.mediaFiles = list4;
        this.contentAlignment = contentAlignment;
        this.slots = dineoutBookingSlotsData;
        this.description = list5;
        this.cta = cta;
    }

    public DineoutRestaurantSmallTileData() {
        this(null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null);
    }
}
