package in.swiggy.grouporder.data;

import in.swiggy.android.imCart.crouton.compose.g;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "in.swiggy.grouporder.data.GroupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1", f = "GroupCartResponseTransformerManager.kt", l = {43, 46, 49, 57, JPAKEParticipant.STATE_ROUND_3_CREATED, SkeinParameters.PARAM_TYPE_OUTPUT, 66, 68, 71}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GroupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f84390a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f84391c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupCartResponseTransformerManager$buildResponse$$inlined$transform$1$1$1(g gVar, d dVar) {
        super(dVar);
        this.f84391c = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f84390a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f84391c.emit(null, this);
    }
}
