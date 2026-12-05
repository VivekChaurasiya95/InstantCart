package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0019¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010%J\u0012\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b/\u00100J\u0012\u00101\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b1\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b3\u0010%J\u0012\u00104\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b4\u0010%J\u0010\u00105\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b5\u0010#J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u0010#J¦\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b9\u0010#J\u0010\u0010:\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b:\u0010\u001bJ\u001a\u0010=\u001a\u00020\u000f2\b\u0010<\u001a\u0004\u0018\u00010;HÖ\u0003¢\u0006\u0004\b=\u0010>R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010?\u001a\u0004\b@\u0010#R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010A\u001a\u0004\bB\u0010%R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010A\u001a\u0004\bC\u0010%R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010D\u001a\u0004\bE\u0010(R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010F\u001a\u0004\bG\u0010*R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010H\u001a\u0004\bI\u0010,R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010J\u001a\u0004\bK\u0010.R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010L\u001a\u0004\bM\u00100R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010N\u001a\u0004\bO\u00102R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010A\u001a\u0004\bP\u0010%R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010A\u001a\u0004\bQ\u0010%R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010?\u001a\u0004\bR\u0010#R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010?\u001a\u0004\bS\u0010#¨\u0006T"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/SkuInfoData;", "Landroid/os/Parcelable;", "", "voucherId", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "dishName", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "media", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DealInformation;", "deal", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VendorInfo;", "vendorInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Category;", "category", "", "showSeparator", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Rating;", "skuRating", EntityTileTextContainer.TITLE, "subtitle", "icon", "backgroundColor", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DealInformation;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VendorInfo;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Category;ZLin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Rating;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "component3", "component4", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "component5", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DealInformation;", "component6", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VendorInfo;", "component7", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Category;", "component8", "()Z", "component9", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Rating;", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DealInformation;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VendorInfo;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Category;ZLin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Rating;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/SkuInfoData;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVoucherId", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getDishName", "getDescription", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "getMedia", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DealInformation;", "getDeal", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VendorInfo;", "getVendorInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Category;", "getCategory", "Z", "getShowSeparator", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Rating;", "getSkuRating", "getTitle", "getSubtitle", "getIcon", "getBackgroundColor", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SkuInfoData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SkuInfoData> CREATOR = new Creator();
    private final String backgroundColor;
    private final Category category;
    private final DealInformation deal;
    private final TextInfoV2 description;
    private final TextInfoV2 dishName;

    @NotNull
    private final String icon;
    private final Media media;
    private final boolean showSeparator;
    private final Rating skuRating;
    private final TextInfoV2 subtitle;
    private final TextInfoV2 title;
    private final VendorInfo vendorInfo;

    @NotNull
    private final String voucherId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<SkuInfoData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SkuInfoData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new SkuInfoData(parcel.readString(), (TextInfoV2) parcel.readSerializable(), (TextInfoV2) parcel.readSerializable(), parcel.readInt() == 0 ? null : Media.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : DealInformation.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : VendorInfo.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Category.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readInt() != 0 ? Rating.CREATOR.createFromParcel(parcel) : null, (TextInfoV2) parcel.readSerializable(), (TextInfoV2) parcel.readSerializable(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SkuInfoData[] newArray(int i2) {
            return new SkuInfoData[i2];
        }
    }

    public /* synthetic */ SkuInfoData(String str, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, Media media, DealInformation dealInformation, VendorInfo vendorInfo, Category category, boolean z, Rating rating, TextInfoV2 textInfoV4, TextInfoV2 textInfoV5, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, textInfoV2, textInfoV3, media, dealInformation, vendorInfo, category, z, rating, textInfoV4, textInfoV5, str2, (i2 & 4096) != 0 ? null : str3);
    }

    public static /* synthetic */ SkuInfoData copy$default(SkuInfoData skuInfoData, String str, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, Media media, DealInformation dealInformation, VendorInfo vendorInfo, Category category, boolean z, Rating rating, TextInfoV2 textInfoV4, TextInfoV2 textInfoV5, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = skuInfoData.voucherId;
        }
        return skuInfoData.copy(str, (i2 & 2) != 0 ? skuInfoData.dishName : textInfoV2, (i2 & 4) != 0 ? skuInfoData.description : textInfoV3, (i2 & 8) != 0 ? skuInfoData.media : media, (i2 & 16) != 0 ? skuInfoData.deal : dealInformation, (i2 & 32) != 0 ? skuInfoData.vendorInfo : vendorInfo, (i2 & 64) != 0 ? skuInfoData.category : category, (i2 & 128) != 0 ? skuInfoData.showSeparator : z, (i2 & 256) != 0 ? skuInfoData.skuRating : rating, (i2 & 512) != 0 ? skuInfoData.title : textInfoV4, (i2 & 1024) != 0 ? skuInfoData.subtitle : textInfoV5, (i2 & Barcode.FORMAT_PDF417) != 0 ? skuInfoData.icon : str2, (i2 & 4096) != 0 ? skuInfoData.backgroundColor : str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVoucherId() {
        return this.voucherId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextInfoV2 getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final TextInfoV2 getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfoV2 getDishName() {
        return this.dishName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextInfoV2 getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Media getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final DealInformation getDeal() {
        return this.deal;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final VendorInfo getVendorInfo() {
        return this.vendorInfo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Category getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getShowSeparator() {
        return this.showSeparator;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Rating getSkuRating() {
        return this.skuRating;
    }

    @NotNull
    public final SkuInfoData copy(@NotNull String voucherId, TextInfoV2 dishName, TextInfoV2 description, Media media, DealInformation deal, VendorInfo vendorInfo, Category category, boolean showSeparator, Rating skuRating, TextInfoV2 title, TextInfoV2 subtitle, @NotNull String icon, String backgroundColor) {
        voucherId.getClass();
        icon.getClass();
        return new SkuInfoData(voucherId, dishName, description, media, deal, vendorInfo, category, showSeparator, skuRating, title, subtitle, icon, backgroundColor);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SkuInfoData)) {
            return false;
        }
        SkuInfoData skuInfoData = (SkuInfoData) other;
        return Intrinsics.e(this.voucherId, skuInfoData.voucherId) && Intrinsics.e(this.dishName, skuInfoData.dishName) && Intrinsics.e(this.description, skuInfoData.description) && Intrinsics.e(this.media, skuInfoData.media) && Intrinsics.e(this.deal, skuInfoData.deal) && Intrinsics.e(this.vendorInfo, skuInfoData.vendorInfo) && Intrinsics.e(this.category, skuInfoData.category) && this.showSeparator == skuInfoData.showSeparator && Intrinsics.e(this.skuRating, skuInfoData.skuRating) && Intrinsics.e(this.title, skuInfoData.title) && Intrinsics.e(this.subtitle, skuInfoData.subtitle) && Intrinsics.e(this.icon, skuInfoData.icon) && Intrinsics.e(this.backgroundColor, skuInfoData.backgroundColor);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final Category getCategory() {
        return this.category;
    }

    public final DealInformation getDeal() {
        return this.deal;
    }

    public final TextInfoV2 getDescription() {
        return this.description;
    }

    public final TextInfoV2 getDishName() {
        return this.dishName;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    public final Media getMedia() {
        return this.media;
    }

    public final boolean getShowSeparator() {
        return this.showSeparator;
    }

    public final Rating getSkuRating() {
        return this.skuRating;
    }

    public final TextInfoV2 getSubtitle() {
        return this.subtitle;
    }

    public final TextInfoV2 getTitle() {
        return this.title;
    }

    public final VendorInfo getVendorInfo() {
        return this.vendorInfo;
    }

    @NotNull
    public final String getVoucherId() {
        return this.voucherId;
    }

    public int hashCode() {
        int iHashCode = this.voucherId.hashCode() * 31;
        TextInfoV2 textInfoV2 = this.dishName;
        int iHashCode2 = (iHashCode + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        TextInfoV2 textInfoV3 = this.description;
        int iHashCode3 = (iHashCode2 + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        Media media = this.media;
        int iHashCode4 = (iHashCode3 + (media == null ? 0 : media.hashCode())) * 31;
        DealInformation dealInformation = this.deal;
        int iHashCode5 = (iHashCode4 + (dealInformation == null ? 0 : dealInformation.hashCode())) * 31;
        VendorInfo vendorInfo = this.vendorInfo;
        int iHashCode6 = (iHashCode5 + (vendorInfo == null ? 0 : vendorInfo.hashCode())) * 31;
        Category category = this.category;
        int iC = w.c((iHashCode6 + (category == null ? 0 : category.hashCode())) * 31, 31, this.showSeparator);
        Rating rating = this.skuRating;
        int iHashCode7 = (iC + (rating == null ? 0 : rating.hashCode())) * 31;
        TextInfoV2 textInfoV4 = this.title;
        int iHashCode8 = (iHashCode7 + (textInfoV4 == null ? 0 : textInfoV4.hashCode())) * 31;
        TextInfoV2 textInfoV5 = this.subtitle;
        int iB = w.b((iHashCode8 + (textInfoV5 == null ? 0 : textInfoV5.hashCode())) * 31, 31, this.icon);
        String str = this.backgroundColor;
        return iB + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.voucherId;
        TextInfoV2 textInfoV2 = this.dishName;
        TextInfoV2 textInfoV3 = this.description;
        Media media = this.media;
        DealInformation dealInformation = this.deal;
        VendorInfo vendorInfo = this.vendorInfo;
        Category category = this.category;
        boolean z = this.showSeparator;
        Rating rating = this.skuRating;
        TextInfoV2 textInfoV4 = this.title;
        TextInfoV2 textInfoV5 = this.subtitle;
        String str2 = this.icon;
        String str3 = this.backgroundColor;
        StringBuilder sb = new StringBuilder("SkuInfoData(voucherId=");
        sb.append(str);
        sb.append(", dishName=");
        sb.append(textInfoV2);
        sb.append(", description=");
        sb.append(textInfoV3);
        sb.append(", media=");
        sb.append(media);
        sb.append(", deal=");
        sb.append(dealInformation);
        sb.append(", vendorInfo=");
        sb.append(vendorInfo);
        sb.append(", category=");
        sb.append(category);
        sb.append(", showSeparator=");
        sb.append(z);
        sb.append(", skuRating=");
        sb.append(rating);
        sb.append(", title=");
        sb.append(textInfoV4);
        sb.append(", subtitle=");
        sb.append(textInfoV5);
        sb.append(", icon=");
        sb.append(str2);
        sb.append(", backgroundColor=");
        return l.v(sb, str3, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.voucherId);
        dest.writeSerializable(this.dishName);
        dest.writeSerializable(this.description);
        Media media = this.media;
        if (media == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            media.writeToParcel(dest, flags);
        }
        DealInformation dealInformation = this.deal;
        if (dealInformation == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dealInformation.writeToParcel(dest, flags);
        }
        VendorInfo vendorInfo = this.vendorInfo;
        if (vendorInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            vendorInfo.writeToParcel(dest, flags);
        }
        Category category = this.category;
        if (category == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            category.writeToParcel(dest, flags);
        }
        dest.writeInt(this.showSeparator ? 1 : 0);
        Rating rating = this.skuRating;
        if (rating == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            rating.writeToParcel(dest, flags);
        }
        dest.writeSerializable(this.title);
        dest.writeSerializable(this.subtitle);
        dest.writeString(this.icon);
        dest.writeString(this.backgroundColor);
    }

    public SkuInfoData(@NotNull String str, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, Media media, DealInformation dealInformation, VendorInfo vendorInfo, Category category, boolean z, Rating rating, TextInfoV2 textInfoV4, TextInfoV2 textInfoV5, @NotNull String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.voucherId = str;
        this.dishName = textInfoV2;
        this.description = textInfoV3;
        this.media = media;
        this.deal = dealInformation;
        this.vendorInfo = vendorInfo;
        this.category = category;
        this.showSeparator = z;
        this.skuRating = rating;
        this.title = textInfoV4;
        this.subtitle = textInfoV5;
        this.icon = str2;
        this.backgroundColor = str3;
    }
}
