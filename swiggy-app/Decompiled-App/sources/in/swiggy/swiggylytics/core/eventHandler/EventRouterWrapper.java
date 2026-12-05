package in.swiggy.swiggylytics.core.eventHandler;

import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.swiggylytics.core.impl.DefaultLogger;
import in.swiggy.swiggylytics.core.impl.m;
import in.swiggy.swiggylytics.core.models.Batch;
import in.swiggy.swiggylytics.core.models.Event;
import io.reactivex.j;
import io.reactivex.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/eventHandler/EventRouterWrapper;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EventRouterWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f85434a;

    public EventRouterWrapper(Set set) {
        set.getClass();
        this.f85434a = set;
    }

    public static void a(EventHandler eventHandler, Batch batch, m mVar) {
        int i2;
        LinkedBlockingDeque linkedBlockingDeque = eventHandler.f85421e;
        if (((Boolean) mVar.invoke()).booleanValue() && (i2 = eventHandler.i() - linkedBlockingDeque.size()) > 0) {
            b(eventHandler, i2);
        }
        if (((Boolean) mVar.invoke()).booleanValue() && linkedBlockingDeque.isEmpty() && batch.b) {
            b(eventHandler, eventHandler.c());
        }
    }

    public static void b(final EventHandler eventHandler, int i2) {
        if (i2 == 0) {
            return;
        }
        if (i2 < 0) {
            eventHandler.f85428l = eventHandler.j().i(eventHandler.i());
        } else {
            eventHandler.f85428l = eventHandler.j().e(i2);
        }
        j jVar = eventHandler.f85428l;
        if (jVar == null) {
            return;
        }
        jVar.subscribe(new n() { // from class: in.swiggy.swiggylytics.core.eventHandler.EventRouterWrapper$processEventHandlerEventsFromDB$2
            @Override // io.reactivex.n
            public final void onComplete() {
            }

            @Override // io.reactivex.n
            public final void onError(Throwable th) {
                th.getClass();
                EventHandler eventHandler2 = eventHandler;
                DefaultLogger defaultLogger = eventHandler2.f85422f;
                String str = "processEventHandlerEventsFromDB error: " + th.getMessage();
                defaultLogger.getClass();
                LogInstrumentation.e("SwiggylyticsCore", str);
                eventHandler2.f85422f.b(th);
            }

            @Override // io.reactivex.n
            public final void onNext(Object obj) {
                List<CommonEventTable> list = (List) obj;
                list.getClass();
                if (list.isEmpty()) {
                    return;
                }
                EventHandler eventHandler2 = eventHandler;
                DefaultLogger defaultLogger = eventHandler2.f85422f;
                String str = "processEventHandlerEventsFromDB fromDB " + list.size();
                defaultLogger.getClass();
                LogInstrumentation.d("SwiggylyticsCore", str);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (CommonEventTable commonEventTable : list) {
                    if (commonEventTable != null) {
                        try {
                            arrayList.add(Event.a(commonEventTable));
                        } catch (Exception e2) {
                            String str2 = "Failed to deserialize common event uid=" + commonEventTable.f85404a + ", releasing claim: " + e2.getMessage();
                            defaultLogger.getClass();
                            LogInstrumentation.e("SwiggylyticsCore", str2);
                            arrayList2.add(commonEventTable);
                        }
                    }
                }
                try {
                    if (!arrayList.isEmpty()) {
                        eventHandler2.a(arrayList);
                    }
                } catch (Exception e3) {
                    String str3 = "Failed to queue common events from DB, releasing claims: " + e3.getMessage();
                    defaultLogger.getClass();
                    LogInstrumentation.e("SwiggylyticsCore", str3);
                    for (CommonEventTable commonEventTable2 : list) {
                        if (commonEventTable2 != null && !arrayList2.contains(commonEventTable2)) {
                            arrayList2.add(commonEventTable2);
                        }
                    }
                }
                if (arrayList2.isEmpty()) {
                    return;
                }
                try {
                    eventHandler2.j().f(arrayList2);
                    String str4 = "Released stranded common is_in_memory claims count=" + arrayList2.size();
                    defaultLogger.getClass();
                    LogInstrumentation.d("SwiggylyticsCore", str4);
                } catch (Exception e4) {
                    String str5 = "Failed to release stranded common is_in_memory claims: " + e4.getMessage();
                    defaultLogger.getClass();
                    LogInstrumentation.e("SwiggylyticsCore", str5);
                    defaultLogger.b(e4);
                }
            }

            @Override // io.reactivex.n
            public final void onSubscribe(io.reactivex.disposables.b bVar) {
                bVar.getClass();
            }
        });
    }

    public final int c() {
        Iterator it = this.f85434a.iterator();
        int iA = 0;
        while (it.hasNext()) {
            iA += ((EventHandler) it.next()).j().a();
        }
        return iA;
    }
}
