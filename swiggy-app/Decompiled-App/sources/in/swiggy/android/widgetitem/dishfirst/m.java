package in.swiggy.android.widgetitem.dishfirst;

import androidx.databinding.ObservableInt;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.dls.componentkit.menuitem.c0;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class m implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79492a;
    public final /* synthetic */ o b;

    public /* synthetic */ m(o oVar, int i2) {
        this.f79492a = i2;
        this.b = oVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String name;
        String name2;
        String name3;
        int i2 = this.f79492a;
        o oVar = this.b;
        switch (i2) {
            case 0:
                int iL1 = oVar.l1();
                oVar.K0();
                ObservableInt observableInt = oVar.W1;
                observableInt.f(iL1);
                androidx.camera.view.c cVar = oVar.y;
                int i3 = observableInt.b;
                if (oVar.O) {
                    if (cVar != null) {
                        cVar.b(oVar);
                    }
                    oVar.O = false;
                }
                if (i3 == 0 && cVar != null) {
                    cVar.b(oVar);
                }
                oVar.B1();
                break;
            case 1:
                Throwable th = (Throwable) obj;
                if (oVar.getClass().isAnonymousClass()) {
                    name = oVar.getClass().getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = oVar.getClass().getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name, th);
                break;
            case 2:
                in.swiggy.dls.componentkit.menuitem.uistate.b bVar = (in.swiggy.dls.componentkit.menuitem.uistate.b) obj;
                bVar.getClass();
                c0 c0Var = oVar.L;
                if (c0Var != null) {
                    oVar.F.getClass();
                    ArrayList arrayListA = in.swiggy.dls.componentkit.menuitem.usecase.b.a(c0Var, bVar);
                    if (!arrayListA.isEmpty() && oVar.X && oVar.Z) {
                        Restaurant restaurant = oVar.U;
                        String str = restaurant.mId;
                        String str2 = str == null ? "" : str;
                        String str3 = restaurant.mName;
                        String str4 = str3 == null ? "" : str3;
                        boolean z = restaurant.isPromoted;
                        MenuItem menuItem = oVar.T;
                        String str5 = menuItem.mId;
                        String str6 = str5 == null ? "" : str5;
                        String str7 = menuItem.mName;
                        oVar.G.a(new in.swiggy.android.apputils.usecase.b(str2, str4, z, str6, str7 == null ? "" : str7, arrayListA, oVar.p, "DishFirstItemViewModel"));
                    }
                }
                break;
            case 3:
                Throwable th2 = (Throwable) obj;
                if (oVar.getClass().isAnonymousClass()) {
                    name2 = oVar.getClass().getName();
                    if (name2.length() > 23) {
                        name2 = name2.substring(name2.length() - 23, name2.length());
                    }
                } else {
                    name2 = oVar.getClass().getSimpleName();
                    if (name2.length() > 23) {
                        name2 = name2.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name2, th2);
                break;
            case 4:
                oVar.D1(h0.u(oVar.U, oVar.U0(), oVar.f79495c));
                break;
            case 5:
                Throwable th3 = (Throwable) obj;
                if (oVar.getClass().isAnonymousClass()) {
                    name3 = oVar.getClass().getName();
                    if (name3.length() > 23) {
                        name3 = name3.substring(name3.length() - 23, name3.length());
                    }
                } else {
                    name3 = oVar.getClass().getSimpleName();
                    if (name3.length() > 23) {
                        name3 = name3.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name3, th3);
                break;
            default:
                ObservableInt observableInt2 = oVar.W1;
                androidx.camera.view.c cVar2 = oVar.y;
                int i4 = observableInt2.b;
                oVar.K0();
                in.swiggy.android.repositories.cart.interfaces.cart.a aVarT0 = oVar.T0();
                MenuComboEntity menuComboEntity = oVar.f79494a.getMenuComboEntity();
                observableInt2.f(aVarT0.k(menuComboEntity != null ? menuComboEntity.getData() : null));
                if (oVar.O) {
                    if (cVar2 != null) {
                        cVar2.b(oVar);
                    }
                    oVar.O = false;
                }
                if (i4 == 0 && cVar2 != null) {
                    cVar2.b(oVar);
                }
                oVar.B1();
                break;
        }
        return Unit.f87273a;
    }
}
