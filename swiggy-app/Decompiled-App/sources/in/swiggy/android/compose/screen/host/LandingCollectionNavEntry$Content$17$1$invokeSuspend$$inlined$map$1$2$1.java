package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.LandingCollectionNavEntry$Content$17$1$invokeSuspend$$inlined$map$1$2", f = "LandingCollectionNavEntry.kt", l = {50}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LandingCollectionNavEntry$Content$17$1$invokeSuspend$$inlined$map$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f34017a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g1 f34018c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionNavEntry$Content$17$1$invokeSuspend$$inlined$map$1$2$1(g1 g1Var, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f34018c = g1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f34017a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f34018c.emit(null, this);
    }
}
