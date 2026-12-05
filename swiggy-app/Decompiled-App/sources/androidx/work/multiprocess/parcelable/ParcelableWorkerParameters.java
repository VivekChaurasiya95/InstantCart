package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.work.WorkerParameters;
import androidx.work.g;
import androidx.work.impl.model.z;
import com.google.android.gms.maps.model.j;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableWorkerParameters implements Parcelable {
    public static final Parcelable.Creator<ParcelableWorkerParameters> CREATOR = new j(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f12886a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f12887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f12888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12890f;

    public ParcelableWorkerParameters(Parcel parcel) {
        this.f12886a = UUID.fromString(parcel.readString());
        this.b = new ParcelableData(parcel).f12873a;
        this.f12887c = new HashSet(parcel.createStringArrayList());
        this.f12888d = new ParcelableRuntimeExtras(parcel).f12878a;
        this.f12889e = parcel.readInt();
        this.f12890f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f12886a.toString());
        new ParcelableData(this.b).writeToParcel(parcel, i2);
        parcel.writeStringList(new ArrayList(this.f12887c));
        ParcelableRuntimeExtras parcelableRuntimeExtras = new ParcelableRuntimeExtras();
        parcelableRuntimeExtras.f12878a = this.f12888d;
        parcelableRuntimeExtras.writeToParcel(parcel, i2);
        parcel.writeInt(this.f12889e);
        parcel.writeInt(this.f12890f);
    }

    public ParcelableWorkerParameters(WorkerParameters workerParameters) {
        this.f12886a = workerParameters.f12340a;
        this.b = workerParameters.b;
        this.f12887c = workerParameters.f12341c;
        this.f12888d = workerParameters.f12342d;
        this.f12889e = workerParameters.f12343e;
        this.f12890f = workerParameters.f12350l;
    }
}
