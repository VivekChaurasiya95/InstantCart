package com.moengage.core.internal.notifier;

import com.moengage.core.internal.lifecycle.j;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.notifier.state.SdkTrackingState;
import com.moengage.core.internal.notifier.state.UserState;
import com.moengage.core.internal.notifier.state.d;
import com.moengage.core.internal.notifier.state.e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.builders.MapBuilder;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f24479a = new LinkedHashMap();
    public static final LinkedHashMap b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f24480c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f24481d = new LinkedHashMap();

    public static void a(t tVar, com.moengage.core.internal.notifier.appstate.b bVar) {
        tVar.getClass();
        bVar.getClass();
        com.moengage.core.internal.notifier.appstate.a aVarE = e(tVar);
        try {
            aVarE.b.add(bVar);
        } catch (Throwable th) {
            g.a(aVarE.f24477a.a(), 1, th, null, new com.moengage.core.internal.notifier.action.b(aVarE, 2), 4);
        }
    }

    public static void b(t tVar, com.moengage.core.internal.notifier.state.c cVar) {
        tVar.getClass();
        cVar.getClass();
        com.moengage.core.internal.notifier.state.b bVarF = f(tVar);
        try {
            bVarF.b.add(cVar);
        } catch (Throwable th) {
            g.a(bVarF.f24483a.a(), 1, th, null, new com.moengage.core.internal.notifier.action.b(bVarF, 5), 4);
        }
    }

    public static void c(t tVar, e eVar) {
        tVar.getClass();
        d dVarG = g(tVar);
        try {
            dVarG.b.add(eVar);
        } catch (Throwable th) {
            g.a(dVarG.f24484a.a(), 1, th, null, new com.moengage.core.internal.notifier.action.b(dVarG, 7), 4);
        }
    }

    public static com.moengage.core.internal.notifier.action.c d(t tVar) {
        com.moengage.core.internal.notifier.action.c cVar;
        LinkedHashMap linkedHashMap = f24479a;
        com.moengage.core.internal.notifier.action.c cVar2 = (com.moengage.core.internal.notifier.action.c) linkedHashMap.get(tVar.f24462a.f24344a);
        if (cVar2 != null) {
            return cVar2;
        }
        synchronized (linkedHashMap) {
            cVar = (com.moengage.core.internal.notifier.action.c) linkedHashMap.get(tVar.f24462a.f24344a);
            if (cVar == null) {
                cVar = new com.moengage.core.internal.notifier.action.c(tVar);
                linkedHashMap.put(tVar.f24462a.f24344a, cVar);
            }
        }
        return cVar;
    }

    public static com.moengage.core.internal.notifier.appstate.a e(t tVar) {
        com.moengage.core.internal.notifier.appstate.a aVar;
        tVar.getClass();
        LinkedHashMap linkedHashMap = f24480c;
        com.moengage.core.internal.notifier.appstate.a aVar2 = (com.moengage.core.internal.notifier.appstate.a) linkedHashMap.get(tVar.f24462a.f24344a);
        if (aVar2 != null) {
            return aVar2;
        }
        synchronized (linkedHashMap) {
            aVar = (com.moengage.core.internal.notifier.appstate.a) linkedHashMap.get(tVar.f24462a.f24344a);
            if (aVar == null) {
                aVar = new com.moengage.core.internal.notifier.appstate.a(tVar);
                linkedHashMap.put(tVar.f24462a.f24344a, aVar);
            }
        }
        return aVar;
    }

    public static com.moengage.core.internal.notifier.state.b f(t tVar) {
        com.moengage.core.internal.notifier.state.b bVar;
        tVar.getClass();
        LinkedHashMap linkedHashMap = f24481d;
        com.moengage.core.internal.notifier.state.b bVar2 = (com.moengage.core.internal.notifier.state.b) linkedHashMap.get(tVar.f24462a.f24344a);
        if (bVar2 != null) {
            return bVar2;
        }
        synchronized (linkedHashMap) {
            bVar = (com.moengage.core.internal.notifier.state.b) linkedHashMap.get(tVar.f24462a.f24344a);
            if (bVar == null) {
                bVar = new com.moengage.core.internal.notifier.state.b(tVar);
                linkedHashMap.put(tVar.f24462a.f24344a, bVar);
            }
        }
        return bVar;
    }

    public static d g(t tVar) {
        d dVar;
        LinkedHashMap linkedHashMap = b;
        d dVar2 = (d) linkedHashMap.get(tVar.f24462a.f24344a);
        if (dVar2 != null) {
            return dVar2;
        }
        synchronized (linkedHashMap) {
            dVar = (d) linkedHashMap.get(tVar.f24462a.f24344a);
            if (dVar == null) {
                dVar = new d(tVar);
                linkedHashMap.put(tVar.f24462a.f24344a, dVar);
            }
        }
        return dVar;
    }

    public static void h(t tVar, boolean z) {
        g.a(tVar.a(), 0, null, null, new j(17), 7);
        com.moengage.core.internal.notifier.state.b bVarF = f(tVar);
        SdkTrackingState sdkTrackingState = SdkTrackingState.SDK_DE_INITIALISED;
        com.moengage.core.internal.collection.impl.a aVar = new com.moengage.core.internal.collection.impl.a();
        Boolean boolValueOf = Boolean.valueOf(z);
        LinkedHashMap linkedHashMap = aVar.f24003a;
        linkedHashMap.put("shouldDeInitialiseGlobalInstance", boolValueOf);
        String str = bVarF.f24483a.f24462a.f24344a;
        str.getClass();
        linkedHashMap.put("workspaceId", str);
        bVarF.a(new com.moengage.core.internal.notifier.action.a(sdkTrackingState, aVar));
    }

    public static void i(t tVar, boolean z) {
        tVar.getClass();
        g.a(tVar.a(), 0, null, null, new j(18), 7);
        d dVarG = g(tVar);
        g.a(dVarG.f24484a.a(), 0, null, null, new j(dVarG, 21), 7);
        com.moengage.core.internal.collection.impl.a aVar = new com.moengage.core.internal.collection.impl.a();
        aVar.f24003a.put("isForced", Boolean.valueOf(z));
        dVarG.a(new com.moengage.core.internal.notifier.action.a(UserState.LOGOUT_COMPLETED, true, aVar));
    }

    public static void j(t tVar, boolean z) {
        tVar.getClass();
        g.a(tVar.a(), 0, null, null, new j(16), 7);
        d dVarG = g(tVar);
        g.a(dVarG.f24484a.a(), 0, null, null, new j(dVarG, 20), 7);
        com.moengage.core.internal.collection.impl.a aVar = new com.moengage.core.internal.collection.impl.a();
        aVar.f24003a.put("isForced", Boolean.valueOf(z));
        dVarG.a(new com.moengage.core.internal.notifier.action.a(UserState.LOGOUT_STARTED, false, aVar));
    }

    public static void k(t tVar, LinkedHashMap linkedHashMap) {
        tVar.getClass();
        g.a(tVar.a(), 0, null, null, new b(linkedHashMap), 7);
        d dVarG = g(tVar);
        g.a(dVarG.f24484a.a(), 0, null, null, new b(dVarG, linkedHashMap), 7);
        com.moengage.core.internal.collection.impl.a aVar = new com.moengage.core.internal.collection.impl.a();
        aVar.f24003a.put("identities", linkedHashMap);
        dVarG.a(new com.moengage.core.internal.notifier.action.a(UserState.USER_IDENTITY_SET, true, aVar));
    }

    public static void l(t tVar, MapBuilder mapBuilder, Map map) {
        tVar.getClass();
        d dVarG = g(tVar);
        g.a(dVarG.f24484a.a(), 0, null, null, new androidx.activity.compose.g(18, dVarG, mapBuilder, map), 7);
        com.moengage.core.internal.collection.impl.a aVar = new com.moengage.core.internal.collection.impl.a();
        LinkedHashMap linkedHashMap = aVar.f24003a;
        linkedHashMap.put("identities", mapBuilder);
        linkedHashMap.put("previousIdentities", map);
        dVarG.a(new com.moengage.core.internal.notifier.action.a(UserState.USER_IDENTITY_UPDATED, true, aVar));
    }
}
