package com.amazon.identity.auth.device.authorization;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public interface IAuthorizationListener extends IInterface {
    public static final String DESCRIPTOR = "com.amazon.identity.auth.device.authorization.IAuthorizationListener";

    public static class Default implements IAuthorizationListener {
        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }

        @Override // com.amazon.identity.auth.device.authorization.IAuthorizationListener
        public final void onCancel(Bundle bundle) {
        }

        @Override // com.amazon.identity.auth.device.authorization.IAuthorizationListener
        public final void onError(com.amazon.identity.auth.device.b bVar) {
        }

        @Override // com.amazon.identity.auth.device.authorization.IAuthorizationListener
        public final void onSuccess(Bundle bundle) {
        }
    }

    public static abstract class Stub extends Binder implements IAuthorizationListener {
        public Stub() {
            attachInterface(this, IAuthorizationListener.DESCRIPTOR);
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            if (i2 == 1598968902) {
                parcel2.writeString(IAuthorizationListener.DESCRIPTOR);
                return true;
            }
            com.amazon.identity.auth.device.b aVar = null;
            if (i2 == 1) {
                parcel.enforceInterface(IAuthorizationListener.DESCRIPTOR);
                onSuccess(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                parcel.enforceInterface(IAuthorizationListener.DESCRIPTOR);
                onCancel(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            }
            parcel.enforceInterface(IAuthorizationListener.DESCRIPTOR);
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.amazon.identity.auth.device.IAuthError");
                aVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof com.amazon.identity.auth.device.b)) ? new com.amazon.identity.auth.device.a(strongBinder) : (com.amazon.identity.auth.device.b) iInterfaceQueryLocalInterface;
            }
            onError(aVar);
            parcel2.writeNoException();
            return true;
        }
    }

    void onCancel(Bundle bundle) throws RemoteException;

    void onError(com.amazon.identity.auth.device.b bVar) throws RemoteException;

    void onSuccess(Bundle bundle) throws RemoteException;
}
