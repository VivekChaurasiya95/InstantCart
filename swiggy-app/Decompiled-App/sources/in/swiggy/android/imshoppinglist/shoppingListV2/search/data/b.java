package in.swiggy.android.imshoppinglist.shoppingListV2.search.data;

import androidx.appcompat.widget.a1;
import in.swiggy.android.tejas.feature.home.model.m;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f53231a;
    public final m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f53232c;

    public b(List list, m mVar, List list2) {
        list2.getClass();
        this.f53231a = list;
        this.b = mVar;
        this.f53232c = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f53231a.equals(bVar.f53231a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f53232c, bVar.f53232c);
    }

    public final int hashCode() {
        int iHashCode = this.f53231a.hashCode() * 31;
        m mVar = this.b;
        return this.f53232c.hashCode() + ((iHashCode + (mVar == null ? 0 : mVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Success(items=");
        sb.append(this.f53231a);
        sb.append(", paginationResponse=");
        sb.append(this.b);
        sb.append(", cards=");
        return a1.m(sb, this.f53232c, ")");
    }
}
