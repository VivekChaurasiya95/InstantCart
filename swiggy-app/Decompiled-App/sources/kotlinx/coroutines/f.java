package kotlinx.coroutines;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {
    public static final CancellationException a(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object b(AbstractList abstractList, SuspendLambda suspendLambda) {
        if (abstractList.isEmpty()) {
            return EmptyList.f87280a;
        }
        i0[] i0VarArr = (i0[]) abstractList.toArray(new i0[0]);
        e eVar = new e(i0VarArr);
        m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(suspendLambda));
        mVar.t();
        int length = i0VarArr.length;
        c[] cVarArr = new c[length];
        for (int i2 = 0; i2 < length; i2++) {
            kotlinx.coroutines.internal.q qVar = i0VarArr[i2];
            qVar.start();
            c cVar = new c(eVar, mVar);
            cVar.f87721f = n.s(qVar, cVar);
            cVarArr[i2] = cVar;
        }
        d dVar = new d(cVarArr);
        for (int i3 = 0; i3 < length; i3++) {
            c cVar2 = cVarArr[i3];
            cVar2.getClass();
            c.f87719h.set(cVar2, dVar);
        }
        if (mVar.y()) {
            dVar.a();
        } else {
            mVar.w(dVar);
        }
        Object objS = mVar.s();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objS;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(ArrayList arrayList, ContinuationImpl continuationImpl) {
        AwaitKt$joinAll$3 awaitKt$joinAll$3;
        Iterator it;
        int i2;
        if (continuationImpl instanceof AwaitKt$joinAll$3) {
            awaitKt$joinAll$3 = (AwaitKt$joinAll$3) continuationImpl;
            int i3 = awaitKt$joinAll$3.f87693d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                awaitKt$joinAll$3.f87693d = i3 - Integer.MIN_VALUE;
            } else {
                awaitKt$joinAll$3 = new AwaitKt$joinAll$3(continuationImpl);
            }
        } else {
            awaitKt$joinAll$3 = new AwaitKt$joinAll$3(continuationImpl);
        }
        Object obj = awaitKt$joinAll$3.f87692c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = awaitKt$joinAll$3.f87693d;
        if (i4 == 0) {
            kotlin.l.b(obj);
            it = arrayList.iterator();
            i2 = 0;
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = awaitKt$joinAll$3.b;
            it = awaitKt$joinAll$3.f87691a;
            kotlin.l.b(obj);
        }
        while (it.hasNext()) {
            g1 g1Var = (g1) it.next();
            awaitKt$joinAll$3.f87691a = it;
            awaitKt$joinAll$3.b = i2;
            awaitKt$joinAll$3.f87693d = 1;
            if (g1Var.M(awaitKt$joinAll$3) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:18:0x0056 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0054 -> B:19:0x0057). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object e(kotlinx.coroutines.g1[] r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.AwaitKt$joinAll$1
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.AwaitKt$joinAll$1 r0 = (kotlinx.coroutines.AwaitKt$joinAll$1) r0
            int r1 = r0.f87690f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f87690f = r1
            goto L18
        L13:
            kotlinx.coroutines.AwaitKt$joinAll$1 r0 = new kotlinx.coroutines.AwaitKt$joinAll$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f87689e
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f87690f
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L32
            int r6 = r0.f87688d
            int r2 = r0.f87687c
            int r4 = r0.b
            java.lang.Object[] r5 = r0.f87686a
            kotlinx.coroutines.g1[] r5 = (kotlinx.coroutines.g1[]) r5
            kotlin.l.b(r7)
            r7 = r5
            goto L57
        L32:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r6)
            r6 = 0
            return r6
        L39:
            kotlin.l.b(r7)
            int r7 = r6.length
            r2 = 0
            r4 = r7
            r7 = r6
            r6 = r4
            r4 = r2
        L42:
            if (r2 >= r6) goto L59
            r5 = r7[r2]
            r0.f87686a = r7
            r0.b = r4
            r0.f87687c = r2
            r0.f87688d = r6
            r0.f87690f = r3
            java.lang.Object r5 = r5.M(r0)
            if (r5 != r1) goto L57
            return r1
        L57:
            int r2 = r2 + r3
            goto L42
        L59:
            kotlin.Unit r6 = kotlin.Unit.f87273a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.f.e(kotlinx.coroutines.g1[], kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final Object f(CoroutineContext coroutineContext, Function0 function0, ContinuationImpl continuationImpl) {
        return n.D(coroutineContext, new InterruptibleKt$runInterruptible$2(function0, null), continuationImpl);
    }
}
