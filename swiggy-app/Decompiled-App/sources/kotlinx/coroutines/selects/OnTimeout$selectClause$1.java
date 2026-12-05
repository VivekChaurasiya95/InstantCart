package kotlinx.coroutines.selects;

import in.swiggy.dls.im.componentkit.croutons.cart.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class OnTimeout$selectClause$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    public static final OnTimeout$selectClause$1 b = new OnTimeout$selectClause$1(3, a.class, CLConstants.CRED_SUB_TYPE_MANDATE_REGISTER, "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        a aVar = (a) obj;
        e eVar = (e) obj2;
        long j2 = aVar.f88242a;
        if (j2 <= 0) {
            ((d) eVar).f88255e = Unit.f87273a;
        } else {
            u uVar = new u(2, eVar, aVar);
            eVar.getClass();
            d dVar = (d) eVar;
            CoroutineContext coroutineContext = dVar.f88252a;
            dVar.f88253c = n.q(coroutineContext).G(j2, uVar, coroutineContext);
        }
        return Unit.f87273a;
    }
}
