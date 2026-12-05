package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuComposeScreenKt$MenuComposeScreen$7$14$22$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String strG;
        in.swiggy.grouporder.data.config.f fVar;
        String str;
        q8 q8Var = ((pb) this.receiver).v;
        k9 k9Var = (k9) q8Var.f35458h.getValue();
        if (!Intrinsics.e(k9Var, i9.f35055a)) {
            if (k9Var instanceof h9) {
                oc ocVar = q8Var.f35463m;
                if (ocVar != null && (strG = ocVar.g()) != null) {
                    kotlinx.coroutines.d0 d0Var = ocVar.o;
                    if (d0Var != null) {
                        kotlinx.coroutines.u1 u1Var = ocVar.s;
                        if (u1Var != null) {
                            u1Var.e(null);
                        }
                        ocVar.s = kotlinx.coroutines.n.w(d0Var, null, null, new MenuGroupOrderController$updateGroupCart$1(ocVar, 0L, null), 3);
                    }
                    in.swiggy.grouporder.analytics.a aVar = ocVar.f35345k;
                    Restaurant restaurant = ocVar.q;
                    String str2 = restaurant != null ? restaurant.mId : null;
                    if (str2 == null) {
                        str2 = "";
                    }
                    in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f84381a;
                    aVar2.d(aVar2.i("menu", "click-cart-button", "view-grp-cart", "-", in.swiggy.grouporder.analytics.a.b(aVar, str2), aVar.c()));
                    in.swiggy.grouporder.data.config.u uVarE = ocVar.b.e();
                    if (uVarE != null && (fVar = uVarE.f84461a) != null && (str = fVar.f84419c) != null) {
                        String strT = kotlin.text.x.t(str, "<group_cart_id>", strG, false);
                        in.swiggy.android.dagger.u8 u8Var = ocVar.f35346l;
                        u8Var.getClass();
                        ((in.swiggy.android.apputils.e) u8Var.f40395d.get()).a(u8Var.b, strT);
                    }
                }
            } else if (k9Var instanceof g9) {
                z7 z7Var = q8Var.f35457g;
                if (z7Var.C) {
                    z7Var.n("click-toast-cart-reject", false);
                }
                q8Var.f35456f.f39911c.getOnBackPressedDispatcher().c();
            } else {
                if (!(k9Var instanceof j9) && !(k9Var instanceof f9)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                q8Var.e();
            }
        }
        return Unit.f87273a;
    }
}
