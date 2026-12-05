package in.swiggy.android.dependencyconfig;

import in.swiggy.android.imCart.data.i;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dependencyconfig.SwiggyLynxInterfaceImpl", f = "SwiggyLynxInterfaceImpl.kt", l = {531, 532}, m = "getImCartV2", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SwiggyLynxInterfaceImpl$getImCartV2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f41459a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f41460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41461d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyLynxInterfaceImpl$getImCartV2$1(g gVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f41460c = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f41461d |= Integer.MIN_VALUE;
        return this.f41460c.e(this);
    }
}
