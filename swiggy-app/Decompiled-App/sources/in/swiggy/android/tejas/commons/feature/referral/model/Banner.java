package in.swiggy.android.tejas.commons.feature.referral.model;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/referral/model/Banner;", "", EntityTileTextContainer.TITLE, "", "subtitle", "imageId", "cta", "Lin/swiggy/android/tejas/commons/feature/referral/model/SecondaryCta;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/referral/model/SecondaryCta;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getImageId", "getCta", "()Lin/swiggy/android/tejas/commons/feature/referral/model/SecondaryCta;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Banner {

    @SerializedName("cta")
    @NotNull
    private final SecondaryCta cta;

    @SerializedName("image_id")
    private final String imageId;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    public /* synthetic */ Banner(String str, String str2, String str3, SecondaryCta secondaryCta, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, secondaryCta);
    }

    public static /* synthetic */ Banner copy$default(Banner banner, String str, String str2, String str3, SecondaryCta secondaryCta, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = banner.title;
        }
        if ((i2 & 2) != 0) {
            str2 = banner.subtitle;
        }
        if ((i2 & 4) != 0) {
            str3 = banner.imageId;
        }
        if ((i2 & 8) != 0) {
            secondaryCta = banner.cta;
        }
        return banner.copy(str, str2, str3, secondaryCta);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SecondaryCta getCta() {
        return this.cta;
    }

    @NotNull
    public final Banner copy(String title, String subtitle, String imageId, @NotNull SecondaryCta cta) {
        cta.getClass();
        return new Banner(title, subtitle, imageId, cta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Banner)) {
            return false;
        }
        Banner banner = (Banner) other;
        return Intrinsics.e(this.title, banner.title) && Intrinsics.e(this.subtitle, banner.subtitle) && Intrinsics.e(this.imageId, banner.imageId) && Intrinsics.e(this.cta, banner.cta);
    }

    @NotNull
    public final SecondaryCta getCta() {
        return this.cta;
    }

    public final String getImageId() {
        return this.imageId;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageId;
        return this.cta.hashCode() + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.imageId;
        SecondaryCta secondaryCta = this.cta;
        StringBuilder sbW = w.w("Banner(title=", str, ", subtitle=", str2, ", imageId=");
        sbW.append(str3);
        sbW.append(", cta=");
        sbW.append(secondaryCta);
        sbW.append(")");
        return sbW.toString();
    }

    public Banner(String str, String str2, String str3, @NotNull SecondaryCta secondaryCta) {
        secondaryCta.getClass();
        this.title = str;
        this.subtitle = str2;
        this.imageId = str3;
        this.cta = secondaryCta;
    }
}
