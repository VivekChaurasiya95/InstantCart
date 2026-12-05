package in.swiggy.android.cappingsdk.integration;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "in.swiggy.android.cappingsdk.integration.SyncWidgetUsecase", f = "SyncWidgetUsecase.kt", l = {37, 40}, m = "invoke", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SyncWidgetUsecase$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f30927a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30928c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncWidgetUsecase$invoke$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f30927a = obj;
        this.f30928c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
