package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends a implements kotlin.jvm.internal.markers.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f6474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f6475d;

    public b(h hVar, Object obj, Object obj2) {
        super(obj, obj2);
        this.f6474c = hVar;
        this.f6475d = obj2;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.a, java.util.Map.Entry
    public final Object getValue() {
        return this.f6475d;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.a, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f6475d;
        this.f6475d = obj;
        f fVar = (f) this.f6474c.b;
        e eVar = fVar.f6486d;
        Object obj3 = this.f6473a;
        if (!eVar.containsKey(obj3)) {
            return obj2;
        }
        boolean z = fVar.f6480c;
        if (!z) {
            eVar.put(obj3, obj);
        } else {
            if (!z) {
                retrofit2.b.a();
                return null;
            }
            r rVar = fVar.f6479a[fVar.b];
            Object obj4 = rVar.f6499a[rVar.f6500c];
            eVar.put(obj3, obj);
            fVar.c(obj4 != null ? obj4.hashCode() : 0, eVar.f6482c, obj4, 0);
        }
        fVar.f6489g = eVar.f6484e;
        return obj2;
    }
}
