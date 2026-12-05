package in.swiggy.dls.componentkit.srp;

import androidx.camera.camera2.internal.l;
import in.swiggy.dls.componentkit.menuitem.MenuItemOfferCategory;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItemOfferCategory f82106a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82107c;

    public e(MenuItemOfferCategory menuItemOfferCategory, String str, String str2) {
        this.f82106a = menuItemOfferCategory;
        this.b = str;
        this.f82107c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f82106a == eVar.f82106a && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f82107c, eVar.f82107c);
    }

    public final int hashCode() {
        MenuItemOfferCategory menuItemOfferCategory = this.f82106a;
        int iHashCode = (menuItemOfferCategory == null ? 0 : menuItemOfferCategory.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f82107c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OfferDataModel(offerCategory=");
        sb.append(this.f82106a);
        sb.append(", offerHeader=");
        sb.append(this.b);
        sb.append(", offerSubHeader=");
        return l.v(sb, this.f82107c, ")");
    }
}
