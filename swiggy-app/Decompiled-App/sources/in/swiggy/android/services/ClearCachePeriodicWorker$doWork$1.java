package in.swiggy.android.services;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.ClearCachePeriodicWorker", f = "ClearCachePeriodicWorker.kt", l = {219}, m = "doWork", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ClearCachePeriodicWorker$doWork$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f64256a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ClearCachePeriodicWorker f64257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f64258d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClearCachePeriodicWorker$doWork$1(ClearCachePeriodicWorker clearCachePeriodicWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f64257c = clearCachePeriodicWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f64258d |= Integer.MIN_VALUE;
        return this.f64257c.a(this);
    }
}
