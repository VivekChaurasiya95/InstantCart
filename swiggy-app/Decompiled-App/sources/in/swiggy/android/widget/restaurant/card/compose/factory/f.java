package in.swiggy.android.widget.restaurant.card.compose.factory;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.restaurant.card.compose.v0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76870a;
    public final /* synthetic */ h b;

    public /* synthetic */ f(h hVar, int i2) {
        this.f76870a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.apputils.models.d dVar;
        boolean z;
        switch (this.f76870a) {
            case 0:
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                fVar.getClass();
                h hVar = this.b;
                Restaurant restaurant = hVar.f76880j;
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
                            hVar.f76876f.f69854a.a(new h1("login", null, null, null, null, null, null, new RestaurantCardComposeViewModel$handleFavouriteResponse$item$1(0, hVar, h.class, "canHandleAction", "canHandleAction()Z", 0), 126));
                        }
                    }
                    Object objD2 = gVar.d();
                    dVar = objD2 instanceof in.swiggy.android.apputils.models.d ? (in.swiggy.android.apputils.models.d) objD2 : null;
                }
                if (dVar != null && Intrinsics.e(dVar.f30364a, restaurant.mId) && (z = dVar.b) != hVar.n) {
                    hVar.n = z;
                    q0 q0Var = hVar.v;
                    v0 v0VarN = v0.n(hVar.p(), hVar.n, hVar.i());
                    q0Var.getClass();
                    q0Var.l(null, v0VarN);
                }
                return Unit.f87273a;
            default:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                boolean zBooleanValue = bool.booleanValue();
                h hVar2 = this.b;
                in.swiggy.android.widget.restaurant.commons.services.i iVar = hVar2.f76875e.f76863e;
                if (zBooleanValue && hVar2.o() && Intrinsics.e(iVar.f77252l, hVar2.f76880j.mId)) {
                    iVar.f77252l = "";
                    hVar2.s();
                } else if (!zBooleanValue && hVar2.n) {
                    hVar2.n = false;
                    q0 q0Var2 = hVar2.v;
                    v0 v0VarN2 = v0.n(hVar2.p(), false, hVar2.i());
                    q0Var2.getClass();
                    q0Var2.l(null, v0VarN2);
                }
                return Unit.f87273a;
        }
    }
}
