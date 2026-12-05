package in.swiggy.android.widget.rxcards.viewmodels;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77950a;
    public final /* synthetic */ e b;

    public /* synthetic */ b(e eVar, int i2) {
        this.f77950a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f77950a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                eVar.T2 = ((Integer) obj).intValue();
                break;
            default:
                in.swiggy.dls.componentkit.restaurantcard.uistate.a aVar = (in.swiggy.dls.componentkit.restaurantcard.uistate.a) obj;
                aVar.getClass();
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar2 = eVar.L;
                in.swiggy.dls.componentkit.restaurantcard.datamodel.l lVarF1 = eVar.f1();
                Restaurant restaurant = eVar.f78003h;
                boolean z = restaurant.isPromoted;
                aVar2.getClass();
                lVarF1.getClass();
                ArrayList arrayList = new ArrayList();
                com.payu.crashlogger.e eVar2 = lVarF1.f81788h;
                boolean z2 = false;
                arrayList.add(new Pair("offers", Boolean.valueOf(((eVar2 instanceof in.swiggy.dls.componentkit.restaurantcard.datamodel.j) && !((in.swiggy.dls.componentkit.restaurantcard.datamodel.j) eVar2).f81780a.isEmpty()) && !aVar.f81801a)));
                if (z && !aVar.b) {
                    z2 = true;
                }
                arrayList.add(new Pair("AdTag", Boolean.valueOf(z2)));
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (((Boolean) ((Pair) obj2).b).booleanValue()) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add((String) ((Pair) it.next()).f87263a);
                }
                if (!arrayList3.isEmpty() && restaurant.q()) {
                    String str = restaurant.mId;
                    str.getClass();
                    String str2 = restaurant.mName;
                    str2.getClass();
                    eVar.M.b(new in.swiggy.android.apputils.usecase.c(str, str2, restaurant.isPromoted, arrayList3, eVar.C2, eVar.f77997a.getWidgetId(), "RestaurantItemViewModel"));
                }
                break;
        }
        return Unit.f87273a;
    }
}
