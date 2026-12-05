package in.swiggy.swiggylytics.core.impl;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.swiggylytics.Swiggylytics;
import in.swiggy.swiggylytics.core.eventHandler.EventHandler;
import in.swiggy.swiggylytics.core.eventHandler.EventHandler$runTimer$1;
import in.swiggy.swiggylytics.core.eventHandler.EventRouterWrapper;
import in.swiggy.swiggylytics.core.interfaces.IConfigManager;
import in.swiggy.swiggylytics.core.interfaces.IConstraintManager;
import in.swiggy.swiggylytics.core.interfaces.IEventManager;
import in.swiggy.swiggylytics.core.interfaces.ILogger;
import in.swiggy.swiggylytics.core.metadata.DbEntryReason;
import in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker;
import in.swiggy.swiggylytics.core.models.Batch;
import in.swiggy.swiggylytics.core.models.Event;
import in.swiggy.swiggylytics.core.models.enums.EventType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class EventManager implements IEventManager {
    public static EventManager A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IConfigManager f85482a;
    public final IConstraintManager b;
    public final ILogger n;
    public Timer o;
    public Timer q;
    public boolean s;
    public boolean t;
    public boolean u;
    public final EventRouterWrapper z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.subjects.c f85483c = new io.reactivex.subjects.c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.subjects.c f85484d = new io.reactivex.subjects.c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.reactivex.subjects.c f85485e = new io.reactivex.subjects.c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.reactivex.subjects.c f85486f = new io.reactivex.subjects.c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.reactivex.subjects.c f85487g = new io.reactivex.subjects.c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.reactivex.subjects.c f85488h = new io.reactivex.subjects.c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final io.reactivex.subjects.c f85489i = new io.reactivex.subjects.c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedBlockingDeque f85490j = new LinkedBlockingDeque();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedBlockingDeque f85491k = new LinkedBlockingDeque();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedBlockingDeque f85492l = new LinkedBlockingDeque();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinkedBlockingQueue f85493m = new LinkedBlockingQueue();
    public int p = 0;
    public int r = 0;
    public int v = 0;
    public int w = 0;
    public int x = 0;
    public final HashMap y = new HashMap();

    public EventManager(ConfigManager configManager, ConstraintManager constraintManager, ILogger iLogger, EventRouterWrapper eventRouterWrapper) {
        this.s = true;
        this.t = true;
        this.u = true;
        this.n = iLogger;
        this.b = constraintManager;
        this.z = eventRouterWrapper;
        this.f85482a = configManager;
        this.s = true;
        this.t = true;
        this.u = true;
        l();
        Swiggylytics.f85392h.hide().observeOn(io.reactivex.schedulers.f.f86927c).subscribe(new b(this, 0), new b(iLogger, 1));
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IEventManager
    public final void a(boolean z) {
        this.u = z;
        this.n.d("EventManager", "canDispatchNonConfig dispatch flags " + this.u);
        if (this.u) {
            int i2 = this.x;
            LinkedBlockingDeque linkedBlockingDeque = this.f85492l;
            if (i2 > 0) {
                m(linkedBlockingDeque, 1);
            } else {
                m(linkedBlockingDeque, this.f85482a.h());
            }
        }
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IEventManager
    public final void b(ArrayList arrayList) {
        f(arrayList);
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IEventManager
    public final void c(boolean z) {
        this.s = z;
        if (z) {
            int i2 = this.w;
            LinkedBlockingDeque linkedBlockingDeque = this.f85491k;
            if (i2 > 0) {
                m(linkedBlockingDeque, 1);
            } else {
                n(linkedBlockingDeque, this.f85482a);
            }
        }
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IEventManager
    public final void d(boolean z) {
        this.t = z;
        this.n.d("EventManager", "canDispatchNonRealTime dispatch flags " + this.t);
        if (this.t) {
            int i2 = this.v;
            LinkedBlockingDeque linkedBlockingDeque = this.f85490j;
            if (i2 > 0) {
                m(linkedBlockingDeque, 1);
            } else {
                n(linkedBlockingDeque, this.f85482a);
            }
        }
    }

    public final void e(Event event) {
        ILogger iLogger = this.n;
        if (event != null) {
            iLogger.d("EventManager", "Event: " + event.toString());
        }
        IConfigManager iConfigManager = this.f85482a;
        if (!iConfigManager.c()) {
            LinkedBlockingQueue linkedBlockingQueue = this.f85493m;
            if (linkedBlockingQueue.contains(event)) {
                return;
            }
            iLogger.d("EventManager", "added event to pending buffer ".concat(event.f()));
            linkedBlockingQueue.add(event);
            return;
        }
        IConstraintManager iConstraintManager = this.b;
        boolean zD = iConstraintManager.d(event);
        EventRouterWrapper eventRouterWrapper = this.z;
        if (zD) {
            DbEventMetadataTracker.get().b(event, DbEntryReason.THROTTLED_AT_INTAKE);
            if (!event.f85625k.booleanValue()) {
                if (iConfigManager.a(event) == EventType.RealTime || iConfigManager.a(event) == EventType.Batched) {
                    this.f85487g.onNext(event);
                } else {
                    this.f85489i.onNext(event);
                }
            }
            eventRouterWrapper.getClass();
            if (event.f85625k.booleanValue()) {
                for (EventHandler eventHandler : eventRouterWrapper.f85434a) {
                    if (eventHandler.b(event)) {
                        eventHandler.f85419c.onNext(event);
                    }
                }
                return;
            }
            return;
        }
        if (iConfigManager.a(event) == EventType.RealTime && !event.f85625k.booleanValue()) {
            LinkedBlockingDeque linkedBlockingDeque = this.f85491k;
            linkedBlockingDeque.add(event);
            i(event);
            if (linkedBlockingDeque.size() >= iConfigManager.f()) {
                iConstraintManager.g(true);
            }
            m(linkedBlockingDeque, iConfigManager.g());
            return;
        }
        EventType eventTypeA = iConfigManager.a(event);
        EventType eventType = EventType.Batched;
        LinkedBlockingDeque linkedBlockingDeque2 = this.f85490j;
        if (eventTypeA == eventType && !event.f85625k.booleanValue()) {
            linkedBlockingDeque2.add(event);
            i(event);
            if (linkedBlockingDeque2.size() >= iConfigManager.e()) {
                iConstraintManager.f(true);
            }
            m(linkedBlockingDeque2, iConfigManager.g());
            return;
        }
        if (!event.f85625k.booleanValue()) {
            event.f85621g = EventType.NonConfig;
            LinkedBlockingDeque linkedBlockingDeque3 = this.f85492l;
            linkedBlockingDeque3.add(event);
            i(event);
            if (linkedBlockingDeque2.size() >= iConfigManager.j()) {
                iConstraintManager.a(true);
            }
            m(linkedBlockingDeque3, iConfigManager.h());
            return;
        }
        eventRouterWrapper.getClass();
        if (event.f85625k.booleanValue()) {
            for (EventHandler eventHandler2 : eventRouterWrapper.f85434a) {
                if (eventHandler2.b(event)) {
                    LinkedBlockingDeque linkedBlockingDeque4 = eventHandler2.f85421e;
                    linkedBlockingDeque4.add(event);
                    linkedBlockingDeque4.size();
                    eventHandler2.i();
                    eventHandler2.m(linkedBlockingDeque4, eventHandler2.d());
                }
            }
        }
    }

    public final void f(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            e((Event) it.next());
        }
    }

    public final synchronized void g(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        int size = arrayList2.size();
        while (size > 0) {
            int iMin = Math.min(size, this.f85482a.g());
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(arrayList2.subList(0, iMin));
            size -= iMin;
            arrayList2.removeAll(arrayList3);
            f(arrayList3);
            if (arrayList3.size() != this.f85482a.g()) {
                m(this.f85491k, 1);
                m(this.f85490j, 1);
            }
        }
    }

    public final void h(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        int size = arrayList2.size();
        while (size > 0) {
            IConfigManager iConfigManager = this.f85482a;
            int iMin = Math.min(size, iConfigManager.h());
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(arrayList2.subList(0, iMin));
            size -= iMin;
            arrayList2.removeAll(arrayList3);
            f(arrayList3);
            if (arrayList3.size() != iConfigManager.h()) {
                m(this.f85492l, 1);
            }
        }
    }

    public final void i(Event event) {
        String strK = event.k();
        HashMap map = this.y;
        if (map.containsKey(strK)) {
            return;
        }
        map.put(event.k(), event);
    }

    public final void j() {
        this.n.d("EventManager", "batch nonRealTimeTimer started");
        Timer timer = this.o;
        if (timer != null && timer != null) {
            timer.cancel();
            this.o.purge();
            this.o = null;
        }
        Timer timer2 = new Timer();
        this.o = timer2;
        timer2.scheduleAtFixedRate(new TimerTask() { // from class: in.swiggy.swiggylytics.core.impl.EventManager.2
            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                io.reactivex.j jVarJust = io.reactivex.j.just(new Object());
                io.reactivex.s sVar = io.reactivex.schedulers.f.f86927c;
                jVarJust.subscribeOn(sVar).observeOn(sVar).subscribe(new io.reactivex.n() { // from class: in.swiggy.swiggylytics.core.impl.EventManager.2.1
                    @Override // io.reactivex.n
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.n
                    public final void onError(Throwable th) {
                        EventManager eventManager = EventManager.this;
                        eventManager.n.d("EventManager", "batch nonRealTimeTimer onError");
                        int i2 = eventManager.p + 1;
                        eventManager.p = i2;
                        if (i2 <= 3) {
                            eventManager.j();
                        } else {
                            eventManager.p = 0;
                        }
                    }

                    @Override // io.reactivex.n
                    public final void onNext(Object obj) {
                        EventManager eventManager = EventManager.this;
                        if (eventManager.v < 0) {
                            eventManager.v = 0;
                        }
                        eventManager.v++;
                        eventManager.m(eventManager.f85490j, 1);
                    }

                    @Override // io.reactivex.n
                    public final void onSubscribe(io.reactivex.disposables.b bVar) {
                    }
                });
            }
        }, 0L, this.f85482a.b());
    }

    public final void k() {
        Timer timer = this.q;
        if (timer != null && timer != null) {
            timer.cancel();
            this.q.purge();
            this.q = null;
        }
        Timer timer2 = new Timer();
        this.q = timer2;
        timer2.scheduleAtFixedRate(new TimerTask() { // from class: in.swiggy.swiggylytics.core.impl.EventManager.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                io.reactivex.j jVarJust = io.reactivex.j.just(new Object());
                io.reactivex.s sVar = io.reactivex.schedulers.f.f86927c;
                jVarJust.subscribeOn(sVar).observeOn(sVar).subscribe(new io.reactivex.n() { // from class: in.swiggy.swiggylytics.core.impl.EventManager.1.1
                    @Override // io.reactivex.n
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.n
                    public final void onError(Throwable th) {
                        EventManager eventManager = EventManager.this;
                        eventManager.n.d("EventManager", "batch realTimeTimer onError");
                        int i2 = eventManager.r + 1;
                        eventManager.r = i2;
                        if (i2 <= 3) {
                            eventManager.k();
                        } else {
                            eventManager.r = 0;
                        }
                    }

                    @Override // io.reactivex.n
                    public final void onNext(Object obj) {
                        EventManager eventManager = EventManager.this;
                        if (eventManager.w < 0) {
                            eventManager.w = 0;
                        }
                        eventManager.w++;
                        eventManager.m(eventManager.f85491k, 1);
                        if (eventManager.x < 0) {
                            eventManager.x = 0;
                        }
                        eventManager.x++;
                        eventManager.m(eventManager.f85492l, 1);
                    }

                    @Override // io.reactivex.n
                    public final void onSubscribe(io.reactivex.disposables.b bVar) {
                    }
                });
            }
        }, 0L, this.f85482a.i());
    }

    public final void l() {
        k();
        j();
        for (EventHandler eventHandler : this.z.f85434a) {
            Timer timer = eventHandler.f85423g;
            if (timer != null) {
                timer.cancel();
                timer.purge();
                eventHandler.f85423g = null;
            }
            Timer timer2 = new Timer();
            eventHandler.f85423g = timer2;
            timer2.scheduleAtFixedRate(new EventHandler$runTimer$1(eventHandler), 0L, eventHandler.g());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    public final void m(LinkedBlockingDeque linkedBlockingDeque, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        IConstraintManager iConstraintManager = this.b;
        if (linkedBlockingDeque != null) {
            try {
                if (linkedBlockingDeque.size() > 0) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        } else {
            z = false;
        }
        if (!z || linkedBlockingDeque.size() < i2) {
            return;
        }
        EventType eventType = ((Event) linkedBlockingDeque.peek()).f85621g;
        EventType eventType2 = EventType.RealTime;
        boolean z4 = eventType == eventType2 ? this.s : true;
        EventType eventType3 = EventType.Batched;
        if (eventType == eventType3) {
            z4 = this.t;
        }
        EventType eventType4 = EventType.NonConfig;
        if (eventType == eventType4) {
            z4 = this.u;
        }
        if (eventType == eventType4) {
            LogInstrumentation.d("ThrottleTesting", "Batching: NonConfigQueueSize: " + linkedBlockingDeque.size());
        }
        this.n.d("EventManager", "triggerBatch canDispatch " + z4);
        DbEntryReason dbEntryReasonE = null;
        if (iConstraintManager.c((Event) linkedBlockingDeque.peek()) && z4) {
            z3 = false;
            z2 = true;
        } else {
            boolean zB = iConstraintManager.b((Event) linkedBlockingDeque.peek());
            if (zB || !z4) {
                if (DbEventMetadataTracker.get().getF85590e()) {
                    dbEntryReasonE = zB ? iConstraintManager.e((Event) linkedBlockingDeque.peek()) : DbEntryReason.DISPATCH_IN_FLIGHT;
                }
                z2 = false;
                z3 = true;
            } else {
                z3 = false;
                z2 = false;
            }
        }
        if (z3 || z2) {
            ArrayList arrayList = new ArrayList();
            IConfigManager iConfigManager = this.f85482a;
            if (eventType == eventType4) {
                linkedBlockingDeque.drainTo(arrayList, iConfigManager.h());
            } else {
                linkedBlockingDeque.drainTo(arrayList, iConfigManager.g());
            }
            if (!z2) {
                if (z3) {
                    if (dbEntryReasonE != null) {
                        DbEventMetadataTracker.get().f(arrayList, dbEntryReasonE);
                    }
                    if (eventType != eventType2 && eventType != eventType3) {
                        this.f85488h.onNext(new Batch(arrayList));
                        return;
                    }
                    this.f85486f.onNext(new Batch(arrayList));
                    return;
                }
                return;
            }
            if (eventType == eventType2) {
                this.w--;
                this.f85484d.onNext(new Batch(arrayList));
                this.s = false;
            } else if (eventType == eventType4) {
                this.x--;
                this.f85485e.onNext(new Batch(arrayList));
                this.u = false;
            } else {
                this.v--;
                this.f85483c.onNext(new Batch(arrayList));
                this.t = false;
            }
        }
    }

    public final void n(LinkedBlockingDeque linkedBlockingDeque, IConfigManager iConfigManager) {
        m(linkedBlockingDeque, iConfigManager.g());
    }
}
