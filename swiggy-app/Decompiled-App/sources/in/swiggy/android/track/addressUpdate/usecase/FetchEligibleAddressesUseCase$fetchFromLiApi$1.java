package in.swiggy.android.track.addressUpdate.usecase;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.addressUpdate.usecase.FetchEligibleAddressesUseCase", f = "FetchEligibleAddressesUseCase.kt", l = {52}, m = "fetchFromLiApi", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FetchEligibleAddressesUseCase$fetchFromLiApi$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f66243a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f66244c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchEligibleAddressesUseCase$fetchFromLiApi$1(f fVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f66243a = obj;
        this.f66244c |= Integer.MIN_VALUE;
        return this.b.a(null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, this);
    }
}
