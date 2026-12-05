package in.swiggy.android.tejas.commons.feature.referral.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0011HÆ\u0003Jq\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00062"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/referral/model/InviteType1ContactSynWidget;", "Lin/swiggy/android/tejas/commons/feature/referral/model/ContactSynWidget;", "type", "", EntityTileTextContainer.TITLE, "", "Lin/swiggy/android/tejas/commons/feature/referral/model/HighlightedDescription;", "imageId", "cta", "Lin/swiggy/android/tejas/commons/feature/referral/model/Cta;", "secondaryCta", "Lin/swiggy/android/tejas/commons/feature/referral/model/SecondaryCta;", "remind", "Lin/swiggy/android/tejas/commons/feature/referral/model/Referrals;", "tabs", "Lin/swiggy/android/tejas/commons/feature/referral/model/Tab;", "banner", "Lin/swiggy/android/tejas/commons/feature/referral/model/Banner;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/referral/model/Cta;Lin/swiggy/android/tejas/commons/feature/referral/model/SecondaryCta;Lin/swiggy/android/tejas/commons/feature/referral/model/Referrals;Ljava/util/List;Lin/swiggy/android/tejas/commons/feature/referral/model/Banner;)V", "getType", "()Ljava/lang/String;", "getTitle", "()Ljava/util/List;", "getImageId", "getCta", "()Lin/swiggy/android/tejas/commons/feature/referral/model/Cta;", "getSecondaryCta", "()Lin/swiggy/android/tejas/commons/feature/referral/model/SecondaryCta;", "getRemind", "()Lin/swiggy/android/tejas/commons/feature/referral/model/Referrals;", "getTabs", "getBanner", "()Lin/swiggy/android/tejas/commons/feature/referral/model/Banner;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class InviteType1ContactSynWidget extends ContactSynWidget {

    @SerializedName("banner")
    private final Banner banner;

    @SerializedName("cta")
    private final Cta cta;

    @SerializedName("image_id")
    private final String imageId;

    @SerializedName("remind")
    private final Referrals remind;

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

    public /* synthetic */ InviteType1ContactSynWidget(String str, List list, String str2, Cta cta, SecondaryCta secondaryCta, Referrals referrals, List list2, Banner banner, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ContactSynWidget.INVITE_TYPE_1 : str, list, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? null : secondaryCta, (i2 & 32) != 0 ? null : referrals, (i2 & 64) != 0 ? null : list2, (i2 & 128) != 0 ? null : banner);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InviteType1ContactSynWidget copy$default(InviteType1ContactSynWidget inviteType1ContactSynWidget, String str, List list, String str2, Cta cta, SecondaryCta secondaryCta, Referrals referrals, List list2, Banner banner, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = inviteType1ContactSynWidget.type;
        }
        if ((i2 & 2) != 0) {
            list = inviteType1ContactSynWidget.title;
        }
        if ((i2 & 4) != 0) {
            str2 = inviteType1ContactSynWidget.imageId;
        }
        if ((i2 & 8) != 0) {
            cta = inviteType1ContactSynWidget.cta;
        }
        if ((i2 & 16) != 0) {
            secondaryCta = inviteType1ContactSynWidget.secondaryCta;
        }
        if ((i2 & 32) != 0) {
            referrals = inviteType1ContactSynWidget.remind;
        }
        if ((i2 & 64) != 0) {
            list2 = inviteType1ContactSynWidget.tabs;
        }
        if ((i2 & 128) != 0) {
            banner = inviteType1ContactSynWidget.banner;
        }
        List list3 = list2;
        Banner banner2 = banner;
        SecondaryCta secondaryCta2 = secondaryCta;
        Referrals referrals2 = referrals;
        return inviteType1ContactSynWidget.copy(str, list, str2, cta, secondaryCta2, referrals2, list3, banner2);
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

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Cta getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SecondaryCta getSecondaryCta() {
        return this.secondaryCta;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Referrals getRemind() {
        return this.remind;
    }

    public final List<Tab> component7() {
        return this.tabs;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Banner getBanner() {
        return this.banner;
    }

    @NotNull
    public final InviteType1ContactSynWidget copy(@NotNull String type, @NotNull List<HighlightedDescription> title, String imageId, Cta cta, SecondaryCta secondaryCta, Referrals remind, List<Tab> tabs, Banner banner) {
        type.getClass();
        title.getClass();
        return new InviteType1ContactSynWidget(type, title, imageId, cta, secondaryCta, remind, tabs, banner);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InviteType1ContactSynWidget)) {
            return false;
        }
        InviteType1ContactSynWidget inviteType1ContactSynWidget = (InviteType1ContactSynWidget) other;
        return Intrinsics.e(this.type, inviteType1ContactSynWidget.type) && Intrinsics.e(this.title, inviteType1ContactSynWidget.title) && Intrinsics.e(this.imageId, inviteType1ContactSynWidget.imageId) && Intrinsics.e(this.cta, inviteType1ContactSynWidget.cta) && Intrinsics.e(this.secondaryCta, inviteType1ContactSynWidget.secondaryCta) && Intrinsics.e(this.remind, inviteType1ContactSynWidget.remind) && Intrinsics.e(this.tabs, inviteType1ContactSynWidget.tabs) && Intrinsics.e(this.banner, inviteType1ContactSynWidget.banner);
    }

    public final Banner getBanner() {
        return this.banner;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final String getImageId() {
        return this.imageId;
    }

    public final Referrals getRemind() {
        return this.remind;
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
        int iD = l.d(this.type.hashCode() * 31, 31, this.title);
        String str = this.imageId;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        Cta cta = this.cta;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        SecondaryCta secondaryCta = this.secondaryCta;
        int iHashCode3 = (iHashCode2 + (secondaryCta == null ? 0 : secondaryCta.hashCode())) * 31;
        Referrals referrals = this.remind;
        int iHashCode4 = (iHashCode3 + (referrals == null ? 0 : referrals.hashCode())) * 31;
        List<Tab> list = this.tabs;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Banner banner = this.banner;
        return iHashCode5 + (banner != null ? banner.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.type;
        List<HighlightedDescription> list = this.title;
        String str2 = this.imageId;
        Cta cta = this.cta;
        SecondaryCta secondaryCta = this.secondaryCta;
        Referrals referrals = this.remind;
        List<Tab> list2 = this.tabs;
        Banner banner = this.banner;
        StringBuilder sbQ = a1.q("InviteType1ContactSynWidget(type=", str, ", title=", list, ", imageId=");
        sbQ.append(str2);
        sbQ.append(", cta=");
        sbQ.append(cta);
        sbQ.append(", secondaryCta=");
        sbQ.append(secondaryCta);
        sbQ.append(", remind=");
        sbQ.append(referrals);
        sbQ.append(", tabs=");
        sbQ.append(list2);
        sbQ.append(", banner=");
        sbQ.append(banner);
        sbQ.append(")");
        return sbQ.toString();
    }

    public InviteType1ContactSynWidget(@NotNull String str, @NotNull List<HighlightedDescription> list, String str2, Cta cta, SecondaryCta secondaryCta, Referrals referrals, List<Tab> list2, Banner banner) {
        str.getClass();
        list.getClass();
        this.type = str;
        this.title = list;
        this.imageId = str2;
        this.cta = cta;
        this.secondaryCta = secondaryCta;
        this.remind = referrals;
        this.tabs = list2;
        this.banner = banner;
    }
}
