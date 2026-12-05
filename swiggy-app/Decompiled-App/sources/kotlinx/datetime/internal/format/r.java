package kotlinx.datetime.internal.format;

import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;
import kotlinx.datetime.format.e0;

/* JADX INFO: loaded from: classes8.dex */
public final class r implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f88398a;
    public final Set b;

    public r(c cVar) {
        this.f88398a = cVar;
        ListBuilder listBuilderB = z.b();
        org.jose4j.lang.b.a(listBuilderB, cVar);
        ListBuilder listBuilderA = z.a(listBuilderB);
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = listBuilderA.listIterator(0);
        while (true) {
            kotlin.collections.builders.d dVar = (kotlin.collections.builders.d) listIterator;
            if (!dVar.hasNext()) {
                break;
            }
            e0 e0VarD = ((j) dVar.next()).c().d();
            if (e0VarD != null) {
                arrayList.add(e0VarD);
            }
        }
        Set setI0 = CollectionsKt.I0(arrayList);
        this.b = setI0;
        if (setI0.isEmpty()) {
            com.google.gson.internal.c.t("Signed format must contain at least one field with a sign");
            throw null;
        }
    }

    @Override // kotlinx.datetime.internal.format.k
    public final kotlinx.datetime.internal.format.formatter.c a() {
        return new kotlinx.datetime.internal.format.formatter.d(this.f88398a.f88360a.a(), new SignedFormatStructure$formatter$1(this));
    }

    @Override // kotlinx.datetime.internal.format.k
    public final kotlinx.datetime.internal.format.parser.m b() {
        return org.jose4j.mac.a.a(a0.j(new kotlinx.datetime.internal.format.parser.m(z.c(new kotlinx.datetime.internal.format.parser.q(new io.ktor.client.engine.i(this, 3), "sign for " + this.b)), EmptyList.f87280a), this.f88398a.f88360a.b()));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f88398a.equals(((r) obj).f88398a);
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.f88398a.hashCode() * 31);
    }

    public final String toString() {
        return "SignedFormatStructure(" + this.f88398a + ')';
    }
}
