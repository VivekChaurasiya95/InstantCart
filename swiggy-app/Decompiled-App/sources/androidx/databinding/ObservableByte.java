package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class ObservableByte extends c implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableByte> CREATOR = new r(5);
    static final long serialVersionUID = 1;
    public byte b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeByte(this.b);
    }
}
