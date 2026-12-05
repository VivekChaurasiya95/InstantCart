package in.swiggy.android.instamart.store;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.store.InstamartSearchStoreManager", f = "InstamartSearchStoreManager.kt", l = {92, 97, 100, 101, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE, 118, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU}, m = "getAPIResponseWithCacheHit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartSearchStoreManager$getAPIResponseWithCacheHit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.instamart.models.i f54117a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f54118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f54119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f54120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f54121f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartSearchStoreManager$getAPIResponseWithCacheHit$1(j jVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f54120e = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f54119d = obj;
        this.f54121f |= Integer.MIN_VALUE;
        return this.f54120e.d(null, this);
    }
}
