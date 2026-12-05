package in.swiggy.android.imshoppinglist.shoppingListV2.listing.data;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53091a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f53092c;

    public a(String str, List list, List list2) {
        list.getClass();
        list2.getClass();
        this.f53091a = str;
        this.b = list;
        this.f53092c = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f53091a, aVar.f53091a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f53092c, aVar.f53092c);
    }

    public final int hashCode() {
        String str = this.f53091a;
        return this.f53092c.hashCode() + l.d((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        return a1.m(a1.q("ShoppingListListingResponse(title=", this.f53091a, ", items=", this.b, ", listNameSuggestions="), this.f53092c, ")");
    }
}
