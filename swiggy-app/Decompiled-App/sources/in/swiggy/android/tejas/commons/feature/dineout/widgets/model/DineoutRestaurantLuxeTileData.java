package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.camera.camera2.internal.l;
import com.airbnb.lottie.compose.a;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.gandalf.widgets.v2.Tag;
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
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001CB¹\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\b\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\b\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bHÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\n0\bHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u00105\u001a\u00020\u000eHÆ\u0003J\t\u00106\u001a\u00020\u000eHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00120\bHÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00140\bHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00180\bHÆ\u0003J\t\u0010<\u001a\u00020\u000eHÆ\u0003J»\u0001\u0010=\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\b2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\b2\b\b\u0002\u0010\u0019\u001a\u00020\u000eHÆ\u0001J\u0013\u0010>\u001a\u00020\u000e2\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010@\u001a\u00020AHÖ\u0001J\t\u0010B\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010&R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\"R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\"R\u0011\u0010\u0019\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b.\u0010&¨\u0006D"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantLuxeTileData;", "", "id", "", "rating", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "secondaryInfo", "", "offers", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Offer;", "brandLogo", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BrandLogo;", "isFavourite", "", "promoted", "adTrackingId", "tags", "Lcom/swiggy/gandalf/widgets/v2/Tag;", "mediaFiles", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantLuxeTileData$DescriptionBlock;", "showDescriptionSeparator", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BrandLogo;ZZLjava/lang/String;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/util/List;Z)V", "getId", "()Ljava/lang/String;", "getRating", "getTitle", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSecondaryInfo", "()Ljava/util/List;", "getOffers", "getBrandLogo", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BrandLogo;", "()Z", "getPromoted", "getAdTrackingId", "getTags", "getMediaFiles", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getDescription", "getShowDescriptionSeparator", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "", "toString", "DescriptionBlock", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DineoutRestaurantLuxeTileData {

    @NotNull
    private final String adTrackingId;
    private final BrandLogo brandLogo;
    private final CTA cta;

    @NotNull
    private final List<DescriptionBlock> description;

    @NotNull
    private final String id;
    private final boolean isFavourite;

    @NotNull
    private final List<Media> mediaFiles;

    @NotNull
    private final List<Offer> offers;
    private final boolean promoted;

    @NotNull
    private final String rating;
    private final List<TextInfoV2> secondaryInfo;
    private final boolean showDescriptionSeparator;

    @NotNull
    private final List<Tag> tags;
    private final TextInfoV2 title;

    public DineoutRestaurantLuxeTileData(String str, String str2, TextInfoV2 textInfoV2, List list, List list2, BrandLogo brandLogo, boolean z, boolean z2, String str3, List list3, List list4, CTA cta, List list5, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : textInfoV2, (i2 & 8) != 0 ? null : list, (i2 & 16) != 0 ? EmptyList.f87280a : list2, (i2 & 32) != 0 ? null : brandLogo, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? false : z2, (i2 & 256) == 0 ? str3 : "", (i2 & 512) != 0 ? EmptyList.f87280a : list3, (i2 & 1024) != 0 ? EmptyList.f87280a : list4, (i2 & Barcode.FORMAT_PDF417) == 0 ? cta : null, (i2 & 4096) != 0 ? EmptyList.f87280a : list5, (i2 & 8192) != 0 ? false : z3);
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

    @NotNull
    public final List<Media> component11() {
        return this.mediaFiles;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    public final List<DescriptionBlock> component13() {
        return this.description;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getShowDescriptionSeparator() {
        return this.showDescriptionSeparator;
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
    public final DineoutRestaurantLuxeTileData copy(@NotNull String id, @NotNull String rating, TextInfoV2 title, List<TextInfoV2> secondaryInfo, @NotNull List<Offer> offers, BrandLogo brandLogo, boolean isFavourite, boolean promoted, @NotNull String adTrackingId, @NotNull List<Tag> tags, @NotNull List<Media> mediaFiles, CTA cta, @NotNull List<DescriptionBlock> description, boolean showDescriptionSeparator) {
        id.getClass();
        rating.getClass();
        offers.getClass();
        adTrackingId.getClass();
        tags.getClass();
        mediaFiles.getClass();
        description.getClass();
        return new DineoutRestaurantLuxeTileData(id, rating, title, secondaryInfo, offers, brandLogo, isFavourite, promoted, adTrackingId, tags, mediaFiles, cta, description, showDescriptionSeparator);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineoutRestaurantLuxeTileData)) {
            return false;
        }
        DineoutRestaurantLuxeTileData dineoutRestaurantLuxeTileData = (DineoutRestaurantLuxeTileData) other;
        return Intrinsics.e(this.id, dineoutRestaurantLuxeTileData.id) && Intrinsics.e(this.rating, dineoutRestaurantLuxeTileData.rating) && Intrinsics.e(this.title, dineoutRestaurantLuxeTileData.title) && Intrinsics.e(this.secondaryInfo, dineoutRestaurantLuxeTileData.secondaryInfo) && Intrinsics.e(this.offers, dineoutRestaurantLuxeTileData.offers) && Intrinsics.e(this.brandLogo, dineoutRestaurantLuxeTileData.brandLogo) && this.isFavourite == dineoutRestaurantLuxeTileData.isFavourite && this.promoted == dineoutRestaurantLuxeTileData.promoted && Intrinsics.e(this.adTrackingId, dineoutRestaurantLuxeTileData.adTrackingId) && Intrinsics.e(this.tags, dineoutRestaurantLuxeTileData.tags) && Intrinsics.e(this.mediaFiles, dineoutRestaurantLuxeTileData.mediaFiles) && Intrinsics.e(this.cta, dineoutRestaurantLuxeTileData.cta) && Intrinsics.e(this.description, dineoutRestaurantLuxeTileData.description) && this.showDescriptionSeparator == dineoutRestaurantLuxeTileData.showDescriptionSeparator;
    }

    @NotNull
    public final String getAdTrackingId() {
        return this.adTrackingId;
    }

    public final BrandLogo getBrandLogo() {
        return this.brandLogo;
    }

    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    public final List<DescriptionBlock> getDescription() {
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

    public final boolean getShowDescriptionSeparator() {
        return this.showDescriptionSeparator;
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
        int iD2 = l.d(l.d(w.b(w.c(w.c((iD + (brandLogo == null ? 0 : brandLogo.hashCode())) * 31, 31, this.isFavourite), 31, this.promoted), 31, this.adTrackingId), 31, this.tags), 31, this.mediaFiles);
        CTA cta = this.cta;
        return Boolean.hashCode(this.showDescriptionSeparator) + l.d((iD2 + (cta != null ? cta.hashCode() : 0)) * 31, 31, this.description);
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
        List<Media> list4 = this.mediaFiles;
        CTA cta = this.cta;
        List<DescriptionBlock> list5 = this.description;
        boolean z3 = this.showDescriptionSeparator;
        StringBuilder sbW = w.w("DineoutRestaurantLuxeTileData(id=", str, ", rating=", str2, ", title=");
        sbW.append(textInfoV2);
        sbW.append(", secondaryInfo=");
        sbW.append(list);
        sbW.append(", offers=");
        sbW.append(list2);
        sbW.append(", brandLogo=");
        sbW.append(brandLogo);
        sbW.append(", isFavourite=");
        a.A(sbW, z, ", promoted=", z2, ", adTrackingId=");
        androidx.activity.a.A(sbW, str3, ", tags=", list3, ", mediaFiles=");
        sbW.append(list4);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", description=");
        sbW.append(list5);
        sbW.append(", showDescriptionSeparator=");
        sbW.append(z3);
        sbW.append(")");
        return sbW.toString();
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003JI\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\bHÖ\u0001J\t\u0010!\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006\""}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantLuxeTileData$DescriptionBlock;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "subText", "iconId", "", "iconWidthDp", "", "iconHeightDp", "iconColor", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;IILjava/lang/String;)V", "getText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSubText", "getIconId", "()Ljava/lang/String;", "getIconWidthDp", "()I", "getIconHeightDp", "getIconColor", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DescriptionBlock {

        @NotNull
        private final String iconColor;
        private final int iconHeightDp;

        @NotNull
        private final String iconId;
        private final int iconWidthDp;
        private final TextInfoV2 subText;
        private final TextInfoV2 text;

        public /* synthetic */ DescriptionBlock(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, String str, int i2, int i3, String str2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? null : textInfoV2, (i4 & 2) != 0 ? null : textInfoV3, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? 0 : i3, (i4 & 32) != 0 ? "" : str2);
        }

        public static /* synthetic */ DescriptionBlock copy$default(DescriptionBlock descriptionBlock, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, String str, int i2, int i3, String str2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                textInfoV2 = descriptionBlock.text;
            }
            if ((i4 & 2) != 0) {
                textInfoV3 = descriptionBlock.subText;
            }
            if ((i4 & 4) != 0) {
                str = descriptionBlock.iconId;
            }
            if ((i4 & 8) != 0) {
                i2 = descriptionBlock.iconWidthDp;
            }
            if ((i4 & 16) != 0) {
                i3 = descriptionBlock.iconHeightDp;
            }
            if ((i4 & 32) != 0) {
                str2 = descriptionBlock.iconColor;
            }
            int i5 = i3;
            String str3 = str2;
            return descriptionBlock.copy(textInfoV2, textInfoV3, str, i2, i5, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextInfoV2 getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextInfoV2 getSubText() {
            return this.subText;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getIconId() {
            return this.iconId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getIconWidthDp() {
            return this.iconWidthDp;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getIconHeightDp() {
            return this.iconHeightDp;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getIconColor() {
            return this.iconColor;
        }

        @NotNull
        public final DescriptionBlock copy(TextInfoV2 text, TextInfoV2 subText, @NotNull String iconId, int iconWidthDp, int iconHeightDp, @NotNull String iconColor) {
            iconId.getClass();
            iconColor.getClass();
            return new DescriptionBlock(text, subText, iconId, iconWidthDp, iconHeightDp, iconColor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DescriptionBlock)) {
                return false;
            }
            DescriptionBlock descriptionBlock = (DescriptionBlock) other;
            return Intrinsics.e(this.text, descriptionBlock.text) && Intrinsics.e(this.subText, descriptionBlock.subText) && Intrinsics.e(this.iconId, descriptionBlock.iconId) && this.iconWidthDp == descriptionBlock.iconWidthDp && this.iconHeightDp == descriptionBlock.iconHeightDp && Intrinsics.e(this.iconColor, descriptionBlock.iconColor);
        }

        @NotNull
        public final String getIconColor() {
            return this.iconColor;
        }

        public final int getIconHeightDp() {
            return this.iconHeightDp;
        }

        @NotNull
        public final String getIconId() {
            return this.iconId;
        }

        public final int getIconWidthDp() {
            return this.iconWidthDp;
        }

        public final TextInfoV2 getSubText() {
            return this.subText;
        }

        public final TextInfoV2 getText() {
            return this.text;
        }

        public int hashCode() {
            TextInfoV2 textInfoV2 = this.text;
            int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
            TextInfoV2 textInfoV3 = this.subText;
            return this.iconColor.hashCode() + l.b(this.iconHeightDp, l.b(this.iconWidthDp, w.b((iHashCode + (textInfoV3 != null ? textInfoV3.hashCode() : 0)) * 31, 31, this.iconId), 31), 31);
        }

        @NotNull
        public String toString() {
            TextInfoV2 textInfoV2 = this.text;
            TextInfoV2 textInfoV3 = this.subText;
            String str = this.iconId;
            int i2 = this.iconWidthDp;
            int i3 = this.iconHeightDp;
            String str2 = this.iconColor;
            StringBuilder sb = new StringBuilder("DescriptionBlock(text=");
            sb.append(textInfoV2);
            sb.append(", subText=");
            sb.append(textInfoV3);
            sb.append(", iconId=");
            androidx.compose.ui.unit.a.y(sb, str, ", iconWidthDp=", i2, ", iconHeightDp=");
            return com.google.android.gms.internal.ads.a.h(sb, i3, ", iconColor=", str2, ")");
        }

        public DescriptionBlock(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, @NotNull String str, int i2, int i3, @NotNull String str2) {
            str.getClass();
            str2.getClass();
            this.text = textInfoV2;
            this.subText = textInfoV3;
            this.iconId = str;
            this.iconWidthDp = i2;
            this.iconHeightDp = i3;
            this.iconColor = str2;
        }

        public DescriptionBlock() {
            this(null, null, null, 0, 0, null, 63, null);
        }
    }

    public DineoutRestaurantLuxeTileData(@NotNull String str, @NotNull String str2, TextInfoV2 textInfoV2, List<TextInfoV2> list, @NotNull List<Offer> list2, BrandLogo brandLogo, boolean z, boolean z2, @NotNull String str3, @NotNull List<Tag> list3, @NotNull List<Media> list4, CTA cta, @NotNull List<DescriptionBlock> list5, boolean z3) {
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
        this.mediaFiles = list4;
        this.cta = cta;
        this.description = list5;
        this.showDescriptionSeparator = z3;
    }

    public DineoutRestaurantLuxeTileData() {
        this(null, null, null, null, null, null, false, false, null, null, null, null, null, false, 16383, null);
    }
}
