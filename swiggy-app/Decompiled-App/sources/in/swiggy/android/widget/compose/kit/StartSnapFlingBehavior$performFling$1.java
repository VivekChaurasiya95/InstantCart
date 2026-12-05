package in.swiggy.android.widget.compose.kit;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.compose.kit.StartSnapFlingBehavior", f = "StartSnapFlingBehavior.kt", l = {SkeinParameters.PARAM_TYPE_OUTPUT, 64}, m = "performFling", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class StartSnapFlingBehavior$performFling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.foundation.gestures.h1 f69838a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f69839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f69840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f69841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f69842f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartSnapFlingBehavior$performFling$1(z0 z0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f69841e = z0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f69840d = obj;
        this.f69842f |= Integer.MIN_VALUE;
        return this.f69841e.a(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this);
    }
}
