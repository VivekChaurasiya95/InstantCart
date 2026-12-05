package in.swiggy.android.imCart.crouton.compose;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.crouton.compose.InstamartCartCroutonStateProvider$croutonState$$inlined$map$4$2", f = "InstamartCartCroutonStateProvider.kt", l = {50}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InstamartCartCroutonStateProvider$croutonState$$inlined$map$4$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f52065a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f52066c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartCroutonStateProvider$croutonState$$inlined$map$4$2$1(g gVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f52066c = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f52065a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f52066c.emit(null, this);
    }
}
