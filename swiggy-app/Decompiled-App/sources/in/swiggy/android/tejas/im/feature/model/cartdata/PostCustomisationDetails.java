package in.swiggy.android.tejas.im.feature.model.cartdata;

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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/PostCustomisationDetails;", "", "recipientNumber", "", "message", "themeId", "recipientName", "recipientType", "imageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRecipientNumber", "()Ljava/lang/String;", "getMessage", "getThemeId", "getRecipientName", "getRecipientType", "getImageUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PostCustomisationDetails {

    @SerializedName("imageUrl")
    private final String imageUrl;

    @SerializedName("message")
    private final String message;

    @SerializedName("recipientName")
    private final String recipientName;

    @SerializedName("recipientNumber")
    private final String recipientNumber;

    @SerializedName("recipientType")
    private final String recipientType;

    @SerializedName("themeId")
    private final String themeId;

    public /* synthetic */ PostCustomisationDetails(String str, String str2, String str3, String str4, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6);
    }

    public static /* synthetic */ PostCustomisationDetails copy$default(PostCustomisationDetails postCustomisationDetails, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = postCustomisationDetails.recipientNumber;
        }
        if ((i2 & 2) != 0) {
            str2 = postCustomisationDetails.message;
        }
        if ((i2 & 4) != 0) {
            str3 = postCustomisationDetails.themeId;
        }
        if ((i2 & 8) != 0) {
            str4 = postCustomisationDetails.recipientName;
        }
        if ((i2 & 16) != 0) {
            str5 = postCustomisationDetails.recipientType;
        }
        if ((i2 & 32) != 0) {
            str6 = postCustomisationDetails.imageUrl;
        }
        String str7 = str5;
        String str8 = str6;
        return postCustomisationDetails.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRecipientNumber() {
        return this.recipientNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getThemeId() {
        return this.themeId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRecipientName() {
        return this.recipientName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRecipientType() {
        return this.recipientType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final PostCustomisationDetails copy(String recipientNumber, String message, String themeId, String recipientName, String recipientType, String imageUrl) {
        return new PostCustomisationDetails(recipientNumber, message, themeId, recipientName, recipientType, imageUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostCustomisationDetails)) {
            return false;
        }
        PostCustomisationDetails postCustomisationDetails = (PostCustomisationDetails) other;
        return Intrinsics.e(this.recipientNumber, postCustomisationDetails.recipientNumber) && Intrinsics.e(this.message, postCustomisationDetails.message) && Intrinsics.e(this.themeId, postCustomisationDetails.themeId) && Intrinsics.e(this.recipientName, postCustomisationDetails.recipientName) && Intrinsics.e(this.recipientType, postCustomisationDetails.recipientType) && Intrinsics.e(this.imageUrl, postCustomisationDetails.imageUrl);
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getRecipientName() {
        return this.recipientName;
    }

    public final String getRecipientNumber() {
        return this.recipientNumber;
    }

    public final String getRecipientType() {
        return this.recipientType;
    }

    public final String getThemeId() {
        return this.themeId;
    }

    public int hashCode() {
        String str = this.recipientNumber;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.themeId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.recipientName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.recipientType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.imageUrl;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.recipientNumber;
        String str2 = this.message;
        String str3 = this.themeId;
        String str4 = this.recipientName;
        String str5 = this.recipientType;
        String str6 = this.imageUrl;
        StringBuilder sbW = w.w("PostCustomisationDetails(recipientNumber=", str, ", message=", str2, ", themeId=");
        a.z(sbW, str3, ", recipientName=", str4, ", recipientType=");
        return l.w(sbW, str5, ", imageUrl=", str6, ")");
    }

    public PostCustomisationDetails(String str, String str2, String str3, String str4, String str5, String str6) {
        this.recipientNumber = str;
        this.message = str2;
        this.themeId = str3;
        this.recipientName = str4;
        this.recipientType = str5;
        this.imageUrl = str6;
    }

    public PostCustomisationDetails() {
        this(null, null, null, null, null, null, 63, null);
    }
}
