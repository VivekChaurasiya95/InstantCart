package in.swiggy.android.overlays.trackCrouton.store.impl;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.overlays.trackCrouton.store.impl.TrackCroutonStoreV4Impl", f = "TrackCroutonStoreV4Impl.kt", l = {PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, 119, 121, 126}, m = "initPolling", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TrackCroutonStoreV4Impl$initPolling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f61538a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f61539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f61540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f61541e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackCroutonStoreV4Impl$initPolling$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f61540d = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61539c = obj;
        this.f61541e |= Integer.MIN_VALUE;
        return b.f(this.f61540d, null, this);
    }
}
