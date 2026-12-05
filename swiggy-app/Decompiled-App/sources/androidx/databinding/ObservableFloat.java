package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableFloat extends c implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableFloat> CREATOR = new o(1);
    static final long serialVersionUID = 1;
    public float b;

    public ObservableFloat(float f2) {
        this.b = f2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final float e() {
        return this.b;
    }

    public final void f(float f2) {
        if (f2 != this.b) {
            this.b = f2;
            b();
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeFloat(this.b);
    }
}
