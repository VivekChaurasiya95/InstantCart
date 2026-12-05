package kotlinx.coroutines.reactive;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.l;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements org.reactivestreams.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f88203a;
    public org.reactivestreams.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.channels.b f88204c;

    public h(int i2, BufferOverflow bufferOverflow, long j2) {
        this.f88203a = j2;
        this.f88204c = l.a(i2 == 0 ? 1 : i2, 4, bufferOverflow);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) throws Throwable {
        ReactiveSubscriber$takeNextOrNull$1 reactiveSubscriber$takeNextOrNull$1;
        Object objD;
        if (continuationImpl instanceof ReactiveSubscriber$takeNextOrNull$1) {
            reactiveSubscriber$takeNextOrNull$1 = (ReactiveSubscriber$takeNextOrNull$1) continuationImpl;
            int i2 = reactiveSubscriber$takeNextOrNull$1.f88193c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                reactiveSubscriber$takeNextOrNull$1.f88193c = i2 - Integer.MIN_VALUE;
            } else {
                reactiveSubscriber$takeNextOrNull$1 = new ReactiveSubscriber$takeNextOrNull$1(this, continuationImpl);
            }
        } else {
            reactiveSubscriber$takeNextOrNull$1 = new ReactiveSubscriber$takeNextOrNull$1(this, continuationImpl);
        }
        Object obj = reactiveSubscriber$takeNextOrNull$1.f88192a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = reactiveSubscriber$takeNextOrNull$1.f88193c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            reactiveSubscriber$takeNextOrNull$1.f88193c = 1;
            kotlinx.coroutines.channels.b bVar = this.f88204c;
            bVar.getClass();
            objD = kotlinx.coroutines.channels.b.D(bVar, reactiveSubscriber$takeNextOrNull$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            objD = ((kotlinx.coroutines.channels.h) obj).f87762a;
        }
        Throwable thA = kotlinx.coroutines.channels.h.a(objD);
        if (thA != null) {
            throw thA;
        }
        if (objD instanceof kotlinx.coroutines.channels.g) {
            return null;
        }
        return objD;
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        this.f88204c.f(null);
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        this.f88204c.k(th, false);
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        kotlinx.coroutines.channels.b bVar = this.f88204c;
        if (bVar.g(obj) instanceof kotlinx.coroutines.channels.g) {
            kotlinx.io.a.k("Element ", obj, " was not added to channel because it was full, ", bVar);
        }
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        this.b = cVar;
        if (cVar != null) {
            cVar.request(this.f88203a);
        } else {
            Intrinsics.l("subscription");
            throw null;
        }
    }
}
