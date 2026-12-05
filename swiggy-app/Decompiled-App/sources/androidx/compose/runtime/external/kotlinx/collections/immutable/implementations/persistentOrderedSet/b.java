package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.q;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.o;

/* JADX INFO: loaded from: classes.dex */
public final class b extends o implements androidx.compose.runtime.external.kotlinx.collections.immutable.b, Collection, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f6504e;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c f6506d;

    static {
        androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b bVar = androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b.f6518a;
        f6504e = new b(bVar, bVar, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c.f6476f);
    }

    public b(Object obj, Object obj2, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVar) {
        this.b = obj;
        this.f6505c = obj2;
        this.f6506d = cVar;
    }

    public final b a(Object obj) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVar = this.f6506d;
        if (cVar.containsKey(obj)) {
            return this;
        }
        if (isEmpty()) {
            return new b(obj, obj, cVar.i(obj, new a()));
        }
        Object obj2 = this.f6505c;
        Object obj3 = cVar.get(obj2);
        obj3.getClass();
        return new b(this.b, obj, cVar.i(obj2, new a(((a) obj3).f6503a, obj)).i(obj, new a(obj2)));
    }

    public final b b(Object obj) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVarI = this.f6506d;
        a aVar = (a) cVarI.get(obj);
        if (aVar == null) {
            return this;
        }
        Object obj2 = aVar.f6503a;
        Object obj3 = aVar.b;
        q qVar = cVarI.f6477d;
        q qVarV = qVar.v(obj != null ? obj.hashCode() : 0, 0, obj);
        if (qVar != qVarV) {
            cVarI = qVarV == null ? androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c.f6476f : new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c(qVarV, cVarI.f6478e - 1);
        }
        androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b bVar = androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b.f6518a;
        if (obj2 != bVar) {
            Object obj4 = cVarI.get(obj2);
            obj4.getClass();
            cVarI = cVarI.i(obj2, new a(((a) obj4).f6503a, obj3));
        }
        if (obj3 != bVar) {
            Object obj5 = cVarI.get(obj3);
            obj5.getClass();
            cVarI = cVarI.i(obj3, new a(obj2, ((a) obj5).b));
        }
        Object obj6 = obj2 != bVar ? this.b : obj3;
        if (obj3 != bVar) {
            obj2 = this.f6505c;
        }
        return new b(obj6, obj2, cVarI);
    }

    @Override // kotlin.collections.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f6506d.containsKey(obj);
    }

    @Override // kotlin.collections.a
    public final int getSize() {
        return this.f6506d.c();
    }

    @Override // kotlin.collections.o, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new d(this.b, this.f6506d, 0);
    }
}
