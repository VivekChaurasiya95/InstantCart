package in.swiggy.android.tejas.commons.feature.referral.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/referral/model/ReferralInfoText;", "Lin/swiggy/android/tejas/commons/feature/referral/model/ContactSynWidget;", "type", "", "header_image", EntityTileTextContainer.TITLE, "subTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getHeader_image", "getTitle", "getSubTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ReferralInfoText extends ContactSynWidget {

    @SerializedName("header_image")
    @NotNull
    private final String header_image;

    @SerializedName("sub_title")
    @NotNull
    private final String subTitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    @SerializedName("type")
    @NotNull
    private final String type;

    public ReferralInfoText(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        a.D(str, str2, str3, str4);
        this.type = str;
        this.header_image = str2;
        this.title = str3;
        this.subTitle = str4;
    }

    public static /* synthetic */ ReferralInfoText copy$default(ReferralInfoText referralInfoText, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = referralInfoText.type;
        }
        if ((i2 & 2) != 0) {
            str2 = referralInfoText.header_image;
        }
        if ((i2 & 4) != 0) {
            str3 = referralInfoText.title;
        }
        if ((i2 & 8) != 0) {
            str4 = referralInfoText.subTitle;
        }
        return referralInfoText.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeader_image() {
        return this.header_image;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    public final ReferralInfoText copy(@NotNull String type, @NotNull String header_image, @NotNull String title, @NotNull String subTitle) {
        type.getClass();
        header_image.getClass();
        title.getClass();
        subTitle.getClass();
        return new ReferralInfoText(type, header_image, title, subTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReferralInfoText)) {
            return false;
        }
        ReferralInfoText referralInfoText = (ReferralInfoText) other;
        return Intrinsics.e(this.type, referralInfoText.type) && Intrinsics.e(this.header_image, referralInfoText.header_image) && Intrinsics.e(this.title, referralInfoText.title) && Intrinsics.e(this.subTitle, referralInfoText.subTitle);
    }

    @NotNull
    public final String getHeader_image() {
        return this.header_image;
    }

    @NotNull
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Override // in.swiggy.android.tejas.commons.feature.referral.model.ContactSynWidget
    @NotNull
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.subTitle.hashCode() + w.b(w.b(this.type.hashCode() * 31, 31, this.header_image), 31, this.title);
    }

    @NotNull
    public String toString() {
        String str = this.type;
        String str2 = this.header_image;
        return l.w(w.w("ReferralInfoText(type=", str, ", header_image=", str2, ", title="), this.title, ", subTitle=", this.subTitle, ")");
    }

    public /* synthetic */ ReferralInfoText(String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ContactSynWidget.INFO_TEXT : str, str2, str3, str4);
    }
}
