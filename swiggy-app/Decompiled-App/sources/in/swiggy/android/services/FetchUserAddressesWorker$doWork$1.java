package in.swiggy.android.services;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.FetchUserAddressesWorker", f = "FetchUserAddressesWorker.kt", l = {49}, m = "doWork", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FetchUserAddressesWorker$doWork$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f64267a;
    public final /* synthetic */ FetchUserAddressesWorker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f64268c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchUserAddressesWorker$doWork$1(FetchUserAddressesWorker fetchUserAddressesWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = fetchUserAddressesWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f64267a = obj;
        this.f64268c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
