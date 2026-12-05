package androidx.test.internal.util;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class ParcelableIBinder implements Parcelable {
    public static final Parcelable.Creator<ParcelableIBinder> CREATOR = new AnonymousClass1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f12073a;

    /* JADX INFO: renamed from: androidx.test.internal.util.ParcelableIBinder$1, reason: invalid class name */
    public class AnonymousClass1 implements Parcelable.Creator<ParcelableIBinder> {
        @Override // android.os.Parcelable.Creator
        public final ParcelableIBinder createFromParcel(Parcel parcel) {
            return new ParcelableIBinder(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final ParcelableIBinder[] newArray(int i2) {
            return new ParcelableIBinder[i2];
        }
    }

    public ParcelableIBinder(Parcel parcel) {
        this.f12073a = parcel.readStrongBinder();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeStrongBinder(this.f12073a);
    }
}
