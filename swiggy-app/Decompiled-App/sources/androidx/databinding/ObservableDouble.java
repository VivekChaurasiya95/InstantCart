package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class ObservableDouble extends c implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableDouble> CREATOR = new r(6);
    static final long serialVersionUID = 1;
    public double b;

    public ObservableDouble(double d2) {
        this.b = d2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void e(double d2) {
        if (d2 != this.b) {
            this.b = d2;
            b();
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeDouble(this.b);
    }
}
