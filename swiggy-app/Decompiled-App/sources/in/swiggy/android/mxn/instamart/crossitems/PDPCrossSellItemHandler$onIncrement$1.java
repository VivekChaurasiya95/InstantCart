package in.swiggy.android.mxn.instamart.crossitems;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.instamart.crossitems.PDPCrossSellItemHandler", f = "PDPCrossSellItemHandler.kt", l = {118, 136, 140}, m = "onIncrement", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PDPCrossSellItemHandler$onIncrement$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f59784a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f59785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59786d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PDPCrossSellItemHandler$onIncrement$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f59785c = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f59786d |= Integer.MIN_VALUE;
        return c.a(this.f59785c, null, null, null, null, null, null, this);
    }
}
