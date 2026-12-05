package in.swiggy.android.tejas.oldapi.models.usercomms;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/usercomms/ChatSmartChoice;", "Landroid/os/Parcelable;", "", "selectionResponseId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "c", "enhancedText", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ChatSmartChoice implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ChatSmartChoice> CREATOR = new a();

    @SerializedName("enhancedText")
    private final String enhancedText;

    @SerializedName("response")
    private final String selectionResponseId;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    @NotNull
    private final String text;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ChatSmartChoice(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new ChatSmartChoice[i2];
        }
    }

    public ChatSmartChoice(String str, String str2, String str3) {
        str2.getClass();
        this.selectionResponseId = str;
        this.text = str2;
        this.enhancedText = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEnhancedText() {
        return this.enhancedText;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getSelectionResponseId() {
        return this.selectionResponseId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatSmartChoice)) {
            return false;
        }
        ChatSmartChoice chatSmartChoice = (ChatSmartChoice) obj;
        return Intrinsics.e(this.selectionResponseId, chatSmartChoice.selectionResponseId) && Intrinsics.e(this.text, chatSmartChoice.text) && Intrinsics.e(this.enhancedText, chatSmartChoice.enhancedText);
    }

    public final int hashCode() {
        String str = this.selectionResponseId;
        int iB = w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.text);
        String str2 = this.enhancedText;
        return iB + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.selectionResponseId;
        String str2 = this.text;
        return l.v(w.w("ChatSmartChoice(selectionResponseId=", str, ", text=", str2, ", enhancedText="), this.enhancedText, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.selectionResponseId);
        parcel.writeString(this.text);
        parcel.writeString(this.enhancedText);
    }
}
