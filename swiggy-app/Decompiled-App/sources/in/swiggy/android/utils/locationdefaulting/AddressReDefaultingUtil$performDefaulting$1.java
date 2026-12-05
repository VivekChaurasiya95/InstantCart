package in.swiggy.android.utils.locationdefaulting;

import in.swiggy.koordinates.addressDefaulting.models.i;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.utils.locationdefaulting.AddressReDefaultingUtil", f = "AddressReDefaultingUtil.kt", l = {361, 369}, m = "performDefaulting", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AddressReDefaultingUtil$performDefaulting$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f68055a;
    public Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f68056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f68057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f68058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f68059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f68060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f68061h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressReDefaultingUtil$performDefaulting$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f68060g = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f68059f = obj;
        this.f68061h |= Integer.MIN_VALUE;
        return this.f68060g.l(null, false, false, null, this);
    }
}
