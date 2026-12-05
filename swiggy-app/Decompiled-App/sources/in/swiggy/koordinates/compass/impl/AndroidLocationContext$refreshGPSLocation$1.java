package in.swiggy.koordinates.compass.impl;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.koordinates.compass.impl.AndroidLocationContext", f = "AndroidLocationContext.kt", l = {100}, m = "refreshGPSLocation", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AndroidLocationContext$refreshGPSLocation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f84997a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f84998c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidLocationContext$refreshGPSLocation$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f84997a = obj;
        this.f84998c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
