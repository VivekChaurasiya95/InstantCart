package defpackage;

import com.bureau.devicefingerprint.models.devicedataholder.DeviceDataHolder;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "com.bureau.devicefingerprint.DataMapper", f = "DataMapper.kt", l = {221}, m = "getAsyncOSData")
public final class aes$key extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f0 f60a;
    public DeviceDataHolder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DeviceDataHolder f61c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f62d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f63e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f64f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aes$key(f0 f0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f63e = f0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f62d = obj;
        this.f64f |= Integer.MIN_VALUE;
        return this.f63e.a(null, this);
    }
}
