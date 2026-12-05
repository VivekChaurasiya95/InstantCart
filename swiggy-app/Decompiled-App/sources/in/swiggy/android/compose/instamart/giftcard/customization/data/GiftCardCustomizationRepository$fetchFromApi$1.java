package in.swiggy.android.compose.instamart.giftcard.customization.data;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.giftcard.customization.data.GiftCardCustomizationRepository", f = "GiftCardCustomizationRepository.kt", l = {25}, m = "fetchFromApi-gIAlu-s", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class GiftCardCustomizationRepository$fetchFromApi$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f33191a;
    public final /* synthetic */ n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33192c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftCardCustomizationRepository$fetchFromApi$1(n nVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f33191a = obj;
        this.f33192c |= Integer.MIN_VALUE;
        Object objB = this.b.b(null, this);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : new Result(objB);
    }
}
