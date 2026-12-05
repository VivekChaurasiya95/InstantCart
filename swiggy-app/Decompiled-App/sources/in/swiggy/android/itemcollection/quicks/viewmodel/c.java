package in.swiggy.android.itemcollection.quicks.viewmodel;

import androidx.databinding.ObservableField;
import in.swiggy.android.dish.dishviewmodels.t;
import in.swiggy.android.dls.addbutton.f;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.dls.componentkit.menuitem.i0;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55343a;
    public final /* synthetic */ d b;

    public /* synthetic */ c(d dVar, int i2) {
        this.f55343a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function1 function1L2;
        int i2 = this.f55343a;
        int i3 = 4;
        d dVar = this.b;
        switch (i2) {
            case 0:
                d dVar2 = this.b;
                c cVar = new c(dVar2, i3);
                c cVar2 = new c(dVar2, 3);
                QuicksDishItemViewModel$addButtomDataModel$2$1 quicksDishItemViewModel$addButtomDataModel$2$1 = new QuicksDishItemViewModel$addButtomDataModel$2$1(0, dVar2, d.class, "launchCart", "launchCart()V", 0);
                i0 i0Var = (i0) dVar2.x.b;
                return new f(cVar, cVar2, quicksDishItemViewModel$addButtomDataModel$2$1, "", i0Var != null ? i0Var.f81074a : 0, null, 96);
            case 1:
                ICartServiceProvider iCartServiceProvider = dVar.s;
                if (iCartServiceProvider == null) {
                    Intrinsics.l("cartServiceProvider");
                    throw null;
                }
                String str = dVar.f55344d.mId;
                str.getClass();
                return iCartServiceProvider.getCartService(new CartServiceProviderContext(str, null, 2, null));
            case 2:
                return dVar.n ? TextColor.TEXT_COLOR_LOW_EMPHASIS : TextColor.TEXT_COLOR_DISABLED;
            case 3:
                ((t) dVar.G.getF87262a()).b();
                return Unit.f87273a;
            case 4:
                Lazy lazy = dVar.G;
                i0 i0Var2 = (i0) dVar.x.b;
                if (i0Var2 == null || i0Var2.f81074a != 0) {
                    ((t) lazy.getF87262a()).c();
                } else {
                    ((t) lazy.getF87262a()).a();
                }
                return Unit.f87273a;
            case 5:
                if (dVar.n) {
                    in.swiggy.android.itemcollection.quicks.analytics.a aVar = dVar.f55350j;
                    String str2 = dVar.f55344d.mId;
                    str2.getClass();
                    String str3 = dVar.f55345e.mId;
                    str3.getClass();
                    int i4 = dVar.f55347g;
                    int i5 = dVar.f55346f;
                    String str4 = dVar.f55349i;
                    String str5 = str4 == null ? "" : str4;
                    String str6 = dVar.f55348h;
                    aVar.c(i4, i5, str2, str3, str5, str6 == null ? "" : str6, dVar.o);
                    in.swiggy.android.dishkit.interfaces.a aVar2 = dVar.w;
                    if (aVar2 != null && (function1L2 = aVar2.L2()) != null) {
                        function1L2.invoke(new MenuItemV2Entity(new ListingMenuItem(dVar.f55345e, dVar.f55344d, null, null, null, 28, null), null, true, null, null, null, null, 96, null));
                    }
                }
                return Unit.f87273a;
            case 6:
                return dVar.f55345e.mName;
            case 7:
                return dVar.S3().d(in.swiggy.android.itemcollection.d.dish_a11y, (String) dVar.D.getF87262a(), dVar.f55345e.mIsVeg ? dVar.S3().getString(in.swiggy.android.itemcollection.d.veg) : dVar.S3().getString(in.swiggy.android.itemcollection.d.non_veg), (String) dVar.I.getF87262a());
            case 8:
                return dVar.S3().getString(in.swiggy.android.itemcollection.d.dish_action_a11y);
            case 9:
                return new t(dVar, 4);
            case 10:
                MenuItem menuItem = dVar.f55345e;
                boolean zU = menuItem.u();
                ObservableField observableField = dVar.H;
                if (zU) {
                    observableField.f(menuItem.h());
                    return menuItem.f();
                }
                observableField.f("");
                return menuItem.h();
            case 11:
                return dVar.n ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : TextColor.TEXT_COLOR_DISABLED;
            default:
                return dVar.n ? TextColor.TEXT_COLOR_MED_EMPHASIS : TextColor.TEXT_COLOR_DISABLED;
        }
    }
}
