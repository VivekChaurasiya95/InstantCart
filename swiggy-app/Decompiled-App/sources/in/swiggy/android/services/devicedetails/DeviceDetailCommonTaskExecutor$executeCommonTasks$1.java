package in.swiggy.android.services.devicedetails;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.devicedetails.DeviceDetailCommonTaskExecutor", f = "DeviceDetailCommonTaskExecutor.kt", l = {26}, m = "executeCommonTasks", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DeviceDetailCommonTaskExecutor$executeCommonTasks$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f64353a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f64354c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceDetailCommonTaskExecutor$executeCommonTasks$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f64353a = obj;
        this.f64354c |= Integer.MIN_VALUE;
        return this.b.a(null, null, null, null, this);
    }
}
