package in.swiggy.android.widget.rig.compose.factory;

import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 implements in.swiggy.android.menucommons.intefaces.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RestaurantEntity f77449a;
    public final in.swiggy.android.listingkit.interfaces.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.a f77450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map f77451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map f77452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b0 f77453f;

    public a0(b0 b0Var) {
        this.f77453f = b0Var;
        this.f77449a = b0Var.u;
        this.b = b0Var.f77462j;
        this.f77450c = b0Var.r;
        this.f77451d = b0Var.f77464l;
        this.f77452e = b0Var.f77465m;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final void A0(Map map) {
        this.f77452e = map;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final void B3(Map map) {
        this.f77451d = map;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final in.swiggy.android.listingkit.interfaces.k I() {
        return this.b;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final Map f0() {
        return this.f77452e;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final RestaurantEntity g1() {
        return this.f77449a;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final Map j2() {
        return this.f77451d;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final in.swiggy.android.menucommons.intefaces.b m2() {
        MenuItem menuItem;
        b0 b0Var = this.f77453f;
        ListingMenuItem listingMenuItem = (ListingMenuItem) CollectionsKt.W(b0Var.w, b0Var.t);
        if (listingMenuItem == null || (menuItem = listingMenuItem.getMenuItem()) == null) {
            return null;
        }
        String str = menuItem.mId;
        str.getClass();
        return new in.swiggy.android.menucommons.intefaces.b(str, menuItem.menuScrollConfig);
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final in.swiggy.android.listingkit.handlers.a v3() {
        return this.f77450c;
    }
}
