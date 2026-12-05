package in.swiggy.android.tejas.oldapi.models.tracknew;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0087\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/tracknew/NbaMetaData;", "Landroid/os/Parcelable;", "", "collectionId", "Ljava/lang/String;", "getCollectionId", "()Ljava/lang/String;", "conversationId", "getConversationId", "searchQuery", "getSearchQuery", "contentUrl", "getContentUrl", AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE, "getContentType", "contentAlignment", "getContentAlignment", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class NbaMetaData implements Parcelable {

    @NotNull
    public static final String HORIZANTAL = "HORIZANTAL";

    @NotNull
    public static final String HORIZONTAL = "HORIZONTAL";

    @NotNull
    public static final String VERTICAL = "VERTICAL";

    @SerializedName("coll_id")
    private final String collectionId;

    @SerializedName("content_alignment")
    private final String contentAlignment;

    @SerializedName("content_type")
    private final String contentType;

    @SerializedName("content_url")
    private final String contentUrl;

    @SerializedName("conversationId")
    private final String conversationId;

    @SerializedName("search_string")
    private final String searchQuery;

    @NotNull
    public static final Parcelable.Creator<NbaMetaData> CREATOR = new b();

    public static final class b implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new NbaMetaData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new NbaMetaData[i2];
        }
    }

    public NbaMetaData(String str, String str2, String str3, String str4, String str5, String str6) {
        this.collectionId = str;
        this.conversationId = str2;
        this.searchQuery = str3;
        this.contentUrl = str4;
        this.contentType = str5;
        this.contentAlignment = str6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NbaMetaData)) {
            return false;
        }
        NbaMetaData nbaMetaData = (NbaMetaData) obj;
        return Intrinsics.e(this.collectionId, nbaMetaData.collectionId) && Intrinsics.e(this.conversationId, nbaMetaData.conversationId) && Intrinsics.e(this.searchQuery, nbaMetaData.searchQuery) && Intrinsics.e(this.contentUrl, nbaMetaData.contentUrl) && Intrinsics.e(this.contentType, nbaMetaData.contentType) && Intrinsics.e(this.contentAlignment, nbaMetaData.contentAlignment);
    }

    public final int hashCode() {
        String str = this.collectionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.conversationId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.searchQuery;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.contentUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.contentType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.contentAlignment;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        String str = this.collectionId;
        String str2 = this.conversationId;
        String str3 = this.searchQuery;
        String str4 = this.contentUrl;
        String str5 = this.contentType;
        String str6 = this.contentAlignment;
        StringBuilder sbW = w.w("NbaMetaData(collectionId=", str, ", conversationId=", str2, ", searchQuery=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", contentUrl=", str4, ", contentType=");
        return androidx.camera.camera2.internal.l.w(sbW, str5, ", contentAlignment=", str6, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.collectionId);
        parcel.writeString(this.conversationId);
        parcel.writeString(this.searchQuery);
        parcel.writeString(this.contentUrl);
        parcel.writeString(this.contentType);
        parcel.writeString(this.contentAlignment);
    }

    public NbaMetaData() {
        this(null, null, null, null, null, null);
    }
}
