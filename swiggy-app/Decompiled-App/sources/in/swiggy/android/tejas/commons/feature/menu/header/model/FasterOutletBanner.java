package in.swiggy.android.tejas.commons.feature.menu.header.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.oldapi.models.menu.FastestOutletViewType;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b!\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001cJ\t\u0010(\u001a\u00020\fHÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003Jp\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0003J\t\u00101\u001a\u00020\nHÖ\u0001J\t\u00102\u001a\u00020\bHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u000e\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0016\u0010\u000f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018¨\u00063"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/menu/header/model/FasterOutletBanner;", "Ljava/io/Serializable;", "fastestOutletViewType", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/FastestOutletViewType;", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/TextMessage;", "subTitle", "siblingOutletId", "", "deliveryTime", "", "deliveryFees", "", "lm_distance", "areaName", "slaString", "<init>", "(Lin/swiggy/android/tejas/commons/oldapi/models/menu/FastestOutletViewType;Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/TextMessage;Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/TextMessage;Ljava/lang/String;ILjava/lang/Float;FLjava/lang/String;Ljava/lang/String;)V", "getFastestOutletViewType", "()Lin/swiggy/android/tejas/commons/oldapi/models/menu/FastestOutletViewType;", "getTitle", "()Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/TextMessage;", "getSubTitle", "getSiblingOutletId", "()Ljava/lang/String;", "getDeliveryTime", "()I", "getDeliveryFees", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getLm_distance", "()F", "getAreaName", "getSlaString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lin/swiggy/android/tejas/commons/oldapi/models/menu/FastestOutletViewType;Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/TextMessage;Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/TextMessage;Ljava/lang/String;ILjava/lang/Float;FLjava/lang/String;Ljava/lang/String;)Lin/swiggy/android/tejas/commons/feature/menu/header/model/FasterOutletBanner;", "equals", "", "other", "", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class FasterOutletBanner implements Serializable {

    @SerializedName("area_name")
    @NotNull
    private final String areaName;

    @SerializedName("delivery_fees")
    private final Float deliveryFees;

    @SerializedName("delivery_time")
    private final int deliveryTime;

    @SerializedName("fastest_outlet_view_type")
    @NotNull
    private final FastestOutletViewType fastestOutletViewType;

    @SerializedName("lm_distance")
    private final float lm_distance;

    @SerializedName("sibling_outlet_id")
    private final String siblingOutletId;

    @SerializedName("sla_string")
    @NotNull
    private final String slaString;

    @SerializedName("sub_title")
    private final TextMessage subTitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final TextMessage title;

    public /* synthetic */ FasterOutletBanner(FastestOutletViewType fastestOutletViewType, TextMessage textMessage, TextMessage textMessage2, String str, int i2, Float f2, float f3, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(fastestOutletViewType, (i3 & 2) != 0 ? null : textMessage, (i3 & 4) != 0 ? null : textMessage2, (i3 & 8) != 0 ? null : str, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? Float.valueOf(b.DEFAULT_ASPECT_RATIO) : f2, (i3 & 64) != 0 ? 0.0f : f3, str2, str3);
    }

    public static /* synthetic */ FasterOutletBanner copy$default(FasterOutletBanner fasterOutletBanner, FastestOutletViewType fastestOutletViewType, TextMessage textMessage, TextMessage textMessage2, String str, int i2, Float f2, float f3, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            fastestOutletViewType = fasterOutletBanner.fastestOutletViewType;
        }
        if ((i3 & 2) != 0) {
            textMessage = fasterOutletBanner.title;
        }
        if ((i3 & 4) != 0) {
            textMessage2 = fasterOutletBanner.subTitle;
        }
        if ((i3 & 8) != 0) {
            str = fasterOutletBanner.siblingOutletId;
        }
        if ((i3 & 16) != 0) {
            i2 = fasterOutletBanner.deliveryTime;
        }
        if ((i3 & 32) != 0) {
            f2 = fasterOutletBanner.deliveryFees;
        }
        if ((i3 & 64) != 0) {
            f3 = fasterOutletBanner.lm_distance;
        }
        if ((i3 & 128) != 0) {
            str2 = fasterOutletBanner.areaName;
        }
        if ((i3 & 256) != 0) {
            str3 = fasterOutletBanner.slaString;
        }
        String str4 = str2;
        String str5 = str3;
        Float f4 = f2;
        float f5 = f3;
        int i4 = i2;
        TextMessage textMessage3 = textMessage2;
        return fasterOutletBanner.copy(fastestOutletViewType, textMessage, textMessage3, str, i4, f4, f5, str4, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FastestOutletViewType getFastestOutletViewType() {
        return this.fastestOutletViewType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextMessage getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextMessage getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSiblingOutletId() {
        return this.siblingOutletId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDeliveryTime() {
        return this.deliveryTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Float getDeliveryFees() {
        return this.deliveryFees;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getLm_distance() {
        return this.lm_distance;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAreaName() {
        return this.areaName;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSlaString() {
        return this.slaString;
    }

    @NotNull
    public final FasterOutletBanner copy(@NotNull FastestOutletViewType fastestOutletViewType, TextMessage title, TextMessage subTitle, String siblingOutletId, int deliveryTime, Float deliveryFees, float lm_distance, @NotNull String areaName, @NotNull String slaString) {
        fastestOutletViewType.getClass();
        areaName.getClass();
        slaString.getClass();
        return new FasterOutletBanner(fastestOutletViewType, title, subTitle, siblingOutletId, deliveryTime, deliveryFees, lm_distance, areaName, slaString);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FasterOutletBanner)) {
            return false;
        }
        FasterOutletBanner fasterOutletBanner = (FasterOutletBanner) other;
        return this.fastestOutletViewType == fasterOutletBanner.fastestOutletViewType && Intrinsics.e(this.title, fasterOutletBanner.title) && Intrinsics.e(this.subTitle, fasterOutletBanner.subTitle) && Intrinsics.e(this.siblingOutletId, fasterOutletBanner.siblingOutletId) && this.deliveryTime == fasterOutletBanner.deliveryTime && Intrinsics.e(this.deliveryFees, fasterOutletBanner.deliveryFees) && Float.compare(this.lm_distance, fasterOutletBanner.lm_distance) == 0 && Intrinsics.e(this.areaName, fasterOutletBanner.areaName) && Intrinsics.e(this.slaString, fasterOutletBanner.slaString);
    }

    @NotNull
    public final String getAreaName() {
        return this.areaName;
    }

    public final Float getDeliveryFees() {
        return this.deliveryFees;
    }

    public final int getDeliveryTime() {
        return this.deliveryTime;
    }

    @NotNull
    public final FastestOutletViewType getFastestOutletViewType() {
        return this.fastestOutletViewType;
    }

    public final float getLm_distance() {
        return this.lm_distance;
    }

    public final String getSiblingOutletId() {
        return this.siblingOutletId;
    }

    @NotNull
    public final String getSlaString() {
        return this.slaString;
    }

    public final TextMessage getSubTitle() {
        return this.subTitle;
    }

    public final TextMessage getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.fastestOutletViewType.hashCode() * 31;
        TextMessage textMessage = this.title;
        int iHashCode2 = (iHashCode + (textMessage == null ? 0 : textMessage.hashCode())) * 31;
        TextMessage textMessage2 = this.subTitle;
        int iHashCode3 = (iHashCode2 + (textMessage2 == null ? 0 : textMessage2.hashCode())) * 31;
        String str = this.siblingOutletId;
        int iB = l.b(this.deliveryTime, (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31, 31);
        Float f2 = this.deliveryFees;
        return this.slaString.hashCode() + w.b(a1.c(this.lm_distance, (iB + (f2 != null ? f2.hashCode() : 0)) * 31, 31), 31, this.areaName);
    }

    @NotNull
    public String toString() {
        FastestOutletViewType fastestOutletViewType = this.fastestOutletViewType;
        TextMessage textMessage = this.title;
        TextMessage textMessage2 = this.subTitle;
        String str = this.siblingOutletId;
        int i2 = this.deliveryTime;
        Float f2 = this.deliveryFees;
        float f3 = this.lm_distance;
        String str2 = this.areaName;
        String str3 = this.slaString;
        StringBuilder sb = new StringBuilder("FasterOutletBanner(fastestOutletViewType=");
        sb.append(fastestOutletViewType);
        sb.append(", title=");
        sb.append(textMessage);
        sb.append(", subTitle=");
        sb.append(textMessage2);
        sb.append(", siblingOutletId=");
        sb.append(str);
        sb.append(", deliveryTime=");
        sb.append(i2);
        sb.append(", deliveryFees=");
        sb.append(f2);
        sb.append(", lm_distance=");
        sb.append(f3);
        sb.append(", areaName=");
        sb.append(str2);
        sb.append(", slaString=");
        return l.v(sb, str3, ")");
    }

    public FasterOutletBanner(@NotNull FastestOutletViewType fastestOutletViewType, TextMessage textMessage, TextMessage textMessage2, String str, int i2, Float f2, float f3, @NotNull String str2, @NotNull String str3) {
        fastestOutletViewType.getClass();
        str2.getClass();
        str3.getClass();
        this.fastestOutletViewType = fastestOutletViewType;
        this.title = textMessage;
        this.subTitle = textMessage2;
        this.siblingOutletId = str;
        this.deliveryTime = i2;
        this.deliveryFees = f2;
        this.lm_distance = f3;
        this.areaName = str2;
        this.slaString = str3;
    }
}
