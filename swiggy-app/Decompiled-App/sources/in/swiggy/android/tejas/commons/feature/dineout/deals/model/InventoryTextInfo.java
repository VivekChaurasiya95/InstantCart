package in.swiggy.android.tejas.commons.feature.dineout.deals.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/InventoryTextInfo;", "", EntityTileTextContainer.TITLE, "", "ctaLink", "subtitle", "titleTextColor", "imageId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getCtaLink", "getSubtitle", "getTitleTextColor", "getImageId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class InventoryTextInfo {
    private final String ctaLink;
    private final String imageId;
    private final String subtitle;

    @NotNull
    private final String title;
    private final String titleTextColor;

    public /* synthetic */ InventoryTextInfo(String str, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5);
    }

    public static /* synthetic */ InventoryTextInfo copy$default(InventoryTextInfo inventoryTextInfo, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = inventoryTextInfo.title;
        }
        if ((i2 & 2) != 0) {
            str2 = inventoryTextInfo.ctaLink;
        }
        if ((i2 & 4) != 0) {
            str3 = inventoryTextInfo.subtitle;
        }
        if ((i2 & 8) != 0) {
            str4 = inventoryTextInfo.titleTextColor;
        }
        if ((i2 & 16) != 0) {
            str5 = inventoryTextInfo.imageId;
        }
        String str6 = str5;
        String str7 = str3;
        return inventoryTextInfo.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCtaLink() {
        return this.ctaLink;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitleTextColor() {
        return this.titleTextColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    @NotNull
    public final InventoryTextInfo copy(@NotNull String title, String ctaLink, String subtitle, String titleTextColor, String imageId) {
        title.getClass();
        return new InventoryTextInfo(title, ctaLink, subtitle, titleTextColor, imageId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InventoryTextInfo)) {
            return false;
        }
        InventoryTextInfo inventoryTextInfo = (InventoryTextInfo) other;
        return Intrinsics.e(this.title, inventoryTextInfo.title) && Intrinsics.e(this.ctaLink, inventoryTextInfo.ctaLink) && Intrinsics.e(this.subtitle, inventoryTextInfo.subtitle) && Intrinsics.e(this.titleTextColor, inventoryTextInfo.titleTextColor) && Intrinsics.e(this.imageId, inventoryTextInfo.imageId);
    }

    public final String getCtaLink() {
        return this.ctaLink;
    }

    public final String getImageId() {
        return this.imageId;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final String getTitleTextColor() {
        return this.titleTextColor;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.ctaLink;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.titleTextColor;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.imageId;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.ctaLink;
        String str3 = this.subtitle;
        String str4 = this.titleTextColor;
        String str5 = this.imageId;
        StringBuilder sbW = w.w("InventoryTextInfo(title=", str, ", ctaLink=", str2, ", subtitle=");
        a.z(sbW, str3, ", titleTextColor=", str4, ", imageId=");
        return l.v(sbW, str5, ")");
    }

    public InventoryTextInfo(@NotNull String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        this.title = str;
        this.ctaLink = str2;
        this.subtitle = str3;
        this.titleTextColor = str4;
        this.imageId = str5;
    }
}
