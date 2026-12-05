package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends Binder implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f11824a;

    public j(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f11824a = multiInstanceInvalidationService;
        attachInterface(this, g.P0);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        k kVar;
        String str = g.P0;
        if (i2 >= 1 && i2 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i2 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        int i4 = 0;
        f fVar = null;
        f fVar2 = null;
        if (i2 == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(f.O0);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof f)) {
                    e eVar = new e();
                    eVar.f11799a = strongBinder;
                    fVar = eVar;
                } else {
                    fVar = (f) iInterfaceQueryLocalInterface;
                }
            }
            String string = parcel.readString();
            fVar.getClass();
            if (string != null) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = this.f11824a;
                synchronized (multiInstanceInvalidationService.f11613c) {
                    try {
                        int i5 = multiInstanceInvalidationService.f11612a + 1;
                        multiInstanceInvalidationService.f11612a = i5;
                        if (multiInstanceInvalidationService.f11613c.register(fVar, Integer.valueOf(i5))) {
                            multiInstanceInvalidationService.b.put(Integer.valueOf(i5), string);
                            i4 = i5;
                        } else {
                            multiInstanceInvalidationService.f11612a--;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            parcel2.writeNoException();
            parcel2.writeInt(i4);
            return true;
        }
        if (i2 == 2) {
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(f.O0);
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof f)) {
                    e eVar2 = new e();
                    eVar2.f11799a = strongBinder2;
                    fVar2 = eVar2;
                } else {
                    fVar2 = (f) iInterfaceQueryLocalInterface2;
                }
            }
            int i6 = parcel.readInt();
            fVar2.getClass();
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.f11824a;
            synchronized (multiInstanceInvalidationService2.f11613c) {
                multiInstanceInvalidationService2.f11613c.unregister(fVar2);
            }
            parcel2.writeNoException();
            return true;
        }
        if (i2 != 3) {
            return super.onTransact(i2, parcel, parcel2, i3);
        }
        int i7 = parcel.readInt();
        String[] strArrCreateStringArray = parcel.createStringArray();
        strArrCreateStringArray.getClass();
        MultiInstanceInvalidationService multiInstanceInvalidationService3 = this.f11824a;
        synchronized (multiInstanceInvalidationService3.f11613c) {
            String str2 = (String) multiInstanceInvalidationService3.b.get(Integer.valueOf(i7));
            if (str2 == null) {
                Log.w("ROOM", "Remote invalidation client ID not registered");
            } else {
                int iBeginBroadcast = multiInstanceInvalidationService3.f11613c.beginBroadcast();
                while (true) {
                    kVar = multiInstanceInvalidationService3.f11613c;
                    if (i4 >= iBeginBroadcast) {
                        break;
                    }
                    try {
                        Object broadcastCookie = kVar.getBroadcastCookie(i4);
                        broadcastCookie.getClass();
                        Integer num = (Integer) broadcastCookie;
                        int iIntValue = num.intValue();
                        String str3 = (String) multiInstanceInvalidationService3.b.get(num);
                        if (i7 != iIntValue && str2.equals(str3)) {
                            try {
                                ((f) multiInstanceInvalidationService3.f11613c.getBroadcastItem(i4)).i(strArrCreateStringArray);
                            } catch (RemoteException e2) {
                                Log.w("ROOM", "Error invoking a remote callback", e2);
                            }
                        }
                        i4++;
                    } catch (Throwable th2) {
                        multiInstanceInvalidationService3.f11613c.finishBroadcast();
                        throw th2;
                    }
                }
                kVar.finishBroadcast();
            }
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
