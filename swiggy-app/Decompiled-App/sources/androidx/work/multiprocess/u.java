package androidx.work.multiprocess;

import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import androidx.work.ExistingWorkPolicy;
import androidx.work.multiprocess.parcelable.ParcelableForegroundRequestInfo;
import androidx.work.multiprocess.parcelable.ParcelableUpdateRequest;
import androidx.work.multiprocess.parcelable.ParcelableWorkContinuationImpl;
import androidx.work.multiprocess.parcelable.ParcelableWorkQuery;
import androidx.work.multiprocess.parcelable.ParcelableWorkRequest;
import androidx.work.multiprocess.parcelable.ParcelableWorkRequests;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class u extends Binder implements e {
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f12899c = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.work.impl.q f12900a;

    public u(RemoteWorkManagerService remoteWorkManagerService) {
        attachInterface(this, e.W0);
        this.f12900a = androidx.work.impl.q.e(remoteWorkManagerService);
    }

    @Override // androidx.work.multiprocess.e
    public final void A(byte[] bArr, g gVar) {
        try {
            ParcelableWorkContinuationImpl parcelableWorkContinuationImpl = (ParcelableWorkContinuationImpl) com.facebook.appevents.cloudbridge.c.i0(bArr, ParcelableWorkContinuationImpl.CREATOR);
            androidx.work.impl.q qVar = this.f12900a;
            androidx.work.multiprocess.parcelable.a aVar = parcelableWorkContinuationImpl.f12880a;
            aVar.getClass();
            new t(((androidx.work.impl.utils.taskexecutor.c) this.f12900a.f12702d).f12776a, gVar, (androidx.concurrent.futures.m) new androidx.work.impl.n(qVar, aVar.f12891a, aVar.b, aVar.f12892c, androidx.work.multiprocess.parcelable.a.a(qVar, aVar.f12893d)).a().f12910a, 1).n();
        } catch (Throwable th) {
            h.a(gVar, th);
        }
    }

    @Override // androidx.work.multiprocess.e
    public final void c(String str, g gVar) {
        androidx.work.impl.q qVar = this.f12900a;
        try {
            qVar.getClass();
            new s(((androidx.work.impl.utils.taskexecutor.c) qVar.f12702d).f12776a, gVar, (androidx.concurrent.futures.m) androidx.work.impl.utils.d.d(qVar, str).f12910a, 3).n();
        } catch (Throwable th) {
            h.a(gVar, th);
        }
    }

    @Override // androidx.work.multiprocess.e
    public final void f(byte[] bArr, g gVar) {
        androidx.work.impl.q qVar = this.f12900a;
        try {
            List list = ((ParcelableWorkRequests) com.facebook.appevents.cloudbridge.c.i0(bArr, ParcelableWorkRequests.CREATOR)).f12885a;
            qVar.getClass();
            if (list.isEmpty()) {
                throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
            }
            new t(((androidx.work.impl.utils.taskexecutor.c) qVar.f12702d).f12776a, gVar, (androidx.concurrent.futures.m) new androidx.work.impl.n(qVar, null, ExistingWorkPolicy.KEEP, list, null).a().f12910a, 0).n();
        } catch (Throwable th) {
            h.a(gVar, th);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        String str = e.W0;
        int i4 = 1;
        if (i2 >= 1 && i2 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i2 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        switch (i2) {
            case 1:
                f(parcel.createByteArray(), m.d(parcel.readStrongBinder()));
                return true;
            case 2:
                y(parcel.readString(), parcel.createByteArray(), m.d(parcel.readStrongBinder()));
                return true;
            case 3:
                A(parcel.createByteArray(), m.d(parcel.readStrongBinder()));
                return true;
            case 4:
                String string = parcel.readString();
                g gVarD = m.d(parcel.readStrongBinder());
                androidx.work.impl.q qVar = this.f12900a;
                try {
                    UUID uuidFromString = UUID.fromString(string);
                    qVar.getClass();
                    new s(((androidx.work.impl.utils.taskexecutor.c) qVar.f12702d).f12776a, gVarD, (androidx.concurrent.futures.m) androidx.work.impl.utils.d.c(qVar, uuidFromString).f12910a, i4).n();
                    break;
                } catch (Throwable th) {
                    h.a(gVarD, th);
                }
                return true;
            case 5:
                w0(parcel.readString(), m.d(parcel.readStrongBinder()));
                return true;
            case 6:
                c(parcel.readString(), m.d(parcel.readStrongBinder()));
                return true;
            case 7:
                g gVarD2 = m.d(parcel.readStrongBinder());
                androidx.work.impl.q qVar2 = this.f12900a;
                try {
                    qVar2.getClass();
                    new s(((androidx.work.impl.utils.taskexecutor.c) qVar2.f12702d).f12776a, gVarD2, (androidx.concurrent.futures.m) androidx.work.impl.utils.d.b(qVar2).f12910a, 4).n();
                    break;
                } catch (Throwable th2) {
                    h.a(gVarD2, th2);
                }
                return true;
            case 8:
                byte[] bArrCreateByteArray = parcel.createByteArray();
                g gVarD3 = m.d(parcel.readStrongBinder());
                try {
                    ParcelableWorkQuery parcelableWorkQuery = (ParcelableWorkQuery) com.facebook.appevents.cloudbridge.c.i0(bArrCreateByteArray, ParcelableWorkQuery.CREATOR);
                    androidx.work.impl.q qVar3 = this.f12900a;
                    new s(((androidx.work.impl.utils.taskexecutor.c) qVar3.f12702d).f12776a, gVarD3, androidx.work.impl.utils.n.d(qVar3.f12701c, qVar3.f12702d, parcelableWorkQuery.a()), 5).n();
                    break;
                } catch (Throwable th3) {
                    h.a(gVarD3, th3);
                }
                return true;
            case 9:
                byte[] bArrCreateByteArray2 = parcel.createByteArray();
                g gVarD4 = m.d(parcel.readStrongBinder());
                try {
                    ParcelableUpdateRequest parcelableUpdateRequest = (ParcelableUpdateRequest) com.facebook.appevents.cloudbridge.c.i0(bArrCreateByteArray2, ParcelableUpdateRequest.CREATOR);
                    androidx.work.impl.q qVar4 = this.f12900a;
                    Context context = qVar4.f12700a;
                    androidx.work.impl.utils.taskexecutor.a aVar = qVar4.f12702d;
                    int i5 = 6;
                    new s(((androidx.work.impl.utils.taskexecutor.c) aVar).f12776a, gVarD4, com.facebook.appevents.cloudbridge.c.m(((androidx.work.impl.utils.taskexecutor.c) aVar).f12776a, "updateProgress", new androidx.compose.foundation.gestures.h(i5, new androidx.work.impl.utils.t(qVar4.f12701c, aVar), UUID.fromString(parcelableUpdateRequest.b()), parcelableUpdateRequest.a())), i5).n();
                    break;
                } catch (Throwable th4) {
                    h.a(gVarD4, th4);
                }
                return true;
            case 10:
                byte[] bArrCreateByteArray3 = parcel.createByteArray();
                g gVarD5 = m.d(parcel.readStrongBinder());
                androidx.work.impl.q qVar5 = this.f12900a;
                try {
                    ParcelableForegroundRequestInfo parcelableForegroundRequestInfo = (ParcelableForegroundRequestInfo) com.facebook.appevents.cloudbridge.c.i0(bArrCreateByteArray3, ParcelableForegroundRequestInfo.CREATOR);
                    androidx.work.impl.utils.taskexecutor.a aVar2 = qVar5.f12702d;
                    new s(((androidx.work.impl.utils.taskexecutor.c) aVar2).f12776a, gVarD5, new androidx.work.impl.utils.s(qVar5.f12701c, qVar5.f12704f, aVar2).a(qVar5.f12700a, UUID.fromString(parcelableForegroundRequestInfo.b()), parcelableForegroundRequestInfo.a()), 7).n();
                    break;
                } catch (Throwable th5) {
                    h.a(gVarD5, th5);
                }
                return true;
            default:
                return super.onTransact(i2, parcel, parcel2, i3);
        }
    }

    @Override // androidx.work.multiprocess.e
    public final void w0(String str, g gVar) {
        androidx.work.impl.q qVar = this.f12900a;
        try {
            qVar.getClass();
            new s(((androidx.work.impl.utils.taskexecutor.c) qVar.f12702d).f12776a, gVar, (androidx.concurrent.futures.m) androidx.work.impl.utils.d.e(qVar, str).f12910a, 2).n();
        } catch (Throwable th) {
            h.a(gVar, th);
        }
    }

    @Override // androidx.work.multiprocess.e
    public final void y(String str, byte[] bArr, g gVar) {
        androidx.work.impl.q qVar = this.f12900a;
        try {
            new s(((androidx.work.impl.utils.taskexecutor.c) qVar.f12702d).f12776a, gVar, (androidx.concurrent.futures.m) androidx.work.impl.u.a(((ParcelableWorkRequest) com.facebook.appevents.cloudbridge.c.i0(bArr, ParcelableWorkRequest.CREATOR)).f12884a, qVar, str).f12910a, 0).n();
        } catch (Throwable th) {
            h.a(gVar, th);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
