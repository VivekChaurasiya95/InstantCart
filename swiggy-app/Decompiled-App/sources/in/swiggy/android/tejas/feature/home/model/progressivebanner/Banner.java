package in.swiggy.android.tejas.feature.home.model.progressivebanner;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000bR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010#\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"¨\u0006%"}, d2 = {"Lin/swiggy/android/tejas/feature/home/model/progressivebanner/Banner;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "accessibility", "Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "a", "()Lin/swiggy/android/tejas/commons/listing/accessibility/models/AccessibilityData;", "", "backgroundImageId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "entityId", "c", "entityType", "e", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "frequencyCapping", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "f", "()Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "iconId", "g", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "primaryCta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "h", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "secondaryCta", "i", "Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/TextMessage;", "subtitle", "Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/TextMessage;", "j", "()Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/TextMessage;", EntityTileTextContainer.TITLE, "l", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Banner implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Banner> CREATOR = new a();
    private final AccessibilityData accessibility;
    private final String backgroundImageId;
    private final String entityId;
    private final String entityType;
    private final FrequencyCapping frequencyCapping;
    private final String iconId;
    private final CTA primaryCta;
    private final CTA secondaryCta;
    private final TextMessage subtitle;
    private final TextMessage title;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Banner(parcel.readInt() == 0 ? null : AccessibilityData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : FrequencyCapping.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() == 0 ? null : CTA.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : CTA.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : TextMessage.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? TextMessage.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new Banner[i2];
        }
    }

    public Banner(AccessibilityData accessibilityData, String str, String str2, String str3, FrequencyCapping frequencyCapping, String str4, CTA cta, CTA cta2, TextMessage textMessage, TextMessage textMessage2) {
        this.accessibility = accessibilityData;
        this.backgroundImageId = str;
        this.entityId = str2;
        this.entityType = str3;
        this.frequencyCapping = frequencyCapping;
        this.iconId = str4;
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.subtitle = textMessage;
        this.title = textMessage2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AccessibilityData getAccessibility() {
        return this.accessibility;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBackgroundImageId() {
        return this.backgroundImageId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getEntityId() {
        return this.entityId;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getEntityType() {
        return this.entityType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Banner)) {
            return false;
        }
        Banner banner = (Banner) obj;
        return Intrinsics.e(this.accessibility, banner.accessibility) && Intrinsics.e(this.backgroundImageId, banner.backgroundImageId) && Intrinsics.e(this.entityId, banner.entityId) && Intrinsics.e(this.entityType, banner.entityType) && Intrinsics.e(this.frequencyCapping, banner.frequencyCapping) && Intrinsics.e(this.iconId, banner.iconId) && Intrinsics.e(this.primaryCta, banner.primaryCta) && Intrinsics.e(this.secondaryCta, banner.secondaryCta) && Intrinsics.e(this.subtitle, banner.subtitle) && Intrinsics.e(this.title, banner.title);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final FrequencyCapping getFrequencyCapping() {
        return this.frequencyCapping;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getIconId() {
        return this.iconId;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    public final int hashCode() {
        AccessibilityData accessibilityData = this.accessibility;
        int iHashCode = (accessibilityData == null ? 0 : accessibilityData.hashCode()) * 31;
        String str = this.backgroundImageId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.entityId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.entityType;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        int iHashCode5 = (iHashCode4 + (frequencyCapping == null ? 0 : frequencyCapping.hashCode())) * 31;
        String str4 = this.iconId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        CTA cta = this.primaryCta;
        int iHashCode7 = (iHashCode6 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode8 = (iHashCode7 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        TextMessage textMessage = this.subtitle;
        int iHashCode9 = (iHashCode8 + (textMessage == null ? 0 : textMessage.hashCode())) * 31;
        TextMessage textMessage2 = this.title;
        return iHashCode9 + (textMessage2 != null ? textMessage2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final TextMessage getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final TextMessage getTitle() {
        return this.title;
    }

    public final String toString() {
        AccessibilityData accessibilityData = this.accessibility;
        String str = this.backgroundImageId;
        String str2 = this.entityId;
        String str3 = this.entityType;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        String str4 = this.iconId;
        CTA cta = this.primaryCta;
        CTA cta2 = this.secondaryCta;
        TextMessage textMessage = this.subtitle;
        TextMessage textMessage2 = this.title;
        StringBuilder sb = new StringBuilder("Banner(accessibility=");
        sb.append(accessibilityData);
        sb.append(", backgroundImageId=");
        sb.append(str);
        sb.append(", entityId=");
        androidx.compose.ui.unit.a.z(sb, str2, ", entityType=", str3, ", frequencyCapping=");
        sb.append(frequencyCapping);
        sb.append(", iconId=");
        sb.append(str4);
        sb.append(", primaryCta=");
        sb.append(cta);
        sb.append(", secondaryCta=");
        sb.append(cta2);
        sb.append(", subtitle=");
        sb.append(textMessage);
        sb.append(", title=");
        sb.append(textMessage2);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        AccessibilityData accessibilityData = this.accessibility;
        if (accessibilityData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            accessibilityData.writeToParcel(parcel, i2);
        }
        parcel.writeString(this.backgroundImageId);
        parcel.writeString(this.entityId);
        parcel.writeString(this.entityType);
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        if (frequencyCapping == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            frequencyCapping.writeToParcel(parcel, i2);
        }
        parcel.writeString(this.iconId);
        CTA cta = this.primaryCta;
        if (cta == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            cta.writeToParcel(parcel, i2);
        }
        CTA cta2 = this.secondaryCta;
        if (cta2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            cta2.writeToParcel(parcel, i2);
        }
        TextMessage textMessage = this.subtitle;
        if (textMessage == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            textMessage.writeToParcel(parcel, i2);
        }
        TextMessage textMessage2 = this.title;
        if (textMessage2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            textMessage2.writeToParcel(parcel, i2);
        }
    }
}
