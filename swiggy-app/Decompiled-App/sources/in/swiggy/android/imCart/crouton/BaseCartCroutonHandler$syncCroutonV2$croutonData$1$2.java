package in.swiggy.android.imCart.crouton;

import in.swiggy.dls.im.componentkit.croutons.cart.e0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AdaptedFunctionReference;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BaseCartCroutonHandler$syncCroutonV2$croutonData$1$2 extends AdaptedFunctionReference implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        b bVar = (b) this.f87417a;
        bVar.getClass();
        try {
            kotlin.k kVar = Result.b;
            e0 e0Var = bVar.y;
            if (e0Var != null) {
                e0Var.f83513c = null;
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
        return Unit.f87273a;
    }
}
