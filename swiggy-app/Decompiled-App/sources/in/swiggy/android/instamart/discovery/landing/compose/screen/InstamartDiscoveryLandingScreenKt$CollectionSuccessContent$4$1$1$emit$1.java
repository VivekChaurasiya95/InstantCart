package in.swiggy.android.instamart.discovery.landing.compose.screen;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1", f = "InstamartDiscoveryLandingScreen.kt", l = {393, 395}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53597a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c1 f53598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f53599d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1$1$emit$1(c1 c1Var, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f53598c = c1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f53599d |= Integer.MIN_VALUE;
        return this.f53598c.b(null, this);
    }
}
