package in.swiggy.android.widget.restaurant.card.compose.factory;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.restaurant.card.compose.x1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class t implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76920a;
    public final /* synthetic */ w b;

    public /* synthetic */ t(w wVar, int i2) {
        this.f76920a = i2;
        this.b = wVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.apputils.models.d dVar;
        boolean z;
        switch (this.f76920a) {
            case 0:
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                fVar.getClass();
                w wVar = this.b;
                Restaurant restaurant = wVar.f76933j;
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    dVar = (in.swiggy.android.apputils.models.d) ((in.swiggy.android.tejas.h) fVar).c();
                } else {
                    if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
                    if (gVar.a() instanceof in.swiggy.android.tejas.commons.error.d) {
                        Object objD = gVar.d();
                        in.swiggy.android.apputils.models.d dVar2 = objD instanceof in.swiggy.android.apputils.models.d ? (in.swiggy.android.apputils.models.d) objD : null;
                        if (Intrinsics.e(dVar2 != null ? dVar2.f30364a : null, restaurant.mId)) {
                            wVar.f76929f.f69854a.a(new h1("login", null, null, null, null, null, null, new RestaurantListCardComposeViewModel$handleFavouriteResponse$item$1(0, wVar, w.class, "canHandleAction", "canHandleAction()Z", 0), 126));
                        }
                    }
                    Object objD2 = gVar.d();
                    dVar = objD2 instanceof in.swiggy.android.apputils.models.d ? (in.swiggy.android.apputils.models.d) objD2 : null;
                }
                if (dVar != null && Intrinsics.e(dVar.f30364a, restaurant.mId) && (z = dVar.b) != wVar.f76936m) {
                    wVar.f76936m = z;
                    q0 q0Var = wVar.x;
                    x1 x1VarN = x1.n(wVar.p(), wVar.f76936m, wVar.i());
                    q0Var.getClass();
                    q0Var.l(null, x1VarN);
                }
                return Unit.f87273a;
            default:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                boolean zBooleanValue = bool.booleanValue();
                w wVar2 = this.b;
                in.swiggy.android.widget.restaurant.commons.services.i iVar = wVar2.f76928e.f76863e;
                if (zBooleanValue && wVar2.o() && Intrinsics.e(iVar.f77252l, wVar2.f76933j.mId)) {
                    iVar.f77252l = "";
                    wVar2.s();
                } else if (!zBooleanValue && wVar2.f76936m) {
                    wVar2.f76936m = false;
                    q0 q0Var2 = wVar2.x;
                    x1 x1VarN2 = x1.n(wVar2.p(), false, wVar2.i());
                    q0Var2.getClass();
                    q0Var2.l(null, x1VarN2);
                }
                return Unit.f87273a;
        }
    }
}
