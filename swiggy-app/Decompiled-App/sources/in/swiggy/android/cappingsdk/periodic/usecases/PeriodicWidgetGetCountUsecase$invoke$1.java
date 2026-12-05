package in.swiggy.android.cappingsdk.periodic.usecases;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.cappingsdk.periodic.usecases.PeriodicWidgetGetCountUsecase", f = "PeriodicWidgetGetCountUsecase.kt", l = {14}, m = "invoke", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PeriodicWidgetGetCountUsecase$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31019a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31020c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicWidgetGetCountUsecase$invoke$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31019a = obj;
        this.f31020c |= Integer.MIN_VALUE;
        return this.b.a(null, this);
    }
}
