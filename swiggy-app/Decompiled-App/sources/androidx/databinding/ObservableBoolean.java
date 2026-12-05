package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableBoolean extends c implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableBoolean> CREATOR = new o(0);
    static final long serialVersionUID = 1;
    public boolean b;

    public ObservableBoolean(boolean z) {
        this.b = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean e() {
        return this.b;
    }

    public final void f(boolean z) {
        if (z != this.b) {
            this.b = z;
            b();
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.b ? 1 : 0);
    }
}
