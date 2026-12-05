package in.swiggy.android.imCart.data.network;

import in.swiggy.android.instamart_base.store.m;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.data.network.CartRemoteRepositoryImpl", f = "CartRemoteRepositoryImpl.kt", l = {91}, m = "publishCart", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CartRemoteRepositoryImpl$publishCart$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f52290a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f52291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f52292d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartRemoteRepositoryImpl$publishCart$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f52291c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f52292d |= Integer.MIN_VALUE;
        return this.f52291c.d(null, null, null, null, null, null, this);
    }
}
