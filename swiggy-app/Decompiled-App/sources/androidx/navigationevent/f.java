package androidx.navigationevent;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f11255a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f11256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ListBuilder f11258e;

    public f(g gVar, List list, List list2, int i2) {
        this.f11255a = gVar;
        this.b = list;
        this.f11256c = list2;
        this.f11257d = i2;
    }

    public final List a() {
        if (this.f11258e == null) {
            ListBuilder listBuilderB = z.b();
            listBuilderB.addAll(this.b);
            g gVar = this.f11255a;
            if (gVar != null) {
                listBuilderB.add(gVar);
            }
            listBuilderB.addAll(this.f11256c);
            this.f11258e = z.a(listBuilderB);
        }
        ListBuilder listBuilder = this.f11258e;
        listBuilder.getClass();
        return listBuilder;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return this.f11257d == fVar.f11257d && a().equals(fVar.a());
    }

    public final int hashCode() {
        return a().hashCode() + (this.f11257d * 31);
    }

    public final String toString() {
        return "NavigationEventHistory(currentIndex=" + this.f11257d + ", mergedHistory=" + a() + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f() {
        EmptyList emptyList = EmptyList.f87280a;
        this(null, emptyList, emptyList, -1);
    }
}
