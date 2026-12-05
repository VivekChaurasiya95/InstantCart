package com.google.android.play.core.appupdate.internal;

import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.play.core.splitinstall.SplitInstallException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d extends Binder implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22635a;

    public /* synthetic */ d(int i2) {
        this.f22635a = i2;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int i2 = this.f22635a;
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        switch (this.f22635a) {
            case 0:
                if (i2 > 16777215) {
                    if (!super.onTransact(i2, parcel, parcel2, i3)) {
                    }
                    return true;
                }
                parcel.enforceInterface(getInterfaceDescriptor());
                com.google.android.play.core.appupdate.g gVar = (com.google.android.play.core.appupdate.g) this;
                if (i2 == 2) {
                    Parcelable.Creator creator = Bundle.CREATOR;
                    int i4 = e.f22636a;
                    Bundle bundle = (Bundle) (parcel.readInt() != 0 ? (Parcelable) creator.createFromParcel(parcel) : null);
                    int iDataAvail = parcel.dataAvail();
                    if (iDataAvail > 0) {
                        throw new BadParcelableException(androidx.camera.camera2.internal.l.i(iDataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    gVar.k(bundle);
                } else {
                    if (i2 != 3) {
                        return false;
                    }
                    Parcelable.Creator creator2 = Bundle.CREATOR;
                    int i5 = e.f22636a;
                    Bundle bundle2 = (Bundle) (parcel.readInt() != 0 ? (Parcelable) creator2.createFromParcel(parcel) : null);
                    int iDataAvail2 = parcel.dataAvail();
                    if (iDataAvail2 > 0) {
                        throw new BadParcelableException(androidx.camera.camera2.internal.l.i(iDataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                    gVar.d(bundle2);
                }
                return true;
            default:
                if (i2 > 16777215) {
                    if (!super.onTransact(i2, parcel, parcel2, i3)) {
                    }
                    return true;
                }
                parcel.enforceInterface(getInterfaceDescriptor());
                com.google.android.play.core.splitinstall.e eVar = (com.google.android.play.core.splitinstall.e) this;
                switch (i2) {
                    case 2:
                        int i6 = parcel.readInt();
                        Parcelable.Creator creator3 = Bundle.CREATOR;
                        com.google.android.play.core.splitinstall.internal.p.b(parcel);
                        com.google.android.play.core.splitinstall.internal.c cVar = eVar.f22778c.b;
                        com.google.android.gms.tasks.i iVar = eVar.b;
                        cVar.c(iVar);
                        com.google.android.play.core.splitinstall.f.f22779c.d("onStartInstall(%d)", Integer.valueOf(i6));
                        iVar.d(Integer.valueOf(i6));
                        break;
                    case 3:
                        int i7 = parcel.readInt();
                        Parcelable.Creator creator4 = Bundle.CREATOR;
                        com.google.android.play.core.splitinstall.internal.p.b(parcel);
                        eVar.f22778c.b.c(eVar.b);
                        com.google.android.play.core.splitinstall.f.f22779c.d("onCompleteInstall(%d)", Integer.valueOf(i7));
                        break;
                    case 4:
                        int i8 = parcel.readInt();
                        Parcelable.Creator creator5 = Bundle.CREATOR;
                        com.google.android.play.core.splitinstall.internal.p.b(parcel);
                        eVar.f22778c.b.c(eVar.b);
                        com.google.android.play.core.splitinstall.f.f22779c.d("onCancelInstall(%d)", Integer.valueOf(i8));
                        break;
                    case 5:
                        int i9 = parcel.readInt();
                        Parcelable.Creator creator6 = Bundle.CREATOR;
                        com.google.android.play.core.splitinstall.internal.p.b(parcel);
                        eVar.f22778c.b.c(eVar.b);
                        com.google.android.play.core.splitinstall.f.f22779c.d("onGetSession(%d)", Integer.valueOf(i9));
                        break;
                    case 6:
                        Parcelable.Creator creator7 = Bundle.CREATOR;
                        Bundle bundle3 = (Bundle) com.google.android.play.core.splitinstall.internal.p.a(parcel);
                        com.google.android.play.core.splitinstall.internal.p.b(parcel);
                        com.google.android.play.core.splitinstall.internal.c cVar2 = eVar.f22778c.b;
                        com.google.android.gms.tasks.i iVar2 = eVar.b;
                        cVar2.c(iVar2);
                        int i10 = bundle3.getInt("error_code");
                        com.google.android.play.core.splitinstall.f.f22779c.b("onError(%d)", Integer.valueOf(i10));
                        iVar2.c(new SplitInstallException(i10));
                        break;
                    case 7:
                        parcel.createTypedArrayList(Bundle.CREATOR);
                        com.google.android.play.core.splitinstall.internal.p.b(parcel);
                        eVar.f22778c.b.c(eVar.b);
                        com.google.android.play.core.splitinstall.f.f22779c.d("onGetSessionStates", new Object[0]);
                        break;
                    case 8:
                        Parcelable.Creator creator8 = Bundle.CREATOR;
                        com.google.android.play.core.splitinstall.internal.p.b(parcel);
                        eVar.f22778c.b.c(eVar.b);
                        com.google.android.play.core.splitinstall.f.f22779c.d("onDeferredUninstall", new Object[0]);
                        break;
                    case 9:
                        Parcelable.Creator creator9 = Bundle.CREATOR;
                        com.google.android.play.core.splitinstall.internal.p.b(parcel);
                        eVar.f22778c.b.c(eVar.b);
                        com.google.android.play.core.splitinstall.f.f22779c.d("onDeferredInstall", new Object[0]);
                        break;
                    case 10:
                        Parcelable.Creator creator10 = Bundle.CREATOR;
                        com.google.android.play.core.splitinstall.internal.p.b(parcel);
                        eVar.f22778c.b.c(eVar.b);
                        com.google.android.play.core.splitinstall.f.f22779c.d("onGetSplitsForAppUpdate", new Object[0]);
                        break;
                    case 11:
                        Parcelable.Creator creator11 = Bundle.CREATOR;
                        com.google.android.play.core.splitinstall.internal.p.b(parcel);
                        eVar.f22778c.b.c(eVar.b);
                        com.google.android.play.core.splitinstall.f.f22779c.d("onCompleteInstallForAppUpdate", new Object[0]);
                        break;
                    case 12:
                        Parcelable.Creator creator12 = Bundle.CREATOR;
                        com.google.android.play.core.splitinstall.internal.p.b(parcel);
                        eVar.f22778c.b.c(eVar.b);
                        com.google.android.play.core.splitinstall.f.f22779c.d("onDeferredLanguageInstall", new Object[0]);
                        break;
                    case 13:
                        Parcelable.Creator creator13 = Bundle.CREATOR;
                        com.google.android.play.core.splitinstall.internal.p.b(parcel);
                        eVar.f22778c.b.c(eVar.b);
                        com.google.android.play.core.splitinstall.f.f22779c.d("onDeferredLanguageUninstall", new Object[0]);
                        break;
                    default:
                        return false;
                }
                return true;
        }
    }
}
