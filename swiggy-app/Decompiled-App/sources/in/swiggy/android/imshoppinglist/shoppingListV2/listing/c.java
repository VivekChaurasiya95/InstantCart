package in.swiggy.android.imshoppinglist.shoppingListV2.listing;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.PageType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53085a;
    public final PageType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53086c;

    public c(String str, PageType pageType, String str2) {
        this.f53085a = str;
        this.b = pageType;
        this.f53086c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f53085a.equals(cVar.f53085a) && this.b == cVar.b && Intrinsics.e(this.f53086c, cVar.f53086c);
    }

    public final int hashCode() {
        int iHashCode = this.f53085a.hashCode() * 31;
        PageType pageType = this.b;
        int iHashCode2 = (iHashCode + (pageType == null ? 0 : pageType.hashCode())) * 31;
        String str = this.f53086c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LoadFragment(listId=");
        sb.append(this.f53085a);
        sb.append(", pageType=");
        sb.append(this.b);
        sb.append(", listType=");
        return l.v(sb, this.f53086c, ")");
    }
}
