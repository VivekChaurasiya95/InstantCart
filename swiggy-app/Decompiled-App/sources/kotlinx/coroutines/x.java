package kotlinx.coroutines;

import androidx.compose.foundation.text.h2;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public abstract class x {
    public static final CoroutineContext a(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, boolean z) {
        Boolean bool = Boolean.FALSE;
        int i2 = 7;
        boolean zBooleanValue = ((Boolean) coroutineContext.fold(bool, new h2(i2))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) coroutineContext2.fold(bool, new h2(i2))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return coroutineContext.plus(coroutineContext2);
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.f87429a = coroutineContext2;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f87364a;
        CoroutineContext coroutineContext3 = (CoroutineContext) coroutineContext.fold(emptyCoroutineContext, new h2(8));
        if (zBooleanValue2) {
            ref$ObjectRef.f87429a = ((CoroutineContext) ref$ObjectRef.f87429a).fold(emptyCoroutineContext, new h2(9));
        }
        return coroutineContext3.plus((CoroutineContext) ref$ObjectRef.f87429a);
    }

    public static final CoroutineContext b(d0 d0Var, CoroutineContext coroutineContext) {
        CoroutineContext coroutineContextA = a(d0Var.getCoroutineContext(), coroutineContext, true);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return (coroutineContextA == eVar || coroutineContextA.get(kotlin.coroutines.f.i1) != null) ? coroutineContextA : coroutineContextA.plus(eVar);
    }

    public static final c2 c(kotlin.coroutines.d dVar, CoroutineContext coroutineContext, Object obj) {
        c2 c2Var = null;
        if ((dVar instanceof kotlin.coroutines.jvm.internal.b) && coroutineContext.get(d2.f87770a) != null) {
            kotlin.coroutines.jvm.internal.b callerFrame = (kotlin.coroutines.jvm.internal.b) dVar;
            while (!(callerFrame instanceof l0) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof c2) {
                    c2Var = (c2) callerFrame;
                    break;
                }
            }
            if (c2Var != null) {
                c2Var.n0(coroutineContext, obj);
            }
        }
        return c2Var;
    }
}
