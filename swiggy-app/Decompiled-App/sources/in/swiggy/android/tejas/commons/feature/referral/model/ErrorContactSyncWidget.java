package in.swiggy.android.tejas.commons.feature.referral.model;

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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003JA\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/referral/model/ErrorContactSyncWidget;", "Lin/swiggy/android/tejas/commons/feature/referral/model/ContactSynWidget;", "type", "", EntityTileTextContainer.TITLE, "subtitle", "imageId", "cta", "Lin/swiggy/android/tejas/commons/feature/referral/model/Cta;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/referral/model/Cta;)V", "getType", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getImageId", "getCta", "()Lin/swiggy/android/tejas/commons/feature/referral/model/Cta;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ErrorContactSyncWidget extends ContactSynWidget {

    @SerializedName("cta")
    private final Cta cta;

    @SerializedName("image_id")
    private final String imageId;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    @SerializedName("type")
    @NotNull
    private final String type;

    public ErrorContactSyncWidget(@NotNull String str, @NotNull String str2, String str3, String str4, Cta cta) {
        str.getClass();
        str2.getClass();
        this.type = str;
        this.title = str2;
        this.subtitle = str3;
        this.imageId = str4;
        this.cta = cta;
    }

    public static /* synthetic */ ErrorContactSyncWidget copy$default(ErrorContactSyncWidget errorContactSyncWidget, String str, String str2, String str3, String str4, Cta cta, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = errorContactSyncWidget.type;
        }
        if ((i2 & 2) != 0) {
            str2 = errorContactSyncWidget.title;
        }
        if ((i2 & 4) != 0) {
            str3 = errorContactSyncWidget.subtitle;
        }
        if ((i2 & 8) != 0) {
            str4 = errorContactSyncWidget.imageId;
        }
        if ((i2 & 16) != 0) {
            cta = errorContactSyncWidget.cta;
        }
        Cta cta2 = cta;
        String str5 = str3;
        return errorContactSyncWidget.copy(str, str2, str5, str4, cta2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final ErrorContactSyncWidget copy(@NotNull String type, @NotNull String title, String subtitle, String imageId, Cta cta) {
        type.getClass();
        title.getClass();
        return new ErrorContactSyncWidget(type, title, subtitle, imageId, cta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorContactSyncWidget)) {
            return false;
        }
        ErrorContactSyncWidget errorContactSyncWidget = (ErrorContactSyncWidget) other;
        return Intrinsics.e(this.type, errorContactSyncWidget.type) && Intrinsics.e(this.title, errorContactSyncWidget.title) && Intrinsics.e(this.subtitle, errorContactSyncWidget.subtitle) && Intrinsics.e(this.imageId, errorContactSyncWidget.imageId) && Intrinsics.e(this.cta, errorContactSyncWidget.cta);
    }

    public final Cta getCta() {
        return this.cta;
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

    @Override // in.swiggy.android.tejas.commons.feature.referral.model.ContactSynWidget
    @NotNull
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        int iB = w.b(this.type.hashCode() * 31, 31, this.title);
        String str = this.subtitle;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imageId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Cta cta = this.cta;
        return iHashCode2 + (cta != null ? cta.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.type;
        String str2 = this.title;
        String str3 = this.subtitle;
        String str4 = this.imageId;
        Cta cta = this.cta;
        StringBuilder sbW = w.w("ErrorContactSyncWidget(type=", str, ", title=", str2, ", subtitle=");
        a.z(sbW, str3, ", imageId=", str4, ", cta=");
        sbW.append(cta);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ ErrorContactSyncWidget(String str, String str2, String str3, String str4, Cta cta, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : cta);
    }
}
