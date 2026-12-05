package in.swiggy.android.imshoppinglist.shoppingListV2.search.data;

import androidx.appcompat.widget.a1;
import in.swiggy.android.tejas.feature.home.model.m;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f53238a;
    public final m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f53239c;

    public e(List list, m mVar, List list2) {
        list.getClass();
        list2.getClass();
        this.f53238a = list;
        this.b = mVar;
        this.f53239c = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f53238a, eVar.f53238a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f53239c, eVar.f53239c);
    }

    public final int hashCode() {
        int iHashCode = this.f53238a.hashCode() * 31;
        m mVar = this.b;
        return this.f53239c.hashCode() + ((iHashCode + (mVar == null ? 0 : mVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShoppingListSearchResults(items=");
        sb.append(this.f53238a);
        sb.append(", paginationResponse=");
        sb.append(this.b);
        sb.append(", cards=");
        return a1.m(sb, this.f53239c, ")");
    }

    public e(List list, int i2) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, null, EmptyList.f87280a);
    }
}
