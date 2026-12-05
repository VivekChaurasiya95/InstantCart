package in.swiggy.android.tejas.commons.feature.dineout.restaurant.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.ui.unit.a;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.FloatyWidgetPosition;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B£\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0000\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0000HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0014HÆ\u0003J¥\u0001\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÆ\u0001J\u0006\u00109\u001a\u00020:J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010>HÖ\u0003J\t\u0010?\u001a\u00020:HÖ\u0001J\t\u0010@\u001a\u00020\u0003HÖ\u0001J\u0016\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020:R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u0006F"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "Landroid/os/Parcelable;", "type", "", "tag", "id", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, ComposeSessionReplayConstants.CSS.PLACEHOLDER, "name", PaymentConstants.URL, "videoCardInfo", "Lin/swiggy/android/tejas/commons/home/model/multicreative/VideoCard;", "position", "Lin/swiggy/android/tejas/commons/oldapi/models/track/pageconfig/FloatyWidgetPosition;", ComposeSessionReplayConstants.CSS.HEIGHT, "Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", ComposeSessionReplayConstants.CSS.WIDTH, "cornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "padding", "Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/home/model/multicreative/VideoCard;Lin/swiggy/android/tejas/commons/oldapi/models/track/pageconfig/FloatyWidgetPosition;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;)V", "getType", "()Ljava/lang/String;", "getTag", "getId", "getDescription", "getPlaceholder", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/Media;", "getName", "getUrl", "getVideoCardInfo", "()Lin/swiggy/android/tejas/commons/home/model/multicreative/VideoCard;", "getPosition", "()Lin/swiggy/android/tejas/commons/oldapi/models/track/pageconfig/FloatyWidgetPosition;", "getHeight", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "getWidth", "getCornerRadius", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "getPadding", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Media implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Media> CREATOR = new Creator();
    private final CornerRadius cornerRadius;
    private final String description;
    private final Dimension height;
    private final String id;
    private final String name;
    private final Padding padding;
    private final Media placeholder;
    private final FloatyWidgetPosition position;
    private final String tag;
    private final String type;
    private final String url;
    private final VideoCard videoCardInfo;
    private final Dimension width;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<Media> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Media createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Media(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Media.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : VideoCard.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : FloatyWidgetPosition.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : Dimension.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Dimension.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : CornerRadius.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Padding.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Media[] newArray(int i2) {
            return new Media[i2];
        }
    }

    public /* synthetic */ Media(String str, String str2, String str3, String str4, Media media, String str5, String str6, VideoCard videoCard, FloatyWidgetPosition floatyWidgetPosition, Dimension dimension, Dimension dimension2, CornerRadius cornerRadius, Padding padding, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : media, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : str6, (i2 & 128) != 0 ? null : videoCard, (i2 & 256) != 0 ? null : floatyWidgetPosition, (i2 & 512) != 0 ? null : dimension, (i2 & 1024) != 0 ? null : dimension2, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : cornerRadius, (i2 & 4096) != 0 ? null : padding);
    }

    public static /* synthetic */ Media copy$default(Media media, String str, String str2, String str3, String str4, Media media2, String str5, String str6, VideoCard videoCard, FloatyWidgetPosition floatyWidgetPosition, Dimension dimension, Dimension dimension2, CornerRadius cornerRadius, Padding padding, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = media.type;
        }
        return media.copy(str, (i2 & 2) != 0 ? media.tag : str2, (i2 & 4) != 0 ? media.id : str3, (i2 & 8) != 0 ? media.description : str4, (i2 & 16) != 0 ? media.placeholder : media2, (i2 & 32) != 0 ? media.name : str5, (i2 & 64) != 0 ? media.url : str6, (i2 & 128) != 0 ? media.videoCardInfo : videoCard, (i2 & 256) != 0 ? media.position : floatyWidgetPosition, (i2 & 512) != 0 ? media.height : dimension, (i2 & 1024) != 0 ? media.width : dimension2, (i2 & Barcode.FORMAT_PDF417) != 0 ? media.cornerRadius : cornerRadius, (i2 & 4096) != 0 ? media.padding : padding);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Dimension getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Dimension getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Padding getPadding() {
        return this.padding;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Media getPlaceholder() {
        return this.placeholder;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final VideoCard getVideoCardInfo() {
        return this.videoCardInfo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final FloatyWidgetPosition getPosition() {
        return this.position;
    }

    @NotNull
    public final Media copy(String type, String tag, String id, String description, Media placeholder, String name, String url, VideoCard videoCardInfo, FloatyWidgetPosition position, Dimension height, Dimension width, CornerRadius cornerRadius, Padding padding) {
        return new Media(type, tag, id, description, placeholder, name, url, videoCardInfo, position, height, width, cornerRadius, padding);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Media)) {
            return false;
        }
        Media media = (Media) other;
        return Intrinsics.e(this.type, media.type) && Intrinsics.e(this.tag, media.tag) && Intrinsics.e(this.id, media.id) && Intrinsics.e(this.description, media.description) && Intrinsics.e(this.placeholder, media.placeholder) && Intrinsics.e(this.name, media.name) && Intrinsics.e(this.url, media.url) && Intrinsics.e(this.videoCardInfo, media.videoCardInfo) && this.position == media.position && Intrinsics.e(this.height, media.height) && Intrinsics.e(this.width, media.width) && Intrinsics.e(this.cornerRadius, media.cornerRadius) && Intrinsics.e(this.padding, media.padding);
    }

    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Dimension getHeight() {
        return this.height;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    public final Media getPlaceholder() {
        return this.placeholder;
    }

    public final FloatyWidgetPosition getPosition() {
        return this.position;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final VideoCard getVideoCardInfo() {
        return this.videoCardInfo;
    }

    public final Dimension getWidth() {
        return this.width;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tag;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.id;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.description;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Media media = this.placeholder;
        int iHashCode5 = (iHashCode4 + (media == null ? 0 : media.hashCode())) * 31;
        String str5 = this.name;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.url;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        VideoCard videoCard = this.videoCardInfo;
        int iHashCode8 = (iHashCode7 + (videoCard == null ? 0 : videoCard.hashCode())) * 31;
        FloatyWidgetPosition floatyWidgetPosition = this.position;
        int iHashCode9 = (iHashCode8 + (floatyWidgetPosition == null ? 0 : floatyWidgetPosition.hashCode())) * 31;
        Dimension dimension = this.height;
        int iHashCode10 = (iHashCode9 + (dimension == null ? 0 : dimension.hashCode())) * 31;
        Dimension dimension2 = this.width;
        int iHashCode11 = (iHashCode10 + (dimension2 == null ? 0 : dimension2.hashCode())) * 31;
        CornerRadius cornerRadius = this.cornerRadius;
        int iHashCode12 = (iHashCode11 + (cornerRadius == null ? 0 : cornerRadius.hashCode())) * 31;
        Padding padding = this.padding;
        return iHashCode12 + (padding != null ? padding.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.type;
        String str2 = this.tag;
        String str3 = this.id;
        String str4 = this.description;
        Media media = this.placeholder;
        String str5 = this.name;
        String str6 = this.url;
        VideoCard videoCard = this.videoCardInfo;
        FloatyWidgetPosition floatyWidgetPosition = this.position;
        Dimension dimension = this.height;
        Dimension dimension2 = this.width;
        CornerRadius cornerRadius = this.cornerRadius;
        Padding padding = this.padding;
        StringBuilder sbW = w.w("Media(type=", str, ", tag=", str2, ", id=");
        a.z(sbW, str3, ", description=", str4, ", placeholder=");
        sbW.append(media);
        sbW.append(", name=");
        sbW.append(str5);
        sbW.append(", url=");
        sbW.append(str6);
        sbW.append(", videoCardInfo=");
        sbW.append(videoCard);
        sbW.append(", position=");
        sbW.append(floatyWidgetPosition);
        sbW.append(", height=");
        sbW.append(dimension);
        sbW.append(", width=");
        sbW.append(dimension2);
        sbW.append(", cornerRadius=");
        sbW.append(cornerRadius);
        sbW.append(", padding=");
        sbW.append(padding);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.type);
        dest.writeString(this.tag);
        dest.writeString(this.id);
        dest.writeString(this.description);
        Media media = this.placeholder;
        if (media == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            media.writeToParcel(dest, flags);
        }
        dest.writeString(this.name);
        dest.writeString(this.url);
        VideoCard videoCard = this.videoCardInfo;
        if (videoCard == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            videoCard.writeToParcel(dest, flags);
        }
        FloatyWidgetPosition floatyWidgetPosition = this.position;
        if (floatyWidgetPosition == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(floatyWidgetPosition.name());
        }
        Dimension dimension = this.height;
        if (dimension == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dimension.writeToParcel(dest, flags);
        }
        Dimension dimension2 = this.width;
        if (dimension2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dimension2.writeToParcel(dest, flags);
        }
        CornerRadius cornerRadius = this.cornerRadius;
        if (cornerRadius == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cornerRadius.writeToParcel(dest, flags);
        }
        Padding padding = this.padding;
        if (padding == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            padding.writeToParcel(dest, flags);
        }
    }

    public Media(String str, String str2, String str3, String str4, Media media, String str5, String str6, VideoCard videoCard, FloatyWidgetPosition floatyWidgetPosition, Dimension dimension, Dimension dimension2, CornerRadius cornerRadius, Padding padding) {
        this.type = str;
        this.tag = str2;
        this.id = str3;
        this.description = str4;
        this.placeholder = media;
        this.name = str5;
        this.url = str6;
        this.videoCardInfo = videoCard;
        this.position = floatyWidgetPosition;
        this.height = dimension;
        this.width = dimension2;
        this.cornerRadius = cornerRadius;
        this.padding = padding;
    }

    public Media() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null);
    }
}
