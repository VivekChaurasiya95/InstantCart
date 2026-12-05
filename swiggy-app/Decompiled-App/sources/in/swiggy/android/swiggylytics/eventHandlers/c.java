package in.swiggy.android.swiggylytics.eventHandlers;

import android.content.Context;
import android.content.SharedPreferences;
import in.swiggy.android.dagger.e;
import in.swiggy.swiggylytics.core.eventHandler.EventHandler;
import in.swiggy.swiggylytics.core.eventHandler.IEventStorage;
import in.swiggy.swiggylytics.core.models.Event;
import in.swiggy.swiggylytics.core.models.config.NetworkConfig;
import in.swiggy.swiggylytics.core.models.enums.CustomEventType;
import in.swiggy.swiggylytics.core.utils.NonConfigEventTransformer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public final class c extends EventHandler {
    public static final Object t = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.a f66125m;
    public final Context n;
    public final NetworkConfig o;
    public final dagger.a p;
    public final Lazy q;
    public final Lazy r;
    public final b s;

    public c(dagger.a aVar, Context context, NetworkConfig networkConfig, dagger.a aVar2, dagger.a aVar3) {
        aVar.getClass();
        context.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.f66125m = aVar;
        this.n = context;
        this.o = networkConfig;
        this.p = aVar3;
        this.q = LazyKt.lazy(new e(aVar2, 1));
        this.r = LazyKt.lazy(new a(this, 0));
        this.s = new b(this, this.f85420d);
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.EventHandler
    public final boolean b(Event event) {
        event.getClass();
        Object obj = event.d().get("on");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            Object obj2 = event.d().get("object_name");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            if (str2 == null) {
                return false;
            }
            str = str2;
        }
        return n().f66117g.contains(str) || event.f85622h == CustomEventType.HighPriority;
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.EventHandler
    public final int c() {
        return n().f66113c;
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.EventHandler
    public final int d() {
        return n().b;
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.EventHandler
    public final b e() {
        return this.s;
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.EventHandler
    public final Event f(Event event) {
        long j2;
        Map mapD = event.d();
        mapD.getClass();
        LinkedHashMap linkedHashMapB = NonConfigEventTransformer.b(mapD);
        Map mapG = event.g();
        mapG.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(mapG);
        linkedHashMap.put("name", "SwiggylyticsEventHighPriority");
        linkedHashMap.put("schemaVersion", n().f66119i);
        Object obj = this.p.get();
        obj.getClass();
        SharedPreferences sharedPreferences = (SharedPreferences) obj;
        synchronized (t) {
            try {
                j2 = sharedPreferences.contains("sequence_number_high_priority") ? 1 + sharedPreferences.getLong("sequence_number_high_priority", 0L) : 1L;
                com.facebook.appevents.internal.e.P(sharedPreferences, "sequence_number_high_priority", Long.valueOf(j2));
            } catch (Throwable th) {
                throw th;
            }
        }
        linkedHashMap.put("sequence_number", Long.valueOf(j2));
        Event event2 = new Event(linkedHashMap, linkedHashMapB);
        event2.f85625k = Boolean.TRUE;
        event2.f85622h = CustomEventType.HighPriority;
        return event2;
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.EventHandler
    public final long g() {
        return n().f66116f;
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.EventHandler
    public final int h() {
        return n().f66114d;
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.EventHandler
    public final int i() {
        return n().f66112a;
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.EventHandler
    public final IEventStorage j() {
        return (IEventStorage) this.r.getF87262a();
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.EventHandler
    public final boolean k() {
        return n().f66118h;
    }

    public final in.swiggy.android.swiggylytics.config.c n() {
        return (in.swiggy.android.swiggylytics.config.c) this.q.getF87262a();
    }
}
