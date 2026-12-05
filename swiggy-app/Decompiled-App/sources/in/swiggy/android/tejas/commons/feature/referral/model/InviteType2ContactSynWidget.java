package in.swiggy.android.tejas.commons.feature.referral.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\rHÆ\u0003JW\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lin/swiggy/android/tejas/commons/feature/referral/model/InviteType2ContactSynWidget;", "Lin/swiggy/android/tejas/commons/feature/referral/model/ContactSynWidget;", "type", "", EntityTileTextContainer.TITLE, "", "Lin/swiggy/android/tejas/commons/feature/referral/model/HighlightedDescription;", "imageId", "secondaryCta", "Lin/swiggy/android/tejas/commons/feature/referral/model/SecondaryCta;", "tabs", "Lin/swiggy/android/tejas/commons/feature/referral/model/Tab;", "banner", "Lin/swiggy/android/tejas/commons/feature/referral/model/Banner;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/referral/model/SecondaryCta;Ljava/util/List;Lin/swiggy/android/tejas/commons/feature/referral/model/Banner;)V", "getType", "()Ljava/lang/String;", "getTitle", "()Ljava/util/List;", "getImageId", "getSecondaryCta", "()Lin/swiggy/android/tejas/commons/feature/referral/model/SecondaryCta;", "getTabs", "getBanner", "()Lin/swiggy/android/tejas/commons/feature/referral/model/Banner;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class InviteType2ContactSynWidget extends ContactSynWidget {

    @SerializedName("banner")
    private final Banner banner;

    @SerializedName("image_id")
    @NotNull
    private final String imageId;

    @SerializedName("secondary_cta")
    private final SecondaryCta secondaryCta;

    @SerializedName("tabs")
    private final List<Tab> tabs;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final List<HighlightedDescription> title;

    @SerializedName("type")
    @NotNull
    private final String type;

    public /* synthetic */ InviteType2ContactSynWidget(String str, List list, String str2, SecondaryCta secondaryCta, List list2, Banner banner, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ContactSynWidget.INVITE_TYPE_2 : str, list, str2, (i2 & 8) != 0 ? null : secondaryCta, (i2 & 16) != 0 ? null : list2, (i2 & 32) != 0 ? null : banner);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InviteType2ContactSynWidget copy$default(InviteType2ContactSynWidget inviteType2ContactSynWidget, String str, List list, String str2, SecondaryCta secondaryCta, List list2, Banner banner, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = inviteType2ContactSynWidget.type;
        }
        if ((i2 & 2) != 0) {
            list = inviteType2ContactSynWidget.title;
        }
        if ((i2 & 4) != 0) {
            str2 = inviteType2ContactSynWidget.imageId;
        }
        if ((i2 & 8) != 0) {
            secondaryCta = inviteType2ContactSynWidget.secondaryCta;
        }
        if ((i2 & 16) != 0) {
            list2 = inviteType2ContactSynWidget.tabs;
        }
        if ((i2 & 32) != 0) {
            banner = inviteType2ContactSynWidget.banner;
        }
        List list3 = list2;
        Banner banner2 = banner;
        return inviteType2ContactSynWidget.copy(str, list, str2, secondaryCta, list3, banner2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final List<HighlightedDescription> component2() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SecondaryCta getSecondaryCta() {
        return this.secondaryCta;
    }

    public final List<Tab> component5() {
        return this.tabs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Banner getBanner() {
        return this.banner;
    }

    @NotNull
    public final InviteType2ContactSynWidget copy(@NotNull String type, @NotNull List<HighlightedDescription> title, @NotNull String imageId, SecondaryCta secondaryCta, List<Tab> tabs, Banner banner) {
        type.getClass();
        title.getClass();
        imageId.getClass();
        return new InviteType2ContactSynWidget(type, title, imageId, secondaryCta, tabs, banner);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InviteType2ContactSynWidget)) {
            return false;
        }
        InviteType2ContactSynWidget inviteType2ContactSynWidget = (InviteType2ContactSynWidget) other;
        return Intrinsics.e(this.type, inviteType2ContactSynWidget.type) && Intrinsics.e(this.title, inviteType2ContactSynWidget.title) && Intrinsics.e(this.imageId, inviteType2ContactSynWidget.imageId) && Intrinsics.e(this.secondaryCta, inviteType2ContactSynWidget.secondaryCta) && Intrinsics.e(this.tabs, inviteType2ContactSynWidget.tabs) && Intrinsics.e(this.banner, inviteType2ContactSynWidget.banner);
    }

    public final Banner getBanner() {
        return this.banner;
    }

    @NotNull
    public final String getImageId() {
        return this.imageId;
    }

    public final SecondaryCta getSecondaryCta() {
        return this.secondaryCta;
    }

    public final List<Tab> getTabs() {
        return this.tabs;
    }

    @NotNull
    public final List<HighlightedDescription> getTitle() {
        return this.title;
    }

    @Override // in.swiggy.android.tejas.commons.feature.referral.model.ContactSynWidget
    @NotNull
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        int iB = w.b(l.d(this.type.hashCode() * 31, 31, this.title), 31, this.imageId);
        SecondaryCta secondaryCta = this.secondaryCta;
        int iHashCode = (iB + (secondaryCta == null ? 0 : secondaryCta.hashCode())) * 31;
        List<Tab> list = this.tabs;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Banner banner = this.banner;
        return iHashCode2 + (banner != null ? banner.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.type;
        List<HighlightedDescription> list = this.title;
        String str2 = this.imageId;
        SecondaryCta secondaryCta = this.secondaryCta;
        List<Tab> list2 = this.tabs;
        Banner banner = this.banner;
        StringBuilder sbQ = a1.q("InviteType2ContactSynWidget(type=", str, ", title=", list, ", imageId=");
        sbQ.append(str2);
        sbQ.append(", secondaryCta=");
        sbQ.append(secondaryCta);
        sbQ.append(", tabs=");
        sbQ.append(list2);
        sbQ.append(", banner=");
        sbQ.append(banner);
        sbQ.append(")");
        return sbQ.toString();
    }

    public InviteType2ContactSynWidget(@NotNull String str, @NotNull List<HighlightedDescription> list, @NotNull String str2, SecondaryCta secondaryCta, List<Tab> list2, Banner banner) {
        str.getClass();
        list.getClass();
        str2.getClass();
        this.type = str;
        this.title = list;
        this.imageId = str2;
        this.secondaryCta = secondaryCta;
        this.tabs = list2;
        this.banner = banner;
    }
}
