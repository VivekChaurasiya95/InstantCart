package in.swiggy.android.gridsectionfactory.di.prefetch;

import in.swiggy.android.gridsectionfactory.prefetch.PreFetchMapKey;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PreFetchMapKey f51708a;
    public final List b;

    public b(PreFetchMapKey preFetchMapKey, List list) {
        preFetchMapKey.getClass();
        list.getClass();
        this.f51708a = preFetchMapKey;
        this.b = list;
    }

    public final List a() {
        return this.b;
    }

    public final PreFetchMapKey b() {
        return this.f51708a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f51708a == bVar.f51708a && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f51708a.hashCode() * 31);
    }

    public final String toString() {
        return "PreFetchItemGroup(key=" + this.f51708a + ", items=" + this.b + ")";
    }
}
