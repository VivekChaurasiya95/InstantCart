package in.swiggy.android.instamart.crosssell.core;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.crosssell.core.IMCrossSellCoordinator", f = "IMCrossSellCoordinator.kt", l = {334}, m = "resolveAnchorEventually", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class IMCrossSellCoordinator$resolveAnchorEventually$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f53457a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f53458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f53459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f53460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f53461f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMCrossSellCoordinator$resolveAnchorEventually$1(e eVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f53460e = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f53459d = obj;
        this.f53461f |= Integer.MIN_VALUE;
        return this.f53460e.c(null, this);
    }
}
