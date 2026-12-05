package in.swiggy.android.imshoppinglist.shoppingListV2.search;

import android.os.Bundle;
import defpackage.w;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListSearchFragmentName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ShoppingListSearchFragmentName f53195a;
    public final Bundle b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f53196c;

    public b(ShoppingListSearchFragmentName shoppingListSearchFragmentName, Bundle bundle) {
        shoppingListSearchFragmentName.getClass();
        this.f53195a = shoppingListSearchFragmentName;
        this.b = bundle;
        this.f53196c = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f53195a == bVar.f53195a && Intrinsics.e(this.b, bVar.b) && this.f53196c == bVar.f53196c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f53196c) + ((this.b.hashCode() + (this.f53195a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigateToNewFragment(name=");
        sb.append(this.f53195a);
        sb.append(", arguments=");
        sb.append(this.b);
        sb.append(", addToBackStack=");
        return w.q(sb, this.f53196c, ")");
    }
}
