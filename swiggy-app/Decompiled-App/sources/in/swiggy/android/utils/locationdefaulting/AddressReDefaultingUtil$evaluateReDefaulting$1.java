package in.swiggy.android.utils.locationdefaulting;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.utils.locationdefaulting.AddressReDefaultingUtil", f = "AddressReDefaultingUtil.kt", l = {293, 299}, m = "evaluateReDefaulting", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AddressReDefaultingUtil$evaluateReDefaulting$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f68044a;
    public Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f68045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f68046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68047e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressReDefaultingUtil$evaluateReDefaulting$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f68046d = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f68045c = obj;
        this.f68047e |= Integer.MIN_VALUE;
        return this.f68046d.b(null, null, this);
    }
}
