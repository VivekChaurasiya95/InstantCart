package kotlinx.coroutines.channels;

import androidx.compose.foundation.text.t1;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.a0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l {
    public static b a(int i2, int i3, BufferOverflow bufferOverflow) {
        if ((i3 & 1) != 0) {
            i2 = 0;
        }
        if ((i3 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        if (i2 == -2) {
            if (bufferOverflow != BufferOverflow.SUSPEND) {
                return new k(1, bufferOverflow, null);
            }
            e.j1.getClass();
            return new b(d.b, null);
        }
        if (i2 == -1) {
            if (bufferOverflow == BufferOverflow.SUSPEND) {
                return new k(1, BufferOverflow.DROP_OLDEST, null);
            }
            com.google.gson.internal.c.t("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            return null;
        }
        if (i2 == 0) {
            return bufferOverflow == BufferOverflow.SUSPEND ? new b(0, null) : new k(1, bufferOverflow, null);
        }
        if (i2 != Integer.MAX_VALUE) {
            return bufferOverflow == BufferOverflow.SUSPEND ? new b(i2, null) : new k(i2, bufferOverflow, null);
        }
        return new b(Integer.MAX_VALUE, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(n nVar, Function0 function0, kotlin.coroutines.d dVar) {
        ProduceKt$awaitClose$1 produceKt$awaitClose$1;
        if (dVar instanceof ProduceKt$awaitClose$1) {
            produceKt$awaitClose$1 = (ProduceKt$awaitClose$1) dVar;
            int i2 = produceKt$awaitClose$1.f87734c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                produceKt$awaitClose$1.f87734c = i2 - Integer.MIN_VALUE;
            } else {
                produceKt$awaitClose$1 = new ProduceKt$awaitClose$1(dVar);
            }
        } else {
            produceKt$awaitClose$1 = new ProduceKt$awaitClose$1(dVar);
        }
        Object obj = produceKt$awaitClose$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = produceKt$awaitClose$1.f87734c;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                if (produceKt$awaitClose$1.getContext().get(a0.b) != nVar) {
                    defpackage.e.f("awaitClose() can only be invoked from the producer context");
                    return null;
                }
                produceKt$awaitClose$1.f87733a = function0;
                produceKt$awaitClose$1.f87734c = 1;
                kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(produceKt$awaitClose$1));
                mVar.t();
                ((m) nVar).l0(new t1(mVar, 2));
                if (mVar.s() == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                function0 = produceKt$awaitClose$1.f87733a;
                kotlin.l.b(obj);
            }
            function0.invoke();
            return Unit.f87273a;
        } catch (Throwable th) {
            function0.invoke();
            throw th;
        }
    }
}
