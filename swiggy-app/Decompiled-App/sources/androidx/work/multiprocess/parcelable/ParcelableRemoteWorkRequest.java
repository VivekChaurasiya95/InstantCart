package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.r;
import androidx.work.WorkerParameters;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableRemoteWorkRequest implements Parcelable {
    public static final Parcelable.Creator<ParcelableRemoteWorkRequest> CREATOR = new r(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12876a;
    public final ParcelableWorkerParameters b;

    public ParcelableRemoteWorkRequest(Parcel parcel) {
        this.f12876a = parcel.readString();
        this.b = new ParcelableWorkerParameters(parcel);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f12876a);
        this.b.writeToParcel(parcel, i2);
    }

    public ParcelableRemoteWorkRequest(String str, WorkerParameters workerParameters) {
        this.f12876a = str;
        this.b = new ParcelableWorkerParameters(workerParameters);
    }
}
