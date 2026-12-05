package androidx.room;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f11799a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f11799a;
    }

    @Override // androidx.room.f
    public final void i(String[] strArr) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(f.O0);
            parcelObtain.writeStringArray(strArr);
            this.f11799a.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
