package kotlinx.datetime.internal.format;

import androidx.core.view.d2;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f88372a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f88373c;

    public o(String str, f fVar) {
        this.f88372a = str;
        this.b = fVar;
        ListBuilder listBuilderB = z.b();
        org.jose4j.lang.b.a(listBuilderB, fVar);
        ListBuilder listBuilderA = z.a(listBuilderB);
        ArrayList arrayList = new ArrayList(b0.q(listBuilderA, 10));
        ListIterator listIterator = listBuilderA.listIterator(0);
        while (true) {
            kotlin.collections.builders.d dVar = (kotlin.collections.builders.d) listIterator;
            if (!dVar.hasNext()) {
                break;
            } else {
                arrayList.add(((j) dVar.next()).c());
            }
        }
        List<a> listE0 = CollectionsKt.E0(CollectionsKt.H0(arrayList));
        ArrayList arrayList2 = new ArrayList(b0.q(listE0, 10));
        for (a aVar : listE0) {
            aVar.getClass();
            Object objB = aVar.b();
            if (objB == null) {
                d2.h(aVar.c(), "The field '", "' does not define a default value");
                throw null;
            }
            arrayList2.add(new n(aVar.a(), objB));
        }
        this.f88373c = arrayList2;
    }

    @Override // kotlinx.datetime.internal.format.k
    public final kotlinx.datetime.internal.format.formatter.c a() {
        kotlinx.datetime.internal.format.formatter.c cVarA = this.b.a();
        ArrayList<n> arrayList = this.f88373c;
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        for (n nVar : arrayList) {
            arrayList2.add(new e(nVar.b, new OptionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1(1, nVar.f88371a, q.class, "getter", "getter(Ljava/lang/Object;)Ljava/lang/Object;", 0)));
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        t tVar = t.f88401a;
        Object gVar = zIsEmpty ? tVar : arrayList2.size() == 1 ? (p) CollectionsKt.o0(arrayList2) : new g(arrayList2);
        return gVar instanceof t ? new kotlinx.datetime.internal.format.formatter.a() : new kotlinx.datetime.internal.format.formatter.d(a0.j(new Pair(new OptionalFormatStructure$formatter$1(1, gVar, p.class, "test", "test(Ljava/lang/Object;)Z", 0), new kotlinx.datetime.internal.format.formatter.a()), new Pair(new OptionalFormatStructure$formatter$2(1, tVar, t.class, "test", "test(Ljava/lang/Object;)Z", 0), cVarA)));
    }

    @Override // kotlinx.datetime.internal.format.k
    public final kotlinx.datetime.internal.format.parser.m b() {
        EmptyList emptyList = EmptyList.f87280a;
        return new kotlinx.datetime.internal.format.parser.m(emptyList, a0.j(this.b.b(), org.jose4j.mac.a.a(a0.j(new h(this.f88372a).b(), new kotlinx.datetime.internal.format.parser.m(this.f88373c.isEmpty() ? emptyList : z.c(new kotlinx.datetime.internal.format.parser.r(new in.swiggy.dls.componentkit.orderitemcard.ui.c(this, 22))), emptyList)))));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f88372a.equals(oVar.f88372a) && this.b.equals(oVar.b);
    }

    public final int hashCode() {
        return this.b.f88363a.hashCode() + (this.f88372a.hashCode() * 31);
    }

    public final String toString() {
        return "Optional(" + this.f88372a + ", " + this.b + ')';
    }
}
