package in.swiggy.android.partialcart;

import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MroCartEntry f61668a;
    public final MenuItemInCart b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f61669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61670d;

    public e(MroCartEntry mroCartEntry, MenuItemInCart menuItemInCart, a aVar, int i2) {
        this.f61668a = mroCartEntry;
        this.b = menuItemInCart;
        this.f61669c = aVar;
        this.f61670d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f61668a.equals(eVar.f61668a) && this.b.equals(eVar.b) && this.f61669c.equals(eVar.f61669c) && this.f61670d == eVar.f61670d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f61670d) + ((this.f61669c.hashCode() + ((this.b.hashCode() + (this.f61668a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SingleSource(entry=" + this.f61668a + ", item=" + this.b + ", key=" + this.f61669c + ", quantity=" + this.f61670d + ")";
    }
}
