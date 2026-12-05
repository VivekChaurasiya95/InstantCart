package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import kotlin.Result;

/* JADX INFO: loaded from: classes.dex */
public final class m extends Binder implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.coroutines.j f12870a;

    public m(kotlin.coroutines.j jVar) {
        this.f12870a = jVar;
        attachInterface(this, g.X0);
    }

    public static g d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(g.X0);
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof g)) ? new f(iBinder) : (g) iInterfaceQueryLocalInterface;
    }

    @Override // androidx.work.multiprocess.g
    public final void d0(String str) {
        kotlin.k kVar = Result.b;
        this.f12870a.resumeWith(new Result.Failure(new RuntimeException(str)));
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        String str = g.X0;
        if (i2 >= 1 && i2 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i2 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i2 == 1) {
            p0(parcel.createByteArray());
        } else {
            if (i2 != 2) {
                return super.onTransact(i2, parcel, parcel2, i3);
            }
            d0(parcel.readString());
        }
        return true;
    }

    @Override // androidx.work.multiprocess.g
    public final void p0(byte[] bArr) {
        bArr.getClass();
        kotlin.k kVar = Result.b;
        this.f12870a.resumeWith(bArr);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
