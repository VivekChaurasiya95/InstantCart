package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.work.g;
import com.google.android.gms.maps.model.j;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableUpdateRequest implements Parcelable {
    public static final Parcelable.Creator<ParcelableUpdateRequest> CREATOR = new j(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12879a;
    public final ParcelableData b;

    public ParcelableUpdateRequest(Parcel parcel) {
        this.f12879a = parcel.readString();
        this.b = new ParcelableData(parcel);
    }

    public final g a() {
        return this.b.f12873a;
    }

    public final String b() {
        return this.f12879a;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f12879a);
        this.b.writeToParcel(parcel, i2);
    }
}
