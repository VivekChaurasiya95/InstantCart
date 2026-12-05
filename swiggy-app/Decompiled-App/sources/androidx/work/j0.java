package androidx.work;

import android.view.View;
import androidx.core.view.k2;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.firebase.remoteconfig.internal.ConfigRealtimeHttpClient;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j0 implements androidx.concurrent.futures.k, com.google.android.datatransport.runtime.synchronization.a, com.google.android.gms.tasks.c, androidx.core.view.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12827a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12828c;

    public /* synthetic */ j0(int i2, Object obj, Object obj2) {
        this.f12827a = i2;
        this.b = obj;
        this.f12828c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    public void a() {
        boolean z;
        com.facebook.internal.o oVar = (com.facebook.internal.o) this.b;
        String str = (String) this.f12828c;
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(com.facebook.appevents.codeless.d.class)) {
            return;
        }
        int i2 = 1;
        boolean zA = false;
        if (oVar != null) {
            try {
                if (oVar.f16314f) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, com.facebook.appevents.codeless.d.class);
            }
        } else {
            z = false;
        }
        com.facebook.k kVar = com.facebook.k.f16347a;
        com.facebook.w wVar = com.facebook.w.f16408a;
        if (!set.contains(com.facebook.w.class)) {
            try {
                com.facebook.w.f16408a.e();
                zA = com.facebook.w.f16413g.a();
            } catch (Throwable th2) {
                com.facebook.internal.instrument.crashshield.a.a(th2, com.facebook.w.class);
            }
        }
        if (z && zA) {
            com.facebook.appevents.codeless.d dVar = com.facebook.appevents.codeless.d.f15975a;
            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(dVar)) {
                return;
            }
            try {
                if (com.facebook.appevents.codeless.d.f15981h) {
                    return;
                }
                com.facebook.appevents.codeless.d.f15981h = true;
                com.facebook.k.c().execute(new com.facebook.appevents.n(str, i2));
                return;
            } catch (Throwable th3) {
                com.facebook.internal.instrument.crashshield.a.a(th3, dVar);
                return;
            }
            com.facebook.internal.instrument.crashshield.a.a(th, com.facebook.appevents.codeless.d.class);
        }
    }

    @Override // androidx.concurrent.futures.k
    public Object attachCompleter(final androidx.concurrent.futures.j jVar) {
        Executor executor = (Executor) this.b;
        final Function0 function0 = (Function0) this.f12828c;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        jVar.a(new defpackage.i(atomicBoolean, 6), DirectExecutor.INSTANCE);
        executor.execute(new Runnable() { // from class: androidx.work.k0
            @Override // java.lang.Runnable
            public final void run() {
                androidx.concurrent.futures.j jVar2 = jVar;
                Function0 function1 = function0;
                if (atomicBoolean.get()) {
                    return;
                }
                try {
                    jVar2.b(function1.invoke());
                } catch (Throwable th) {
                    jVar2.d(th);
                }
            }
        });
        return Unit.f87273a;
    }

    @Override // com.google.android.datatransport.runtime.synchronization.a
    public Object execute() {
        int i2 = this.f12827a;
        Object obj = this.f12828c;
        com.google.android.datatransport.cct.internal.t tVar = (com.google.android.datatransport.cct.internal.t) this.b;
        switch (i2) {
            case 2:
                Iterable iterable = (Iterable) obj;
                com.google.android.datatransport.runtime.scheduling.persistence.j jVar = (com.google.android.datatransport.runtime.scheduling.persistence.j) tVar.f16682c;
                jVar.getClass();
                if (iterable.iterator().hasNext()) {
                    jVar.a().compileStatement("DELETE FROM events WHERE _id in ".concat(com.google.android.datatransport.runtime.scheduling.persistence.j.s(iterable))).execute();
                }
                break;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((com.google.android.datatransport.runtime.scheduling.persistence.j) tVar.f16688i).q(((Integer) entry.getValue()).intValue(), LogEventDropped$Reason.INVALID_PAYLOD, (String) entry.getKey());
                }
                break;
        }
        return null;
    }

    @Override // androidx.core.view.x
    public k2 h(View view, k2 k2Var) {
        int i2 = this.f12827a;
        Object obj = this.f12828c;
        Object obj2 = this.b;
        switch (i2) {
            case 7:
                view.getClass();
                ((kotlin.jvm.functions.c) obj2).invoke(view, k2Var, (in.swiggy.dls.common_component_kit.util.bindingadapters.a) obj);
                break;
            case 8:
                view.getClass();
                ((kotlin.jvm.functions.c) obj2).invoke(view, k2Var, (in.swiggy.dls.componentkit.bindingadapter.a) obj);
                break;
            case 9:
                view.getClass();
                ((in.swiggy.dls.componentkit.bindingadapter.d) obj2).invoke(view, k2Var, (in.swiggy.dls.componentkit.bindingadapter.a) obj);
                break;
            default:
                view.getClass();
                ((in.swiggy.dls.componentkit.bindingadapter.c) obj2).invoke(view, k2Var, (in.swiggy.dls.componentkit.bindingadapter.a) obj);
                break;
        }
        return k2Var;
    }

    @Override // com.google.android.gms.tasks.c
    public Object then(Task task) {
        int i2 = this.f12827a;
        Object obj = this.f12828c;
        Object obj2 = this.b;
        switch (i2) {
            case 4:
                return ((ConfigFetchHandler) obj2).lambda$fetchIfCacheExpiredAndNotThrottled$3((Date) obj, task);
            case 5:
                return ((ConfigFetchHandler) obj2).lambda$fetchNowWithTypeAndAttemptNumber$1((HashMap) obj, task);
            default:
                return ((ConfigRealtimeHttpClient) obj2).lambda$beginRealtimeHttpStream$1((Task) obj, task);
        }
    }
}
