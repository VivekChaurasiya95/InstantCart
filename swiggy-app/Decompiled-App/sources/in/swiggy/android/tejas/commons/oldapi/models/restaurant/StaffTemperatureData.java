package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.listing.base.BaseCard;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0005\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/StaffTemperatureData;", "Lin/swiggy/android/tejas/commons/feature/listing/base/BaseCard;", "Landroid/os/Parcelable;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "subTitle", "getSubTitle", "setSubTitle", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/TemperatureRecording;", "recordings", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/TemperatureRecording;", "getRecordings", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/TemperatureRecording;", "setRecordings", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/TemperatureRecording;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StaffTemperatureData extends BaseCard implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<StaffTemperatureData> CREATOR = new a();

    @SerializedName("recordings")
    private TemperatureRecording recordings;

    @SerializedName("subTitle")
    private String subTitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    private String title;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new StaffTemperatureData(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : TemperatureRecording.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new StaffTemperatureData[i2];
        }
    }

    public StaffTemperatureData(String str, String str2, TemperatureRecording temperatureRecording) {
        this.title = str;
        this.subTitle = str2;
        this.recordings = temperatureRecording;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.title);
        parcel.writeString(this.subTitle);
        TemperatureRecording temperatureRecording = this.recordings;
        if (temperatureRecording == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            temperatureRecording.writeToParcel(parcel, i2);
        }
    }
}
