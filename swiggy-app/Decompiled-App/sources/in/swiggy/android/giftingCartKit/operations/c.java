package in.swiggy.android.giftingCartKit.operations;

import defpackage.w;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem f51691a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f51692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f51693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CTA f51694e;

    public c(MenuItem menuItem, Restaurant restaurant, String str, CTA cta, int i2) {
        cta = (i2 & 16) != 0 ? null : cta;
        menuItem.getClass();
        restaurant.getClass();
        this.f51691a = menuItem;
        this.b = restaurant;
        this.f51692c = str;
        this.f51693d = null;
        this.f51694e = cta;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f51691a, cVar.f51691a) && Intrinsics.e(this.b, cVar.b) && this.f51692c.equals(cVar.f51692c) && Intrinsics.e(this.f51693d, cVar.f51693d) && Intrinsics.e(this.f51694e, cVar.f51694e);
    }

    public final int hashCode() {
        int iB = w.b(o6.b(this.b, this.f51691a.hashCode() * 31, 31), 31, this.f51692c);
        e0 e0Var = this.f51693d;
        int iHashCode = (iB + (e0Var == null ? 0 : e0Var.hashCode())) * 31;
        CTA cta = this.f51694e;
        return iHashCode + (cta != null ? cta.hashCode() : 0);
    }

    public final String toString() {
        return "IncrementFoodItem(menuItem=" + this.f51691a + ", restaurant=" + this.b + ", vegClassifier=" + this.f51692c + ", onDismissAction=" + this.f51693d + ", actionCTA=" + this.f51694e + ")";
    }
}
