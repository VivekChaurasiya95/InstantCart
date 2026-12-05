package in.swiggy.android.feature.deviceId;

import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.feature.deviceId.DeviceIdWorker", f = "DeviceIdWorker.kt", l = {119, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU}, m = "doWork", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DeviceIdWorker$doWork$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f48508a;
    public final /* synthetic */ DeviceIdWorker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f48509c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceIdWorker$doWork$1(DeviceIdWorker deviceIdWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = deviceIdWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f48508a = obj;
        this.f48509c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
