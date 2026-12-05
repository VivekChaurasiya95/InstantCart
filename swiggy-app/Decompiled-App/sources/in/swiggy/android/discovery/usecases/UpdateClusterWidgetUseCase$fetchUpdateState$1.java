package in.swiggy.android.discovery.usecases;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.UpdateClusterWidgetUseCase", f = "UpdateClusterWidgetUseCase.kt", l = {61}, m = "fetchUpdateState", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class UpdateClusterWidgetUseCase$fetchUpdateState$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f42756a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a2 f42757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42758d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateClusterWidgetUseCase$fetchUpdateState$1(a2 a2Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f42757c = a2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f42758d |= Integer.MIN_VALUE;
        return a2.a(this.f42757c, null, this);
    }
}
