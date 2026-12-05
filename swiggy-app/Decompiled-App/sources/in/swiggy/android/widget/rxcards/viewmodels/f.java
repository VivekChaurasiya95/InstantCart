package in.swiggy.android.widget.rxcards.viewmodels;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77958a;
    public final /* synthetic */ j b;

    public /* synthetic */ f(j jVar, int i2) {
        this.f77958a = i2;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f77958a;
        j jVar = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                boolean zBooleanValue = bool.booleanValue();
                in.swiggy.android.widget.restaurant.commons.services.i iVar = jVar.A;
                if (zBooleanValue && Intrinsics.e(iVar.f77252l, jVar.S.mId)) {
                    jVar.R0();
                    iVar.f77252l = "0";
                } else if (!zBooleanValue) {
                    iVar.f77246f.onNext(in.swiggy.android.tejas.f.a.b(in.swiggy.android.tejas.f.Companion, new in.swiggy.android.apputils.models.d("0", 4, false, false), null, 6));
                    jVar.C1.f(false);
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.dls.componentkit.restaurantcollection.uistate.a aVar = (in.swiggy.dls.componentkit.restaurantcollection.uistate.a) obj;
                aVar.getClass();
                Restaurant restaurant = jVar.S;
                in.swiggy.dls.componentkit.restaurantcollection.e eVar = jVar.A1;
                if (eVar != null) {
                    in.swiggy.dls.componentkit.restaurantcollection.b bVar = eVar.f81821k;
                    in.swiggy.dls.componentkit.restaurantcollection.c cVar = bVar instanceof in.swiggy.dls.componentkit.restaurantcollection.c ? (in.swiggy.dls.componentkit.restaurantcollection.c) bVar : null;
                    if (cVar != null) {
                        in.swiggy.dls.componentkit.restaurantcollection.a aVar2 = cVar.f81810a;
                        jVar.N.getClass();
                        ArrayList arrayListN = in.swiggy.android.mxn_common.helpers.b.N(aVar2, aVar);
                        if (!arrayListN.isEmpty() && restaurant.q()) {
                            String str = restaurant.mId;
                            str.getClass();
                            String str2 = restaurant.mName;
                            str2.getClass();
                            jVar.O.b(new in.swiggy.android.apputils.usecase.c(str, str2, restaurant.isPromoted, arrayListN, jVar.s, jVar.f77987k.getWidgetId(), "RestaurantCollectionItemViewModel"));
                        }
                    }
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                fVar.getClass();
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    jVar.T0((in.swiggy.android.apputils.models.d) ((in.swiggy.android.tejas.h) fVar).c());
                } else {
                    if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
                    Object objD = gVar.d();
                    objD.getClass();
                    in.swiggy.android.apputils.models.d dVar = (in.swiggy.android.apputils.models.d) objD;
                    jVar.T0(dVar);
                    if (Intrinsics.e(dVar.f30364a, jVar.S.mId) && (gVar.a() instanceof in.swiggy.android.tejas.commons.error.d)) {
                        in.swiggy.android.listingkit.interfaces.k.v(jVar.F, "login", null, null, 6);
                    }
                }
                return Unit.f87273a;
        }
    }
}
