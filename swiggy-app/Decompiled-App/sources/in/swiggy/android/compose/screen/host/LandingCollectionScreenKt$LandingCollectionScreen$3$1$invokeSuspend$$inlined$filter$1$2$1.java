package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.LandingCollectionScreenKt$LandingCollectionScreen$3$1$invokeSuspend$$inlined$filter$1$2", f = "LandingCollectionScreen.kt", l = {50}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LandingCollectionScreenKt$LandingCollectionScreen$3$1$invokeSuspend$$inlined$filter$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f34058a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g1 f34059c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionScreenKt$LandingCollectionScreen$3$1$invokeSuspend$$inlined$filter$1$2$1(g1 g1Var, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f34059c = g1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f34058a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f34059c.emit(null, this);
    }
}
