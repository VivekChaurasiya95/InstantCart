package com.oplus.flashbacksdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends Binder implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f25082a;

    public l(m mVar) {
        this.f25082a = mVar;
        attachInterface(this, "com.oplus.flashbacksdk.IViewsSession");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        int i4;
        if (i2 == 1598968902) {
            parcel2.writeString("com.oplus.flashbacksdk.IViewsSession");
            return true;
        }
        switch (i2) {
            case 1:
                parcel.enforceInterface("com.oplus.flashbacksdk.IViewsSession");
                int i5 = parcel.readInt();
                synchronized (this.f25082a.f25083a) {
                    try {
                        HashMap map = this.f25082a.f25089h;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : map.entrySet()) {
                            if (((Number) entry.getKey()).intValue() == i5) {
                                if (entry.getValue() == null) {
                                    throw null;
                                }
                                throw new ClassCastException();
                            }
                        }
                        Iterator it = linkedHashMap.entrySet().iterator();
                        while (it.hasNext()) {
                            if (((Map.Entry) it.next()).getValue() != null) {
                                throw new ClassCastException();
                            }
                            m.o.post(new androidx.emoji2.text.m(5));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                parcel2.writeNoException();
                return true;
            case 2:
                parcel.enforceInterface("com.oplus.flashbacksdk.IViewsSession");
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 3:
                parcel.enforceInterface("com.oplus.flashbacksdk.IViewsSession");
                m mVar = this.f25082a;
                mVar.g(mVar.f25093l, false);
                m.o.post(new androidx.emoji2.text.m(this));
                parcel2.writeNoException();
                return true;
            case 4:
                parcel.enforceInterface("com.oplus.flashbacksdk.IViewsSession");
                String packageName = this.f25082a.f25093l.getPackageName();
                packageName.getClass();
                parcel2.writeNoException();
                parcel2.writeString(packageName);
                return true;
            case 5:
                parcel.enforceInterface("com.oplus.flashbacksdk.IViewsSession");
                parcel2.writeNoException();
                parcel2.writeString("AuthCode");
                return true;
            case 6:
                parcel.enforceInterface("com.oplus.flashbacksdk.IViewsSession");
                try {
                    i4 = Integer.parseInt("1.0.2-SNAPSHOT");
                    break;
                } catch (Exception unused) {
                    i4 = -1;
                }
                parcel2.writeNoException();
                parcel2.writeInt(i4);
                return true;
            default:
                return super.onTransact(i2, parcel, parcel2, i3);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
