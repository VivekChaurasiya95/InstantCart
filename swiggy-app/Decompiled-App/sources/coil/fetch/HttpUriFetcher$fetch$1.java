package coil.fetch;

import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil.fetch.HttpUriFetcher", f = "HttpUriFetcher.kt", l = {76, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE}, m = RemoteConfigComponent.FETCH_FILE_NAME)
@Metadata(k = 3, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HttpUriFetcher$fetch$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f13185a;
    public coil.disk.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f13186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f13187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f13188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13189f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpUriFetcher$fetch$1(k kVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f13188e = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13187d = obj;
        this.f13189f |= Integer.MIN_VALUE;
        return this.f13188e.a(this);
    }
}
