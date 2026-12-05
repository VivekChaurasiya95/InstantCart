package kotlinx.coroutines.reactive;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends kotlinx.coroutines.a implements org.reactivestreams.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f88197f = AtomicLongFieldUpdater.newUpdater(e.class, "requested$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f88198g = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "producer$volatile");
    private volatile boolean cancellationRequested;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f88199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final org.reactivestreams.b f88200e;
    private volatile /* synthetic */ Object producer$volatile;
    private volatile /* synthetic */ long requested$volatile;

    public e(n nVar, org.reactivestreams.b bVar, CoroutineContext coroutineContext) {
        super(coroutineContext, false, true);
        this.f88199d = nVar;
        this.f88200e = bVar;
        this.producer$volatile = new d(this.f87707c, this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object k0(e eVar, kotlin.coroutines.d dVar) {
        FlowSubscription$flowProcessing$1 flowSubscription$flowProcessing$1;
        eVar.getClass();
        if (dVar instanceof FlowSubscription$flowProcessing$1) {
            flowSubscription$flowProcessing$1 = (FlowSubscription$flowProcessing$1) dVar;
            int i2 = flowSubscription$flowProcessing$1.f88186c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowSubscription$flowProcessing$1.f88186c = i2 - Integer.MIN_VALUE;
            } else {
                flowSubscription$flowProcessing$1 = new FlowSubscription$flowProcessing$1(eVar, dVar);
            }
        } else {
            flowSubscription$flowProcessing$1 = new FlowSubscription$flowProcessing$1(eVar, dVar);
        }
        Object obj = flowSubscription$flowProcessing$1.f88185a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = flowSubscription$flowProcessing$1.f88186c;
        try {
            if (i3 == 0) {
                l.b(obj);
                flowSubscription$flowProcessing$1.f88186c = 1;
                Object objCollect = eVar.f88199d.collect(new c(eVar, 0), flowSubscription$flowProcessing$1);
                if (objCollect != coroutineSingletons) {
                    objCollect = Unit.f87273a;
                }
                if (objCollect == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            try {
                eVar.f88200e.onComplete();
            } catch (Throwable th) {
                f0.c(th, eVar.f87707c);
            }
            return Unit.f87273a;
        } catch (Throwable th2) {
            if (!eVar.cancellationRequested || eVar.a() || th2 != eVar.q()) {
                try {
                    eVar.f88200e.onError(th2);
                } catch (Throwable th3) {
                    kotlin.e.a(th2, th3);
                    f0.c(th2, eVar.f87707c);
                }
            }
            return Unit.f87273a;
        }
    }

    @Override // org.reactivestreams.c
    public final /* synthetic */ void cancel() {
        this.cancellationRequested = true;
        e(null);
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        long j3;
        e eVar;
        kotlin.coroutines.d dVar;
        if (j2 <= 0) {
            return;
        }
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f88197f;
            j3 = atomicLongFieldUpdater.get(this);
            long j4 = j3 + j2;
            if (j4 <= 0) {
                j4 = Long.MAX_VALUE;
            }
            eVar = this;
            if (atomicLongFieldUpdater.compareAndSet(eVar, j3, j4)) {
                break;
            } else {
                this = eVar;
            }
        }
        if (j3 <= 0) {
            do {
                dVar = (kotlin.coroutines.d) f88198g.getAndSet(eVar, null);
            } while (dVar == null);
            k kVar = Result.b;
            dVar.resumeWith(Unit.f87273a);
        }
    }
}
