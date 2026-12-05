package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class c extends kotlin.collections.i implements Map, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f6476f = new c(q.f6495e, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f6477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6478e;

    public c(q qVar, int i2) {
        this.f6477d = qVar;
        this.f6478e = i2;
    }

    @Override // kotlin.collections.i
    public final Set a() {
        return new k(this);
    }

    @Override // kotlin.collections.i
    public final Set b() {
        return new m(this);
    }

    @Override // kotlin.collections.i
    public final int c() {
        return this.f6478e;
    }

    @Override // kotlin.collections.i, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f6477d.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // kotlin.collections.i
    public final Collection d() {
        return new o(this, 0);
    }

    public e f() {
        return new e(this);
    }

    @Override // kotlin.collections.i, java.util.Map
    public Object get(Object obj) {
        return this.f6477d.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public /* bridge */ e h() {
        return f();
    }

    public final c i(Object obj, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.a aVar) {
        p pVarU = this.f6477d.u(obj, obj != null ? obj.hashCode() : 0, 0, aVar);
        return pVarU == null ? this : new c((q) pVarU.b, this.f6478e + pVarU.f6494a);
    }
}
