package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.r;
import androidx.work.j;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableForegroundRequestInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableForegroundRequestInfo> CREATOR = new r(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12874a;
    public final j b;

    public ParcelableForegroundRequestInfo(Parcel parcel) {
        this.f12874a = parcel.readString();
        this.b = new j(parcel.readInt(), (Notification) parcel.readParcelable(getClass().getClassLoader()), parcel.readInt());
    }

    public final j a() {
        return this.b;
    }

    public final String b() {
        return this.f12874a;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f12874a);
        j jVar = this.b;
        parcel.writeInt(jVar.f12825a);
        parcel.writeInt(jVar.b);
        parcel.writeParcelable(jVar.f12826c, i2);
    }
}
