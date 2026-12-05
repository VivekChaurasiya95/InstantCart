package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.internal.SafeCollector;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function2 f87962a;

    public f0(Function2 function2) {
        this.f87962a = function2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.g
    public final Object collect(h hVar, kotlin.coroutines.d dVar) throws Throwable {
        AbstractFlow$collect$1 abstractFlow$collect$1;
        SafeCollector safeCollector;
        if (dVar instanceof AbstractFlow$collect$1) {
            abstractFlow$collect$1 = (AbstractFlow$collect$1) dVar;
            int i2 = abstractFlow$collect$1.f87779d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                abstractFlow$collect$1.f87779d = i2 - Integer.MIN_VALUE;
            } else {
                abstractFlow$collect$1 = new AbstractFlow$collect$1(this, dVar);
            }
        } else {
            abstractFlow$collect$1 = new AbstractFlow$collect$1(this, dVar);
        }
        Object obj = abstractFlow$collect$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = abstractFlow$collect$1.f87779d;
        if (i3 != 0) {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            safeCollector = abstractFlow$collect$1.f87777a;
            try {
                kotlin.l.b(obj);
                safeCollector.releaseIntercepted();
                return Unit.f87273a;
            } catch (Throwable th) {
                th = th;
                safeCollector.releaseIntercepted();
                throw th;
            }
        }
        kotlin.l.b(obj);
        SafeCollector safeCollector2 = new SafeCollector(hVar, abstractFlow$collect$1.getContext());
        try {
            abstractFlow$collect$1.f87777a = safeCollector2;
            abstractFlow$collect$1.f87779d = 1;
            try {
                Object objInvoke = this.f87962a.invoke(safeCollector2, abstractFlow$collect$1);
                if (objInvoke != coroutineSingletons) {
                    objInvoke = Unit.f87273a;
                }
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
                safeCollector = safeCollector2;
                safeCollector.releaseIntercepted();
                return Unit.f87273a;
            } catch (Throwable th2) {
                th = th2;
                safeCollector = safeCollector2;
                safeCollector.releaseIntercepted();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
