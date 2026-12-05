package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class ObservableLong extends c implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableLong> CREATOR = new com.google.android.gms.maps.model.j(6);
    static final long serialVersionUID = 1;
    public long b;

    public ObservableLong(long j2) {
        this.b = j2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void e(long j2) {
        if (j2 != this.b) {
            this.b = j2;
            b();
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.b);
    }
}
