package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e {
    public static final kotlinx.coroutines.flow.h a(kotlinx.coroutines.flow.h hVar, CoroutineContext coroutineContext) {
        return ((hVar instanceof t) || (hVar instanceof r)) ? hVar : new w(hVar, coroutineContext);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(CoroutineContext coroutineContext, Object obj, Object obj2, Function2 function2, kotlin.coroutines.d dVar) {
        ChannelFlowKt$withContextUndispatched$1 channelFlowKt$withContextUndispatched$1;
        Object objC;
        Object objInvoke;
        if (dVar instanceof ChannelFlowKt$withContextUndispatched$1) {
            channelFlowKt$withContextUndispatched$1 = (ChannelFlowKt$withContextUndispatched$1) dVar;
            int i2 = channelFlowKt$withContextUndispatched$1.f87979g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                channelFlowKt$withContextUndispatched$1.f87979g = i2 - Integer.MIN_VALUE;
            } else {
                channelFlowKt$withContextUndispatched$1 = new ChannelFlowKt$withContextUndispatched$1(dVar);
            }
        } else {
            channelFlowKt$withContextUndispatched$1 = new ChannelFlowKt$withContextUndispatched$1(dVar);
        }
        Object obj3 = channelFlowKt$withContextUndispatched$1.f87978f;
        Object obj4 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = channelFlowKt$withContextUndispatched$1.f87979g;
        if (i3 != 0) {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj5 = channelFlowKt$withContextUndispatched$1.f87976d;
            CoroutineContext coroutineContext2 = channelFlowKt$withContextUndispatched$1.f87975c;
            try {
                kotlin.l.b(obj3);
                objC = obj5;
                coroutineContext = coroutineContext2;
                kotlinx.coroutines.internal.u.a(coroutineContext, objC);
                return obj3;
            } catch (Throwable th) {
                objC = obj5;
                coroutineContext = coroutineContext2;
                th = th;
                kotlinx.coroutines.internal.u.a(coroutineContext, objC);
                throw th;
            }
        }
        kotlin.l.b(obj3);
        objC = kotlinx.coroutines.internal.u.c(coroutineContext, obj2);
        try {
            channelFlowKt$withContextUndispatched$1.f87974a = coroutineContext;
            channelFlowKt$withContextUndispatched$1.b = obj;
            channelFlowKt$withContextUndispatched$1.f87975c = coroutineContext;
            channelFlowKt$withContextUndispatched$1.f87976d = objC;
            channelFlowKt$withContextUndispatched$1.f87979g = 1;
            u uVar = new u(channelFlowKt$withContextUndispatched$1, coroutineContext);
            if (function2 == null) {
                objInvoke = kotlin.coroutines.intrinsics.a.d(function2, obj, uVar);
            } else {
                kotlin.jvm.internal.u.m(2, function2);
                objInvoke = function2.invoke(obj, uVar);
            }
            obj3 = objInvoke;
            if (obj3 == obj4) {
                return obj4;
            }
            kotlinx.coroutines.internal.u.a(coroutineContext, objC);
            return obj3;
        } catch (Throwable th2) {
            th = th2;
            kotlinx.coroutines.internal.u.a(coroutineContext, objC);
            throw th;
        }
    }
}
