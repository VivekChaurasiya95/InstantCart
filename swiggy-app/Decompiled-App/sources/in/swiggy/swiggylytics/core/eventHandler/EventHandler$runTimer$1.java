package in.swiggy.swiggylytics.core.eventHandler;

import io.reactivex.j;
import io.reactivex.n;
import io.reactivex.schedulers.f;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"in/swiggy/swiggylytics/core/eventHandler/EventHandler$runTimer$1", "Ljava/util/TimerTask;", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EventHandler$runTimer$1 extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EventHandler f85429a;

    public EventHandler$runTimer$1(EventHandler eventHandler) {
        this.f85429a = eventHandler;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        j jVarSubscribeOn = j.just(new Object()).subscribeOn(f.f86927c);
        final EventHandler eventHandler = this.f85429a;
        jVarSubscribeOn.subscribe(new n() { // from class: in.swiggy.swiggylytics.core.eventHandler.EventHandler$runTimer$1$run$1
            @Override // io.reactivex.n
            public final void onComplete() {
            }

            @Override // io.reactivex.n
            public final void onError(Throwable th) {
                th.getClass();
                EventHandler eventHandler2 = eventHandler;
                int i2 = eventHandler2.f85424h + 1;
                eventHandler2.f85424h = i2;
                if (i2 > eventHandler2.h()) {
                    eventHandler2.f85424h = 0;
                    return;
                }
                Timer timer = eventHandler2.f85423g;
                if (timer != null) {
                    timer.cancel();
                    timer.purge();
                    eventHandler2.f85423g = null;
                }
                Timer timer2 = new Timer();
                eventHandler2.f85423g = timer2;
                timer2.scheduleAtFixedRate(new EventHandler$runTimer$1(eventHandler2), 0L, eventHandler2.g());
            }

            @Override // io.reactivex.n
            public final void onNext(Object obj) {
                obj.getClass();
                EventHandler eventHandler2 = eventHandler;
                if (eventHandler2.f85427k < 0) {
                    eventHandler2.f85427k = 0;
                }
                eventHandler2.f85427k++;
                eventHandler2.m(eventHandler2.f85421e, 1);
            }

            @Override // io.reactivex.n
            public final void onSubscribe(io.reactivex.disposables.b bVar) {
                bVar.getClass();
            }
        });
    }
}
