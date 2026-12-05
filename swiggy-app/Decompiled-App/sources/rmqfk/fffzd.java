package rmqfk;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes8.dex */
public final class fffzd extends rmqfk {
    public static final Parcelable.Creator<fffzd> CREATOR = new irjuc();

    public class irjuc implements Parcelable.Creator<fffzd> {
        @Override // android.os.Parcelable.Creator
        public final fffzd createFromParcel(Parcel parcel) {
            return new fffzd(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final fffzd[] newArray(int i2) {
            return new fffzd[i2];
        }
    }

    public fffzd() {
    }

    @Override // rmqfk.rmqfk, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    @Override // rmqfk.rmqfk, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
    }

    public fffzd(Parcel parcel) {
        super(parcel);
    }
}
