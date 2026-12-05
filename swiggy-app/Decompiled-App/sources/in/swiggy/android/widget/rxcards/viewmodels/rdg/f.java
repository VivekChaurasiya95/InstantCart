package in.swiggy.android.widget.rxcards.viewmodels.rdg;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.BoltMenuItemEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.dls.componentkit.menuitem.c0;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78015a;
    public final /* synthetic */ i b;

    public /* synthetic */ f(i iVar, int i2) {
        this.f78015a = i2;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.listingkit.handlers.a aVar;
        String name;
        String name2;
        String screenName;
        int i2 = this.f78015a;
        i iVar = this.b;
        switch (i2) {
            case 0:
                boolean zU = h0.u(iVar.b, iVar.w, iVar.A);
                ObservableBoolean observableBoolean = iVar.P;
                if (observableBoolean.b != zU) {
                    observableBoolean.f(zU);
                }
                break;
            case 1:
                iVar.h();
                Integer num = (Integer) iVar.K.b;
                if (((num != null ? num.intValue() : 0) > 0) && iVar.W && (aVar = iVar.f78029l) != null) {
                    iVar.n();
                    aVar.Q0((BoltMenuItemEntity) iVar.F.getF87262a());
                    iVar.W = false;
                }
                break;
            case 2:
                Throwable th = (Throwable) obj;
                if (iVar.getClass().isAnonymousClass()) {
                    name = iVar.getClass().getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = iVar.getClass().getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                w.l(name, th);
                break;
            case 3:
                Throwable th2 = (Throwable) obj;
                if (iVar.getClass().isAnonymousClass()) {
                    name2 = iVar.getClass().getName();
                    if (name2.length() > 23) {
                        name2 = name2.substring(name2.length() - 23, name2.length());
                    }
                } else {
                    name2 = iVar.getClass().getSimpleName();
                    if (name2.length() > 23) {
                        name2 = name2.substring(0, 23);
                    }
                }
                w.l(name2, th2);
                break;
            default:
                in.swiggy.dls.componentkit.menuitem.uistate.b bVar = (in.swiggy.dls.componentkit.menuitem.uistate.b) obj;
                bVar.getClass();
                ListingMenuItem listingMenuItem = iVar.f78019a;
                c0 c0Var = iVar.J;
                if (c0Var != null) {
                    iVar.D.getClass();
                    ArrayList arrayListA = in.swiggy.dls.componentkit.menuitem.usecase.b.a(c0Var, bVar);
                    if (!arrayListA.isEmpty() && iVar.M && iVar.O) {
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
                        AnalyticsData analyticsData = iVar.f78020c;
                        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                            screenName = "explore";
                        }
                        iVar.E.a(new in.swiggy.android.apputils.usecase.b(str2, str4, z, str6, str8, arrayListA, screenName, "HorizontalMenuItemViewModel"));
                    }
                }
                break;
        }
        return Unit.f87273a;
    }
}
