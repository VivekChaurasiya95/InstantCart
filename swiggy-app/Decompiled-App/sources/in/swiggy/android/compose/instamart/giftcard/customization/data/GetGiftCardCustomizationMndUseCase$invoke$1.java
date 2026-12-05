package in.swiggy.android.compose.instamart.giftcard.customization.data;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.giftcard.customization.data.GetGiftCardCustomizationMndUseCase", f = "GetGiftCardCustomizationMndUseCase.kt", l = {37}, m = "invoke-gIAlu-s", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class GetGiftCardCustomizationMndUseCase$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f33187a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33188c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetGiftCardCustomizationMndUseCase$invoke$1(l lVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f33187a = obj;
        this.f33188c |= Integer.MIN_VALUE;
        Object objA = this.b.a(null, this);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : new Result(objA);
    }
}
