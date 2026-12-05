package in.swiggy.android.track.v4.viewmodels;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.TrackOrderFragmentV4ViewModel", f = "TrackOrderFragmentV4ViewModel.kt", l = {2652}, m = "handleImmersiveAdsVideo", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TrackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f67369a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f67370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f67371d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$1(p pVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f67370c = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f67371d |= Integer.MIN_VALUE;
        return this.f67370c.t4(false, this);
    }
}
