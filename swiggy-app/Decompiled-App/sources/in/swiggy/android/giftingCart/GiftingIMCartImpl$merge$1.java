package in.swiggy.android.giftingCart;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.giftingCart.GiftingIMCartImpl", f = "GiftingIMCartImpl.kt", l = {390, 391}, m = "merge", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class GiftingIMCartImpl$merge$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f51617a;
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f51618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f51619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f51620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f51621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f51622g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftingIMCartImpl$merge$1(g gVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f51621f = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f51620e = obj;
        this.f51622g |= Integer.MIN_VALUE;
        return g.g(this.f51621f, null, false, this);
    }
}
