package coil3.network.internal;

import defpackage.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import okio.f;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(coil3.network.ktor3.internal.c cVar, ContinuationImpl continuationImpl) {
        UtilsKt$readBuffer$1 utilsKt$readBuffer$1;
        coil3.network.ktor3.internal.c cVar2;
        Throwable th;
        f fVar;
        if (continuationImpl instanceof UtilsKt$readBuffer$1) {
            utilsKt$readBuffer$1 = (UtilsKt$readBuffer$1) continuationImpl;
            int i2 = utilsKt$readBuffer$1.f13729d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                utilsKt$readBuffer$1.f13729d = i2 - Integer.MIN_VALUE;
            } else {
                utilsKt$readBuffer$1 = new UtilsKt$readBuffer$1(continuationImpl);
            }
        } else {
            utilsKt$readBuffer$1 = new UtilsKt$readBuffer$1(continuationImpl);
        }
        Object obj = utilsKt$readBuffer$1.f13728c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = utilsKt$readBuffer$1.f13729d;
        if (i3 != 0) {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fVar = utilsKt$readBuffer$1.b;
            cVar2 = utilsKt$readBuffer$1.f13727a;
            try {
                l.b(obj);
                com.google.android.gms.dynamite.f.S(cVar2, null);
                return fVar;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    com.google.android.gms.dynamite.f.S(cVar2, th);
                    throw th3;
                }
            }
        }
        l.b(obj);
        try {
            f fVar2 = new f();
            utilsKt$readBuffer$1.f13727a = cVar;
            utilsKt$readBuffer$1.b = fVar2;
            utilsKt$readBuffer$1.f13729d = 1;
            if (coil3.network.ktor3.internal.e.a(cVar.f13756a, fVar2, utilsKt$readBuffer$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            cVar2 = cVar;
            fVar = fVar2;
            com.google.android.gms.dynamite.f.S(cVar2, null);
            return fVar;
        } catch (Throwable th4) {
            cVar2 = cVar;
            th = th4;
            throw th;
        }
    }
}
