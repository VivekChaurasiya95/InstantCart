package android.support.v4.os;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.j;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new j(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f111a;

    public void a(int i2, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        synchronized (this) {
            try {
                if (this.f111a == null) {
                    this.f111a = new c(this);
                }
                parcel.writeStrongBinder(this.f111a.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
