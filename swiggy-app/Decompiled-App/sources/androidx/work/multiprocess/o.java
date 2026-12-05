package androidx.work.multiprocess;

import android.os.IBinder;
import android.os.IInterface;
import defpackage.w;
import java.io.Serializable;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {
    public static final androidx.concurrent.futures.p a(Executor executor, com.google.common.util.concurrent.j jVar, l lVar) {
        executor.getClass();
        jVar.getClass();
        androidx.concurrent.futures.q qVar = androidx.concurrent.futures.r.f8887a;
        return androidx.concurrent.futures.r.a(kotlinx.coroutines.n.p(executor).plus(kotlinx.coroutines.n.b()), false, new RemoteExecuteKt$execute$1(jVar, lVar, null));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008f A[Catch: all -> 0x009b, TryCatch #4 {all -> 0x009b, blocks: (B:31:0x008b, B:33:0x008f, B:36:0x009d), top: B:52:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v9, types: [byte[], java.io.Serializable] */
    public static final Serializable b(IInterface iInterface, l lVar, ContinuationImpl continuationImpl) {
        RemoteExecuteKt$execute$2 remoteExecuteKt$execute$2;
        Ref$ObjectRef ref$ObjectRef;
        Throwable th;
        IBinder iBinder;
        if (continuationImpl instanceof RemoteExecuteKt$execute$2) {
            remoteExecuteKt$execute$2 = (RemoteExecuteKt$execute$2) continuationImpl;
            int i2 = remoteExecuteKt$execute$2.f12843e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                remoteExecuteKt$execute$2.f12843e = i2 - Integer.MIN_VALUE;
            } else {
                remoteExecuteKt$execute$2 = new RemoteExecuteKt$execute$2(continuationImpl);
            }
        } else {
            remoteExecuteKt$execute$2 = new RemoteExecuteKt$execute$2(continuationImpl);
        }
        Object obj = remoteExecuteKt$execute$2.f12842d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = remoteExecuteKt$execute$2.f12843e;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefZ = w.z(obj);
            IBinder iBinderAsBinder = iInterface.asBinder();
            try {
                remoteExecuteKt$execute$2.f12840a = iInterface;
                remoteExecuteKt$execute$2.b = ref$ObjectRefZ;
                remoteExecuteKt$execute$2.f12841c = iBinderAsBinder;
                remoteExecuteKt$execute$2.f12843e = 1;
                kotlin.coroutines.j jVar = new kotlin.coroutines.j(kotlin.coroutines.intrinsics.a.c(remoteExecuteKt$execute$2));
                n nVar = new n(jVar, 0);
                ref$ObjectRefZ.f87429a = nVar;
                iBinderAsBinder.linkToDeath(nVar, 0);
                lVar.a(iInterface, new m(jVar));
                Object objA = jVar.a();
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
                ref$ObjectRef = ref$ObjectRefZ;
                obj = objA;
                iBinder = iBinderAsBinder;
            } catch (Throwable th2) {
                ref$ObjectRef = ref$ObjectRefZ;
                th = th2;
                iBinder = iBinderAsBinder;
                if (!(th instanceof CancellationException)) {
                    androidx.work.r.e().d(j.f12866e, "Unable to execute", th);
                }
                throw th;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iBinder = remoteExecuteKt$execute$2.f12841c;
            ref$ObjectRef = remoteExecuteKt$execute$2.b;
            IInterface iInterface2 = remoteExecuteKt$execute$2.f12840a;
            try {
                kotlin.l.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    if (!(th instanceof CancellationException)) {
                        androidx.work.r.e().d(j.f12866e, "Unable to execute", th);
                    }
                    throw th;
                } catch (Throwable th4) {
                    IBinder.DeathRecipient deathRecipient = (IBinder.DeathRecipient) ref$ObjectRef.f87429a;
                    if (deathRecipient != null) {
                        iBinder.getClass();
                        try {
                            iBinder.unlinkToDeath(deathRecipient, 0);
                        } catch (NoSuchElementException unused) {
                        }
                    }
                    throw th4;
                }
            }
        }
        ?? r8 = (byte[]) obj;
        IBinder.DeathRecipient deathRecipient2 = (IBinder.DeathRecipient) ref$ObjectRef.f87429a;
        if (deathRecipient2 != null) {
            iBinder.getClass();
            try {
                iBinder.unlinkToDeath(deathRecipient2, 0);
            } catch (NoSuchElementException unused2) {
            }
        }
        return r8;
    }
}
