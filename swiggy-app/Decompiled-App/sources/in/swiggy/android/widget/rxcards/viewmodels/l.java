package in.swiggy.android.widget.rxcards.viewmodels;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77991a;
    public final /* synthetic */ p b;

    public /* synthetic */ l(p pVar, int i2) {
        this.f77991a = i2;
        this.b = pVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f77991a;
        boolean z = false;
        ArrayList arrayList = null;
        p pVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                fVar.getClass();
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    pVar.d1((in.swiggy.android.apputils.models.d) ((in.swiggy.android.tejas.h) fVar).c());
                } else {
                    if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
                    if (gVar.d() instanceof in.swiggy.android.apputils.models.d) {
                        Object objD = gVar.d();
                        objD.getClass();
                        in.swiggy.android.apputils.models.d dVar = (in.swiggy.android.apputils.models.d) objD;
                        pVar.d1(dVar);
                        if (Intrinsics.e(dVar.f30364a, pVar.f78003h.mId)) {
                            pVar.Y0(gVar.a());
                        }
                    }
                }
                return Unit.f87273a;
            case 1:
                String str = (String) obj;
                str.getClass();
                in.swiggy.android.listingkit.interfaces.k.v(pVar.s, "deeplink", str, null, 4);
                return Unit.f87273a;
            case 2:
                in.swiggy.android.listingkit.actions.c cVar = (in.swiggy.android.listingkit.actions.c) obj;
                cVar.getClass();
                in.swiggy.android.listingkit.handlers.c cVar2 = pVar.v;
                if (cVar2 != null) {
                    cVar2.I2(cVar, pVar);
                }
                return Unit.f87273a;
            case 3:
                in.swiggy.dls.componentkit.restaurantlist.uistate.a aVar = (in.swiggy.dls.componentkit.restaurantlist.uistate.a) obj;
                aVar.getClass();
                Restaurant restaurant = pVar.f78003h;
                in.swiggy.dls.componentkit.restaurantlist.datamodels.m mVar = pVar.z2;
                if (mVar != null) {
                    pVar.K.getClass();
                    ArrayList arrayList2 = new ArrayList();
                    in.swiggy.dls.componentkit.overlay.d dVar2 = mVar.f81892h;
                    in.swiggy.dls.componentkit.restaurantlist.datamodels.l lVar = mVar.n;
                    arrayList2.add(new Pair("overlayOffers", Boolean.valueOf((dVar2 == null || aVar.f81923a) ? false : true)));
                    arrayList2.add(new Pair("restaurantCallout", Boolean.valueOf((lVar == null || aVar.b) ? false : true)));
                    arrayList2.add(new Pair("swiggyOneLabel", Boolean.valueOf((lVar instanceof in.swiggy.dls.componentkit.restaurantlist.datamodels.k) && !aVar.f81924c)));
                    arrayList2.add(new Pair("freeDelivery", Boolean.valueOf((lVar instanceof in.swiggy.dls.componentkit.restaurantlist.datamodels.j) && !aVar.f81925d)));
                    Boolean bool = mVar.f81893i;
                    Boolean bool2 = Boolean.TRUE;
                    arrayList2.add(new Pair("promoted", Boolean.valueOf(bool.equals(bool2) && !aVar.f81926e)));
                    if (Boolean.FALSE.equals(bool2) && !aVar.f81927f) {
                        z = true;
                    }
                    arrayList2.add(new Pair("special", Boolean.valueOf(z)));
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : arrayList2) {
                        if (((Boolean) ((Pair) obj2).b).booleanValue()) {
                            arrayList3.add(obj2);
                        }
                    }
                    arrayList = new ArrayList(b0.q(arrayList3, 10));
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        arrayList.add((String) ((Pair) it.next()).f87263a);
                    }
                }
                ArrayList arrayList4 = arrayList;
                if (arrayList4 != null && (!arrayList4.isEmpty()) && restaurant.q()) {
                    String str2 = restaurant.mId;
                    str2.getClass();
                    String str3 = restaurant.mName;
                    str3.getClass();
                    pVar.M.b(new in.swiggy.android.apputils.usecase.c(str2, str3, restaurant.isPromoted, arrayList4, pVar.f77998c, pVar.f77997a.getWidgetId(), "RestaurantItemViewModelV2"));
                }
                return Unit.f87273a;
            default:
                Boolean bool3 = (Boolean) obj;
                bool3.getClass();
                boolean zBooleanValue = bool3.booleanValue();
                in.swiggy.android.widget.restaurant.commons.services.i iVar = pVar.f78008m;
                if (zBooleanValue && Intrinsics.e(iVar.f77252l, pVar.f78003h.mId)) {
                    pVar.a1();
                    iVar.f77252l = "0";
                } else if (!zBooleanValue) {
                    iVar.f77246f.onNext(in.swiggy.android.tejas.f.a.b(in.swiggy.android.tejas.f.Companion, new in.swiggy.android.apputils.models.d("0", 4, false, false), null, 6));
                    pVar.f2.f(false);
                }
                return Unit.f87273a;
        }
    }
}
