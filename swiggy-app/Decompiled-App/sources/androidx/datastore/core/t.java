package androidx.datastore.core;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.sync.c f10363a;
    public final androidx.appcompat.app.v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f0 f10364c;

    public t(String str) {
        str.getClass();
        this.f10363a = kotlinx.coroutines.sync.d.a();
        this.b = new androidx.appcompat.app.v(8);
        this.f10364c = new f0(new SingleProcessCoordinator$updateNotifications$1(2, null));
    }

    public final Integer a() {
        return new Integer(((AtomicInteger) this.b.b).get());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r8 == r1) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [androidx.datastore.core.t] */
    /* JADX WARN: Type inference failed for: r6v1, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Function1 function1, ContinuationImpl continuationImpl) {
        SingleProcessCoordinator$lock$1 singleProcessCoordinator$lock$1;
        kotlinx.coroutines.sync.c cVar;
        if (continuationImpl instanceof SingleProcessCoordinator$lock$1) {
            singleProcessCoordinator$lock$1 = (SingleProcessCoordinator$lock$1) continuationImpl;
            int i2 = singleProcessCoordinator$lock$1.f10290e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                singleProcessCoordinator$lock$1.f10290e = i2 - Integer.MIN_VALUE;
            } else {
                singleProcessCoordinator$lock$1 = new SingleProcessCoordinator$lock$1(this, continuationImpl);
            }
        } else {
            singleProcessCoordinator$lock$1 = new SingleProcessCoordinator$lock$1(this, continuationImpl);
        }
        Object objInvoke = singleProcessCoordinator$lock$1.f10288c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = singleProcessCoordinator$lock$1.f10290e;
        try {
            if (i3 == 0) {
                kotlin.l.b(objInvoke);
                singleProcessCoordinator$lock$1.f10287a = function1;
                kotlinx.coroutines.sync.c cVar2 = this.f10363a;
                singleProcessCoordinator$lock$1.b = cVar2;
                singleProcessCoordinator$lock$1.f10290e = 1;
                Object objA = cVar2.a(singleProcessCoordinator$lock$1);
                cVar = cVar2;
                if (objA != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                kotlinx.coroutines.sync.c cVar3 = singleProcessCoordinator$lock$1.b;
                function1 = (Function1) singleProcessCoordinator$lock$1.f10287a;
                kotlin.l.b(objInvoke);
                cVar = cVar3;
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlinx.coroutines.sync.a aVar = (kotlinx.coroutines.sync.a) singleProcessCoordinator$lock$1.f10287a;
                kotlin.l.b(objInvoke);
                this = aVar;
            }
            this.e(null);
            return objInvoke;
            singleProcessCoordinator$lock$1.f10287a = cVar;
            singleProcessCoordinator$lock$1.b = null;
            singleProcessCoordinator$lock$1.f10290e = 2;
            objInvoke = function1.invoke(singleProcessCoordinator$lock$1);
            this = cVar;
        } catch (Throwable th) {
            this.e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        SingleProcessCoordinator$tryLock$1 singleProcessCoordinator$tryLock$1;
        kotlinx.coroutines.sync.c cVar;
        boolean z;
        Throwable th;
        if (continuationImpl instanceof SingleProcessCoordinator$tryLock$1) {
            singleProcessCoordinator$tryLock$1 = (SingleProcessCoordinator$tryLock$1) continuationImpl;
            int i2 = singleProcessCoordinator$tryLock$1.f10294e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                singleProcessCoordinator$tryLock$1.f10294e = i2 - Integer.MIN_VALUE;
            } else {
                singleProcessCoordinator$tryLock$1 = new SingleProcessCoordinator$tryLock$1(this, continuationImpl);
            }
        } else {
            singleProcessCoordinator$tryLock$1 = new SingleProcessCoordinator$tryLock$1(this, continuationImpl);
        }
        Object obj = singleProcessCoordinator$tryLock$1.f10292c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = singleProcessCoordinator$tryLock$1.f10294e;
        if (i3 != 0) {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = singleProcessCoordinator$tryLock$1.b;
            cVar = singleProcessCoordinator$tryLock$1.f10291a;
            try {
                kotlin.l.b(obj);
                if (z) {
                    cVar.e(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z) {
                    cVar.e(null);
                }
                throw th;
            }
        }
        kotlin.l.b(obj);
        kotlinx.coroutines.sync.c cVar2 = this.f10363a;
        boolean zG = cVar2.g();
        try {
            Object objValueOf = Boolean.valueOf(zG);
            singleProcessCoordinator$tryLock$1.f10291a = cVar2;
            singleProcessCoordinator$tryLock$1.b = zG;
            singleProcessCoordinator$tryLock$1.f10294e = 1;
            Object objInvoke = function2.invoke(objValueOf, singleProcessCoordinator$tryLock$1);
            if (objInvoke == obj2) {
                return obj2;
            }
            cVar = cVar2;
            z = zG;
            obj = objInvoke;
            if (z) {
                cVar.e(null);
            }
            return obj;
        } catch (Throwable th3) {
            cVar = cVar2;
            z = zG;
            th = th3;
            if (z) {
                cVar.e(null);
            }
            throw th;
        }
    }
}
