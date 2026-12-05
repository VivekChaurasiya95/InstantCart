package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.compose.ui.unit.a;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003Jc\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u0006-"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutContentBannerData;", "", "id", "", "type", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "secondaryInfo", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "media", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "brandLogo", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BrandLogo;", "backgroundColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BrandLogo;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getType", "getTitle", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSecondaryInfo", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getMedia", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "getBrandLogo", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BrandLogo;", "getBackgroundColor", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DineoutContentBannerData {

    @NotNull
    private final String backgroundColor;
    private final BrandLogo brandLogo;
    private final CTA cta;

    @NotNull
    private final String id;
    private final Media media;
    private final TextInfoV2 secondaryInfo;
    private final TextInfoV2 title;

    @NotNull
    private final String type;

    public /* synthetic */ DineoutContentBannerData(String str, String str2, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, CTA cta, Media media, BrandLogo brandLogo, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : textInfoV2, (i2 & 8) != 0 ? null : textInfoV3, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? null : media, (i2 & 64) != 0 ? null : brandLogo, (i2 & 128) != 0 ? "" : str3);
    }

    public static /* synthetic */ DineoutContentBannerData copy$default(DineoutContentBannerData dineoutContentBannerData, String str, String str2, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, CTA cta, Media media, BrandLogo brandLogo, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dineoutContentBannerData.id;
        }
        if ((i2 & 2) != 0) {
            str2 = dineoutContentBannerData.type;
        }
        if ((i2 & 4) != 0) {
            textInfoV2 = dineoutContentBannerData.title;
        }
        if ((i2 & 8) != 0) {
            textInfoV3 = dineoutContentBannerData.secondaryInfo;
        }
        if ((i2 & 16) != 0) {
            cta = dineoutContentBannerData.cta;
        }
        if ((i2 & 32) != 0) {
            media = dineoutContentBannerData.media;
        }
        if ((i2 & 64) != 0) {
            brandLogo = dineoutContentBannerData.brandLogo;
        }
        if ((i2 & 128) != 0) {
            str3 = dineoutContentBannerData.backgroundColor;
        }
        BrandLogo brandLogo2 = brandLogo;
        String str4 = str3;
        CTA cta2 = cta;
        Media media2 = media;
        return dineoutContentBannerData.copy(str, str2, textInfoV2, textInfoV3, cta2, media2, brandLogo2, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextInfoV2 getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextInfoV2 getSecondaryInfo() {
        return this.secondaryInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Media getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final BrandLogo getBrandLogo() {
        return this.brandLogo;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final DineoutContentBannerData copy(@NotNull String id, @NotNull String type, TextInfoV2 title, TextInfoV2 secondaryInfo, CTA cta, Media media, BrandLogo brandLogo, @NotNull String backgroundColor) {
        id.getClass();
        type.getClass();
        backgroundColor.getClass();
        return new DineoutContentBannerData(id, type, title, secondaryInfo, cta, media, brandLogo, backgroundColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineoutContentBannerData)) {
            return false;
        }
        DineoutContentBannerData dineoutContentBannerData = (DineoutContentBannerData) other;
        return Intrinsics.e(this.id, dineoutContentBannerData.id) && Intrinsics.e(this.type, dineoutContentBannerData.type) && Intrinsics.e(this.title, dineoutContentBannerData.title) && Intrinsics.e(this.secondaryInfo, dineoutContentBannerData.secondaryInfo) && Intrinsics.e(this.cta, dineoutContentBannerData.cta) && Intrinsics.e(this.media, dineoutContentBannerData.media) && Intrinsics.e(this.brandLogo, dineoutContentBannerData.brandLogo) && Intrinsics.e(this.backgroundColor, dineoutContentBannerData.backgroundColor);
    }

    @NotNull
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final BrandLogo getBrandLogo() {
        return this.brandLogo;
    }

    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final Media getMedia() {
        return this.media;
    }

    public final TextInfoV2 getSecondaryInfo() {
        return this.secondaryInfo;
    }

    public final TextInfoV2 getTitle() {
        return this.title;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iB = w.b(this.id.hashCode() * 31, 31, this.type);
        TextInfoV2 textInfoV2 = this.title;
        int iHashCode = (iB + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        TextInfoV2 textInfoV3 = this.secondaryInfo;
        int iHashCode2 = (iHashCode + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode3 = (iHashCode2 + (cta == null ? 0 : cta.hashCode())) * 31;
        Media media = this.media;
        int iHashCode4 = (iHashCode3 + (media == null ? 0 : media.hashCode())) * 31;
        BrandLogo brandLogo = this.brandLogo;
        return this.backgroundColor.hashCode() + ((iHashCode4 + (brandLogo != null ? brandLogo.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.type;
        TextInfoV2 textInfoV2 = this.title;
        TextInfoV2 textInfoV3 = this.secondaryInfo;
        CTA cta = this.cta;
        Media media = this.media;
        BrandLogo brandLogo = this.brandLogo;
        String str3 = this.backgroundColor;
        StringBuilder sbW = w.w("DineoutContentBannerData(id=", str, ", type=", str2, ", title=");
        sbW.append(textInfoV2);
        sbW.append(", secondaryInfo=");
        sbW.append(textInfoV3);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", media=");
        sbW.append(media);
        sbW.append(", brandLogo=");
        sbW.append(brandLogo);
        sbW.append(", backgroundColor=");
        sbW.append(str3);
        sbW.append(")");
        return sbW.toString();
    }

    public DineoutContentBannerData(@NotNull String str, @NotNull String str2, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, CTA cta, Media media, BrandLogo brandLogo, @NotNull String str3) {
        a.u(str, str2, str3);
        this.id = str;
        this.type = str2;
        this.title = textInfoV2;
        this.secondaryInfo = textInfoV3;
        this.cta = cta;
        this.media = media;
        this.brandLogo = brandLogo;
        this.backgroundColor = str3;
    }

    public DineoutContentBannerData() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }
}
