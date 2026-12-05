package in.swiggy.android.track.v4.viewmodels;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.TrackActionsFragmentViewModel", f = "TrackActionsFragmentViewModel.kt", l = {625}, m = "updateD2RInstruction", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TrackActionsFragmentViewModel$updateD2RInstruction$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.track.v4.data.trackactions.m f67356a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f67357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f67358d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackActionsFragmentViewModel$updateD2RInstruction$1(i iVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f67357c = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f67358d |= Integer.MIN_VALUE;
        return i.R3(this.f67357c, null, this);
    }
}
