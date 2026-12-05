package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.LandingCollectionNavEntry", f = "LandingCollectionNavEntry.kt", l = {613}, m = "showSnackbar", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class LandingCollectionNavEntry$showSnackbar$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.widget.compose.kit.t1 f34034a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l6 f34035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34036d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionNavEntry$showSnackbar$1(l6 l6Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f34035c = l6Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f34036d |= Integer.MIN_VALUE;
        return l6.c(this.f34035c, null, null, this);
    }
}
