package in.swiggy.android.tejas.oldapi.models.tracknew;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import defpackage.w;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/tracknew/TrackMessage;", "Landroid/os/Parcelable;", "", PayU3DS2Constants.KEY, "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "value", "getValue", "", "showMessage", "Z", "getShowMessage", "()Z", HexAttribute.HEX_ATTR_THREAD_PRI, "getPriority", "icon", "getIcon", "Lin/swiggy/android/tejas/oldapi/models/tracknew/TrackMessageCSSProperty;", "cssProperty", "Lin/swiggy/android/tejas/oldapi/models/tracknew/TrackMessageCSSProperty;", "getCssProperty", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/TrackMessageCSSProperty;", "Ljava/util/ArrayList;", "Lin/swiggy/android/tejas/oldapi/models/tracknew/TrackMessageMetaData;", "metadata", "Ljava/util/ArrayList;", "getMetadata", "()Ljava/util/ArrayList;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TrackMessage implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TrackMessage> CREATOR = new a();

    @SerializedName("css_properties")
    private final TrackMessageCSSProperty cssProperty;

    @SerializedName("icon_id")
    private final String icon;

    @SerializedName(PayU3DS2Constants.KEY)
    private final String key;

    @SerializedName("metadata")
    private final ArrayList<TrackMessageMetaData> metadata;

    @SerializedName(HexAttribute.HEX_ATTR_THREAD_PRI)
    private final String priority;

    @SerializedName("show_message")
    private final boolean showMessage;

    @SerializedName("value")
    private final String value;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            int iA = 0;
            boolean z = true;
            if (parcel.readInt() == 0) {
                z = false;
            }
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            ArrayList arrayList = null;
            TrackMessageCSSProperty trackMessageCSSPropertyCreateFromParcel = parcel.readInt() == 0 ? null : TrackMessageCSSProperty.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                while (iA != i2) {
                    iA = com.swiggy.gandalf.widgets.v2.h.a(TrackMessageMetaData.CREATOR, parcel, arrayList2, iA, 1);
                }
                arrayList = arrayList2;
            }
            return new TrackMessage(string, string2, z, string3, string4, trackMessageCSSPropertyCreateFromParcel, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new TrackMessage[i2];
        }
    }

    public TrackMessage(String str, String str2, boolean z, String str3, String str4, TrackMessageCSSProperty trackMessageCSSProperty, ArrayList arrayList) {
        this.key = str;
        this.value = str2;
        this.showMessage = z;
        this.priority = str3;
        this.icon = str4;
        this.cssProperty = trackMessageCSSProperty;
        this.metadata = arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrackMessage)) {
            return false;
        }
        TrackMessage trackMessage = (TrackMessage) obj;
        return Intrinsics.e(this.key, trackMessage.key) && Intrinsics.e(this.value, trackMessage.value) && this.showMessage == trackMessage.showMessage && Intrinsics.e(this.priority, trackMessage.priority) && Intrinsics.e(this.icon, trackMessage.icon) && Intrinsics.e(this.cssProperty, trackMessage.cssProperty) && Intrinsics.e(this.metadata, trackMessage.metadata);
    }

    public final int hashCode() {
        String str = this.key;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.value;
        int iC = w.c((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.showMessage);
        String str3 = this.priority;
        int iHashCode2 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.icon;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        TrackMessageCSSProperty trackMessageCSSProperty = this.cssProperty;
        int iHashCode4 = (iHashCode3 + (trackMessageCSSProperty == null ? 0 : trackMessageCSSProperty.hashCode())) * 31;
        ArrayList<TrackMessageMetaData> arrayList = this.metadata;
        return iHashCode4 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        String str = this.key;
        String str2 = this.value;
        boolean z = this.showMessage;
        String str3 = this.priority;
        String str4 = this.icon;
        TrackMessageCSSProperty trackMessageCSSProperty = this.cssProperty;
        ArrayList<TrackMessageMetaData> arrayList = this.metadata;
        StringBuilder sbW = w.w("TrackMessage(key=", str, ", value=", str2, ", showMessage=");
        androidx.compose.ui.unit.a.B(sbW, z, ", priority=", str3, ", icon=");
        sbW.append(str4);
        sbW.append(", cssProperty=");
        sbW.append(trackMessageCSSProperty);
        sbW.append(", metadata=");
        return androidx.activity.a.l(")", sbW, arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.key);
        parcel.writeString(this.value);
        parcel.writeInt(this.showMessage ? 1 : 0);
        parcel.writeString(this.priority);
        parcel.writeString(this.icon);
        TrackMessageCSSProperty trackMessageCSSProperty = this.cssProperty;
        if (trackMessageCSSProperty == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            trackMessageCSSProperty.writeToParcel(parcel, i2);
        }
        ArrayList<TrackMessageMetaData> arrayList = this.metadata;
        if (arrayList == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(arrayList.size());
        Iterator<TrackMessageMetaData> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(parcel, i2);
        }
    }
}
