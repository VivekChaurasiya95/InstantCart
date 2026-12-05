package in.swiggy.android.feature.search;

import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$searchHelper$1 extends FunctionReferenceImpl implements Function1<in.swiggy.android.searchkit.l, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MarketPlace marketPlaceD;
        in.swiggy.android.searchkit.l lVar = (in.swiggy.android.searchkit.l) obj;
        lVar.getClass();
        e0 e0Var = (e0) this.receiver;
        e0Var.getClass();
        in.swiggy.android.searchkit.j jVar = in.swiggy.android.searchkit.j.b;
        in.swiggy.android.searchkit.j jVar2 = in.swiggy.android.searchkit.j.f63590c;
        if (lVar.equals(jVar2) && ((Stack) e0Var.q2.f4070d).size() == 1) {
            if (e0Var.i2 && e0Var.l2) {
                e0Var.l2 = false;
            }
            e0Var.b0(270);
            e0Var.L().X.b();
            e0Var.L().T.b();
        }
        if (lVar.equals(in.swiggy.android.searchkit.k.b) || lVar.equals(jVar)) {
            in.swiggy.android.tejas.feature.listing.navigation.model.a aVar = e0Var.t2.f63981m;
            if (aVar != null && (marketPlaceD = aVar.d()) != null && marketPlaceD.getBusinessLineId() != null) {
                e0Var.M().getClass();
            }
        } else if (lVar.equals(jVar2)) {
            e0Var.M().getClass();
        }
        boolean zEquals = lVar.equals(jVar);
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (zEquals) {
            Float fValueOf = Float.valueOf(((Number) e0Var.r3.getF87262a()).floatValue());
            if (!e0Var.v().f50398h.b) {
                fValueOf = null;
            }
            if (fValueOf != null) {
                fFloatValue = fValueOf.floatValue();
            }
        }
        e0Var.q3.f(fFloatValue);
        if (!lVar.equals(jVar2)) {
            ((in.swiggy.android.fragmentservices.impl.l) e0Var.f50234a).R(false);
        }
        e0Var.D0(lVar);
        if (lVar.equals(jVar2) || lVar.equals(in.swiggy.android.searchkit.i.b)) {
            e0Var.a0().d();
        }
        return Unit.f87273a;
    }
}
