package in.swiggy.android.tejas.commons.feature.referral.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 '2\u00020\u0001:\u0001'B[\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J]\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\nHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0013R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013¨\u0006("}, d2 = {"Lin/swiggy/android/tejas/commons/feature/referral/model/MastheadContactSynWidget;", "Lin/swiggy/android/tejas/commons/feature/referral/model/ContactSynWidget;", "type", "", "expandedImageId", "collapsedImageId", "isExpandable", "", "state", "collapsedAspectRatio", "", "expandedAspectRatio", "showFaqIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IIZ)V", "getType", "()Ljava/lang/String;", "getExpandedImageId", "getCollapsedImageId", "()Z", "getState", "getCollapsedAspectRatio", "()I", "getExpandedAspectRatio", "getShowFaqIcon", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "toString", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MastheadContactSynWidget extends ContactSynWidget {

    @NotNull
    public static final String COLLAPSED = "COLLAPSED";

    @NotNull
    public static final String EXPANDED = "EXPANDED";

    @SerializedName("collapsed_aspect_ratio")
    private final int collapsedAspectRatio;

    @SerializedName("collapsed_image_id")
    private final String collapsedImageId;

    @SerializedName("expanded_aspect_ratio")
    private final int expandedAspectRatio;

    @SerializedName("expanded_image_id")
    private final String expandedImageId;

    @SerializedName("is_expandable")
    private final boolean isExpandable;

    @SerializedName("show_faq_icon")
    private final boolean showFaqIcon;

    @SerializedName("state")
    @NotNull
    private final String state;

    @SerializedName("type")
    @NotNull
    private final String type;

    public /* synthetic */ MastheadContactSynWidget(String str, String str2, String str3, boolean z, String str4, int i2, int i3, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? ContactSynWidget.MASTHEAD : str, (i4 & 2) != 0 ? null : str2, (i4 & 4) != 0 ? null : str3, (i4 & 8) != 0 ? false : z, (i4 & 16) != 0 ? "" : str4, (i4 & 32) != 0 ? 1 : i2, (i4 & 64) != 0 ? 1 : i3, (i4 & 128) != 0 ? false : z2);
    }

    public static /* synthetic */ MastheadContactSynWidget copy$default(MastheadContactSynWidget mastheadContactSynWidget, String str, String str2, String str3, boolean z, String str4, int i2, int i3, boolean z2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = mastheadContactSynWidget.type;
        }
        if ((i4 & 2) != 0) {
            str2 = mastheadContactSynWidget.expandedImageId;
        }
        if ((i4 & 4) != 0) {
            str3 = mastheadContactSynWidget.collapsedImageId;
        }
        if ((i4 & 8) != 0) {
            z = mastheadContactSynWidget.isExpandable;
        }
        if ((i4 & 16) != 0) {
            str4 = mastheadContactSynWidget.state;
        }
        if ((i4 & 32) != 0) {
            i2 = mastheadContactSynWidget.collapsedAspectRatio;
        }
        if ((i4 & 64) != 0) {
            i3 = mastheadContactSynWidget.expandedAspectRatio;
        }
        if ((i4 & 128) != 0) {
            z2 = mastheadContactSynWidget.showFaqIcon;
        }
        int i5 = i3;
        boolean z3 = z2;
        String str5 = str4;
        int i6 = i2;
        return mastheadContactSynWidget.copy(str, str2, str3, z, str5, i6, i5, z3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExpandedImageId() {
        return this.expandedImageId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCollapsedImageId() {
        return this.collapsedImageId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsExpandable() {
        return this.isExpandable;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getCollapsedAspectRatio() {
        return this.collapsedAspectRatio;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getExpandedAspectRatio() {
        return this.expandedAspectRatio;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getShowFaqIcon() {
        return this.showFaqIcon;
    }

    @NotNull
    public final MastheadContactSynWidget copy(@NotNull String type, String expandedImageId, String collapsedImageId, boolean isExpandable, @NotNull String state, int collapsedAspectRatio, int expandedAspectRatio, boolean showFaqIcon) {
        type.getClass();
        state.getClass();
        return new MastheadContactSynWidget(type, expandedImageId, collapsedImageId, isExpandable, state, collapsedAspectRatio, expandedAspectRatio, showFaqIcon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MastheadContactSynWidget)) {
            return false;
        }
        MastheadContactSynWidget mastheadContactSynWidget = (MastheadContactSynWidget) other;
        return Intrinsics.e(this.type, mastheadContactSynWidget.type) && Intrinsics.e(this.expandedImageId, mastheadContactSynWidget.expandedImageId) && Intrinsics.e(this.collapsedImageId, mastheadContactSynWidget.collapsedImageId) && this.isExpandable == mastheadContactSynWidget.isExpandable && Intrinsics.e(this.state, mastheadContactSynWidget.state) && this.collapsedAspectRatio == mastheadContactSynWidget.collapsedAspectRatio && this.expandedAspectRatio == mastheadContactSynWidget.expandedAspectRatio && this.showFaqIcon == mastheadContactSynWidget.showFaqIcon;
    }

    public final int getCollapsedAspectRatio() {
        return this.collapsedAspectRatio;
    }

    public final String getCollapsedImageId() {
        return this.collapsedImageId;
    }

    public final int getExpandedAspectRatio() {
        return this.expandedAspectRatio;
    }

    public final String getExpandedImageId() {
        return this.expandedImageId;
    }

    public final boolean getShowFaqIcon() {
        return this.showFaqIcon;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }

    @Override // in.swiggy.android.tejas.commons.feature.referral.model.ContactSynWidget
    @NotNull
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.expandedImageId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.collapsedImageId;
        return Boolean.hashCode(this.showFaqIcon) + l.b(this.expandedAspectRatio, l.b(this.collapsedAspectRatio, w.b(w.c((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.isExpandable), 31, this.state), 31), 31);
    }

    public final boolean isExpandable() {
        return this.isExpandable;
    }

    @NotNull
    public String toString() {
        String str = this.type;
        String str2 = this.expandedImageId;
        String str3 = this.collapsedImageId;
        boolean z = this.isExpandable;
        String str4 = this.state;
        int i2 = this.collapsedAspectRatio;
        int i3 = this.expandedAspectRatio;
        boolean z2 = this.showFaqIcon;
        StringBuilder sbW = w.w("MastheadContactSynWidget(type=", str, ", expandedImageId=", str2, ", collapsedImageId=");
        a.A(sbW, str3, ", isExpandable=", z, ", state=");
        a.y(sbW, str4, ", collapsedAspectRatio=", i2, ", expandedAspectRatio=");
        sbW.append(i3);
        sbW.append(", showFaqIcon=");
        sbW.append(z2);
        sbW.append(")");
        return sbW.toString();
    }

    public MastheadContactSynWidget(@NotNull String str, String str2, String str3, boolean z, @NotNull String str4, int i2, int i3, boolean z2) {
        str.getClass();
        str4.getClass();
        this.type = str;
        this.expandedImageId = str2;
        this.collapsedImageId = str3;
        this.isExpandable = z;
        this.state = str4;
        this.collapsedAspectRatio = i2;
        this.expandedAspectRatio = i3;
        this.showFaqIcon = z2;
    }

    public MastheadContactSynWidget() {
        this(null, null, null, false, null, 0, 0, false, 255, null);
    }
}
