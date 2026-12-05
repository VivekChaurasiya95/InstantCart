package in.swiggy.android.imCart;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.InstamartCartImpl", f = "InstamartCartImpl.kt", l = {223, 224}, m = "merge", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartCartImpl$merge$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f51951a;
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f51952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f51953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f51954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f51955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f51956g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b0 f51957h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f51958i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartImpl$merge$1(b0 b0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f51957h = b0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f51956g = obj;
        this.f51958i |= Integer.MIN_VALUE;
        return this.f51957h.n(null, false, null, false, this);
    }
}
