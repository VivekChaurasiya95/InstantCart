package kotlinx.serialization.modules;

import com.google.android.gms.common.api.internal.e0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.r0;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.KSerializer;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f88708a = new HashMap();
    public final HashMap b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f88709c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f88710d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f88711e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f88712f;

    public static void c(d dVar, kotlin.reflect.c cVar, kotlin.reflect.c cVar2, KSerializer kSerializer) {
        Object next;
        kotlin.reflect.c cVar3;
        cVar2.getClass();
        kSerializer.getClass();
        String strI = kSerializer.getDescriptor().i();
        HashMap map = dVar.b;
        Object map2 = map.get(cVar);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(cVar, map2);
        }
        Map map3 = (Map) map2;
        HashMap map4 = dVar.f88710d;
        Object map5 = map4.get(cVar);
        if (map5 == null) {
            map5 = new HashMap();
            map4.put(cVar, map5);
        }
        Map map6 = (Map) map5;
        KSerializer kSerializer2 = (KSerializer) map3.get(cVar2);
        if (kSerializer2 != null && !kSerializer2.equals(kSerializer)) {
            throw new SerializerAlreadyRegisteredException("Serializer for " + cVar2 + " already registered in the scope of " + cVar);
        }
        KSerializer kSerializer3 = (KSerializer) map6.get(strI);
        if (kSerializer3 == null || kSerializer3.equals(kSerializer)) {
            map3.put(cVar2, kSerializer);
            map6.put(strI, kSerializer);
            return;
        }
        Iterator it = ((Iterable) r0.t(map3).b).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Map.Entry) next).getValue() != kSerializer3);
        Map.Entry entry = (Map.Entry) next;
        if (entry == null || (cVar3 = (kotlin.reflect.c) entry.getKey()) == null) {
            in.swiggy.android.widget.dish.compose.factory.d.h(strI, "Name ", " is registered in the module but no Kotlin class is associated with it.");
            return;
        }
        throw new IllegalArgumentException("Multiple polymorphic serializers in a scope of '" + cVar + "' have the same serial name '" + strI + "': " + kSerializer + " for '" + cVar2 + "' and " + kSerializer3 + " for '" + cVar3 + '\'');
    }

    public static void h(d dVar, kotlin.reflect.c cVar, c cVar2) {
        HashMap map = dVar.f88708a;
        cVar.getClass();
        c cVar3 = (c) map.get(cVar);
        if (cVar3 != null && !cVar3.equals(cVar2)) {
            throw new SerializerAlreadyRegisteredException("Contextual serializer or serializer provider for " + cVar + " already registered in this module");
        }
        map.put(cVar, cVar2);
        if (com.facebook.appevents.internal.e.u(cVar).isInterface()) {
            dVar.f88712f = true;
        }
    }

    public final e0 a() {
        return new e0(this.f88708a, this.b, this.f88709c, this.f88710d, this.f88711e, this.f88712f);
    }

    @Override // kotlinx.serialization.modules.e
    public final void b(kotlin.reflect.c cVar, kotlin.reflect.c cVar2, KSerializer kSerializer) {
        c(this, cVar, cVar2, kSerializer);
    }

    @Override // kotlinx.serialization.modules.e
    public final void d(kotlin.reflect.c cVar, Function1 function1) {
        HashMap map = this.f88711e;
        Function1 function2 = (Function1) map.get(cVar);
        if (function2 == null || function2.equals(function1)) {
            map.put(cVar, function1);
        } else {
            retrofit2.b.b("Default deserializers provider for ", cVar, " is already registered: ", function2);
        }
    }

    @Override // kotlinx.serialization.modules.e
    public final void e(kotlin.reflect.c cVar, KSerializer kSerializer) {
        h(this, cVar, new a(kSerializer));
    }

    @Override // kotlinx.serialization.modules.e
    public final void f(kotlin.reflect.c cVar, Function1 function1) {
        HashMap map = this.f88709c;
        Function1 function2 = (Function1) map.get(cVar);
        if (function2 == null || function2.equals(function1)) {
            map.put(cVar, function1);
        } else {
            retrofit2.b.b("Default serializers provider for ", cVar, " is already registered: ", function2);
        }
    }

    @Override // kotlinx.serialization.modules.e
    public final void g(kotlin.reflect.c cVar, Function1 function1) {
        cVar.getClass();
        function1.getClass();
        h(this, cVar, new b(function1));
    }
}
