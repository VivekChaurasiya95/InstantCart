package kotlinx.collections.immutable.implementations.immutableMap;

import androidx.collection.x;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends x implements kotlin.jvm.internal.markers.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f87629d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f87630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f87631f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Map map, Object obj, kotlinx.collections.immutable.implementations.persistentOrderedMap.a aVar) {
        super(1, obj, aVar.f87656a);
        map.getClass();
        this.f87630e = map;
        this.f87631f = aVar;
    }

    @Override // androidx.collection.x, java.util.Map.Entry
    public final Object getValue() {
        switch (this.f87629d) {
            case 0:
                return this.f87631f;
            default:
                return ((kotlinx.collections.immutable.implementations.persistentOrderedMap.a) this.f87631f).f87656a;
        }
    }

    @Override // androidx.collection.x, java.util.Map.Entry
    public final Object setValue(Object obj) {
        int i2 = this.f87629d;
        Object obj2 = this.b;
        Object obj3 = this.f87630e;
        switch (i2) {
            case 0:
                Object obj4 = this.f87631f;
                this.f87631f = obj;
                e eVar = (e) ((androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.h) obj3).b;
                d dVar = eVar.f87642d;
                if (!dVar.containsKey(obj2)) {
                    return obj4;
                }
                boolean z = eVar.f87636c;
                if (!z) {
                    dVar.put(obj2, obj);
                } else {
                    if (!z) {
                        retrofit2.b.a();
                        return null;
                    }
                    k kVar = eVar.f87635a[eVar.b];
                    Object obj5 = kVar.f87652a[kVar.f87653c];
                    dVar.put(obj2, obj);
                    eVar.c(obj5 != null ? obj5.hashCode() : 0, dVar.f87638c, obj5, 0);
                }
                eVar.f87645g = dVar.f87640e;
                return obj4;
            default:
                kotlinx.collections.immutable.implementations.persistentOrderedMap.a aVar = (kotlinx.collections.immutable.implementations.persistentOrderedMap.a) this.f87631f;
                Object obj6 = aVar.f87656a;
                kotlinx.collections.immutable.implementations.persistentOrderedMap.a aVar2 = new kotlinx.collections.immutable.implementations.persistentOrderedMap.a(obj, aVar.b, aVar.f87657c);
                this.f87631f = aVar2;
                ((Map) obj3).put(obj2, aVar2);
                return obj6;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.h hVar, Object obj, Object obj2) {
        super(1, obj, obj2);
        hVar.getClass();
        this.f87630e = hVar;
        this.f87631f = obj2;
    }
}
