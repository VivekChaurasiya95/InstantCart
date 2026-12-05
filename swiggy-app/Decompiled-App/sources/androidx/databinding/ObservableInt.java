package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableInt extends c implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableInt> CREATOR = new o(2);
    static final long serialVersionUID = 1;
    public int b;

    public ObservableInt(int i2) {
        this.b = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int e() {
        return this.b;
    }

    public final void f(int i2) {
        if (i2 != this.b) {
            this.b = i2;
            b();
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.b);
    }
}
