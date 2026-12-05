package in.swiggy.android.tejas.oldapi.models.tracknew;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/tracknew/TrackMessageMetaData;", "Landroid/os/Parcelable;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "type", "getType", "setType", "Lin/swiggy/android/tejas/oldapi/models/tracknew/TrackMessageCSSProperty;", "cssProperty", "Lin/swiggy/android/tejas/oldapi/models/tracknew/TrackMessageCSSProperty;", "getCssProperty", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/TrackMessageCSSProperty;", "setCssProperty", "(Lin/swiggy/android/tejas/oldapi/models/tracknew/TrackMessageCSSProperty;)V", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackMessageMetaData implements Parcelable {

    @NotNull
    public static final String TYPE_BODY_TEMP = "body_temp";

    @NotNull
    public static final String TYPE_SAFETY_TAG = "safety_tag";

    @SerializedName("css_properties")
    private TrackMessageCSSProperty cssProperty;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private String text;

    @SerializedName("type")
    private String type;

    @NotNull
    public static final Parcelable.Creator<TrackMessageMetaData> CREATOR = new b();

    public static final class b implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new TrackMessageMetaData(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : TrackMessageCSSProperty.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new TrackMessageMetaData[i2];
        }
    }

    public TrackMessageMetaData(String str, String str2, TrackMessageCSSProperty trackMessageCSSProperty) {
        this.text = str;
        this.type = str2;
        this.cssProperty = trackMessageCSSProperty;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.text);
        parcel.writeString(this.type);
        TrackMessageCSSProperty trackMessageCSSProperty = this.cssProperty;
        if (trackMessageCSSProperty == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            trackMessageCSSProperty.writeToParcel(parcel, i2);
        }
    }
}
