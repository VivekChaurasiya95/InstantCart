package in.swiggy.android.utils.locationdefaulting;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.utils.locationdefaulting.AddressReDefaultingUtil", f = "AddressReDefaultingUtil.kt", l = {314, 320}, m = "evaluateReDefaultingL2", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AddressReDefaultingUtil$evaluateReDefaultingL2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f68048a;
    public Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f68049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f68050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68051e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressReDefaultingUtil$evaluateReDefaultingL2$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f68050d = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f68049c = obj;
        this.f68051e |= Integer.MIN_VALUE;
        return this.f68050d.c(null, null, this);
    }
}
