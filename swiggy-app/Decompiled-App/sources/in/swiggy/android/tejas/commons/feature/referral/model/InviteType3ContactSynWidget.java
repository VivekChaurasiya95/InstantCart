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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005HÆ\u0003JK\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006#"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/referral/model/InviteType3ContactSynWidget;", "Lin/swiggy/android/tejas/commons/feature/referral/model/ContactSynWidget;", "type", "", EntityTileTextContainer.TITLE, "", "Lin/swiggy/android/tejas/commons/feature/referral/model/HighlightedDescription;", "imageId", "secondaryCta", "Lin/swiggy/android/tejas/commons/feature/referral/model/SecondaryCta;", "tabs", "Lin/swiggy/android/tejas/commons/feature/referral/model/Tab;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/referral/model/SecondaryCta;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "getTitle", "()Ljava/util/List;", "getImageId", "getSecondaryCta", "()Lin/swiggy/android/tejas/commons/feature/referral/model/SecondaryCta;", "getTabs", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class InviteType3ContactSynWidget extends ContactSynWidget {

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

    public /* synthetic */ InviteType3ContactSynWidget(String str, List list, String str2, SecondaryCta secondaryCta, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ContactSynWidget.INVITE_TYPE_3 : str, list, str2, (i2 & 8) != 0 ? null : secondaryCta, (i2 & 16) != 0 ? null : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InviteType3ContactSynWidget copy$default(InviteType3ContactSynWidget inviteType3ContactSynWidget, String str, List list, String str2, SecondaryCta secondaryCta, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = inviteType3ContactSynWidget.type;
        }
        if ((i2 & 2) != 0) {
            list = inviteType3ContactSynWidget.title;
        }
        if ((i2 & 4) != 0) {
            str2 = inviteType3ContactSynWidget.imageId;
        }
        if ((i2 & 8) != 0) {
            secondaryCta = inviteType3ContactSynWidget.secondaryCta;
        }
        if ((i2 & 16) != 0) {
            list2 = inviteType3ContactSynWidget.tabs;
        }
        List list3 = list2;
        String str3 = str2;
        return inviteType3ContactSynWidget.copy(str, list, str3, secondaryCta, list3);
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

    @NotNull
    public final InviteType3ContactSynWidget copy(@NotNull String type, @NotNull List<HighlightedDescription> title, @NotNull String imageId, SecondaryCta secondaryCta, List<Tab> tabs) {
        type.getClass();
        title.getClass();
        imageId.getClass();
        return new InviteType3ContactSynWidget(type, title, imageId, secondaryCta, tabs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InviteType3ContactSynWidget)) {
            return false;
        }
        InviteType3ContactSynWidget inviteType3ContactSynWidget = (InviteType3ContactSynWidget) other;
        return Intrinsics.e(this.type, inviteType3ContactSynWidget.type) && Intrinsics.e(this.title, inviteType3ContactSynWidget.title) && Intrinsics.e(this.imageId, inviteType3ContactSynWidget.imageId) && Intrinsics.e(this.secondaryCta, inviteType3ContactSynWidget.secondaryCta) && Intrinsics.e(this.tabs, inviteType3ContactSynWidget.tabs);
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
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.type;
        List<HighlightedDescription> list = this.title;
        String str2 = this.imageId;
        SecondaryCta secondaryCta = this.secondaryCta;
        List<Tab> list2 = this.tabs;
        StringBuilder sbQ = a1.q("InviteType3ContactSynWidget(type=", str, ", title=", list, ", imageId=");
        sbQ.append(str2);
        sbQ.append(", secondaryCta=");
        sbQ.append(secondaryCta);
        sbQ.append(", tabs=");
        return a1.m(sbQ, list2, ")");
    }

    public InviteType3ContactSynWidget(@NotNull String str, @NotNull List<HighlightedDescription> list, @NotNull String str2, SecondaryCta secondaryCta, List<Tab> list2) {
        str.getClass();
        list.getClass();
        str2.getClass();
        this.type = str;
        this.title = list;
        this.imageId = str2;
        this.secondaryCta = secondaryCta;
        this.tabs = list2;
    }
}
