package in.swiggy.android.menu.footer;

import in.swiggy.grouporder.data.config.f;
import in.swiggy.grouporder.data.config.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GroupCartMenuCroutonViewModel$buttonState$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        f fVar;
        b bVar = (b) this.receiver;
        bVar.Y3(0L);
        in.swiggy.grouporder.analytics.a aVar = bVar.f55793f;
        in.swiggy.grouporder.a aVar2 = bVar.f55792e;
        String str = aVar2.f84376e;
        if (str == null) {
            str = "";
        }
        in.swiggy.android.analytics.interfaces.a aVar3 = aVar.f84381a;
        aVar3.d(aVar3.i("menu", "click-cart-button", "view-grp-cart", "-", in.swiggy.grouporder.analytics.a.b(aVar, str), aVar.c()));
        u uVarE = bVar.f55791d.e();
        String str2 = (uVarE == null || (fVar = uVarE.f84461a) == null) ? null : fVar.f84419c;
        String str3 = aVar2.f84377f;
        if (str2 != null && str3 != null) {
            bVar.n.invoke(x.t(str2, "<group_cart_id>", str3, false));
        }
        return Unit.f87273a;
    }
}
