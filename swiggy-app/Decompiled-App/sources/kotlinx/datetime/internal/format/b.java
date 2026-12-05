package kotlinx.datetime.internal.format;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f88359a;
    public final ArrayList b;

    public b(f fVar, ArrayList arrayList) {
        this.f88359a = fVar;
        this.b = arrayList;
    }

    @Override // kotlinx.datetime.internal.format.k
    public final kotlinx.datetime.internal.format.formatter.c a() {
        return this.f88359a.a();
    }

    @Override // kotlinx.datetime.internal.format.k
    public final kotlinx.datetime.internal.format.parser.m b() {
        EmptyList emptyList = EmptyList.f87280a;
        ListBuilder listBuilderB = z.b();
        listBuilderB.add(this.f88359a.b());
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            listBuilderB.add(((k) it.next()).b());
        }
        return new kotlinx.datetime.internal.format.parser.m(emptyList, z.a(listBuilderB));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f88359a.equals(bVar.f88359a) && this.b.equals(bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f88359a.f88363a.hashCode() * 31);
    }

    public final String toString() {
        return "AlternativesParsing(" + this.b + ')';
    }
}
