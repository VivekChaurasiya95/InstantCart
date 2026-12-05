package androidx.work.multiprocess;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f12862a;

    public d(IBinder iBinder) {
        this.f12862a = iBinder;
    }

    @Override // androidx.work.multiprocess.e
    public final void A(byte[] bArr, g gVar) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(e.W0);
            parcelObtain.writeByteArray(bArr);
            parcelObtain.writeStrongInterface(gVar);
            this.f12862a.transact(3, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f12862a;
    }

    @Override // androidx.work.multiprocess.e
    public final void c(String str, g gVar) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(e.W0);
            parcelObtain.writeString(str);
            parcelObtain.writeStrongInterface(gVar);
            this.f12862a.transact(6, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // androidx.work.multiprocess.e
    public final void f(byte[] bArr, g gVar) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(e.W0);
            parcelObtain.writeByteArray(bArr);
            parcelObtain.writeStrongInterface(gVar);
            this.f12862a.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // androidx.work.multiprocess.e
    public final void w0(String str, g gVar) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(e.W0);
            parcelObtain.writeString(str);
            parcelObtain.writeStrongInterface(gVar);
            this.f12862a.transact(5, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // androidx.work.multiprocess.e
    public final void y(String str, byte[] bArr, g gVar) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(e.W0);
            parcelObtain.writeString(str);
            parcelObtain.writeByteArray(bArr);
            parcelObtain.writeStrongInterface(gVar);
            this.f12862a.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
