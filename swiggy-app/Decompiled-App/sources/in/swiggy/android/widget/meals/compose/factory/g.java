package in.swiggy.android.widget.meals.compose.factory;

import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import com.swiggy.android.dw.schema.model.v2.k0;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.addbutton.r;
import in.swiggy.android.dls.addbutton.u;
import in.swiggy.android.dls.addbutton.w;
import in.swiggy.android.dls.compose.addbutton.n;
import in.swiggy.android.dls.p;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.grid.model.MealEntity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.meals.compose.kit.MealCartMutation;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MealEntity f74870a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f74871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f74872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f74873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f74874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Restaurant f74875g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f74876h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f74877i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MenuComboItem f74878j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ICartService f74879k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q0 f74880l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f74881m;
    public LambdaSubscriber n;
    public final boolean o;

    /* JADX WARN: Code duplicated, block: B:58:0x0171  */
    public g(MealEntity mealEntity, ICartServiceProvider iCartServiceProvider, boolean z, Function1 function1, boolean z2, Function1 function2) {
        MenuComboItem menuComboItem;
        Restaurant restaurant;
        List<ListingMenuItem> items;
        Object next;
        String str;
        iCartServiceProvider.getClass();
        this.f74870a = mealEntity;
        this.b = z;
        this.f74871c = function1;
        this.f74872d = z2;
        this.f74873e = function2;
        this.f74874f = z ? "add_button_default_large" : "add_button_default_small";
        Restaurant data = mealEntity.getRestaurant().getData();
        this.f74875g = data;
        this.f74876h = in.swiggy.android.widget.instamart.item.kit.marker.c.A(data.mId, mealEntity.getId());
        List<MenuItemV2Entity> dishes = mealEntity.getDishes();
        ArrayList arrayList = new ArrayList(b0.q(dishes, 10));
        Iterator<T> it = dishes.iterator();
        while (it.hasNext()) {
            arrayList.add(((MenuItemV2Entity) it.next()).getData().getMenuItem());
        }
        this.f74877i = arrayList;
        MealEntity mealEntity2 = this.f74870a;
        boolean z3 = true;
        mealEntity2 = mealEntity2.getDishes().size() <= 1 ? null : mealEntity2;
        if (mealEntity2 != null) {
            List<MenuItemV2Entity> dishes2 = mealEntity2.getDishes();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = dishes2.iterator();
            while (it2.hasNext()) {
                String str2 = ((MenuItemV2Entity) it2.next()).getData().getMenuItem().mName;
                if (str2 != null) {
                    arrayList2.add(str2);
                }
            }
            String strB0 = CollectionsKt.b0(arrayList2, ", ", null, null, null, 62);
            String id = mealEntity2.getId();
            List<MenuItemV2Entity> dishes3 = mealEntity2.getDishes();
            if (!(dishes3 instanceof Collection) || !dishes3.isEmpty()) {
                Iterator<T> it3 = dishes3.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        str = MenuItem.VEG;
                        break;
                    } else if (!((MenuItemV2Entity) it3.next()).getData().getMenuItem().mIsVeg) {
                        str = MenuItem.NON_VEG;
                        break;
                    }
                }
            } else {
                str = MenuItem.VEG;
                break;
            }
            String str3 = str;
            List<MenuItemV2Entity> dishes4 = mealEntity2.getDishes();
            ArrayList arrayList3 = new ArrayList(b0.q(dishes4, 10));
            Iterator<T> it4 = dishes4.iterator();
            while (it4.hasNext()) {
                arrayList3.add(((MenuItemV2Entity) it4.next()).getData());
            }
            menuComboItem = new MenuComboItem(strB0, id, str3, arrayList3, mealEntity2.getPrice(), mealEntity2.getFinalPrice(), null, null, null, 384, null);
            menuComboItem.setNewVegClassifier();
        } else {
            menuComboItem = null;
        }
        this.f74878j = menuComboItem;
        if (menuComboItem != null && (items = menuComboItem.getItems()) != null) {
            Iterator<T> it5 = items.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                }
                next = it5.next();
                String str4 = ((ListingMenuItem) next).getRestaurant().mId;
                if (str4 != null && (!StringsKt.T(str4))) {
                    break;
                }
            }
            ListingMenuItem listingMenuItem = (ListingMenuItem) next;
            restaurant = (listingMenuItem == null || (restaurant = listingMenuItem.getRestaurant()) == null) ? this.f74875g : restaurant;
        }
        String str5 = restaurant.mId;
        this.f74879k = iCartServiceProvider.getCartService(new CartServiceProviderContext(str5 == null ? "" : str5, null, 2, null));
        this.f74880l = i.a(Integer.valueOf(d()));
        List<MenuItemV2Entity> dishes5 = this.f74870a.getDishes();
        if ((dishes5 instanceof Collection) && dishes5.isEmpty()) {
            z3 = false;
        } else {
            Iterator<T> it6 = dishes5.iterator();
            while (it6.hasNext()) {
                if (!((MenuItemV2Entity) it6.next()).getData().getMenuItem().mIsInStock) {
                }
            }
            z3 = false;
        }
        this.o = z3;
    }

    public final void a(final k0 k0Var, m mVar, final int i2) {
        int i3;
        k0Var.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1632648922);
        if ((i2 & 48) == 0) {
            i3 = (i0Var.i(this) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        final boolean z = true;
        final int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 17) != 16)) {
            Unit unit = Unit.f87273a;
            boolean zI = i0Var.i(this);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zI || objU == w0Var) {
                objU = new MealAddButtonComposeSlotFactory$Content$1$1(this, null);
                i0Var.t0(objU);
            }
            j.g(i0Var, unit, (Function2) objU);
            boolean zI2 = i0Var.i(this);
            Object objU2 = i0Var.U();
            if (zI2 || objU2 == w0Var) {
                objU2 = new d(this, i4);
                i0Var.t0(objU2);
            }
            j.e(unit, (Function1) objU2, i0Var);
            if (this.o) {
                i0Var.j0(-2033512418);
                b(i0Var, (i3 >> 3) & 14);
                i0Var.s(false);
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2(this) { // from class: in.swiggy.android.widget.meals.compose.factory.e
                        public final /* synthetic */ g b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = i4;
                            int i6 = i2;
                            k0 k0Var2 = k0Var;
                            g gVar = this.b;
                            m mVar2 = (m) obj;
                            ((Integer) obj2).getClass();
                            switch (i5) {
                                case 0:
                                    gVar.a(k0Var2, mVar2, j.t(i6 | 1));
                                    break;
                                default:
                                    gVar.a(k0Var2, mVar2, j.t(i6 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            i0Var.j0(-2039138980);
            i0Var.s(false);
            h1 h1VarD = t.d(this.f74880l, i0Var, 0);
            w wVar = this.b ? r.f43982c : u.f43985c;
            boolean zI3 = i0Var.i(this);
            Object objU3 = i0Var.U();
            if (zI3 || objU3 == w0Var) {
                MealAddButtonComposeSlotFactory$Content$4$1 mealAddButtonComposeSlotFactory$Content$4$1 = new MealAddButtonComposeSlotFactory$Content$4$1(0, this, g.class, "incrementMeal", "incrementMeal()V", 0);
                i0Var.t0(mealAddButtonComposeSlotFactory$Content$4$1);
                objU3 = mealAddButtonComposeSlotFactory$Content$4$1;
            }
            Function0 function0 = (Function0) ((kotlin.reflect.f) objU3);
            boolean zI4 = i0Var.i(this);
            Object objU4 = i0Var.U();
            if (zI4 || objU4 == w0Var) {
                MealAddButtonComposeSlotFactory$Content$5$1 mealAddButtonComposeSlotFactory$Content$5$1 = new MealAddButtonComposeSlotFactory$Content$5$1(0, this, g.class, "decrementMeal", "decrementMeal()V", 0);
                i0Var.t0(mealAddButtonComposeSlotFactory$Content$5$1);
                objU4 = mealAddButtonComposeSlotFactory$Content$5$1;
            }
            n.d(new in.swiggy.android.dls.addbutton.g(wVar, function0, (Function0) ((kotlin.reflect.f) objU4), null, null, ((Number) h1VarD.getValue()).intValue(), null, null, null, null, null, null, null, null, null, null, null, 262080), ((Number) h1VarD.getValue()).intValue(), null, null, null, i0Var, 24584, 44);
        } else {
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new Function2(this) { // from class: in.swiggy.android.widget.meals.compose.factory.e
                public final /* synthetic */ g b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i5 = z;
                    int i6 = i2;
                    k0 k0Var2 = k0Var;
                    g gVar = this.b;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (i5) {
                        case 0:
                            gVar.a(k0Var2, mVar2, j.t(i6 | 1));
                            break;
                        default:
                            gVar.a(k0Var2, mVar2, j.t(i6 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public final void b(m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-689192874);
        int i3 = i2 & 1;
        if (i0Var.Z(i3, i3 != 0)) {
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, p.add_button_unavailable);
            q qVarI = h.i(4.0f, n2.y(androidx.compose.ui.n.b, null, 3), i0Var, 468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            q qVarD = androidx.compose.foundation.p.d(qVarI, wVar.s(), androidx.compose.ui.graphics.i0.b);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            q qVarL = k.l(androidx.compose.foundation.p.f(qVarD, 1.0f, wVar2.X1(), androidx.compose.foundation.shape.g.b(4.0f)), 8.0f, 6.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            x.g(strA, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 1, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8072);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.m(this, i2, 21);
        }
    }

    public final void c() {
        if (this.o) {
            return;
        }
        if (this.f74878j == null && CollectionsKt.p0(this.f74877i) == null) {
            return;
        }
        this.f74873e.invoke(new in.swiggy.android.widget.meals.compose.kit.b(this.f74870a, MealCartMutation.ADD_OR_INCREMENT, new androidx.compose.foundation.contextmenu.j(this, d() == 0, 14)));
    }

    public final int d() {
        ICartService iCartService = this.f74879k;
        MenuComboItem menuComboItem = this.f74878j;
        if (menuComboItem != null) {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
            cart.getClass();
            return cart.k(menuComboItem);
        }
        MenuItem menuItem = (MenuItem) CollectionsKt.p0(this.f74877i);
        if (menuItem == null) {
            return 0;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = iCartService.getCart();
        cart2.getClass();
        return cart2.c0(menuItem);
    }
}
