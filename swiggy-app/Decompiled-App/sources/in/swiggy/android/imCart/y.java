package in.swiggy.android.imCart;

import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes.dex */
public interface y extends g0, q0, g {
    kotlinx.coroutines.channels.b A();

    default void B() {
    }

    void C(in.swiggy.koordinates.compass.core.dataModels.j jVar);

    kotlinx.coroutines.flow.q0 D();

    kotlinx.coroutines.flow.j0 E();

    kotlinx.coroutines.flow.q0 F();

    in.swiggy.android.instamart_base.store.m G();

    default in.swiggy.android.widget.rxcards.viewmodels.rig.o H(String str, Variation variation, ArrayList arrayList, int i2) {
        str.getClass();
        return in.swiggy.android.imCart.listeners.i.f52387c;
    }

    void I(in.swiggy.android.instamart_base.store.l lVar, in.swiggy.koordinates.compass.core.dataModels.j jVar, String str);

    void J(in.swiggy.android.instamart_base.store.m mVar, in.swiggy.koordinates.compass.core.dataModels.j jVar, String str);

    void K();

    kotlinx.coroutines.flow.j0 L();

    boolean N();

    kotlinx.coroutines.channels.b O();

    void P(in.swiggy.koordinates.compass.core.dataModels.j jVar);

    default kotlinx.coroutines.flow.g S() {
        return kotlinx.coroutines.flow.f.f87961a;
    }

    Object d(OfferToastInfo offerToastInfo, SuspendLambda suspendLambda);

    e0 getCart();

    void o(in.swiggy.android.imCart.operations.i iVar);

    void p(q qVar);

    kotlinx.coroutines.flow.j0 q();

    void r(in.swiggy.android.instamart_base.store.p pVar);

    default Object s(boolean z, kotlin.coroutines.d dVar) {
        in.swiggy.android.tejas.im.feature.h.a aVar = in.swiggy.android.tejas.im.feature.h.Companion;
        in.swiggy.android.tejas.commons.error.g gVar = new in.swiggy.android.tejas.commons.error.g(7, null, null, null);
        aVar.getClass();
        return in.swiggy.android.tejas.im.feature.h.a.a(gVar);
    }

    kotlinx.coroutines.channels.b t();

    kotlinx.coroutines.flow.j0 u();

    default Object v(String str, String str2, in.swiggy.android.imCart.data.o oVar, kotlin.coroutines.d dVar) {
        return new in.swiggy.android.imCart.data.c("Not supported");
    }

    void w();

    kotlinx.coroutines.flow.j0 x();

    Unit y(Set set);

    kotlinx.coroutines.flow.j0 z();
}
