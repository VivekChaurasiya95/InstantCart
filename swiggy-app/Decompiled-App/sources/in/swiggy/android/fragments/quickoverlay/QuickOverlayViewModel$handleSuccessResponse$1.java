package in.swiggy.android.fragments.quickoverlay;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.quickoverlay.QuickOverlayViewModel", f = "QuickOverlayViewModel.kt", l = {1342}, m = "handleSuccessResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class QuickOverlayViewModel$handleSuccessResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f51451a;
    public final /* synthetic */ v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f51452c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickOverlayViewModel$handleSuccessResponse$1(v vVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = vVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f51451a = obj;
        this.f51452c |= Integer.MIN_VALUE;
        return v.S3(this.b, null, false, false, this);
    }
}
