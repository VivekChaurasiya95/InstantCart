package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class ObservableChar extends c implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableChar> CREATOR = new com.google.android.gms.maps.model.j(5);
    static final long serialVersionUID = 1;
    public char b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.b);
    }
}
