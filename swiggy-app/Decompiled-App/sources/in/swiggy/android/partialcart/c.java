package in.swiggy.android.partialcart;

import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MroCartEntry f61661a;
    public final ComboItemInCart b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f61662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f61663d;

    public c(MroCartEntry mroCartEntry, ComboItemInCart comboItemInCart, Set set, int i2) {
        this.f61661a = mroCartEntry;
        this.b = comboItemInCart;
        this.f61662c = set;
        this.f61663d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f61661a.equals(cVar.f61661a) && this.b.equals(cVar.b) && this.f61662c.equals(cVar.f61662c) && this.f61663d == cVar.f61663d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f61663d) + androidx.compose.ui.unit.a.c(this.f61662c, (this.b.hashCode() + (this.f61661a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "ComboSource(entry=" + this.f61661a + ", combo=" + this.b + ", lineKeys=" + this.f61662c + ", remainingQuantity=" + this.f61663d + ")";
    }
}
