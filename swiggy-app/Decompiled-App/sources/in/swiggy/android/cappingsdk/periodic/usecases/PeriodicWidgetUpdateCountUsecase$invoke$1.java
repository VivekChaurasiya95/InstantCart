package in.swiggy.android.cappingsdk.periodic.usecases;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.cappingsdk.periodic.usecases.PeriodicWidgetUpdateCountUsecase", f = "PeriodicWidgetUpdateCountUsecase.kt", l = {16, Argon2Parameters.ARGON2_VERSION_13}, m = "invoke", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PeriodicWidgetUpdateCountUsecase$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.cappingsdk.periodic.data.models.d f31029a;
    public in.swiggy.android.cappingsdk.periodic.data.models.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f31031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f31032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f31033f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicWidgetUpdateCountUsecase$invoke$1(e eVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f31032e = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31031d = obj;
        this.f31033f |= Integer.MIN_VALUE;
        return this.f31032e.a(null, this);
    }
}
