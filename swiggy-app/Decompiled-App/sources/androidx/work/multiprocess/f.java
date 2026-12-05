package androidx.work.multiprocess;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f12863a;

    public f(IBinder iBinder) {
        this.f12863a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f12863a;
    }

    @Override // androidx.work.multiprocess.g
    public final void d0(String str) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(g.X0);
            parcelObtain.writeString(str);
            this.f12863a.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // androidx.work.multiprocess.g
    public final void p0(byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(g.X0);
            parcelObtain.writeByteArray(bArr);
            this.f12863a.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
