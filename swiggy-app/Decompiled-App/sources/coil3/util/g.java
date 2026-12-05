package coil3.util;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    /* JADX WARN: Code duplicated, block: B:29:0x0076  */
    /* JADX WARN: Code duplicated, block: B:36:0x0087  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(Lifecycle lifecycle, ContinuationImpl continuationImpl) throws Throwable {
        LifecyclesKt$awaitStarted$1 lifecyclesKt$awaitStarted$1;
        Lifecycle lifecycle2;
        Ref$ObjectRef ref$ObjectRef;
        Throwable th;
        LifecycleObserver lifecycleObserver;
        LifecycleObserver lifecycleObserver2;
        if (continuationImpl instanceof LifecyclesKt$awaitStarted$1) {
            lifecyclesKt$awaitStarted$1 = (LifecyclesKt$awaitStarted$1) continuationImpl;
            int i2 = lifecyclesKt$awaitStarted$1.f13880d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lifecyclesKt$awaitStarted$1.f13880d = i2 - Integer.MIN_VALUE;
            } else {
                lifecyclesKt$awaitStarted$1 = new LifecyclesKt$awaitStarted$1(continuationImpl);
            }
        } else {
            lifecyclesKt$awaitStarted$1 = new LifecyclesKt$awaitStarted$1(continuationImpl);
        }
        Object obj = lifecyclesKt$awaitStarted$1.f13879c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = lifecyclesKt$awaitStarted$1.f13880d;
        int i4 = 1;
        if (i3 != 0) {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = lifecyclesKt$awaitStarted$1.b;
            lifecycle2 = lifecyclesKt$awaitStarted$1.f13878a;
            try {
                kotlin.l.b(obj);
                lifecycleObserver2 = (LifecycleObserver) ref$ObjectRef.f87429a;
                if (lifecycleObserver2 != null) {
                    lifecycle2.removeObserver(lifecycleObserver2);
                }
                return Unit.f87273a;
            } catch (Throwable th2) {
                th = th2;
                lifecycleObserver = (LifecycleObserver) ref$ObjectRef.f87429a;
                if (lifecycleObserver != null) {
                    lifecycle2.removeObserver(lifecycleObserver);
                }
                throw th;
            }
        }
        kotlin.l.b(obj);
        if (lifecycle.getState().isAtLeast(Lifecycle.State.STARTED)) {
            return Unit.f87273a;
        }
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        try {
            lifecyclesKt$awaitStarted$1.f13878a = lifecycle;
            lifecyclesKt$awaitStarted$1.b = ref$ObjectRef2;
            lifecyclesKt$awaitStarted$1.f13880d = 1;
            m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(lifecyclesKt$awaitStarted$1));
            mVar.t();
            coil.util.b bVar = new coil.util.b(mVar, i4);
            ref$ObjectRef2.f87429a = bVar;
            lifecycle.addObserver(bVar);
            if (mVar.s() == coroutineSingletons) {
                return coroutineSingletons;
            }
            lifecycle2 = lifecycle;
            ref$ObjectRef = ref$ObjectRef2;
            lifecycleObserver2 = (LifecycleObserver) ref$ObjectRef.f87429a;
            if (lifecycleObserver2 != null) {
                lifecycle2.removeObserver(lifecycleObserver2);
            }
            return Unit.f87273a;
        } catch (Throwable th3) {
            lifecycle2 = lifecycle;
            ref$ObjectRef = ref$ObjectRef2;
            th = th3;
            lifecycleObserver = (LifecycleObserver) ref$ObjectRef.f87429a;
            if (lifecycleObserver != null) {
                lifecycle2.removeObserver(lifecycleObserver);
            }
            throw th;
        }
    }
}
