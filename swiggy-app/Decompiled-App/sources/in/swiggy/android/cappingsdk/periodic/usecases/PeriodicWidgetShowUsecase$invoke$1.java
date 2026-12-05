package in.swiggy.android.cappingsdk.periodic.usecases;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.cappingsdk.periodic.usecases.PeriodicWidgetShowUsecase", f = "PeriodicWidgetShowUsecase.kt", l = {22}, m = "invoke", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PeriodicWidgetShowUsecase$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.cappingsdk.periodic.data.models.d f31026a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f31027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31028d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicWidgetShowUsecase$invoke$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f31027c = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f31028d |= Integer.MIN_VALUE;
        return this.f31027c.a(null, this);
    }
}
