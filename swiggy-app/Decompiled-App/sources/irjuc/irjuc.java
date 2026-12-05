package irjuc;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes8.dex */
public interface irjuc extends IInterface {

    /* JADX INFO: renamed from: irjuc.irjuc$irjuc, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0143irjuc extends Binder implements irjuc {

        /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
        public static final /* synthetic */ int f86952irjuc = 0;

        /* JADX INFO: renamed from: irjuc.irjuc$irjuc$irjuc, reason: collision with other inner class name */
        public static class C0144irjuc implements irjuc {

            /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
            public final IBinder f86953irjuc;

            public C0144irjuc(IBinder iBinder) {
                this.f86953irjuc = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f86953irjuc;
            }

            @Override // irjuc.irjuc
            public final String irjuc(String str, String str2, String str3) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.phonepe.app.external.sdksupport.MerchantBridge");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    if (!this.f86953irjuc.transact(1, parcelObtain, parcelObtain2, 0)) {
                        int i2 = AbstractBinderC0143irjuc.f86952irjuc;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }

    String irjuc(String str, String str2, String str3) throws RemoteException;
}
