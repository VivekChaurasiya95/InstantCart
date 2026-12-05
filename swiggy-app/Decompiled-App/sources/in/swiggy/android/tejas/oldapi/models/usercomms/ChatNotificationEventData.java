package in.swiggy.android.tejas.oldapi.models.usercomms;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/usercomms/ChatNotificationEventData;", "Landroid/os/Parcelable;", "", "messageId", "Ljava/lang/String;", "getMessageId", "()Ljava/lang/String;", "", "success", "I", "getSuccess", "()I", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ChatNotificationEventData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ChatNotificationEventData> CREATOR = new a();

    @SerializedName("id")
    @NotNull
    private final String messageId;

    @SerializedName("success")
    private final int success;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ChatNotificationEventData(parcel.readString(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new ChatNotificationEventData[i2];
        }
    }

    public ChatNotificationEventData(String str, int i2) {
        str.getClass();
        this.messageId = str;
        this.success = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatNotificationEventData)) {
            return false;
        }
        ChatNotificationEventData chatNotificationEventData = (ChatNotificationEventData) obj;
        return Intrinsics.e(this.messageId, chatNotificationEventData.messageId) && this.success == chatNotificationEventData.success;
    }

    public final int hashCode() {
        return Integer.hashCode(this.success) + (this.messageId.hashCode() * 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.j(this.success, "ChatNotificationEventData(messageId=", this.messageId, ", success=", ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.messageId);
        parcel.writeInt(this.success);
    }
}
