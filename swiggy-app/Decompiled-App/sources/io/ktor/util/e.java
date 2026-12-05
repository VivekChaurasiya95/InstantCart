package io.ktor.util;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f86270a = new ConcurrentHashMap();

    public final Object a(a aVar, Function0 function0) {
        aVar.getClass();
        ConcurrentHashMap concurrentHashMap = this.f86270a;
        Object obj = concurrentHashMap.get(aVar);
        if (obj != null) {
            return obj;
        }
        Object objInvoke = function0.invoke();
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(aVar, objInvoke);
        if (objPutIfAbsent != null) {
            objInvoke = objPutIfAbsent;
        }
        objInvoke.getClass();
        return objInvoke;
    }

    public final Object b(a aVar) {
        aVar.getClass();
        Object objD = d(aVar);
        if (objD != null) {
            return objD;
        }
        com.facebook.appevents.h.j(aVar, "No instance for key ");
        return null;
    }

    public final Map c() {
        return this.f86270a;
    }

    public final Object d(a aVar) {
        aVar.getClass();
        return c().get(aVar);
    }

    public final void e(a aVar, Object obj) {
        aVar.getClass();
        obj.getClass();
        c().put(aVar, obj);
    }
}
