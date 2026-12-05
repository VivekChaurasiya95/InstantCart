package in.swiggy.android.widget.rxcards.viewmodels.rig;

import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78060a;
    public final /* synthetic */ i b;

    public /* synthetic */ g(i iVar, int i2) {
        this.f78060a = i2;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.listingkit.handlers.a aVar;
        int i2 = this.f78060a;
        i iVar = this.b;
        switch (i2) {
            case 0:
                iVar.a();
                Integer num = (Integer) iVar.G.b;
                if ((num != null ? num.intValue() : 0) > 0 && (aVar = iVar.f78066g) != null) {
                    in.swiggy.android.analytics.attribution.b bVar = iVar.f78063d;
                    if (bVar != null) {
                        iVar.q.k(bVar);
                    }
                    MenuItemV2Entity menuItemV2Entity = iVar.C;
                    if (menuItemV2Entity == null) {
                        Intrinsics.l("menuItemV2Entity");
                        throw null;
                    }
                    aVar.Q0(menuItemV2Entity);
                }
                return Unit.f87273a;
            default:
                in.swiggy.dls.componentkit.menuitem.uistate.a aVar2 = (in.swiggy.dls.componentkit.menuitem.uistate.a) obj;
                aVar2.getClass();
                ListingMenuItem listingMenuItem = iVar.f78061a;
                in.swiggy.dls.componentkit.menuitem.j jVar = iVar.S;
                if (jVar != null) {
                    iVar.Q.getClass();
                    ArrayList arrayListA = in.swiggy.dls.componentkit.menuitem.usecase.a.a(jVar, aVar2);
                    if (!arrayListA.isEmpty() && iVar.I && iVar.L) {
                        Restaurant restaurant = iVar.b;
                        String str = restaurant.mId;
                        String str2 = str == null ? "" : str;
                        String str3 = restaurant.mName;
                        String str4 = str3 == null ? "" : str3;
                        boolean z = restaurant.isPromoted;
                        String str5 = listingMenuItem.getMenuItem().mId;
                        String str6 = str5 == null ? "" : str5;
                        String str7 = listingMenuItem.getMenuItem().mName;
                        String str8 = str7 == null ? "" : str7;
                        String screenName = iVar.f78062c.getScreenName();
                        if (screenName == null) {
                            screenName = "explore";
                        }
                        iVar.R.a(new in.swiggy.android.apputils.usecase.b(str2, str4, z, str6, str8, arrayListA, screenName, "HorizontalMenuItemViewModel"));
                    }
                }
                return Unit.f87273a;
        }
    }
}
