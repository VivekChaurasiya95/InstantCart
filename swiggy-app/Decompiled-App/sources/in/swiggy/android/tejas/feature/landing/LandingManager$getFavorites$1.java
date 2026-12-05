package in.swiggy.android.tejas.feature.landing;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.tejas.feature.landing.LandingManager", f = "LandingManager.kt", l = {PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE}, m = "getFavorites", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class LandingManager$getFavorites$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingManager$getFavorites$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.b(null, null, null, this);
    }
}
