package in.swiggy.android.feature.deviceId;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.feature.deviceId.DeviceIdWorker", f = "DeviceIdWorker.kt", l = {55}, m = "retryRequests", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DeviceIdWorker$retryRequests$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f48510a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f48511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DeviceIdWorker f48512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f48513e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceIdWorker$retryRequests$1(DeviceIdWorker deviceIdWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f48512d = deviceIdWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f48511c = obj;
        this.f48513e |= Integer.MIN_VALUE;
        return this.f48512d.e(null, this);
    }
}
