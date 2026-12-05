package in.swiggy.android.cappingsdk.periodic.usecases;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.cappingsdk.periodic.usecases.PeriodicWidgetResetCountUsecase", f = "PeriodicWidgetResetCountUsecase.kt", l = {17, 28}, m = "invoke", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PeriodicWidgetResetCountUsecase$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.cappingsdk.periodic.data.models.d f31021a;
    public in.swiggy.android.cappingsdk.periodic.data.models.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f31023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f31024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f31025f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicWidgetResetCountUsecase$invoke$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f31024e = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31023d = obj;
        this.f31025f |= Integer.MIN_VALUE;
        return this.f31024e.a(null, this);
    }
}
