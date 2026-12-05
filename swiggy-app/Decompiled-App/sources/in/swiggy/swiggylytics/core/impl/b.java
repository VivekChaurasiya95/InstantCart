package in.swiggy.swiggylytics.core.impl;

import in.swiggy.swiggylytics.core.interfaces.ILogger;
import in.swiggy.swiggylytics.core.models.Event;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85533a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f85533a = i2;
        this.b = obj;
    }

    @Override // io.reactivex.functions.b
    public final void accept(Object obj) {
        int i2 = this.f85533a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                EventManager eventManager = (EventManager) obj2;
                LinkedBlockingQueue<Event> linkedBlockingQueue = eventManager.f85493m;
                if (eventManager.f85482a.c()) {
                    for (Event event : linkedBlockingQueue) {
                        linkedBlockingQueue.remove(event);
                        eventManager.e(event);
                    }
                }
                break;
            default:
                ((ILogger) obj2).b((Throwable) obj);
                break;
        }
    }
}
