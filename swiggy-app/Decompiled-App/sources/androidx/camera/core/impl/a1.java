package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.camera.camera2.internal.d2;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public class a1 implements e0 {
    public static final d2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a1 f1420c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TreeMap f1421a;

    static {
        d2 d2Var = new d2(1);
        b = d2Var;
        f1420c = new a1(new TreeMap(d2Var));
    }

    public a1(TreeMap treeMap) {
        this.f1421a = treeMap;
    }

    public static a1 b(e0 e0Var) {
        if (a1.class.equals(e0Var.getClass())) {
            return (a1) e0Var;
        }
        TreeMap treeMap = new TreeMap(b);
        for (c cVar : e0Var.a()) {
            Set<Config$OptionPriority> setG = e0Var.g(cVar);
            ArrayMap arrayMap = new ArrayMap();
            for (Config$OptionPriority config$OptionPriority : setG) {
                arrayMap.put(config$OptionPriority, e0Var.d(cVar, config$OptionPriority));
            }
            treeMap.put(cVar, arrayMap);
        }
        return new a1(treeMap);
    }

    @Override // androidx.camera.core.impl.e0
    public final Set a() {
        return Collections.unmodifiableSet(this.f1421a.keySet());
    }

    @Override // androidx.camera.core.impl.e0
    public final boolean c(c cVar) {
        return this.f1421a.containsKey(cVar);
    }

    @Override // androidx.camera.core.impl.e0
    public final Object d(c cVar, Config$OptionPriority config$OptionPriority) {
        Map map = (Map) this.f1421a.get(cVar);
        if (map == null) {
            com.facebook.appevents.h.g(cVar, "Option does not exist: ");
            return null;
        }
        if (map.containsKey(config$OptionPriority)) {
            return map.get(config$OptionPriority);
        }
        retrofit2.b.b("Option does not exist: ", cVar, " with priority=", config$OptionPriority);
        return null;
    }

    @Override // androidx.camera.core.impl.e0
    public final Object e(c cVar) {
        Map map = (Map) this.f1421a.get(cVar);
        if (map != null) {
            return map.get((Config$OptionPriority) Collections.min(map.keySet()));
        }
        com.facebook.appevents.h.g(cVar, "Option does not exist: ");
        return null;
    }

    @Override // androidx.camera.core.impl.e0
    public final void f(androidx.camera.camera2.interop.d dVar) {
        for (Map.Entry entry : this.f1421a.tailMap(new c("camera2.captureRequest.option.", Void.class, null)).entrySet()) {
            if (!((c) entry.getKey()).f1425a.startsWith("camera2.captureRequest.option.")) {
                return;
            }
            c cVar = (c) entry.getKey();
            androidx.camera.camera2.impl.a aVar = (androidx.camera.camera2.impl.a) dVar.b;
            e0 e0Var = (e0) dVar.f1290c;
            aVar.b.p(cVar, e0Var.h(cVar), e0Var.e(cVar));
        }
    }

    @Override // androidx.camera.core.impl.e0
    public final Set g(c cVar) {
        Map map = (Map) this.f1421a.get(cVar);
        return map == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(map.keySet());
    }

    @Override // androidx.camera.core.impl.e0
    public final Config$OptionPriority h(c cVar) {
        Map map = (Map) this.f1421a.get(cVar);
        if (map != null) {
            return (Config$OptionPriority) Collections.min(map.keySet());
        }
        com.facebook.appevents.h.g(cVar, "Option does not exist: ");
        return null;
    }

    @Override // androidx.camera.core.impl.e0
    public final Object i(c cVar, Object obj) {
        try {
            return e(cVar);
        } catch (IllegalArgumentException unused) {
            return obj;
        }
    }
}
