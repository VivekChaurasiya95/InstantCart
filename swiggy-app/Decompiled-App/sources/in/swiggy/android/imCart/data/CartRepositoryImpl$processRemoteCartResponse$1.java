package in.swiggy.android.imCart.data;

import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.data.CartRepositoryImpl", f = "CartRepositoryImpl.kt", l = {119, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU, 125, 126, 127, 141, 145, 147, 148, 152, 153}, m = "processRemoteCartResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CartRepositoryImpl$processRemoteCartResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.imCart.data.network.g f52216a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f52217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f52218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f52219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f52220f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartRepositoryImpl$processRemoteCartResponse$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f52219e = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f52218d = obj;
        this.f52220f |= Integer.MIN_VALUE;
        return this.f52219e.c(null, false, this);
    }
}
