package rx.internal.schedulers;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends rx.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f91022a;
    public final rx.internal.util.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f91023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rx.k f91024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f91025e;

    public c(a aVar) {
        d dVar;
        d dVar2;
        this.f91022a = 0;
        this.b = new rx.internal.util.f(1);
        this.f91023c = aVar;
        this.f91025e = new AtomicBoolean();
        if (aVar.f91017d.b) {
            dVar2 = e.f91027c;
        } else {
            do {
                if (aVar.f91016c.isEmpty()) {
                    dVar = new d(aVar.f91015a);
                    aVar.f91017d.c(dVar);
                    break;
                }
                dVar = (d) aVar.f91016c.poll();
            } while (dVar == null);
            dVar2 = dVar;
        }
        this.f91024d = dVar2;
    }

    @Override // rx.k
    public final boolean a() {
        switch (this.f91022a) {
            case 0:
                return this.b.b;
            default:
                return ((rx.internal.util.f) this.f91024d).b;
        }
    }

    @Override // rx.k
    public final void b() {
        int i2 = this.f91022a;
        rx.k kVar = this.f91024d;
        switch (i2) {
            case 0:
                if (((AtomicBoolean) this.f91025e).compareAndSet(false, true)) {
                    a aVar = (a) this.f91023c;
                    d dVar = (d) kVar;
                    aVar.getClass();
                    dVar.f91026j = System.nanoTime() + aVar.b;
                    aVar.f91016c.offer(dVar);
                }
                this.b.b();
                break;
            default:
                ((rx.internal.util.f) kVar).b();
                break;
        }
    }

    @Override // rx.h
    public final rx.k c(rx.functions.a aVar) {
        switch (this.f91022a) {
            case 0:
                return d(aVar, 0L, null);
            default:
                if (((rx.internal.util.f) this.f91024d).b) {
                    return rx.subscriptions.e.f91083a;
                }
                g gVar = (g) this.f91025e;
                b bVar = new b(this, aVar, 1);
                rx.internal.util.f fVar = (rx.internal.util.f) this.f91023c;
                gVar.b.getClass();
                ScheduledAction scheduledAction = new ScheduledAction(bVar, fVar, false);
                fVar.c(scheduledAction);
                scheduledAction.f91012a.c(new k(scheduledAction, gVar.f91045a.submit(scheduledAction)));
                return scheduledAction;
        }
    }

    @Override // rx.h
    public final rx.k d(rx.functions.a aVar, long j2, TimeUnit timeUnit) {
        switch (this.f91022a) {
            case 0:
                if (this.b.b) {
                    return rx.subscriptions.e.f91083a;
                }
                ScheduledAction scheduledActionG = ((d) this.f91024d).g(new b(this, aVar, 0), j2, timeUnit);
                this.b.c(scheduledActionG);
                scheduledActionG.f91012a.c(new ScheduledAction.Remover(scheduledActionG, this.b));
                return scheduledActionG;
            default:
                if (((rx.internal.util.f) this.f91024d).b) {
                    return rx.subscriptions.e.f91083a;
                }
                g gVar = (g) this.f91025e;
                b bVar = new b(this, (rx.g) aVar, 2);
                rx.internal.util.f fVar = this.b;
                gVar.b.getClass();
                ScheduledAction scheduledAction = new ScheduledAction(bVar, fVar);
                fVar.c(scheduledAction);
                ScheduledExecutorService scheduledExecutorService = gVar.f91045a;
                scheduledAction.f91012a.c(new k(scheduledAction, j2 <= 0 ? scheduledExecutorService.submit(scheduledAction) : scheduledExecutorService.schedule(scheduledAction, j2, timeUnit)));
                return scheduledAction;
        }
    }

    public c(g gVar) {
        this.f91022a = 1;
        rx.internal.util.f fVar = new rx.internal.util.f(0);
        this.f91023c = fVar;
        rx.internal.util.f fVar2 = new rx.internal.util.f(1);
        this.b = fVar2;
        rx.internal.util.f fVar3 = new rx.internal.util.f(0);
        fVar3.f91065c = new LinkedList(Arrays.asList(fVar, fVar2));
        this.f91024d = fVar3;
        this.f91025e = gVar;
    }
}
